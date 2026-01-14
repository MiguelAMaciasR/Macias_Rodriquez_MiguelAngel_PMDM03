package dam.pmdm.macias_rodriquez_miguelangel_pmdm03

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity


/**
 * Activity encargada del registro de nuevos usuarios.
 *
 * Actualmente solo carga la interfaz gráfica del registro,
 * quedando preparada para añadir lógica de validación
 * o integración con Firebase Authentication.
 */
class RegisterActivity : AppCompatActivity() {

    /**
     * Método que se ejecuta al crear la actividad.
     *
     * Inicializa la pantalla de registro asociando
     * el layout correspondiente.
     *
     * @param savedInstanceState Estado previo de la actividad
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)
    }
}
