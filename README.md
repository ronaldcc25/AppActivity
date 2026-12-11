# Informe: Taller práctico — Layouts en Android Studio

---

## 1. Objetivo

Investigar y aplicar los principales tipos de layouts de Android Studio (`LinearLayout`, `RelativeLayout`, `ConstraintLayout`, `FrameLayout` y `GridLayout`) integrados en una aplicación con botonera principal, logrando interfaces funcionales, ordenadas y adaptables a distintos tamaños y orientaciones de pantalla.

---

## 2. Desarrollo de los ejercicios

### Pantalla principal (`MainActivity`)
Se reutilizó el proyecto desarrollado en clases conservando el título, las imágenes y la botonera principal, ampliándola a cinco botones enlazados mediante `Intent` hacia cada actividad del taller.

<img width="391" height="877" alt="image" src="https://github.com/user-attachments/assets/8640099f-73a6-46ce-9e26-e6de98af7b49" />

### Ejercicio 1: `LinearLayout` — Tarjeta de perfil (`ejercicio1.xml`)
Se construyó una tarjeta de perfil vertical con foto, nombre, carrera, una fila horizontal de tres botones (**Seguir**, **Mensaje** y **Compartir**) y un `TextView` de biografía limitado a tres líneas mediante `android:maxLines="3"`.

- **Análisis (`layout_weight = 2` en el segundo botón):** El botón **Mensaje** pasa a ocupar el doble de ancho que **Seguir** y **Compartir** (ambos con peso `1`). Esto sucede porque, al usar `layout_width="0dp"`, `LinearLayout` distribuye todo el ancho disponible de manera proporcional a la suma total de pesos

<img width="392" height="881" alt="image" src="https://github.com/user-attachments/assets/7d6dc1a2-7d45-4fa6-8438-fbc00fcb1698" />


### Ejercicio 2: `RelativeLayout` — Tarjeta de noticia (`ejercicio2.xml`)
Se creó una tarjeta con imagen a la izquierda (`@+id/imgNoticia`), título, fecha y nombre del autor ubicados a su derecha, y el botón **Leer más** alineado al borde inferior de la imagen usando `android:layout_alignBottom="@id/imgNoticia"` y `android:layout_alignParentEnd="true"`.

- **Eliminar el `id` de la imagen ¿Qué pasaría?¿Por qué las demás vistas dejarían de posicionarse bien?:** Si se elimina `@+id/imgNoticia`, el proyecto no compila mientras otras vistas lo referencien en `layout_toEndOf` o `layout_alignBottom`. Si además se quitan esas referencias, todas las vistas pierden su punto de anclaje relativo y se apilan en la esquina superior izquierda del contenedor, porque `RelativeLayout` depende de los identificadores para ubicar los elementos entre sí.

<img width="391" height="881" alt="image" src="https://github.com/user-attachments/assets/37fa82f0-68dc-462c-9a3c-1785d0f6515e" />


### Ejercicio 3: `ConstraintLayout` — Pantalla de login (`ejercicio3.xml`)
Se diseñó una pantalla de inicio de sesión con título, campos de correo y contraseña (`0dp` / *match constraint*), casilla `CheckBox` **Recordarme**, una `Guideline` vertical al 50% para colocar los botones **Ingresar** y **Cancelar** lado a lado, y el enlace de registro.

- **Orientación horizontal:** Con márgenes grandes el contenido inferior podía quedar cortado al rotar el dispositivo. Al reducir los márgenes superiores y envolver el `ConstraintLayout` en un `ScrollView` (`fillViewport="true"`), la pantalla se mantiene totalmente visible y usable en horizontal.
- **Eliminar una restricción horizontal:** Al quitar una restricción horizontal de una vista, el editor muestra una advertencia de restricción faltante y en el emulador la vista se desplaza por defecto al borde izquierdo (`x = 0`). Si tenía `layout_width="0dp"`, al perder uno de sus dos extremos deja de expandirse correctamente.

<img width="1600" height="719" alt="image" src="https://github.com/user-attachments/assets/15c0f84d-e0ea-4e1d-8545-12661802fa42" />


### Ejercicio 4: `FrameLayout` — Ícono con insignia y banner (`ejercicio4.xml`)
Se implementó un ícono con una insignia de notificación (`"3"`) ubicada en la esquina inferior derecha (`android:layout_gravity="bottom|end"`), junto a un segundo ejemplo tipo banner con una imagen de fondo y un texto centrado encima (`android:layout_gravity="center"`).

- **Cambio de orden de vistas en el XML:** Siempre queda al frente la vista declarada al final del archivo XML. `FrameLayout` dibuja sus vistas hijas en orden secuencial: la primera se dibuja al fondo y las siguientes se superponen encima. Por ello, si `ImageView` va después del `TextView`, la imagen oculta la insignia.

<img width="390" height="880" alt="image" src="https://github.com/user-attachments/assets/f765bcde-6fed-4bf8-9cea-cd261f4e749d" />


### Ejercicio 5: `GridLayout` — Calculadora básica (`ejercicio5.xml`)
Se implementó una pantalla superior (`TextView` alineado a la derecha con `textSize="40sp"`) sobre un `GridLayout` de 4 columnas (`columnCount="4"`) con los botones del `0` al `9`, punto decimal, `C`, `=`, `+`, `-`, `×` y `÷`, asignando dos columnas (`layout_columnSpan="2"` y `layout_columnWeight="2"`) a los botones `0`, `C` y `=`.

<img width="392" height="877" alt="image" src="https://github.com/user-attachments/assets/051881b5-5152-40cd-a1fd-d7c5d6828e20" />


---

## 3. Preguntas de verificación

1. **¿Qué ventaja ofrece `ConstraintLayout` frente a anidar varios `LinearLayout`?**
   Permite construir pantallas complejas dentro de una jerarquía plana (un solo contenedor), evitando múltiples niveles de anidamiento. Esto mejora el rendimiento al medir y renderizar vistas y facilita diseños adaptables mediante restricciones, porcentajes y `Guideline`.

2. **¿Para qué sirve usar `0dp` junto con `layout_weight`?**
   Indica a `LinearLayout` que no calcule el tamaño de la vista según su contenido en esa dimensión, sino únicamente según el peso asignado. Así se reparte el espacio disponible de forma exacta y proporcional y se evitan cálculos de medición redundantes.

3. **¿Cuál es la diferencia entre `gravity` y `layout_gravity`?**
   `android:gravity` define la alineación del contenido interno de una vista (por ejemplo, el texto dentro de un `TextView` o los hijos dentro de un `LinearLayout`), mientras que `android:layout_gravity` define la posición de la propia vista dentro de su contenedor padre (por ejemplo, ubicar una insignia en `bottom|end` dentro de un `FrameLayout`).

4. **¿Por qué se recomienda usar `dp` para medidas y `sp` para texto?**
   `dp` (*density-independent pixels*) mantiene proporciones visuales consistentes en pantallas con diferentes densidades de píxeles; `sp` (*scale-independent pixels*) cumple la misma función y además respeta la configuración de tamaño de fuente elegida por el usuario para accesibilidad.

5. **¿Qué problema genera anidar demasiados layouts y cómo se puede evitar?**
   Aumenta el costo de las fases de medición (*measure*) y posicionamiento (*layout*) —en especial al anidar `LinearLayout` con `layout_weight`—, lo que puede causar lentitud o caída de fotogramas y dificulta el mantenimiento del XML. Se evita utilizando `ConstraintLayout` para mantener una jerarquía plana.

---

## 4. Conclusiones y recomendaciones

### Conclusiones
- Cada layout de Android cumple un propósito específico: `LinearLayout` para apilar y distribuir por pesos, `RelativeLayout` para relaciones directas entre vistas, `ConstraintLayout` para diseños complejos con jerarquía plana, `FrameLayout` para superponer elementos y `GridLayout` para cuadrículas regulares.
- Combinar correctamente unidades (`dp` y `sp`), restricciones y `ScrollView` garantiza que las pantallas se mantengan legibles y funcionales tanto en orientación vertical como horizontal.
- Organizar cada ejercicio en su propia `Activity` conectada desde la botonera principal permite probar y mantener cada diseño de manera ordenada dentro de un mismo proyecto.

### Recomendaciones
- Preferir `ConstraintLayout` para pantallas complejas o formularios, evitando anidar múltiples `LinearLayout` innecesariamente.
- Probar siempre cada interfaz en orientación vertical y horizontal en el emulador para detectar cortes o solapamientos.
- En proyectos de producción, centralizar textos y colores en `strings.xml` y `colors.xml` para facilitar el mantenimiento y la internacionalización.
