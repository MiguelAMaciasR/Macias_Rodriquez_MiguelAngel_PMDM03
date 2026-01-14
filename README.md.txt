Introducción
Esta aplicación Android es como un proyecto práctico para aprender a integrar servicios en la nube con Firebase dentro de una app real.
Está inspirada en la serie Rick y Morty y permite a cada usuario gestionar los episodios que ha visto.
La app consume la API pública de Rick y Morty para mostrar los episodios y sus datos.
Cada usuario puede marcar episodios como vistos y consultar estadísticas personalizadas.
El acceso está protegido mediante Firebase Authentication, evitando el uso sin iniciar sesión.
Además, se almacenan los datos del usuario en Firebase Firestore, mejorando la experiencia y persistencia.

Características principales
    • Autenticación de usuarios mediante Firebase Authentication, utilizando email y contraseña para garantizar que cada usuario accede a sus propios datos.
    • Listado de episodios de Rick y Morty obtenido desde la API pública, mostrado en un RecyclerView de forma clara y ordenada.
    • Filtro de episodios, que permite alternar entre todos los episodios y solo aquellos marcados como vistos por el usuario.
    • Marcado de episodios como vistos, con persistencia en Firebase Firestore para mantener el estado sincronizado entre sesiones.
    • Vista de detalle de episodio, donde se muestra información  de personajes que aparecen en cada episodio( en mi caso la misma).
    • Pantalla de estadísticas, que refleja el progreso del usuario y el número de episodios vistos en una gráfica visual .
    • Pantalla de ajustes, donde se permite cambiar , el tema visual (claro/oscuro) y cerrar sesión.
    • Sección “Acerca de”, con información del desarrollador y la versión de la aplicación.

Tecnologías utilizadas
    • Kotlin como lenguaje principal para el desarrollo de la aplicación Android.
    • Firebase Authentication para la gestión de usuarios, permitiendo el registro e inicio de sesión mediante email y contraseña.
    • Firebase Firestore como base de datos en la nube para almacenar los episodios marcados como vistos y el progreso de cada usuario.
    • Retrofit para el consumo de la API pública de Rick y Morty y la obtención de los datos de episodios y personajes.
    • RecyclerView para mostrar de forma eficiente y dinámica la lista de episodios y personajes.
    • Navigation Component para gestionar la navegación entre fragments y el menú lateral de la aplicación.
    • SharedPreferences para almacenar los ajustes del usuario y el tema visual.
    • Material Components para seguir las guías de diseño de Material Design y mejorar la experiencia de usuario.
    • ViewBinding para un acceso seguro y sencillo a los elementos de la interfaz gráfica.


Instrucciones de uso
    1. Clonar el repositorio
Clonamos el proyecto desde GitHub usando el comando git clone y  lo abrimos directamente en Android Studio.
    2. Configurar Firebase
Accedemos a Firebase Console y creamos un nuevo proyecto. Añadimos una aplicación Android indicando exactamente el mismo package name del proyecto. Descargamos el archivo google-services.json y lo colócamos dentro de la carpeta /app.
En Firebase activamos Authentication (Email/Password) y Firestore Database.
    3. Ejecutar la aplicación
Sincronizamos Gradle en Android Studio y ejecutamos la app en un emulador o dispositivo físico. Iniciamos sesión con un usuario existente o creamos uno nuevo para comenzar a usar la aplicación.


Conclusiones del desarrollador
El desarrollo de esta aplicación me ha permitido aplicar de forma práctica conceptos clave de Android, integrando servicios en la nube y una arquitectura basada en fragments. A lo largo del proyecto ha aprendido a gestionar la autenticación de usuarios con Firebase, almacenar información persistente en Firestore y consumir datos de una API externa.
Las principales dificultades han estado relacionadas con el control del flujo de navegación y la gestión del estado entre pantallas, especialmente para evitar accesos no deseados sin autenticación y sincronizar correctamente los episodios marcados como vistos. Por ello, el proyecto me ha servido para mejorar la capacidad de depuración, organización del código y comprensión del ciclo de vida de Activities y Fragments, lo cual me vendrá bien para futuros desarrollos Android.
