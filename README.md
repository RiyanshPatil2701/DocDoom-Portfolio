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
- [Screenshots](#screenshots)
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
- [Architecture overview](#architecture-overview)
- [Privacy and permissions](#privacy-and-permissions)
- [Project information](#project-information)
- [Third-party software](#third-party-software)
- [Feedback and contact](#feedback-and-contact)
- [About the developer](#about-the-developer)
- [License](#license)

## About DocDoom

DocDoom is an Android document utility app that brings common file tasks together in one place. It is designed to help users work with PDFs, Word documents, images, and archives without repeatedly switching between separate websites or apps.

The app includes tools to create, organize, convert, compress, personalize, and share documents. Its document workflows are designed to run locally on the Android device.

## Why DocDoom

DocDoom started from a familiar everyday problem: simple document tasks often require finding a different website or app for each job. The goal of this project is to make those tasks easier to access through one straightforward Android app.

## Screenshots

The screenshots below are from the app. Workflow contact sheets are included as visual references for the feature walkthroughs.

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

## Features and workflows

This section describes the user-facing flows visible in the supplied app screenshots and recordings. Exact implementation details are mapped to source files in the [Technology-to-feature mapping](#technology-to-feature-mapping) section.

### Home

The Home screen provides a quick overview and shortcuts to frequently used actions.

- **Phone storage overview:** Displays used, available, and total device storage.
- **Quick actions:** Provides shortcuts to commonly used tools, including Images to PDF, Merge PDF, Compress, and All tools.
- **Recent documents:** Shows recently accessed or generated documents. Users can switch between grid and list layouts and open the full Files view.
- **Favorites:** Keeps selected documents easy to find.
- **Document menu:** Provides actions such as sharing, adding to favorites, and removing an item from the Recent list.

### Files

The Files screen is the in-app document library for documents managed by DocDoom.

- **Filters:** Browse All, Recent, or Favorites.
- **Search:** Find documents by name.
- **Sorting:** Sort by newest first, oldest first, name A–Z, name Z–A, largest first, or smallest first.
- **Grid and list layouts:** Change how documents are displayed.
- **Multi-selection:** Select one or more documents, or use Select all.
- **Actions:** Share selected files or remove them from the app's document list.

### Tools

The Tools screen groups the document utilities into categories and provides a search field to find a tool.

The supplied screens show these groups and tools:

| Group | Tools shown |
|---|---|
| Create & convert | Images to PDF, Doc to PDF, Scan to PDF |
| Organize PDFs | Merge PDF, Split PDF |
| Optimize & personalize | Compress, Sign PDF, Watermark PDF |

### Images to PDF

Convert selected pictures into a single PDF document.

1. Open **Images to PDF**.
2. Choose images using the Android photo picker.
3. Review the selected images in the page list.
4. Manage the selected pages, including removing unwanted images.
5. Create the PDF.
6. Review the generated PDF and save or share it.

The image-to-PDF screen uses Android bitmap and PDF APIs to decode images, draw pages, and generate a PDF. The source also includes PDF validation and preview helpers.

Workflow reference:

<p align="center">
  <img src="docs/screenshots/workflow-images-to-pdf.jpg" alt="Images to PDF workflow contact sheet" width="700">
</p>

### Word document to PDF

Convert a supported Word `.docx` document into PDF.

1. Open **Doc to PDF**.
2. Choose a Word document through the Android document picker.
3. DocDoom loads and renders the document.
4. The rendered pages are assembled into a PDF.
5. The generated PDF is validated and made available for saving.

**Implementation note:** The project packages the `silurus__ooxml` WebJar renderer assets and uses an Android WebView with a JavaScript bridge to render DOCX content. Android's `PdfDocument` API is used to create the resulting PDF from the rendered page output.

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
6. Create the PDF and save it.

The scanner uses CameraX for camera capture. The project also includes an OpenCV-based document detector, while the scanner screen contains the capture, review, and PDF creation flow.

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

The merge operation is implemented in `PdfMergeEngine`, which uses PDFBox-Android's `PDFMergerUtility`.

Workflow reference:

<p align="center">
  <img src="docs/screenshots/workflow-merge-pdf.jpg" alt="Merge PDF workflow contact sheet" width="700">
</p>

### Split PDF

Extract selected pages or split a PDF into individual page files.

1. Open **Split PDF** and select a PDF.
2. Review the page thumbnails and total page count.
3. Select individual pages or enter a page range.
4. Choose the extraction/splitting action.
5. Save the generated PDF file or files.

The screen source contains separate flows for extracting selected pages and splitting every page into its own output file.

Workflow reference:

<p align="center">
  <img src="docs/screenshots/workflow-split-pdf.jpg" alt="Split PDF workflow contact sheet" width="700">
</p>

### Compress

The Compress area offers separate workflows for PDFs, images, and files/documents.

#### PDF compression

1. Choose a PDF using the document picker.
2. Review the PDF information.
3. Choose a compression level: Low, Recommended, or High.
4. Start compression.
5. Review the result and save or share the compressed PDF.

The PDF compression engine uses PDFBox-Android to inspect and rewrite PDF content, including image resources.

#### Image compression

1. Choose an image.
2. Review the image information and preview.
3. Choose an output format (the screen supports JPEG and WebP paths; PNG handling is also present in the implementation).
4. Adjust the image quality.
5. Compress and save the result.

The implementation includes sampled bitmap decoding, image inspection, metadata handling, and native JPEG/PNG compression entry points.

#### File and document compression

The app also includes separate screens for archive compression and Office document compression.

- **ZIP archive creation:** Select files or folders, choose a compression level, and create an archive. The ZIP engine includes AES encryption configuration.
- **Office document compression:** The project includes an Office document compression engine that processes OOXML/ZIP-based document contents and optimizes embedded media.

The exact controls and supported input formats should be confirmed against the current UI before adding more detailed user instructions.


### Sign PDF

Add a visible handwritten signature to a PDF.

1. Select a PDF.
2. Create a signature by drawing it, or choose an image-based signature.
3. Review the signature.
4. Choose the page scope, such as a selected page, all pages, or a custom page range.
5. Adjust the signature's position and size.
6. Apply the signature and save the resulting PDF.

The implementation creates a signature bitmap and draws it into the PDF. This is a visual signature workflow; it is not described as a certificate-backed or cryptographically verified digital signature.

### Watermark PDF

Add a text or image watermark to a PDF.

The watermark screen's implementation includes controls for watermark type, text/image content, placement, layer order, and page range. The user can configure the watermark, preview the first page, apply it, and save the resulting PDF.

The implementation models watermark settings including position, layer (above or behind page content), and watermark type.

### PDF viewer

The project includes an in-app PDF viewer screen. It also declares Android intent filters for opening and receiving PDF files from other apps, allowing DocDoom to be offered as a PDF-opening destination.

### Image metadata

The project includes an image metadata inspection helper and a JPEG metadata helper. The latter includes a method for preserving safe metadata during image processing.

## Technology stack

The following technologies are confirmed by the supplied project files.

| Technology | Where it is used |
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
| Android WebView | Hosting the DOCX renderer |
| `silurus__ooxml` WebJar | DOCX rendering assets packaged into the app |
| Room | Local document database and DAO/repository layer |
| DataStore Preferences | Local preference storage dependency |
| Zip4j | ZIP archive creation, compression, and AES encryption support |
| AndroidX DocumentFile | Working with document-tree and document-provider files |
| AndroidX ExifInterface | Reading and handling image EXIF metadata |
| Android NDK and CMake | Building the native image-processing component |
| libjpeg-turbo, libpng, zlib | Native image codec/compression sources included in the C++ project |
| Kotlin Coroutines | Background/suspending work in data engines |
| FileProvider | Sharing app-generated files through content URIs |

### Technology-to-feature mapping

| Feature | Main source files | Confirmed implementation technologies |
|---|---|---|
| Images to PDF | `presentation/tools/ImageToPdfScreen.kt` | Android bitmap APIs, `PdfDocument`, `PdfRenderer`, `FileProvider` |
| Word to PDF | `presentation/tools/DocToPdfScreen.kt` | WebView, JavaScript bridge, OOXML WebJar renderer, `PdfDocument` |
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

## Architecture overview

The complete Android Studio project and application source code are maintained in a private repository. This public repository is intended to document the product, demonstrate the implemented workflows, and explain the engineering approach without publishing the application's source code.

At a high level, DocDoom is organized around:

- **Presentation layer:** Jetpack Compose screens for Home, Files, Settings, and individual document tools.
- **Data and persistence layer:** local document records, preferences, storage information, and repositories.
- **Document-processing layer:** focused engines/helpers for PDF operations, image processing, archive creation, and Office document handling.
- **Android platform integration:** system document/photo pickers, CameraX capture, PDF rendering, and file sharing through content URIs.
- **Native component:** C/C++ image-processing and codec components built with the Android NDK and CMake.

The technology-to-feature table above identifies the implementation areas and technologies used. The underlying source files are not included in this public showcase.

## Privacy and permissions

DocDoom is intended to process selected documents locally on the Android device. The supplied manifest does not declare the `INTERNET` permission.

The manifest declares:

| Permission / feature | Purpose indicated by the project |
|---|---|
| `CAMERA` | Capturing document pages in Scan to PDF |
| `READ_EXTERNAL_STORAGE` (up to API 32) | Legacy media/storage access |
| `READ_MEDIA_IMAGES` | Image media access on newer Android versions |
| `READ_MEDIA_VIDEO` | Video media access on newer Android versions |
| `READ_MEDIA_AUDIO` | Audio media access on newer Android versions |
| `READ_MEDIA_VISUAL_USER_SELECTED` | Android 14+ selected visual-media access |
| Camera hardware feature (not required) | Declares camera support as optional |

Most file workflows use Android's system picker APIs, which let users choose the files they want to open. The scanner requests camera access for capture.

**Release note:** Review the media permissions before publishing. The project contains a storage permission helper and MediaStore-based category-size queries; confirm whether the app still needs broad media permissions and remove any permission that is not required by the final functionality. The absence of `INTERNET` in this manifest is a useful source-level check, but the final merged release manifest should also be reviewed.

## Project information

The values below describe the project snapshot used to prepare this showcase and may change as development continues.


| Item | Value |
|---|---|
| App name | DocDoom |
| Developer | Riyansh Patil |
| Application ID | `com.example.docdoom` |
| Version name in supplied project | `1.0` |
| Version code in supplied project | `1` |
| Minimum SDK | `28` |
| Target SDK | `36` |
| Compile SDK | `37` |

## Source code availability

The complete application source code is kept in a private repository by the developer. This public repository intentionally contains product documentation and visual demonstrations rather than the full Android Studio project. No source code is being represented as publicly available here.

## Third-party software

DocDoom uses third-party libraries and native components. Their respective authors and maintainers retain their rights, and each component is governed by its own license.

Key direct dependencies visible in the supplied Gradle files include:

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

The native source tree also includes libjpeg-turbo, libpng, and zlib. Consult the license and notice files distributed with each dependency/source component for the applicable attribution and license terms. This README's list is a summary of key dependencies, not a replacement for the full license texts.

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

DocDoom is developed by **Riyansh Patil**, an independent developer and university student.

The project began as an attempt to make everyday document tasks—such as compressing PDFs, converting files, preparing signature images, and organizing documents—simpler and less time-consuming.

## License

No open-source license for DocDoom itself was present in the supplied project archive. Unless the copyright holder adds a separate license, the original DocDoom source code and original assets are not granted an open-source reuse license by this README.

This does not change the licenses or rights applicable to third-party libraries, native components, and assets included in or used by the project.
