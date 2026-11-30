# DocDoom

DocDoom is an offline Android app for PDF and file tasks: merge, split, compress, sign, scan, and convert.
Built with **Kotlin + Jetpack Compose**, with a custom **C++/JNI** layer for image compression.
The core document workflows are implemented; the app is still in active development.
**Source is private for now.**

**Developer:** Riyansh Patil · [GitHub](https://github.com/RiyanshPatil2701) · [LinkedIn](https://www.linkedin.com/in/riyansh-patil-726637285)

Third-year B.Tech CSIT student at **Symbiosis University of Applied Sciences, Indore**. Focused on Android development with Kotlin and Jetpack Compose, and currently seeking software engineering internship opportunities.

**Personal email:** [riyanshpatil889@gmail.com](mailto:riyanshpatil889@gmail.com) · **DocDoom feedback:** [docdoom.asktora@gmail.com](mailto:docdoom.asktora@gmail.com)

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

**APK:** An APK will be added with the v1 release.

## Implemented workflows

- Home and Files show recent documents and favorites, with search, sorting, grid/list views, and multi-select actions.
- Images to PDF turns selected pictures into a PDF after page review and reordering.
- Word to PDF renders `.docx` locally with bundled WebView assets, then assembles the rendered pages into a PDF.
- Scan to PDF captures pages with CameraX or imports images, then supports review, reordering, removal, and PDF export.
- Merge PDF combines selected PDFs in the chosen order; Split PDF extracts selected pages or creates one PDF per page.
- Compression handles PDFs and images, with separate workflows for ZIP archives and Office documents.
- Sign PDF adds a visible drawn or image-based signature (not a certificate-backed digital signature).
- Watermark PDF adds text or image marks with placement and page-range controls.
- The built-in PDF viewer opens local PDFs and accepts PDF files shared from other apps.

## Engineering notes

### Native image compression

The C++/JNI layer is custom application code. It handles Kotlin/JNI calls, input and output paths, PNG decoding and channel normalization, quality-based RGB quantization, alpha handling, codec errors, temporary files, and cleanup. It uses upstream `libjpeg-turbo`, `libpng`, and `zlib` for codec operations; those libraries are third-party components.

One practical issue was decoded image size. A compressed image file can expand substantially in memory after decoding, so the native PNG path checks the decoded pixel buffer against a **256 MiB limit** before processing. Oversized inputs are rejected cleanly rather than allowing an uncontrolled allocation.

### In-app compression results

These are results from two individual files processed in DocDoom, not guaranteed reductions for every input.

| Workflow | Input | Output | Result shown in the app |
|---|---:|---:|---|
| PDF · 100 pages · High | 146.80 MB | **5.18 MB** | **96% smaller** · 141.62 MB saved |
| Image · 3840 × 2160 · WebP at 60% | 13.41 MB | **533.1 KB** | **96.1% smaller** · 12.89 MB saved |

<p align="center">
  <img src="docs/screenshots/compression-pdf-settings.jpg" alt="PDF compression settings with High selected for a 100-page, 146.80 MB PDF" width="245">
  <img src="docs/screenshots/compression-pdf-result.jpg" alt="PDF compression result: 146.80 MB reduced to 5.18 MB" width="245">
  <img src="docs/screenshots/compression-image-result.jpg" alt="Image compression result: 3840 by 2160 image reduced from 13.41 MB to 533.1 KB as WebP at 60 percent quality" width="245">
</p>

### PDF compression

For the 100-page example above, the **High** preset downsamples eligible embedded images to a maximum long edge of **848 px** and re-encodes them at **78% JPEG quality**. An image is replaced only when its encoded stream is smaller; text and vector objects are not rasterized by this step. Actual results depend on the source PDF.

Replacing embedded images can leave detached PDF objects behind, so the optimized document is rebuilt into a fresh PDF before it is saved. Some PDFs become larger after recompression; in that case, DocDoom copies the original file to the output instead of presenting a larger file as a successful compression result.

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

Core document workflows are implemented. Current work is focused on UI/UX polish, removing redundant elements, and fixing edge cases ahead of v1.

## Privacy and permissions

DocDoom does not declare the `INTERNET` permission. `CAMERA` is used for Scan to PDF; legacy media-read entries are still present in the development manifest and are slated for cleanup.

## Technology

- **App/UI:** Kotlin, Jetpack Compose, Material 3
- **Persistence:** Room, DAO/repository pattern
- **Concurrency:** Kotlin Coroutines
- **Camera and files:** CameraX, Android Photo Picker, Storage Access Framework, AndroidX DocumentFile, FileProvider
- **PDF:** PDFBox-Android, Android `PdfDocument`, Android `PdfRenderer`
- **DOCX:** Android WebView with bundled `silurus__ooxml` renderer assets
- **Image compression:** Android bitmap APIs, Android NDK, CMake, custom C++/JNI integration, `libjpeg-turbo`, `libpng`, `zlib`
- **Archives:** Zip4j

## License

All rights reserved. Third-party dependencies remain under their respective licenses.
