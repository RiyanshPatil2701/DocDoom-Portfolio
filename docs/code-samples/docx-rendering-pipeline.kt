// Selected excerpts from:
// app/src/main/java/com/example/docdoom/presentation/tools/DocToPdfScreen.kt
// The bundled renderer assets are local app assets; network loads are blocked.

view.settings.javaScriptEnabled = true
view.settings.domStorageEnabled = false
view.settings.allowFileAccess = false
view.settings.allowContentAccess = false
view.settings.blockNetworkLoads = true

val exportBridge = DocxExportBridge(
    webView = view,
    pageDirectory = pageDirectory,
    result = pageResult,
    onProgress = onProgress,
    mainHandler = mainHandler
)
bridge = exportBridge
view.addJavascriptInterface(exportBridge, "AndroidBridge")
view.loadUrl("https://appassets.androidplatform.net/assets/docx-export.html")

// The JavaScript renderer returns each rendered page as a JPEG through
// onPageRendered(); Kotlin stores the pages in order before PDF assembly.

private fun createPdfFromRenderedPages(
    pages: List<RenderedPageImage>,
    outputFile: File
): File {
    if (pages.isEmpty()) throw IOException("The DOCX renderer did not return any pages.")
    val document = PdfDocument()
    try {
        pages.forEachIndexed { index, pageImage ->
            val bitmap = BitmapFactory.decodeFile(pageImage.file.absolutePath)
                ?: throw IOException("Couldn't decode rendered page ${index + 1}.")
            try {
                val pageWidth = pageImage.widthPt.coerceIn(1, 14400)
                val pageHeight = pageImage.heightPt.coerceIn(1, 14400)
                val pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, index + 1).create()
                val page = document.startPage(pageInfo)
                try {
                    val destination = RectF(0f, 0f, pageWidth.toFloat(), pageHeight.toFloat())
                    page.canvas.drawBitmap(
                        bitmap,
                        null,
                        destination,
                        Paint(Paint.ANTI_ALIAS_FLAG or Paint.FILTER_BITMAP_FLAG)
                    )
                } finally {
                    document.finishPage(page)
                }
            } finally {
                bitmap.recycle()
            }
        }
        outputFile.outputStream().buffered().use { output ->
            document.writeTo(output)
            output.flush()
        }
    } finally {
        document.close()
    }
    return outputFile
}
