package dam.pmdm.macias_rodriquez_miguelangel_pmdm03.ui.episodes

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.R
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.databinding.ItemEpisodeBinding
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.model.Episode


/**
 * Adapter encargado de mostrar la lista de episodios en el RecyclerView.
 *
 * Gestionamos:
 * - El pintado de cada episodio
 * - El estado "visto / no visto"
 * - Los eventos de click y check
 */
class EpisodeAdapter(
    private var episodes: List<Episode>,
    private val onChecked: (Episode, Boolean) -> Unit,
    private val onClick: (Episode) -> Unit
) : RecyclerView.Adapter<EpisodeAdapter.EpisodeViewHolder>() {

    /**
     * ViewHolder que contiene las vistas del item de episodio.
     *
     * Usamos ViewBinding para acceder de forma segura a las vistas.
     */
    inner class EpisodeViewHolder(val binding: ItemEpisodeBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EpisodeViewHolder {
        // Inflamos el layout del item de episodio
        val binding = ItemEpisodeBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return EpisodeViewHolder(binding)
    }

    override fun onBindViewHolder(holder: EpisodeViewHolder, position: Int) {
        // Obtenemos el episodio correspondiente a la posición
        val episode = episodes[position]

        // Mostramos los datos básicos del episodio
        holder.binding.tvName.text = episode.name
        holder.binding.tvCode.text = episode.episode
        holder.binding.tvDate.text = episode.air_date

        // Reiniciamos el listener para evitar llamadas duplicadas
        holder.binding.checkboxViewed.setOnCheckedChangeListener(null)

        // Aplicamos el estado actual del episodio
        holder.binding.checkboxViewed.isChecked = episode.isViewed

        // Aplicamos el estilo visual según si está visto o no
        applyViewedStyle(holder, episode)

        // Escuchamos cambios en el checkbox
        holder.binding.checkboxViewed.setOnCheckedChangeListener { _, checked ->
            // Actualizamos el estado del modelo
            episode.isViewed = checked

            // Notificamos al fragment el cambio
            onChecked(episode, checked)

            // Volvemos a aplicar el estilo visual
            applyViewedStyle(holder, episode)
        }

        // Gestionamos el click sobre el item completo
        holder.itemView.setOnClickListener {
            onClick(episode)
        }
    }

    override fun getItemCount() = episodes.size

    /**
     * Actualizamos la lista mostrada en el RecyclerView.
     *
     * Se usa para aplicar filtros sin volver a llamar a la API.
     */
    fun updateList(newList: List<Episode>) {
        episodes = newList
        notifyDataSetChanged()
    }

    /**
     * Aplicamos el estilo visual según el estado del episodio.
     *
     * Usamos colores y transparencia para diferenciar vistos y no vistos.
     */
    private fun applyViewedStyle(holder: EpisodeViewHolder, episode: Episode) {
        val context = holder.itemView.context

        if (episode.isViewed) {
            // Episodio visto → color verde
            val green = context.getColor(R.color.rm_green_neon)
            holder.binding.tvName.setTextColor(green)
            holder.binding.tvCode.setTextColor(green)
            holder.binding.tvDate.setTextColor(green)
            holder.binding.root.alpha = 0.85f
        } else {
            // Episodio no visto → color rojo
            val red = context.getColor(R.color.rm_red_raspberry)
            holder.binding.tvName.setTextColor(red)
            holder.binding.tvCode.setTextColor(red)
            holder.binding.tvDate.setTextColor(red)
            holder.binding.root.alpha = 1f
        }
    }
}


