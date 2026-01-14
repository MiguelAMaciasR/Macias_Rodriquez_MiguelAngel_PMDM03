package dam.pmdm.macias_rodriquez_miguelangel_pmdm03.model

/**
 * Clase que representa la respuesta completa de la API de Rick & Morty
 * Contiene la información de paginación y la lista de episodios
 */
data class EpisodeResponse(
    val info: Info,
    val results: List<Episode>
)

/**
 * Información de paginación que devuelve la API
 */
data class Info(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)

/**
 * Representa un episodio individual
 * Los nombres de las propiedades DEBEN coincidir con el JSON
 * para que Gson pueda mapear automáticamente
 */
data class Episode(
    val id: Int,
    val name: String,
    val episode: String,
    val air_date: String,
    val characters: List<String>,
    var isViewed: Boolean = false
)

