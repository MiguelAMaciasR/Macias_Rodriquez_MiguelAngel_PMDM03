package dam.pmdm.macias_rodriquez_miguelangel_pmdm03.ui.stats

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.R
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.data.repository.EpisodeRepository

/**
 * Fragment que muestra estadísticas de progreso del usuario.
 *
 * Calculamos:
 * - Episodios vistos
 * - Episodios no vistos
 * - Porcentaje total
 *
 * Mostramos la información en texto y en una gráfica circular.
 */
class StatsFragment : Fragment(R.layout.fragment_stats) {

    // Inicializamos Firebase
    private val db = FirebaseFirestore.getInstance()
    private val userId = FirebaseAuth.getInstance().currentUser?.uid

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Referenciamos las vistas
        val txtStats = view.findViewById<TextView>(R.id.txtStats)
        val pieChart = view.findViewById<PieChart>(R.id.pieChart)

        // Obtenemos el total de episodios desde el repositorio
        val totalEpisodes = EpisodeRepository.allEpisodes.size

        // Si no hay usuario autenticado, salimos
        userId ?: return

        // Consultamos en Firestore los episodios vistos por el usuario
        db.collection("users")
            .document(userId)
            .collection("viewedEpisodes")
            .get()
            .addOnSuccessListener { snapshot ->

                // Calculamos estadísticas básicas
                val viewed = snapshot.size()
                val notViewed = totalEpisodes - viewed
                val percent =
                    if (totalEpisodes > 0) (viewed * 100) / totalEpisodes else 0

                // Mostramos el resumen en texto
                txtStats.text =
                    "Has visto $viewed de $totalEpisodes episodios ($percent%)"

                // Creamos las entradas para la gráfica
                val entries = listOf(
                    PieEntry(viewed.toFloat(), "Vistos"),
                    PieEntry(notViewed.toFloat(), "No vistos")
                )

                // Configuramos el dataset de la gráfica
                val dataSet = PieDataSet(entries, "")
                dataSet.colors = listOf(
                    requireContext().getColor(R.color.rm_green),
                    requireContext().getColor(R.color.rm_dark_blue)
                )
                dataSet.valueTextSize = 14f

                // Aplicamos los datos a la gráfica
                pieChart.data = PieData(dataSet)
                pieChart.description.isEnabled = false
                pieChart.centerText = "$percent%"
                pieChart.animateY(800)
            }
    }
}
