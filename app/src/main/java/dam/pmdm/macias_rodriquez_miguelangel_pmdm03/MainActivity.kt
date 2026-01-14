package dam.pmdm.macias_rodriquez_miguelangel_pmdm03

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import dam.pmdm.macias_rodriquez_miguelangel_pmdm03.databinding.ActivityMainBinding



/**
 * Activity principal de la aplicación.
 *
 * Se encarga de:
 * - Mostrar la interfaz base
 * - Configurar la Toolbar
 * - Configurar el NavHostFragment
 * - Gestionar el NavigationDrawer
 *
 * Esta Activity solo se lanza cuando el usuario
 * ya ha sido autenticado correctamente.
 */
class MainActivity : AppCompatActivity() {

    // ViewBinding asociado al layout activity_main.xml
    private lateinit var binding: ActivityMainBinding

    /**
     * Método de ciclo de vida llamado al crear la Activity.
     *
     * - Inicializa el ViewBinding
     * - Configura la Toolbar
     * - Configura la navegación principal
     */
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflamos el layout usando ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Establecemos la Toolbar como ActionBar
        setSupportActionBar(binding.toolbar)

        // Configuramos Navigation Component y Drawer
        configurarNavegacion()
    }

    /**
     * Configura el Navigation Component junto al DrawerLayout.
     *
     * Define los destinos principales de nivel superior,
     * que no mostrarán la flecha de "volver".
     */
    private fun configurarNavegacion() {

        // Obtenemos el NavHostFragment desde el layout
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment

        // Obtenemos el NavController
        val navController = navHostFragment.navController

        // Definimos los destinos principales del Drawer
        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.episodesFragment,
                R.id.statsFragment,
                R.id.settingsFragment,
                R.id.aboutFragment
            ),
            binding.drawerLayout
        )

        // Conectamos Toolbar con Navigation Component
        setupActionBarWithNavController(navController, appBarConfiguration)

        // Conectamos el menú lateral con el NavController
        binding.navigationView.setupWithNavController(navController)
    }

    /**
     * Gestiona el comportamiento del botón "Up" (flecha atrás).
     */
    override fun onSupportNavigateUp(): Boolean {

        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment

        return navHostFragment.navController.navigateUp()
                || super.onSupportNavigateUp()
    }
}
