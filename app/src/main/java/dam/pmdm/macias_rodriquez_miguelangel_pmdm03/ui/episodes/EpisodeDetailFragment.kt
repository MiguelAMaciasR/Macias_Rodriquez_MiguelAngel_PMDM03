package dam.pmdm.macias_rodriquez_miguelangel_pmdm03.ui.episodes

import android.os.Bundle
import android.view.View
import android.widget.Switch
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.navArgs
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.R
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.data.repository.EpisodeRepository

/**
* Fragment que muestra el detalle de un episodio.
*
* Permite:
* - Mostrar información del episodio
* - Marcarlo como visto o no visto
* - Persistir el estado en Firestore
*/
class EpisodeDetailFragment : Fragment(R.layout.fragment_episode_detail) {

    // Recuperamos los argumentos de navegación de SafeArgs
    private val args: EpisodeDetailFragmentArgs by navArgs()

    // Instancia de Firestore
    private val db = FirebaseFirestore.getInstance()

    // ID del usuario autenticado
    private val userId = FirebaseAuth.getInstance().currentUser?.uid

    // Referencias a las vistas del layout
    private lateinit var txtName: TextView
    private lateinit var txtCode: TextView
    private lateinit var txtDate: TextView
    private lateinit var switchViewed: Switch

    /**
     * Método llamado cuando la vista del fragment está creada.
     *
     * Aquí:
     * - Inicializamos las vistas
     * - Cargamos los datos del episodio
     * - Configuramos el listener del Switch
     */
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inicializamos las vistas
        txtName = view.findViewById(R.id.txtName)
        txtCode = view.findViewById(R.id.txtCode)
        txtDate = view.findViewById(R.id.txtDate)
        switchViewed = view.findViewById(R.id.switchViewed)

        // Obtenemos el id del episodio recibido por navegación
        val episodeId = args.episodeId

        // Cargamos los datos del episodio
        loadEpisode(episodeId)

        // Listener único para controlar el estado del episodio
        switchViewed.setOnCheckedChangeListener { _, isChecked ->

            // Buscamos el episodio en el repositorio
            val episode = EpisodeRepository.allEpisodes
                .firstOrNull { it.id == episodeId }
                ?: return@setOnCheckedChangeListener

            // Actualizamos el estado en memoria
            episode.isViewed = isChecked

            // Persistimos el estado en Firestore
            if (isChecked) {
                markAsViewed(episodeId)
            } else {
                unmarkAsViewed(episodeId)
            }
        }
    }

    /**
     * Carga los datos del episodio desde el repositorio.
     *
     * Se usa el repositorio como fuente de verdad
     * para mantener sincronía con la lista.
     */
    private fun loadEpisode(episodeId: Int) {

        val episode = EpisodeRepository.allEpisodes
            .firstOrNull { it.id == episodeId }
            ?: return

        // Mostramos los datos en pantalla
        txtName.text = episode.name
        txtCode.text = episode.episode
        txtDate.text = episode.air_date

        // Aplicamos el estado actual del switch
        switchViewed.isChecked = episode.isViewed
    }

    /**
     * Marca el episodio como visto en Firestore.
     */
    private fun markAsViewed(episodeId: Int) {
        userId ?: return

        db.collection("users")
            .document(userId)
            .collection("viewedEpisodes")
            .document(episodeId.toString())
            .set(mapOf("viewed" to true))
    }

    /**
     * Elimina el episodio de la lista de vistos en Firestore.
     */
    private fun unmarkAsViewed(episodeId: Int) {
        userId ?: return

        db.collection("users")
            .document(userId)
            .collection("viewedEpisodes")
            .document(episodeId.toString())
            .delete()
    }

}
