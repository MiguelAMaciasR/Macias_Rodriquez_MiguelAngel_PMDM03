package dam.pmdm.macias_rodriquez_miguelangel_pmdm03.network

import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.model.EpisodeResponse
import retrofit2.http.GET

/**
 * Definimos los endpoints de la API de Rick & Morty.
 *
 * Desde esta interfaz declaramos las llamadas HTTP
 * que usaremos con Retrofit.
 */
interface RickAndMortyApi {

    // Obtenemos la lista de episodios desde el endpoint /episode
    // Usamos suspend para poder llamarlo desde corrutinas
    @GET("episode")
    suspend fun getEpisodes(): EpisodeResponse
}
