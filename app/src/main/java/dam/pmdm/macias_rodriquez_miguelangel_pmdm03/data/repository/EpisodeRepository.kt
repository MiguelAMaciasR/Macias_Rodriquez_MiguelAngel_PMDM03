package dam.pmdm.macias_rodriquez_miguelangel_pmdm03.data.repository

import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.model.Episode

/**
 * Repositorio global de episodios.
 *
 * Almacena la lista completa de episodios obtenidos desde la API
 * para que pueda ser reutilizada por otros fragments (Stats, Detail, etc.).
 */
object EpisodeRepository {

    /**
     * Lista completa de episodios cargados desde la API.
     */
    var allEpisodes: List<Episode> = emptyList()
}
