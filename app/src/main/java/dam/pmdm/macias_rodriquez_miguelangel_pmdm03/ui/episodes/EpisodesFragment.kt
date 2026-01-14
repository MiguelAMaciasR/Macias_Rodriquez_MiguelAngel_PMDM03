package dam.pmdm.macias_rodriquez_miguelangel_pmdm03.ui.episodes

import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.R
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.data.repository.EpisodeRepository
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.databinding.FragmentEpisodesBinding
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.model.Episode
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.network.RetrofitInstance
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await

/**
 * Fragment principal que muestra la lista de episodios.
 *
 * Funcionalidades:
 * - Consumimos la API de Rick & Morty (Retrofit)
 * - Consultamos episodios vistos en Firestore
 * - Permitimos marcar episodios como vistos
 * - Aplicamos filtros (TODOS / VISTOS) sin recargar la API
 */
class EpisodesFragment : Fragment(R.layout.fragment_episodes) {

    // ViewBinding
    private var _binding: FragmentEpisodesBinding? = null
    private val binding get() = _binding!!

    // Controlamos la carga inicial
    private var firstLoad = true

    // Firebase
    private val db = FirebaseFirestore.getInstance()
    private val userId = FirebaseAuth.getInstance().currentUser?.uid

    // Lista completa de episodios
    private val allEpisodes = mutableListOf<Episode>()

    // Adapter del RecyclerView
    private lateinit var adapter: EpisodeAdapter

    // Estado del filtro actual
    private var showingViewedOnly = false

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentEpisodesBinding.bind(view)

        setHasOptionsMenu(true)

        // Configuramos el RecyclerView
        binding.recyclerEpisodes.layoutManager =
            LinearLayoutManager(requireContext())

        // Creamos el adapter una única vez
        adapter = EpisodeAdapter(
            allEpisodes,

            { episode, checked ->
                // Actualizamos el estado del episodio
                episode.isViewed = checked

                // Persistimos el cambio en Firestore
                if (checked) saveViewedEpisode(episode)
                else deleteViewedEpisode(episode)
            },

            { episode ->
                // Navegamos al detalle del episodio
                val bundle = Bundle().apply {
                    putInt("episodeId", episode.id)
                }
                findNavController().navigate(
                    R.id.actionEpisodesFragmentToEpisodeDetailFragment,
                    bundle
                )

}
                )

        binding.recyclerEpisodes.adapter = adapter

        // Cargamos los episodios solo la primera vez
        loadEpisodes()
    }

    /**
     * Cargamos los episodios desde la API y Firestore.
     *
     * Evitamos recargas innecesarias usando la bandera firstLoad.
     */
    private fun loadEpisodes() {
        if (!firstLoad) return

        firstLoad = false

        viewLifecycleOwner.lifecycleScope.launch {
            try {
                // Obtenemos los episodios vistos del usuario
                val viewedIds = getViewedEpisodes()

                // Llamamos a la API
                val response = RetrofitInstance.api.getEpisodes()

                allEpisodes.clear()

                // Combinamos datos de API y Firestore
                response.results.forEach { episode ->
                    episode.isViewed =
                        episode.isViewed || viewedIds.contains(episode.id)
                    allEpisodes.add(episode)
                }

                // Guardamos la lista completa en el repositorio
                EpisodeRepository.allEpisodes = allEpisodes

                // Mostramos la lista según el filtro actual
                showEpisodes()

            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    /**
     * Mostramos los episodios aplicando el filtro seleccionado.
     */
    private fun showEpisodes() {
        val listToShow = if (showingViewedOnly) {
            allEpisodes.filter { it.isViewed }
        } else {
            allEpisodes
        }

        // Notificamos al adapter el cambio de datos
        adapter.updateList(listToShow)
    }

    /**
     * Guardamos un episodio como visto en Firestore.
     */
    private fun saveViewedEpisode(episode: Episode) {
        userId ?: return
        db.collection("users")
            .document(userId)
            .collection("viewedEpisodes")
            .document(episode.id.toString())
            .set(mapOf("viewed" to true))
    }

    /**
     * Eliminamos un episodio de la lista de vistos en Firestore.
     */
    private fun deleteViewedEpisode(episode: Episode) {
        userId ?: return
        db.collection("users")
            .document(userId)
            .collection("viewedEpisodes")
            .document(episode.id.toString())
            .delete()
    }

    /**
     * Obtenemos los IDs de los episodios vistos por el usuario.
     */
    private suspend fun getViewedEpisodes(): Set<Int> {
        userId ?: return emptySet()

        val snapshot = db.collection("users")
            .document(userId)
            .collection("viewedEpisodes")
            .get()
            .await()

        return snapshot.documents
            .mapNotNull { it.id.toIntOrNull() }
            .toSet()
    }

    /**
     * Crea el menú de opciones del fragment.
     *
     * Se utiliza para inflar el menú superior que permite
     * filtrar los episodios (TODOS / VISTOS).
     *
     * @param menu Menú donde se inflan las opciones
     * @param inflater Inflater encargado de cargar el menú XML
     */
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        // Inflamos el menú de filtros
        inflater.inflate(R.menu.menu_episodes, menu)
    }

    /**
     * Gestiona la selección de opciones del menú.
     *
     * Permite cambiar el filtro de episodios mostrados:
     * - Mostrar todos los episodios
     * - Mostrar solo los episodios marcados como vistos
     *
     * @param item Opción de menú seleccionada
     * @return true si la opción ha sido gestionada
     */
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_all -> {
                showingViewedOnly = false
                showEpisodes()
                true
            }
            R.id.action_viewed -> {
                showingViewedOnly = true
                showEpisodes()
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }


    /**
     * Método del ciclo de vida que se ejecuta cuando el fragment
     * vuelve a primer plano.
     *
     * Se utiliza para refrescar la lista de episodios,
     * por ejemplo, tras volver desde el detalle de un episodio.
     */
    override fun onResume() {
        super.onResume()

        // Mostramos la toolbar al entrar en Episodios
        (requireActivity() as AppCompatActivity)
            .supportActionBar?.show()

        // Refrescamos la lista al volver del detalle
        showEpisodes()
    }



    /**
     * Se ejecuta cuando la vista del fragment se destruye.
     *
     * Liberamos el ViewBinding para evitar fugas de memoria,
     * ya que el fragment puede seguir existiendo sin su vista.
     */
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }



}


