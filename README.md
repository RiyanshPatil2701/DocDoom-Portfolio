# DocDoom

<p align="center">
  <strong>Your documents. Under control.</strong>
</p>

<p align="center">
  An offline-first Android app for everyday document, PDF, image, and file tasks.
</p>

<p align="center">
  <em>Developed by Riyansh Patil</em>
</p>

<p align="center">
  <strong>Public project showcase · Application source code remains private</strong>
</p>

---

## Table of contents

- [About DocDoom](#about-docdoom)
- [Why DocDoom](#why-docdoom)
- [Engineering Highlights](#engineering-highlights)
- [Development history and source code access](#development-history-and-source-code-access)
- [Screenshots](#screenshots)
- [Video demonstrations](#video-demonstrations)
- [Features and workflows](#features-and-workflows)
  - [Home](#home)
  - [Files](#files)
  - [Tools](#tools)
  - [Images to PDF](#images-to-pdf)
  - [Word document to PDF](#word-document-to-pdf)
  - [Scan to PDF](#scan-to-pdf)
  - [Merge PDF](#merge-pdf)
  - [Split PDF](#split-pdf)
  - [Compress](#compress)
  - [Sign PDF](#sign-pdf)
  - [Watermark PDF](#watermark-pdf)
  - [PDF viewer](#pdf-viewer)
  - [Image metadata](#image-metadata)
- [Technology stack](#technology-stack)
- [Technology-to-feature mapping](#technology-to-feature-mapping)
- [Architecture & implementation](#architecture--implementation)
- [Privacy and permissions](#privacy-and-permissions)
- [Project information](#project-information)
- [Source code availability](#source-code-availability)
- [Third-party software](#third-party-software)
- [Feedback and contact](#feedback-and-contact)
- [About the developer](#about-the-developer)
- [License](#license)

## About DocDoom

DocDoom is an Android document utility app that brings common file tasks together in one place. I built it to help users work with PDFs, Word documents, images, and archives without repeatedly switching between separate websites or apps.

The app brings together tools to create, organize, convert, compress, personalize, and share documents. I designed its document workflows to run locally on the Android device.

## Why DocDoom

DocDoom started from a problem I regularly faced: simple document tasks often meant finding a different website or app for each job. I wanted a straightforward Android app where I could handle these everyday tasks in one place, with fewer steps and without relying on online document-processing services.

## Engineering Highlights

- **Native image compression:** I built a C/C++ native compression layer using `libjpeg-turbo`, `libpng`, and `zlib`, compiled with Android NDK and CMake. This keeps image codec operations efficient while giving the native layer explicit control over allocations and buffer lifetimes.
- **Fully offline document workflows:** I designed DocDoom to work 100% offline. The app does not request the Android `INTERNET` permission. Even `.docx` conversion happens locally: bundled renderer assets run inside a WebView through a JavaScript bridge, and Android's `PdfDocument` API creates the output PDF on-device.
- **Document detection and capture:** I combined CameraX with OpenCV-based document edge detection to support live document framing, perspective-aware capture, and scan-to-PDF workflows.

## Development history and source code access

I build DocDoom independently and keep the complete Android Studio project, application source code, and original development repository private. This is a deliberate choice: DocDoom is an ongoing product that I intend to maintain and potentially distribute, and I want to retain control over its implementation and brand assets. A public source repository is not required to publish an Android app on Google Play.

I still want the engineering work to be reviewable. This portfolio therefore includes the app's architecture, technology-to-feature mapping, screenshots, eight recorded feature walkthroughs, and a summary of selected milestones from my development commit history. The original commit repository remains private, so its individual commit pages are not publicly browsable from this showcase.

### Selected development milestones

The entries below are selected directly from my development commit history. Short SHAs are included as references; the original repository and its full commit pages remain private.

| Date | Short SHA | Commit message |
|---|---|---|
| Nov 1, 2026 | `5b04690` | Initial commit: DocDoom Android project |
| Nov 1, 2026 | `780aa31` | Persist storage overview card preference |
| Nov 2, 2026 | `d9f607e` | Complete document tools and adaptive image compression foundation |
| Nov 6, 2026 | `4258c39` | Complete and stabilize Image and PDF compression |
| Nov 8, 2026 | `c79bd8c` | feat: complete native PDF viewer with search and highlights |
| Nov 11, 2026 | `68dc8bc` | Add working Scan to PDF feature, take images and create pdf on the go! |
| Nov 11, 2026 | `d0795c3` | Add DOCX to PDF converter with polished UI, Also added Watermark Tool |
| Nov 14, 2026 | `ade9363` | Sign Pdf feature implemented! |
| Nov 14, 2026 | `b49f1ce` | Split PDF feature implemented, extract pages from a big pdf get a new extracted pdf |
| Nov 21, 2026 | `d6af114` | Splash screen and app logo included |
| Nov 21, 2026 | `53abc10` | minor updates and quality of life improvements |
| Nov 22, 2026 | `9955d43` | Changes in UI and design |

This timeline highlights how I built DocDoom incrementally: starting with the Android project and storage preferences, then adding document tools, compression, PDF viewing, scanning, conversion, signing, watermarking, and UI refinements. It is a selected summary, not a replacement for the private repository's full commit log. I can walk through the implementation choices and demonstrate the app during a technical discussion.

<p align="center">
  <img src="docs/screenshots/development-history.png" alt="GitHub commit history showing DocDoom development milestones from November 1 to November 22, 2026" width="900">
</p>

<p align="center">
  <em>Commit history from my private DocDoom development repository. The repository and individual commit pages remain private.</em>
</p>

## Screenshots

These screenshots show the app's current interface. Workflow contact sheets provide a quick visual walkthrough of the main document tools.

### Home

<p align="center">
  <img src="docs/screenshots/home-storage.png" alt="DocDoom Home screen with phone storage and quick actions" width="300">
  <img src="docs/screenshots/home-favorites.png" alt="DocDoom Home screen showing recent documents and favorites" width="300">
</p>

### Files

<p align="center">
  <img src="docs/screenshots/files-sort.png" alt="Files screen with sorting options" width="300">
  <img src="docs/screenshots/files-selection.png" alt="Files screen with multi-select and share or remove actions" width="300">
</p>

### Tools

<p align="center">
  <img src="docs/screenshots/tools-create-convert.png" alt="Tools screen showing create and convert tools" width="300">
  <img src="docs/screenshots/tools-organize.png" alt="Tools screen showing PDF organization tools" width="300">
</p>

### Settings

<p align="center">
  <img src="docs/screenshots/settings-privacy.png" alt="Settings screen showing privacy and feedback sections" width="300">
  <img src="docs/screenshots/settings-appearance.png" alt="Settings screen showing appearance and storage settings" width="300">
</p>

### Compression examples

These are in-app results from individual files processed on my device. They are examples of what the current compression workflows can achieve, not guaranteed results for every input.

<p align="center">
  <img src="docs/screenshots/compression-pdf-settings.jpg" alt="PDF compression screen with High compression selected for a 146.80 MB, 100-page document" width="300">
  <img src="docs/screenshots/compression-pdf-result.jpg" alt="PDF compression result: 146.80 MB reduced to 5.18 MB, 96 percent smaller" width="300">
  <img src="docs/screenshots/compression-image-result.jpg" alt="Image compression comparison: 13.41 MB image reduced to 533.1 KB in WebP at 60 percent quality" width="300">
</p>

## Video demonstrations

I recorded these walkthroughs to show the main document workflows in action. Each animated preview is a short, muted loop; click the preview or the link below it to open the full MP4 recording.

<table>
  <tr>
    <td width="50%" valign="top">
      <strong>Images to PDF</strong><br>
      <a href="docs/demos/01-images-to-pdf.mp4"><img src="docs/demos/previews/images-to-pdf.gif" alt="Animated preview of selecting images for a PDF" width="190"></a><br>
      <a href="docs/demos/01-images-to-pdf.mp4">Watch full MP4</a>
    </td>
    <td width="50%" valign="top">
      <strong>Word document to PDF</strong><br>
      <a href="docs/demos/02-word-to-pdf.mp4"><img src="docs/demos/previews/word-to-pdf.gif" alt="Animated preview of local DOCX to PDF conversion" width="190"></a><br>
      <a href="docs/demos/02-word-to-pdf.mp4">Watch full MP4</a>
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <strong>Scan to PDF</strong><br>
      <a href="docs/demos/03-scan-to-pdf.mp4"><img src="docs/demos/previews/scan-to-pdf.gif" alt="Animated preview of capturing and reviewing scan pages" width="190"></a><br>
      <a href="docs/demos/03-scan-to-pdf.mp4">Watch full MP4</a>
    </td>
    <td width="50%" valign="top">
      <strong>Merge PDF</strong><br>
      <a href="docs/demos/04-merge-pdf.mp4"><img src="docs/demos/previews/merge-pdf.gif" alt="Animated preview of a merged PDF preview" width="190"></a><br>
      <a href="docs/demos/04-merge-pdf.mp4">Watch full MP4</a>
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <strong>Split PDF</strong><br>
      <a href="docs/demos/05-split-pdf.mp4"><img src="docs/demos/previews/split-pdf.gif" alt="Animated preview of selecting a PDF page range to extract" width="190"></a><br>
      <a href="docs/demos/05-split-pdf.mp4">Watch full MP4</a>
    </td>
    <td width="50%" valign="top">
      <strong>Compress</strong><br>
      <a href="docs/demos/06-compress.mp4"><img src="docs/demos/previews/compress.gif" alt="Animated preview of PDF compression settings and progress" width="190"></a><br>
      <a href="docs/demos/06-compress.mp4">Watch full MP4</a>
    </td>
  </tr>
  <tr>
    <td width="50%" valign="top">
      <strong>Sign PDF</strong><br>
      <a href="docs/demos/07-sign-pdf.mp4"><img src="docs/demos/previews/sign-pdf.gif" alt="Animated preview of drawing a signature for a PDF" width="190"></a><br>
      <a href="docs/demos/07-sign-pdf.mp4">Watch full MP4</a>
    </td>
    <td width="50%" valign="top">
      <strong>Watermark PDF</strong><br>
      <a href="docs/demos/08-watermark-pdf.mp4"><img src="docs/demos/previews/watermark-pdf.gif" alt="Animated preview of configuring a PDF watermark" width="190"></a><br>
      <a href="docs/demos/08-watermark-pdf.mp4">Watch full MP4</a>
    </td>
  </tr>
</table>

## Features and workflows

I organized DocDoom's main experience around Home, Files, and Tools, with dedicated workflows for individual document tasks. The technology mapping below connects each feature to the Android components and libraries I use.

### Home

The Home screen gives users a quick overview and shortcuts to frequently used actions.

- **Phone storage overview:** Displays used, available, and total device storage.
- **Quick actions:** Shortcuts to common tools, including Images to PDF, Merge PDF, Compress, and All tools.
- **Recent documents:** Shows recently accessed or generated documents. Users can switch between grid and list layouts and open the full Files view.
- **Favorites:** Keeps selected documents easy to find.
- **Document menu:** Offers actions such as sharing, adding to favorites, and removing an item from the Recent list.

### Files

The Files screen acts as the in-app document library for files managed by DocDoom.

- **Filters:** Browse All, Recent, or Favorites.
- **Search:** Find documents by name.
- **Sorting:** Sort by newest first, oldest first, name A–Z, name Z–A, largest first, or smallest first.
- **Grid and list layouts:** Switch how documents are displayed.
- **Multi-selection:** Select one or more documents, or use Select all.
- **Actions:** Share selected files or remove them from the app's document list.

### Tools

I grouped the document utilities into categories and added search so users can find a tool quickly.

| Group | Tools |
|---|---|
| Create & convert | Images to PDF, Doc to PDF, Scan to PDF |
| Organize PDFs | Merge PDF, Split PDF |
| Optimize & personalize | Compress, Sign PDF, Watermark PDF |

### Images to PDF

Convert selected pictures into a single PDF document.

1. Open **Images to PDF**.
2. Choose images using the Android Photo Picker.
3. Review the selected images in the page list.
4. Manage the selected pages, including removing unwanted images.
5. Create the PDF.
6. Review the generated PDF and save or share it.

I use Android bitmap and PDF APIs to decode images, draw pages, and generate the PDF. The workflow also includes PDF validation and preview helpers.

Workflow reference:

<p align="center">
  <img src="docs/screenshots/workflow-images-to-pdf.jpg" alt="Images to PDF workflow contact sheet" width="700">
</p>

### Word document to PDF

Convert a supported Word `.docx` document into PDF.

1. Open **Doc to PDF**.
2. Choose a Word document through the Android document picker.
3. I load and render the `.docx` locally in an Android WebView using the bundled renderer.
4. The rendered pages are captured as images.
5. I place those page images into an Android `PdfDocument` to create the output PDF, then let the user review and save it.

**Why I use this approach:** I convert the rendered pages into images before assembling the PDF because I want to preserve the document's visual layout and formatting as closely as possible. This prioritizes visual consistency over a text-native PDF; the final result can still vary with the source document and renderer.

Workflow reference:

<p align="center">
  <img src="docs/screenshots/workflow-word-to-pdf.jpg" alt="Word to PDF workflow contact sheet" width="700">
</p>

### Scan to PDF

Capture paper documents with the device camera and create a PDF.

1. Open **Scan to PDF**.
2. Grant camera permission when Android requests it.
3. Capture document pages.
4. Review the captured pages.
5. Add more pages or manage the captured page list.
6. Create and save the PDF.

I use CameraX for camera preview and capture, with OpenCV-based document detection to identify page boundaries and support perspective-aware scanning. The scanner workflow includes capture, review, and PDF creation.

Workflow reference:

<p align="center">
  <img src="docs/screenshots/workflow-scan-to-pdf.jpg" alt="Scan to PDF workflow contact sheet" width="700">
</p>

### Merge PDF

Combine multiple PDF files into one document.

1. Open **Merge PDF**.
2. Select the PDF files to combine.
3. Review the selected files and their order.
4. Add or remove files as needed.
5. Start the merge operation.
6. Preview and save or share the merged PDF.

I implemented the merge operation in `PdfMergeEngine` using PDFBox-Android's `PDFMergerUtility`.

Workflow reference:

<p align="center">
  <img src="docs/screenshots/workflow-merge-pdf.jpg" alt="Merge PDF workflow contact sheet" width="700">
</p>

### Split PDF

Extract selected pages or split a PDF into individual page files.

1. Open **Split PDF** and select a PDF.
2. Review the page thumbnails and total page count.
3. Select individual pages or enter a page range.
4. Choose the extraction or splitting action.
5. Save the generated PDF file or files.

I implemented separate flows for extracting selected pages and splitting every page into its own output file. Android `PdfRenderer` handles page rendering for the thumbnails.

Workflow reference:

<p align="center">
  <img src="docs/screenshots/workflow-split-pdf.jpg" alt="Split PDF workflow contact sheet" width="700">
</p>

### Compress

The Compress area brings together workflows for PDFs, images, archives, and Office documents. I keep the original input file untouched and create a separate compressed output.

#### In-app compression examples

The screenshots above show two individual results from the app:

| Workflow | Input | Output | Result shown in the app | Settings / notes |
|---|---:|---:|---|---|
| PDF compression | 146.80 MB, 100 pages | 5.18 MB | 96% smaller; 141.62 MB saved | High compression selected. The screen states that text and page layout are not rasterized, and the original remains untouched. |
| Image compression | 13.41 MB, 3840 × 2160 | 533.1 KB | 96.1% smaller; 12.89 MB saved | WebP output at 60% quality, with original and compressed previews shown side by side. |

These are example outcomes from the specific files shown, not a promise of the same reduction for every PDF or image. Results depend on the source file, its contents, output format, and compression settings.

#### PDF compression

1. Choose a PDF using the document picker.
2. Review the PDF information.
3. Choose a compression level: Low, Recommended, or High.
4. Start compression.
5. Review the result and save or share the compressed PDF.

I use PDFBox-Android to inspect and rewrite PDF content, including image resources.

#### Image compression

1. Choose an image.
2. Review the image information and preview.
3. Choose an output format (JPEG and WebP paths are supported; PNG handling is also included).
4. Adjust the image quality.
5. Compress and save the result.

The image workflow includes sampled bitmap decoding, image inspection, metadata handling, and native JPEG/PNG compression through the C/C++ layer.

#### File and document compression

I built separate workflows for archive compression and Office document compression.

- **ZIP archive creation:** Select files or folders, choose a compression level, and create an archive. The ZIP engine includes AES encryption configuration.
- **Office document compression:** Processes OOXML/ZIP-based document contents and optimizes embedded media.

### Sign PDF

Add a visible handwritten signature to a PDF.

1. Select a PDF.
2. Create a signature by drawing it, or choose an image-based signature.
3. Review the signature.
4. Choose the page scope, such as a selected page, all pages, or a custom page range.
5. Adjust the signature's position and size.
6. Apply the signature and save the resulting PDF.

I create a signature bitmap and draw it into the PDF. This is a **visual signature** workflow, not a certificate-backed or cryptographically verified digital signature.

### Watermark PDF

Add a text or image watermark to a PDF.

The watermark workflow includes controls for watermark type, text or image content, placement, layer order, and page range. Users can configure the watermark, preview the first page, apply it, and save the resulting PDF.

I model watermark settings such as position, layer (above or behind page content), and watermark type.

### PDF viewer

DocDoom includes an in-app PDF viewer. I also added Android intent filters for opening and receiving PDF files from other apps, so DocDoom can appear as an available PDF-opening destination.

### Image metadata

DocDoom includes an image metadata inspector and a JPEG metadata helper. The helper also includes a method for preserving safe metadata during image processing.

## Technology stack

I built DocDoom with Kotlin, Jetpack Compose, Android platform APIs, and dedicated libraries for document and image processing.

| Technology | Where I use it |
|---|---|
| Kotlin | Main application and feature implementation language |
| Jetpack Compose | UI screens and composable interfaces |
| Material 3 | Compose UI components and app theming |
| AndroidX Activity Result APIs | Launching document and photo pickers and requesting camera permission |
| Android Storage Access Framework | User-selected file access through document picker contracts |
| Android Photo Picker | User-selected image access in the image-to-PDF flow |
| CameraX | Camera preview and document page capture |
| OpenCV | Document image detection and geometry analysis |
| PDFBox-Android | PDF merging and PDF compression operations |
| Android `PdfDocument` | Creating PDFs from images and rendered DOCX pages |
| Android `PdfRenderer` | Rendering PDF pages for previews and page thumbnails |
| Android WebView | Hosting the DOCX renderer locally |
| `silurus__ooxml` WebJar | DOCX rendering assets packaged into the app |
| Room | Local document database and DAO/repository layer |
| DataStore Preferences | Local preference storage dependency |
| Zip4j | ZIP archive creation, compression, and AES encryption support |
| AndroidX DocumentFile | Working with document-tree and document-provider files |
| AndroidX ExifInterface | Reading and handling image EXIF metadata |
| Android NDK and CMake | Building the native image-processing component |
| libjpeg-turbo, libpng, zlib | Native image codec and compression libraries included in the C++ project |
| Kotlin Coroutines | Background and suspending work in data engines |
| FileProvider | Sharing app-generated files through content URIs |

### Technology-to-feature mapping

| Feature | Main source files | Implementation technologies |
|---|---|---|
| Images to PDF | `presentation/tools/ImageToPdfScreen.kt` | Android bitmap APIs, `PdfDocument`, `PdfRenderer`, `FileProvider` |
| Word to PDF | `presentation/tools/DocToPdfScreen.kt` | Local WebView rendering, JavaScript bridge, OOXML WebJar renderer, page-image capture, `PdfDocument` |
| Scan to PDF | `presentation/tools/scanner/DocumentCameraScreen.kt` | CameraX, Android bitmap/PDF APIs |
| Document edge detection | `presentation/tools/scanner/DocumentDetector.kt` | OpenCV |
| Merge PDF | `presentation/tools/MergePdfScreen.kt`, `data/pdf/PdfMergeEngine.kt` | PDFBox-Android |
| Split PDF | `presentation/tools/SplitPdfScreen.kt` | Android `PdfRenderer` for page rendering; PDF page extraction logic in the screen |
| Compress PDF | `presentation/tools/CompressPdfScreen.kt`, `data/pdf/PdfCompressionEngine.kt` | PDFBox-Android, Android PDF rendering APIs |
| Compress image | `presentation/tools/CompressImageScreen.kt`, `NativeImageCompressor.kt` | Android bitmap APIs, native JPEG/PNG compression |
| Image metadata | `presentation/tools/ImageMetadataInspector.kt`, `data/image/JpegMetadataHelper.kt` | Android bitmap decoding, AndroidX ExifInterface |
| Compress Office document | `presentation/tools/CompressDocumentScreen.kt`, `data/document/OfficeDocumentCompressionEngine.kt` | ZIP/OOXML processing, Android bitmap APIs for embedded media |
| Create ZIP archive | `presentation/tools/CompressFileScreen.kt`, `data/archive/ZipCompressionEngine.kt` | Zip4j, AndroidX DocumentFile |
| Sign PDF | `presentation/tools/SignPdfScreen.kt` | Android Canvas/Bitmap drawing and PDF page rendering |
| Watermark PDF | `presentation/tools/WatermarkPdfScreen.kt` | Android Canvas/Bitmap drawing and PDF page rendering |
| PDF viewing | `presentation/tools/PdfViewerScreen.kt` | AndroidX PDF Viewer Fragment dependency and Fragment integration |
| Local document records | `data/database/DocDoomDatabase.kt`, `DocumentDao.kt`, `DocumentEntity.kt`, `DocumentRepository.kt` | Room |
| Storage overview | `data/storage/StorageRepository.kt`, `ui/components/StorageOverviewCard.kt` | Android `StatFs` and MediaStore APIs |

## Architecture & implementation

I structure DocDoom around a Compose presentation layer, local data and persistence, focused document-processing components, and Android platform integrations.

- **Presentation layer:** Jetpack Compose screens for Home, Files, Settings, and individual document tools.
- **Data and persistence layer:** Local document records, preferences, storage information, and repositories.
- **Document-processing layer:** Focused engines and helpers for PDF operations, image processing, archive creation, and Office document handling.
- **Android platform integration:** System document and photo pickers, CameraX capture, PDF rendering, and file sharing through content URIs.
- **Native component:** C/C++ image-processing and codec components built with Android NDK and CMake.

I keep the complete Android Studio project and application source code in a private repository. This public repository documents the app, its workflows, and the engineering approach without publishing the full implementation.

## Privacy and permissions

I built DocDoom to process documents locally on the Android device. The app is fully offline and its manifest does not request the Android `INTERNET` permission.

The manifest declares:

| Permission / feature | Purpose |
|---|---|
| `CAMERA` | Capturing document pages in Scan to PDF |
| `READ_EXTERNAL_STORAGE` (up to API 32) | Legacy media/storage access |
| `READ_MEDIA_IMAGES` | Image media access on newer Android versions |
| `READ_MEDIA_VIDEO` | Video media access on newer Android versions |
| `READ_MEDIA_AUDIO` | Audio media access on newer Android versions |
| `READ_MEDIA_VISUAL_USER_SELECTED` | Android 14+ selected visual-media access |
| Camera hardware feature (not required) | Declares camera support as optional |

Most file workflows use Android's system picker APIs, which let users choose the files they want to open. The scanner requests camera access for capture.

## Project information

| Item | Value |
|---|---|
| App name | DocDoom |
| Developer | Riyansh Patil |
| Application ID | `com.riyanshpatil.docdoom` (planned release ID) |
| Version name | `1.0` |
| Version code | `1` |
| Minimum SDK | `28` |
| Target SDK | `36` |
| Compile SDK | `37` |

## Source code availability

The full Android Studio project and application source code remain in my private development repository. I use this public repository to share the product, its technical approach, visual workflows, and selected development milestones without publishing the proprietary implementation.

## Third-party software

DocDoom uses third-party libraries and native components. Their authors and maintainers retain their respective rights, and each component remains subject to its own license.

Key dependencies include:

- AndroidX and Jetpack Compose libraries
- Room
- CameraX
- OpenCV
- PDFBox-Android
- Zip4j
- AndroidX DocumentFile
- AndroidX PDF Viewer
- AndroidX WebKit
- AndroidX ExifInterface
- `silurus__ooxml` WebJar

The native source tree also includes libjpeg-turbo, libpng, and zlib. Refer to each dependency's license and notice files for the applicable attribution and license terms. This list summarizes key dependencies and does not replace their full license texts.

## Feedback and contact

Found a bug, have a feature idea, or want to share general feedback?

**Email:** [docdoom.asktora@gmail.com](mailto:docdoom.asktora@gmail.com)

When reporting a bug, please include:

- The feature you were using
- The steps to reproduce the issue
- What you expected to happen
- What happened instead
- Your Android version and device model, if possible

## About the developer

I'm **Riyansh Patil**, an independent developer and university student. I started DocDoom to make everyday document tasks—such as compressing PDFs, converting files, preparing signature images, and organizing documents—simpler and less time-consuming.

## License

All rights reserved. The DocDoom source code and brand assets are proprietary and maintained in a private repository. Third-party open-source dependencies remain under their respective licenses.
