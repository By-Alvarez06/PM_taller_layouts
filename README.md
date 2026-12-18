# Taller práctico: Layouts en Android Studio

Proyecto desarrollado en **Android Studio** (*Empty Views Activity*) para practicar y comparar los principales tipos de layouts en Android: `LinearLayout`, `RelativeLayout`, `ConstraintLayout`, `FrameLayout` y `GridLayout`, integrados mediante una botonera en la pantalla principal.

## Información del entorno

* **Lenguaje:** Kotlin y XML (Views clásicas)
* **Plantilla:** *Empty Views Activity*
* **Android Gradle Plugin (AGP):** `9.5.3`
* **SDK:** `minSdk = 29`, `targetSdk = 37`, `compileSdk = 37`
* **Dependencias principales:** `androidx.appcompat`, `androidx.constraintlayout`, `androidx.core:core-ktx`, `com.google.android.material`

---

## Estructura del proyecto y navegación

La pantalla de inicio (`MainActivity`) mantiene su diseño original (título, íconos y botón hacia `HOME`) y agrega debajo la sección **"Ejercicios del Taller"** dentro de un `ScrollView`, con un botón para abrir cada ejercicio en su propia `Activity` (todas declaradas en `app/src/main/AndroidManifest.xml`).

| Pantalla / Ejercicio | Activity | Layout XML | Contenedor principal | Descripción |
| :--- | :--- | :--- | :--- | :--- |
| **Menú principal** | `MainActivity.kt` | `activity_main.xml` | `ConstraintLayout` + `ScrollView` / `LinearLayout` | Pantalla base y botonera de acceso |
| **Home** | `HOME.kt` | `activity_home.xml` | `ConstraintLayout` + `LinearLayout` | Pantalla secundaria base del proyecto |
| **Ejercicio 1** | `Ejercicio1Activity.kt` | `ejercicio1.xml` | `LinearLayout` | Tarjeta de perfil |
| **Ejercicio 2** | `Ejercicio2Activity.kt` | `ejercicio2.xml` | `RelativeLayout` | Tarjeta de noticia |
| **Ejercicio 3** | `Ejercicio3Activity.kt` | `ejercicio3.xml` | `ScrollView` + `ConstraintLayout` | Pantalla de login |
| **Ejercicio 4** | `Ejercicio4Activity.kt` | `ejercicio4.xml` | `LinearLayout` + `FrameLayout` | Ícono con insignia y banner |
| **Ejercicio 5** | `Ejercicio5Activity.kt` | `ejercicio5.xml` | `LinearLayout` + `GridLayout` | Calculadora básica |

---

## Desarrollo de los ejercicios y respuestas

### Ejercicio 1: `LinearLayout` — Tarjeta de perfil

* **Archivo:** `app/src/main/res/layout/ejercicio1.xml` / `Ejercicio1Activity.kt`
* **Implementación:**
  * Contenedor vertical centrado (`android:gravity="center_horizontal"`) con foto de perfil (`120dp` x `120dp`), nombre y carrera.
  * Fila horizontal anidada con tres botones (`btnSeguir`, `btnMensaje`, `btnCompartir`) usando `android:layout_width="0dp"` y `layout_weight`.
  * `TextView` (`tvBiografia`) debajo de los botones con `android:maxLines="3"` y `android:ellipsize="end"`.
* **Respuesta (Tarea 2 — ¿Qué ocurre al cambiar el `layout_weight` del segundo botón a `2` y por qué?):**
  * Con dos botones (`Seguir` = `1` y `Mensaje` = `2`), el espacio horizontal disponible se divide en `1 + 2 = 3` partes iguales: **Seguir** ocupa `1/3` y **Mensaje** ocupa `2/3` (el doble de ancho).
  * Al agregar el tercer botón **Compartir** con `layout_weight="1"` (Tarea 3), el peso total pasa a ser `1 + 2 + 1 = 4`, por lo que los botones quedan repartidos en **25%**, **50%** y **25%** del ancho disponible respectivamente.

---

### Ejercicio 2: `RelativeLayout` — Tarjeta de noticia

* **Archivo:** `app/src/main/res/layout/ejercicio2.xml` / `Ejercicio2Activity.kt`
* **Implementación:**
  * Imagen `imgNoticia` (`80dp` x `80dp`) a la izquierda; `tvTitulo`, `tvFecha` y `tvAutor` (Tarea 1) ubicados a su derecha (`layout_toEndOf="@id/imgNoticia"`) y apilados verticalmente con `layout_below`.
  * Botón `btnLeer` ("Leer más") alineado al borde inferior de la imagen (`layout_alignBottom="@id/imgNoticia"`) y al extremo final del padre (`layout_alignParentEnd="true"`) (Tarea 2).
* **Respuesta (Tarea 3 — ¿Qué pasaría si eliminas el `id` de la imagen?):**
  * Primero, el proyecto **no compilaría** porque `tvTitulo`, `tvFecha`, `tvAutor` y `btnLeer` referencian `@id/imgNoticia`.
  * Si también se quitaran esas referencias, las demás vistas perderían su anclaje relativo y el `RelativeLayout` las ubicaría por defecto en la esquina superior izquierda `(0, 0)`, superponiéndose unas sobre otras y sobre la imagen.

---

### Ejercicio 3: `ConstraintLayout` — Pantalla de login

* **Archivo:** `app/src/main/res/layout/ejercicio3.xml` / `Ejercicio3Activity.kt`
* **Implementación:**
  * Pantalla con título (`tvTitulo`), campos de correo (`etCorreo`) y contraseña (`etClave`) con ancho `0dp` (*match constraint*), casilla `CheckBox` (`cbRecordarme`), `Guideline` vertical al 50% (`guidelineCentro`), botones `btnIngresar` y `btnCancelar` lado a lado, y enlace de registro (`tvRegistro`).
* **Respuesta (Tarea 1 — Orientación horizontal):**
  * Al rotar a horizontal la altura disponible disminuye considerablemente y los márgenes verticales amplios del diseño base empujan los últimos elementos fuera de la pantalla. Para mantenerla usable, se redujeron los márgenes verticales y se envolvió el `ConstraintLayout` dentro de un `ScrollView` (`android:fillViewport="true"`).
* **Respuesta (Tarea 4 — ¿Qué ocurre al eliminar una restricción horizontal?):**
  * **En una vista con `wrap_content`** (por ejemplo `tvTitulo` si se quita `End_toEndOf`): deja de estar centrada y se alinea al borde de la restricción que conserva (`Start_toStartOf`). Si pierde ambas restricciones horizontales, queda pegada en `x = 0` (izquierda) y Android Studio marca una advertencia/error de restricción faltante.
  * **En una vista con `layout_width="0dp"`** (por ejemplo `etCorreo` si se quita `End_toEndOf`): al no tener dos restricciones opuestas entre las cuales estirarse, colapsa al ancho mínimo de su contenido (similar a `wrap_content`) alineada al lado que conservó la restricción.

---

### Ejercicio 4: `FrameLayout` — Ícono con insignia de notificación y banner

* **Archivo:** `app/src/main/res/layout/ejercicio4.xml` / `Ejercicio4Activity.kt`
* **Implementación:**
  * **Ejemplo 1:** `FrameLayout` con `ImageView` (`100dp` x `100dp`) y `TextView` `"3"` movido a la esquina inferior derecha usando `android:layout_gravity="bottom|end"` (Tarea 1).
  * **Ejemplo 2 (Tarea 3):** segundo `FrameLayout` tipo banner (`180dp` de altura) con `ImageView` de fondo (`@drawable/ic_launcher_background`, `scaleType="centerCrop"`) y `TextView` centrado encima (`android:layout_gravity="center"`).
* **Respuesta (Tarea 2 — ¿Qué vista queda al frente al cambiar el orden en el XML y por qué?):**
  * `FrameLayout` apila y dibuja sus vistas hijas en el **mismo orden en que están declaradas en el XML**: la primera vista queda al fondo y **la última queda al frente (encima)**. Si se coloca el `TextView` de la insignia antes que el `ImageView`, la imagen se dibuja encima y oculta el contador.

---

### Ejercicio 5: `GridLayout` — Calculadora básica

* **Archivo:** `app/src/main/res/layout/ejercicio5.xml` / `Ejercicio5Activity.kt`
* **Implementación:**
  * `TextView` superior (`tvPantalla`) alineado a la derecha (`android:gravity="end"`) con `textSize="40sp"` y texto `"0"` (Tarea 3).
  * `GridLayout` de 4 columnas (`android:columnCount="4"`) distribuido en 5 filas con `layout_width="0dp"` y `layout_columnWeight` (Tareas 1 y 2):
    * **Fila 1:** `C` (`layout_columnSpan="3"`, `layout_columnWeight="3"`), `÷` (`1`)
    * **Fila 2:** `7`, `8`, `9`, `×` (peso `1` cada uno)
    * **Fila 3:** `4`, `5`, `6`, `-` (peso `1` cada uno)
    * **Fila 4:** `1`, `2`, `3`, `+` (peso `1` cada uno)
    * **Fila 5:** `0` (`layout_columnSpan="2"`, `layout_columnWeight="2"`), `=` (`layout_columnSpan="2"`, `layout_columnWeight="2"`)

---

## Ampliación del Taller: Localización y Base de Datos (SQLite)

Para extender la funcionalidad práctica del proyecto, se agregaron dos nuevos módulos al menú principal que implementan componentes nativos avanzados de Android.

### Módulo GPS: Localización del Dispositivo
* **Archivos:** `InfoGPS.kt` / `activity_info_gps.xml`
* **Implementación:**
  * Uso de la API moderna de Google Play Services: `FusedLocationProviderClient`.
  * Validación de permisos de ubicación en tiempo de ejecución (`ACCESS_FINE_LOCATION` y `ACCESS_COARSE_LOCATION`). Si el usuario no los tiene, el sistema los solicita y, al aprobarlos (`onRequestPermissionsResult`), obtiene automáticamente las coordenadas.
  * Interfaz de usuario que exhibe la "Latitud" y "Longitud" actualizadas dinámicamente mediante un botón.
  * Botón "Regresar" que limpia la pila de actividades (`Intent.FLAG_ACTIVITY_CLEAR_TOP`) para evitar bucles de navegación.

### Módulo SQLite: Registro de Medidores de Agua
* **Implementación de Base de Datos:**
  * **Modelo (`Medidor.kt`):** *Data class* que estructura la información de los medidores (Código, Consumo, Barrio, Latitud, Longitud, Fecha).
  * **Controlador (`MedidorDbHelper.kt`):** Hereda de `SQLiteOpenHelper`. Se encarga de la creación de la base de datos `medidores.db`, su tabla principal, y provee las funciones `insertarMedidor()` y `obtenerTodos()` para escribir y leer datos.
* **Flujo de Usuario:**
  * **1. Registro (`RegistroMedidorActivity.kt`):** Pantalla de captura de datos (usando `EditText`). Reutiliza la lógica del módulo GPS para capturar las coordenadas exactas del registro mediante un botón "Obtener GPS". Utiliza `SimpleDateFormat` para sellar automáticamente la fecha del dispositivo en el registro.
  * **2. Visualización (`ListaMedidoresActivity.kt`):** Una segunda pantalla que exhibe el historial completo de medidores.
    * Utiliza `RecyclerView` (lista de alto rendimiento) conectado a un adaptador personalizado (`MedidorAdapter.kt`).
    * Muestra cada registro en tarjetas individuales (`item_medidor.xml`) con el formato requerido: **Código / Fecha** como título azul, seguido de los detalles técnicos.

---

## Personalización de la App

* **Splash Screen Moderno:** Se migró el inicio de la app a la API `androidx.core:core-splashscreen` que soporta de forma nativa los requerimientos de Android 12+. Este método usa `Theme.SplashScreen` y `installSplashScreen()` en el `MainActivity` para cargar la imagen de forma centralizada y limpia, reemplazando la antigua técnica de colocar imágenes en el fondo de la ventana (`layer-list`).
* **Adaptive Icons:** Se personalizó el icono de la aplicación (`images.png`) actualizando los archivos `ic_launcher.xml` e `ic_launcher_round.xml` (Mipmap). Se implementó un fondo sólido y la imagen de frente para soportar los recortes de iconos dinámicos de los distintos fabricantes (Samsung, Pixel, Xiaomi, etc.).
* **Iconografía en Pantalla Principal:** Se diseñaron iconos vectoriales (`ic_home`, `ic_star`, `ic_settings`) mediante Vector Drawables para reemplazar los placeholders originales en la barra superior.

---

## Preguntas de verificación

1. **¿Qué ventaja ofrece `ConstraintLayout` frente a anidar varios `LinearLayout`?**
   Permite construir interfaces complejas manteniendo una **jerarquía plana** (sin contenedores anidados), lo que reduce los pases de medición y dibujo, mejora el rendimiento de renderizado y facilita diseñar pantallas adaptables a distintos tamaños.

2. **¿Para qué sirve usar `0dp` junto con `layout_weight`?**
   Evita que Android mida primero el tamaño intrínseco del contenido de cada vista (en la dirección del peso) y le indica que asigne exactamente el espacio restante de forma proporcional al valor de `layout_weight`, logrando divisiones exactas y mejor rendimiento (un solo pase de medición).

3. **¿Cuál es la diferencia entre `gravity` y `layout_gravity`?**
   * `android:gravity` alinea el **contenido interno** de la propia vista (por ejemplo, el texto dentro de un `TextView` o los hijos dentro de un `LinearLayout`).
   * `android:layout_gravity` posiciona a la **vista completa** dentro de su contenedor padre (por ejemplo, centrar un `Button` dentro de un `LinearLayout` o ubicar una insignia en un `FrameLayout`).

4. **¿Por qué se recomienda usar `dp` para medidas y `sp` para texto?**
   * `dp` (*density-independent pixels*) escala según la densidad de píxeles de la pantalla para mantener dimensiones físicas consistentes en distintos dispositivos.
   * `sp` (*scale-independent pixels*) escala además según la preferencia de tamaño de fuente configurada por el usuario en el sistema, garantizando legibilidad y accesibilidad.

5. **¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?**
   Cada nivel adicional de anidación multiplica los pases de medición y posicionamiento (*measure* y *layout*), aumentando el tiempo de renderizado (lo que puede causar lentitud o *jank* en pantalla) y dificultando el mantenimiento del XML. Se evita usando `ConstraintLayout` para mantener jerarquías planas, eliminando contenedores redundantes y usando `layout_weight` o `GridLayout` según corresponda.

---

## Conclusiones y recomendaciones

### Conclusiones
* Cada layout responde a una necesidad concreta: `LinearLayout` es ideal para listas simples o repartos proporcionales con `layout_weight`; `RelativeLayout` sirve para relaciones directas entre vistas simples; `FrameLayout` resuelve superposiciones como insignias o banners; `GridLayout` simplifica cuadrículas como teclados; y `ConstraintLayout` unifica diseños complejos en una jerarquía plana.
* El uso correcto de restricciones, pesos (`0dp` + `layout_weight`) y `ScrollView` garantiza que una misma interfaz sea funcional tanto en orientación vertical como horizontal.

### Recomendaciones
* Utilizar `ConstraintLayout` como contenedor principal en pantallas con múltiples elementos para evitar anidaciones innecesarias.
* Verificar siempre el comportamiento de las pantallas en el emulador en **orientación vertical y horizontal** y en distintos tamaños de pantalla.
* Definir `id` descriptivos (por ejemplo, `tvTitulo`, `btnIngresar`, `imgNoticia`) y emplear siempre `dp` para dimensiones/márgenes y `sp` para tamaños de texto.

---

## Cómo ejecutar el proyecto

1. Clonar el repositorio y abrir la carpeta en **Android Studio**.
2. Esperar a que finalice la sincronización de Gradle.
3. Seleccionar un emulador o dispositivo físico y presionar **Run (`app`)**.
4. También es posible compilar el APK de depuración desde la terminal en la raíz del proyecto:
   ```bash
   ./gradlew assembleDebug
   ```

---

## Capturas de pantalla

> Espacio reservado para adjuntar las capturas de pantalla de cada ejercicio ejecutándose en el emulador antes de la entrega final:
>
> * Menú principal (`MainActivity`)

<img width="512" height="1115" alt="image" src="https://github.com/user-attachments/assets/514e9581-6e6c-4e10-a623-fdd4b4b404f0" />


> * Ejercicio 1 (`LinearLayout` — Tarjeta de perfil)

<img width="512" height="1115" alt="image" src="https://github.com/user-attachments/assets/1ae4802f-b51b-4ea6-9d18-af9ec6819dbe" />


> * Ejercicio 2 (`RelativeLayout` — Tarjeta de noticia)

<img width="512" height="1115" alt="image" src="https://github.com/user-attachments/assets/e3d0c993-9fa3-4b32-baf5-92c9f4ccde48" />


> * Ejercicio 3 (`ConstraintLayout` — Pantalla de login en vertical y horizontal)

<img width="512" height="1115" alt="image" src="https://github.com/user-attachments/assets/52e7c926-11f5-4d32-8603-53d0aa011451" />


> * Ejercicio 4 (`FrameLayout` — Ícono con insignia y banner)

<img width="512" height="1115" alt="image" src="https://github.com/user-attachments/assets/aa9ab0f8-9d17-45bd-97e9-ea5effaff5b4" />


> * Ejercicio 5 (`GridLayout` — Calculadora básica)

<img width="512" height="1115" alt="image" src="https://github.com/user-attachments/assets/5a609d9a-9ab3-482b-8d91-bb56d20e1808" />

> * Módulo: Pantalla de Localización GPS

<img width="468" height="1040" alt="image" src="https://github.com/user-attachments/assets/3d2316e0-93d0-4e55-9155-9bac55f6dec9" />

> * Módulo: Formulario Registro Medidor (SQLite + GPS)

<img width="468" height="1040" alt="image" src="https://github.com/user-attachments/assets/39fec32a-df68-4fdd-9c83-a3a3917f9df7" />

> * Módulo: Lista de Registros Guardados (SQLite + RecyclerView)

<img width="468" height="1040" alt="image" src="https://github.com/user-attachments/assets/05fb8d06-c8eb-474d-9c6f-104b2ad9449a" />


