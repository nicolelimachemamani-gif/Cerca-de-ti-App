# Cerca de Ti — App Android (APK)

Aplicación Android de **Cerca de Ti**, recomendador gastronómico (restaurantes, cafeterías y bares) desarrollado para la primera unidad del curso de **Sistemas de Recomendación**.

---

## ¿Cómo funciona?

La app (`pe.edu.unap.cercadeti`) envuelve la interfaz interactiva y el modelo preentrenado *item-based* (`CercaDeTi/app/src/main/assets/index.html`) dentro de un `WebView` nativo:

- **100 % offline para recomendar:** el modelo entrenado con datos reales de Yelp en Philadelphia (5,643 locales, 27,342 usuarios, 418,152 calificaciones) viene empaquetado en `assets/index.html` y las predicciones se calculan en el teléfono.
- **Persistencia local:** habilita `DOM Storage` (`localStorage`) para conservar los gustos, calificaciones y lugares guardados del usuario.
- **Integración nativa:**
  - Los enlaces externos (como **"Cómo llegar"** en Google Maps) se abren fuera de la app mediante `Intent.ACTION_VIEW`.
  - El botón físico **Atrás** de Android navega hacia atrás dentro de las vistas internas de la app antes de salir.

---

## Especificaciones técnicas

| Parámetro | Valor |
| --- | --- |
| **Package / Namespace** | `pe.edu.unap.cercadeti` |
| **`minSdk`** | 24 (Android 7.0) |
| **`targetSdk` / `compileSdk`** | 34 |
| **Java** | 17 |

---

## Cómo compilar el APK en Android Studio

1. Abre **Android Studio** y elige **File > Open** seleccionando la carpeta `CercaDeTi/` dentro de este repositorio.
2. Espera a que termine la sincronización de Gradle.
3. Ve a **Build > Build App Bundle(s) / APK(s) > Build APK(s)**.
4. El APK generado quedará en `CercaDeTi/app/build/outputs/apk/debug/app-debug.apk`.

Consulta [CercaDeTi/LEEME.txt](CercaDeTi/LEEME.txt) para más detalles.
