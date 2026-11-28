# DocDoom — Selected Code Samples

These are deliberately scoped excerpts from the private DocDoom application source. They demonstrate selected implementation decisions without publishing complete feature files or the complete Android Studio project.

## 1. Native image compression

- `native-image-compression.cpp`: DocDoom-authored PNG pixel quantization and decoded-memory guard.
- `NativeImageCompressor.kt`: the Kotlin/JNI bridge that loads the native library and exposes JPEG/PNG compression entry points.
- Upstream codec work is provided by `libjpeg-turbo`, `libpng`, and `zlib`; their implementation source is not copied into this sample.

## 2. PDF compression safeguards

`pdf-compression-safeguards.kt` shows the PDF rebuild step used after image replacement and the fallback that copies the original if the optimized output is not smaller.

## 3. Offline DOCX rendering pipeline

`docx-rendering-pipeline.kt` shows the local WebView configuration, JavaScript bridge connection, and image-page assembly into `PdfDocument`. Page-image output prioritizes visual layout preservation over a text-native/searchable PDF.

## Scope

These samples are selected excerpts, not a buildable project. Supporting classes, imports, resources, and surrounding application logic remain in the private repository. Third-party dependencies retain their own licenses.
