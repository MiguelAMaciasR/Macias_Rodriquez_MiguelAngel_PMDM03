package dam.pmdm.macias_rodriquez_miguelangel_pmdm03.ui.settings

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.Switch
import androidx.appcompat.app.AppCompatDelegate
import androidx.fragment.app.Fragment
import com.google.firebase.auth.FirebaseAuth
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.LoginActivity
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.R


/**
 * Fragment de ajustes de la aplicación.
 *
 * Permitimos:
 * - Activar o desactivar el modo oscuro
 * - Cerrar sesión del usuario actual
 */
class SettingsFragment : Fragment(R.layout.fragment_settings) {

    // Switch para cambiar el tema de la app
    private lateinit var switchTheme: Switch

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Inicializamos las vistas
        switchTheme = view.findViewById(R.id.switchTheme)
        val btnLogout = view.findViewById<Button>(R.id.btnLogout)

        // Obtenemos las preferencias compartidas
        val prefs = requireContext()
            .getSharedPreferences("settings", Context.MODE_PRIVATE)

        // Recuperamos el estado del modo oscuro
        val darkMode = prefs.getBoolean("dark_mode", false)
        switchTheme.isChecked = darkMode
        applyTheme(darkMode)

        // Escuchamos cambios en el switch del tema
        switchTheme.setOnCheckedChangeListener { _, isChecked ->
            // Guardamos la preferencia
            prefs.edit().putBoolean("dark_mode", isChecked).apply()

            // Aplicamos el tema seleccionado
            applyTheme(isChecked)
        }

        btnLogout.setOnClickListener {

            // Cerramos sesión en Firebase
            FirebaseAuth.getInstance().signOut()

            // Volvemos a la pantalla de login
            val intent = Intent(requireContext(), LoginActivity::class.java)

            // Limpiamos la pila para que no pueda volver atrás
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK

            startActivity(intent)
        }
    }

     /**
     * Aplicamos el tema claro u oscuro a la aplicación.
     */
    private fun applyTheme(darkMode: Boolean) {
        AppCompatDelegate.setDefaultNightMode(
            if (darkMode)
                AppCompatDelegate.MODE_NIGHT_YES
            else
                AppCompatDelegate.MODE_NIGHT_NO
        )
    }
}

