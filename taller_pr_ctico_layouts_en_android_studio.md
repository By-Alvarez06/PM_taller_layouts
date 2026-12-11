# Taller práctico: Layouts en Android Studio

**Entorno:** Android Studio (plantilla *Empty Views Activity*)

## 1. Objetivo del taller

Investigar y aplicar los principales tipos de layouts de Android Studio (`LinearLayout`, `RelativeLayout`, `ConstraintLayout`, `FrameLayout` y `GridLayout`) para construir interfaces de usuario funcionales, ordenadas y adaptables a distintos tamaños de pantalla.

## 2. Requisitos previos

Usando el proyecto anterior desarrollado en clases, asignamos para cada ejercicio una ventana de la botonera principal.

## 3. Repaso rápido

| Layout | Cómo organiza las vistas | Úsalo cuando... |
| :--- | :--- | :--- |
| **LinearLayout** | En una fila o columna (`orientation`) | Necesitas apilar elementos o repartir espacio con `layout_weight` |
| **RelativeLayout** | Por posición respecto a otras vistas o al padre | Interfaces simples con relaciones del tipo "debajo de" o "a la derecha de" |
| **ConstraintLayout** | Mediante restricciones entre vistas | Pantallas complejas con jerarquía plana (recomendado por Google) |
| **FrameLayout** | Apila vistas una sobre otra | Superponer elementos, como una insignia sobre una imagen |
| **GridLayout** | En filas y columnas | Cuadrículas como calculadoras o galerías |

---

## 4. Ejercicio 1: LinearLayout — Tarjeta de perfil

* **Meta:** Construir una tarjeta de perfil con foto, nombre, carrera y dos botones del mismo ancho.
* **Conceptos que se practican:** `orientation`, `gravity`, `layout_weight`, `layout_marginTop`, layouts anidados.

**Código base (`ejercicio1.xml`):**

```xml
<?xml version="1.0" encoding="utf-8"?>
<LinearLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:orientation="vertical"
    android:gravity="center_horizontal"
    android:padding="24dp">

    <ImageView
        android:layout_width="120dp"
        android:layout_height="120dp"
        android:src="@mipmap/ic_launcher_round"
        android:contentDescription="Foto de perfil" />

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="16dp"
        android:text="Nombre Apellido"
        android:textSize="22sp"
        android:textStyle="bold" />

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:text="Estudiante de Computación · UTPL"
        android:textSize="14sp" />

    <LinearLayout
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_marginTop="24dp"
        android:orientation="horizontal">

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:text="Seguir" />

        <Button
            android:layout_width="0dp"
            android:layout_height="wrap_content"
            android:layout_weight="1"
            android:layout_marginStart="8dp"
            android:text="Mensaje" />
    </LinearLayout>
</LinearLayout>
```

**Tareas:**
1. Ejecuta el código y verifica que ambos botones ocupan el mismo ancho.
2. Cambia el `layout_weight` del segundo botón a `2`. ¿Qué ocurre y por qué?
3. Agrega un tercer botón "Compartir" que ocupe el mismo espacio que "Seguir".
4. Agrega debajo un `TextView` con una biografía de tres líneas y limita su ancho con `android:maxLines`.

---

## 5. Ejercicio 2: RelativeLayout — Tarjeta de noticia

* **Meta:** Crear una tarjeta con imagen a la izquierda, título y fecha a su derecha y un botón "Leer más" alineado al final.
* **Conceptos que se practican:** `layout_toEndOf`, `layout_below`, `layout_alignParentEnd`, `id`.

**Código base (`ejercicio2.xml`):**

```xml
<?xml version="1.0" encoding="utf-8"?>
<RelativeLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:padding="16dp">

    <ImageView
        android:id="@+id/imgNoticia"
        android:layout_width="80dp"
        android:layout_height="80dp"
        android:src="@mipmap/ic_launcher"
        android:contentDescription="Imagen de la noticia" />

    <TextView
        android:id="@+id/tvTitulo"
        android:layout_width="match_parent"
        android:layout_height="wrap_content"
        android:layout_toEndOf="@id/imgNoticia"
        android:layout_marginStart="12dp"
        android:text="Título de la noticia"
        android:textSize="18sp"
        android:textStyle="bold" />

    <TextView
        android:id="@+id/tvFecha"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_below="@id/tvTitulo"
        android:layout_toEndOf="@id/imgNoticia"
        android:layout_marginStart="12dp"
        android:text="11 de diciembre de 2026" />

    <Button
        android:id="@+id/btnLeer"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_below="@id/imgNoticia"
        android:layout_alignParentEnd="true"
        android:layout_marginTop="12dp"
        android:text="Leer más" />
</RelativeLayout>
```

**Tareas:**
1. Agrega un `TextView` con el nombre del autor, ubicado debajo de la fecha.
2. Mueve el botón "Leer más" para que quede alineado al borde inferior de la imagen usando `layout_alignBottom`.
3. Reflexiona: ¿qué pasaría si eliminas el `id` de la imagen? ¿Por qué las demás vistas dejarían de posicionarse bien?

---

## 6. Ejercicio 3: ConstraintLayout — Pantalla de login

* **Meta:** Diseñar una pantalla de inicio de sesión con título, dos campos de texto, un botón y un enlace de registro, todos centrados y adaptables.
* **Conceptos que se practican:** restricciones horizontales y verticales, `0dp` (*match constraint*), márgenes entre vistas.

**Código base (`ejercicio3.xml`):**

```xml
<?xml version="1.0" encoding="utf-8"?>
<androidx.constraintlayout.widget.ConstraintLayout
    xmlns:android="http://schemas.android.com/apk/res/android"
    xmlns:app="http://schemas.android.com/apk/res-auto"
    android:layout_width="match_parent"
    android:layout_height="match_parent"
    android:padding="24dp">

    <TextView
        android:id="@+id/tvTitulo"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="64dp"
        android:text="Iniciar sesión"
        android:textSize="28sp"
        android:textStyle="bold"
        app:layout_constraintTop_toTopOf="parent"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <EditText
        android:id="@+id/etCorreo"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_marginTop="32dp"
        android:hint="Correo electrónico"
        android:inputType="textEmailAddress"
        app:layout_constraintTop_toBottomOf="@id/tvTitulo"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <EditText
        android:id="@+id/etClave"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_marginTop="16dp"
        android:hint="Contraseña"
        android:inputType="textPassword"
        app:layout_constraintTop_toBottomOf="@id/etCorreo"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <Button
        android:id="@+id/btnIngresar"
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_marginTop="24dp"
        android:text="Ingresar"
        app:layout_constraintTop_toBottomOf="@id/etClave"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />

    <TextView
        android:id="@+id/tvRegistro"
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_marginTop="16dp"
        android:text="¿No tienes cuenta? Regístrate"
        app:layout_constraintTop_toBottomOf="@id/btnIngresar"
        app:layout_constraintStart_toStartOf="parent"
        app:layout_constraintEnd_toEndOf="parent" />
</androidx.constraintlayout.widget.ConstraintLayout>
```

**Tareas:**
1. Rota el emulador a horizontal. ¿La pantalla sigue siendo usable? Si no, ajusta los márgenes.
2. Agrega una casilla `CheckBox` "Recordarme" entre la contraseña y el botón, actualizando las restricciones del botón.
3. Usa una *guideline* vertical al 50 % para colocar "Ingresar" y un segundo botón "Cancelar" lado a lado.
4. Elimina una restricción horizontal de cualquier vista y observa qué ocurre en el emulador. Explica el resultado.

---

## 7. Ejercicio 4: FrameLayout — Ícono con insignia de notificación

* **Meta:** Superponer un contador de notificaciones sobre un ícono.
* **Conceptos que se practican:** apilamiento de vistas y `layout_gravity`.

**Código base (`ejercicio4.xml`):**

```xml
<?xml version="1.0" encoding="utf-8"?>
<FrameLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="wrap_content"
    android:layout_height="wrap_content"
    android:layout_margin="32dp">

    <ImageView
        android:layout_width="100dp"
        android:layout_height="100dp"
        android:src="@mipmap/ic_launcher"
        android:contentDescription="Ícono de mensajes" />

    <TextView
        android:layout_width="wrap_content"
        android:layout_height="wrap_content"
        android:layout_gravity="top|end"
        android:background="#E53935"
        android:padding="6dp"
        android:text="3"
        android:textColor="#FFFFFF"
        android:textStyle="bold" />
</FrameLayout>
```

**Tareas:**
1. Mueve la insignia a la esquina inferior derecha.
2. Cambia el orden de las vistas en el XML. ¿Qué vista queda al frente y por qué?
3. Crea un segundo ejemplo: una imagen de fondo con un texto centrado encima (como un banner).

---

## 8. Ejercicio 5: GridLayout — Calculadora básica

* **Meta:** Construir el teclado de una calculadora de 4 columnas.
* **Conceptos que se practican:** `columnCount`, `layout_columnWeight`, `layout_columnSpan`.

**Código base (`ejercicio5.xml`):**

```xml
<?xml version="1.0" encoding="utf-8"?>
<GridLayout xmlns:android="http://schemas.android.com/apk/res/android"
    android:layout_width="match_parent"
    android:layout_height="wrap_content"
    android:columnCount="4"
    android:padding="8dp">

    <Button
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_columnWeight="1"
        android:text="7" />

    <Button
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_columnWeight="1"
        android:text="8" />

    <Button
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_columnWeight="1"
        android:text="9" />

    <Button
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_columnWeight="1"
        android:text="÷" />

    <Button
        android:layout_width="0dp"
        android:layout_height="wrap_content"
        android:layout_columnWeight="2"
        android:layout_columnSpan="2"
        android:text="0" />
</GridLayout>
```

**Tareas:**
1. Completa el teclado con las filas del 4 al 6, del 1 al 3, y las teclas `C`, `=`, `+`, `-`, `×`.
2. Haz que el botón `=` ocupe dos columnas.
3. Agrega encima del teclado un `TextView` de pantalla (alineado a la derecha, `textSize` de `40sp`) para mostrar el resultado.

---

## 9. Preguntas de verificación

Responde de forma breve en el informe de entrega:

1. ¿Qué ventaja ofrece `ConstraintLayout` frente a anidar varios `LinearLayout`?
2. ¿Para qué sirve usar `0dp` junto con `layout_weight`?
3. ¿Cuál es la diferencia entre `gravity` y `layout_gravity`?
4. ¿Por qué se recomienda usar `dp` para medidas y `sp` para texto?
5. ¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?

## 10. Entregables

* Proyecto completo en un repositorio de GitHub.
* Capturas de pantalla de cada ejercicio ejecutándose en el emulador.
* Informe breve con las respuestas a las preguntas de verificación.
* Conclusiones y recomendaciones.