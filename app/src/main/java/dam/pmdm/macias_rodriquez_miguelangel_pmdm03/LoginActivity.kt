package dam.pmdm.macias_rodriquez_miguelangel_pmdm03

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.firebase.ui.auth.AuthUI
import com.google.firebase.auth.FirebaseAuth

/**
 * Activity encargada de la autenticación del usuario.
 *
 * Esta pantalla se muestra al iniciar la aplicación.
 * Si el usuario ya está autenticado en Firebase,
 * se redirige directamente a MainActivity.
 *
 * La autenticación se realiza mediante FirebaseUI
 * usando proveedor de email y contraseña.
 */
class LoginActivity : AppCompatActivity() {

    /**
     * Método de ciclo de vida llamado al crear la Activity.
     *
     * - Comprueba si el usuario ya está autenticado.
     * - Si lo está, evita mostrar el login y navega al flujo principal.
     * - Si no, carga el layout y lanza el login de FirebaseUI.
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Obtenemos el usuario autenticado actualmente en Firebase
        val user = FirebaseAuth.getInstance().currentUser

        // Si el usuario ya está logueado, vamos directamente a la app
        if (user != null) {
            startActivity(Intent(this, MainActivity::class.java))
            finish() // Cerramos esta Activity para que no vuelva atrás
            return
        }

        // Cargamos el layout del login
        setContentView(R.layout.activity_login)

        // Lanzamos el flujo de autenticación
        lanzarLogin()
    }

    /**
     * Lanza el intent de FirebaseUI para realizar el login.
     *
     * En este caso solo se permite autenticación por email.
     */
    private fun lanzarLogin() {

        // Lista de proveedores de autenticación permitidos
        val providers = arrayListOf(
            AuthUI.IdpConfig.EmailBuilder().build()
        )

        // Creamos el intent de login con FirebaseUI
        val intent = AuthUI.getInstance()
            .createSignInIntentBuilder()
            .setAvailableProviders(providers)
            .build()

        // Lanzamos la pantalla de login esperando resultado
        startActivityForResult(intent, 100)
    }

    /**
     * Recibe el resultado del proceso de autenticación.
     *
     * - Si el login es correcto, navega a MainActivity.
     * - Si falla o se cancela, se cierra la aplicación.
     */
    override fun onActivityResult(
        requestCode: Int,
        resultCode: Int,
        data: Intent?
    ) {
        super.onActivityResult(requestCode, resultCode, data)

        if (resultCode == RESULT_OK) {
            // Login correcto → entramos en la aplicación
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        } else {
            // Login cancelado o fallido → cerramos la app
            finish()
        }
    }
}
