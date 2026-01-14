package dam.pmdm.macias_rodriquez_miguelangel_pmdm03

import android.content.pm.PackageManager
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController

/**
 * Fragment que muestra información general sobre la aplicación.
 *
 * Desde aquí mostramos:
 * - La versión actual de la app
 * - Un botón para volver a la pantalla anterior
 */
class AboutFragment : Fragment(R.layout.fragment_about) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Referenciamos las vistas del layout
        val txtVersion = view.findViewById<TextView>(R.id.txtVersion)
        val btnClose = view.findViewById<Button>(R.id.btnClose)

        // Obtenemos la versión de la aplicación desde el sistema
        val versionName = try {
            requireContext()
                .packageManager
                .getPackageInfo(requireContext().packageName, 0)
                .versionName
        } catch (e: PackageManager.NameNotFoundException) {
            // Aplicamos un valor por defecto si ocurre algún error
            "1.0.0"
        }

        // Mostramos la versión en pantalla
        txtVersion.text = "Versión: $versionName"

        // Al pulsar cerrar, volvemos al fragment anterior
        btnClose.setOnClickListener {
            findNavController().navigateUp()
        }
    }
}



