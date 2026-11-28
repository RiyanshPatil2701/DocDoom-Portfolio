# DocDoom

DocDoom is an offline Android app for PDF and file tasks: merge, split, compress, sign, scan, and convert.
Built with **Kotlin + Jetpack Compose**, with a custom **C++/JNI** layer for image compression.
The core document workflows are implemented; the app is still in active development.
**Source is private for now.**

**Developer:** Riyansh Patil · **Feedback:** [docdoom.asktora@gmail.com](mailto:docdoom.asktora@gmail.com)

## Screenshots & demos

<p align="center">
  <img src="docs/screenshots/home-favorites.png" alt="DocDoom Home screen with recent documents and favorites" width="245">
  <img src="docs/screenshots/files-sort.png" alt="DocDoom Files screen with sorting options" width="245">
  <img src="docs/screenshots/tools-organize.png" alt="DocDoom Tools screen with PDF organization tools" width="245">
</p>

| Workflow | GIF preview | Full recording |
|---|---|---|
| Images to PDF | ![Images to PDF](docs/demos/previews/images-to-pdf.gif) | [MP4](docs/demos/01-images-to-pdf.mp4) |
| Word to PDF | ![Word to PDF](docs/demos/previews/word-to-pdf.gif) | [MP4](docs/demos/02-word-to-pdf.mp4) |
| Scan to PDF | ![Scan to PDF](docs/demos/previews/scan-to-pdf.gif) | [MP4](docs/demos/03-scan-to-pdf.mp4) |
| Merge PDF | ![Merge PDF](docs/demos/previews/merge-pdf.gif) | [MP4](docs/demos/04-merge-pdf.mp4) |
| Split PDF | ![Split PDF](docs/demos/previews/split-pdf.gif) | [MP4](docs/demos/05-split-pdf.mp4) |
| Compress | ![Compress](docs/demos/previews/compress.gif) | [MP4](docs/demos/06-compress.mp4) |
| Sign PDF | ![Sign PDF](docs/demos/previews/sign-pdf.gif) | [MP4](docs/demos/07-sign-pdf.mp4) |
| Watermark PDF | ![Watermark PDF](docs/demos/previews/watermark-pdf.gif) | [MP4](docs/demos/08-watermark-pdf.mp4) |

**APK:** No public APK is available yet; this is an in-development project.

## Implemented workflows

- **Home and Files:** recent documents, favorites, search, sorting, grid/list views, and multi-select file actions. The storage overview card on Home is provisional and is being reconsidered; it may be refined or removed.
- **Images to PDF:** select pictures, review and arrange pages, then create a PDF.
- **Word to PDF:** render `.docx` locally using bundled WebView assets, then assemble the rendered pages into a PDF.
- **Scan to PDF:** use CameraX to capture pages, or import images; review, reorder, remove, and export them as a PDF.
- **Merge PDF:** combine selected PDFs in a chosen order.
- **Split PDF:** extract selected pages or create one PDF per page.
- **Compression:** compress PDFs and images; separate workflows are also present for ZIP archives and Office documents.
- **Sign PDF:** add a visible drawn or image-based signature. This is not a certificate-backed digital signature.
- **Watermark PDF:** add text or image watermarks and configure placement and page range.
- **PDF viewer:** open PDFs inside DocDoom and receive PDF files from other apps.

## Engineering notes

### Native image compression

The C++/JNI layer is custom application code. It handles Kotlin/JNI calls, input and output paths, PNG decoding and channel normalization, quality-based RGB quantization, alpha handling, codec errors, temporary files, and cleanup. It uses upstream `libjpeg-turbo`, `libpng`, and `zlib` for codec operations; those libraries are third-party components.

One practical issue was decoded image size. A compressed image file can expand substantially in memory after decoding, so the native PNG path checks the decoded pixel buffer against a **256 MiB limit** before processing. Oversized inputs are rejected cleanly rather than allowing an uncontrolled allocation.

### PDF compression

Replacing embedded images can leave detached PDF objects behind, so the optimized document is rebuilt into a fresh PDF before it is saved. Another safeguard came from a simple failure case: some PDFs become larger after recompression. When that happens, DocDoom copies the original file to the output instead of presenting a larger file as a successful compression result.

### DOCX to PDF trade-off

The `.docx` renderer runs from bundled assets in a WebView with network loads blocked. A JavaScript bridge sends rendered page images back to Kotlin, and Android `PdfDocument` assembles them. This targets visual layout preservation, but the resulting PDF is image-based rather than text-native, so text selection and searchability are limited.

### Scanner scope

The current scanner uses CameraX capture and page management. Automatic edge detection and perspective correction were deferred; they are not active in the current Scan to PDF flow.

## Selected code samples

These are focused excerpts from the private app project, not complete standalone source files:

| Sample | Focus |
|---|---|
| [`native-image-compression.cpp`](docs/code-samples/native-image-compression.cpp) and [`NativeImageCompressor.kt`](docs/code-samples/NativeImageCompressor.kt) | Custom PNG quantization, alpha handling, decoded-memory guard, and JNI bridge |
| [`pdf-compression-safeguards.kt`](docs/code-samples/pdf-compression-safeguards.kt) | Clean PDF rebuild, resource closing, and original-file fallback |
| [`docx-rendering-pipeline.kt`](docs/code-samples/docx-rendering-pipeline.kt) | Local WebView renderer, JavaScript bridge, and image-page PDF assembly |

The custom JNI integration, processing logic, and Kotlin orchestration are application code. The codec libraries and Android/third-party dependencies remain under their respective licenses.

<details>
<summary><strong>Development milestones</strong></summary>

| Date | Commit | Milestone |
|---|---|---|
| Nov 1, 2026 | `5b04690` | Initial Android project |
| Nov 2, 2026 | `d9f607e` | Document tools and image-compression foundation |
| Nov 6, 2026 | `4258c39` | Image and PDF compression stabilization |
| Nov 8, 2026 | `c79bd8c` | PDF viewer with search and highlights |
| Nov 11, 2026 | `68dc8bc` | Scan to PDF workflow |
| Nov 11, 2026 | `d0795c3` | DOCX to PDF and Watermark PDF |
| Nov 14, 2026 | `ade9363` | Sign PDF |
| Nov 14, 2026 | `b49f1ce` | Split PDF |
| Nov 22, 2026 | `9955d43` | UI and design updates |

</details>

## Architecture and current development

The UI is built with Compose. Some screens keep their interaction state with Compose state APIs such as `remember`, `mutableStateOf`, and `mutableStateListOf`; focused work has been moved into components such as `PdfCompressionEngine`, `PdfMergeEngine`, and `DocumentRepository`.

The Split PDF extraction and page-splitting logic still lives in `SplitPdfScreen.kt`. Moving that work into a dedicated engine is a next refactor, rather than something already completed. Room stores local document records. CameraX, Android pickers, `PdfRenderer`, and `PdfDocument` handle the Android platform workflows.

Core tools are implemented and being refined. Dark Mode is not implemented yet. The Home storage overview/dashboard card is also under review and may be simplified or removed before release.

## Privacy and permissions

DocDoom processes document workflows locally and does not declare the Android `INTERNET` permission.

| Permission | Purpose / status |
|---|---|
| `CAMERA` | Intended to remain; used for Scan to PDF capture. |

**Permission cleanup is in progress:** the current development manifest still contains legacy storage/media read permissions. I plan to remove them while reworking the Home storage overview. The intended final permission set is `CAMERA` only; DocDoom does not request `INTERNET`.

## Technology

- **App/UI:** Kotlin, Jetpack Compose, Material 3
- **Persistence:** Room, DAO/repository pattern
- **Concurrency:** Kotlin Coroutines
- **Camera and files:** CameraX, Android Photo Picker, Storage Access Framework, AndroidX DocumentFile, FileProvider
- **PDF:** PDFBox-Android, Android `PdfDocument`, Android `PdfRenderer`
- **DOCX:** Android WebView with bundled `silurus__ooxml` renderer assets
- **Image compression:** Android bitmap APIs, Android NDK, CMake, custom C++/JNI integration, `libjpeg-turbo`, `libpng`, `zlib`
- **Archives:** Zip4j

## Contact and license

Feedback: [docdoom.asktora@gmail.com](mailto:docdoom.asktora@gmail.com)

All rights reserved. DocDoom's application source and brand assets are private for now; third-party dependencies remain under their respective licenses.
