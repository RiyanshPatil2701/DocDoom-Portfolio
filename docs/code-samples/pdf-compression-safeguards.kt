// Selected excerpt from:
// app/src/main/java/com/example/docdoom/data/pdf/PdfCompressionEngine.kt
// Shows the cleanup/rebuild step and the output-size safety fallback.

// Rebuild into a brand-new document. PDFBox's save() can retain detached
// COS streams from the source document. Appending pages into a fresh document
// clones objects reachable from pages, dropping stale image streams left
// behind after XObject replacement.
onProgress("Rebuilding PDF and removing unused data…")
val optimizedDocument = PDDocument.load(
    stagedOutput,
    MemoryUsageSetting.setupTempFileOnly()
)
val cleanDocument = PDDocument()
try {
    PDFMergerUtility().appendDocument(cleanDocument, optimizedDocument)
    cleanDocument.documentInformation = optimizedDocument.documentInformation
    cleanDocument.documentCatalog.language = optimizedDocument.documentCatalog.language
    cleanDocument.save(cleanOutput)
} finally {
    cleanDocument.close()
    optimizedDocument.close()
}

// Never return a larger file as a successful compression result.
if (cleanOutput.length() < originalBytes) {
    cleanOutput.copyTo(outputFile, overwrite = true)
} else {
    input.copyTo(outputFile, overwrite = true)
}
