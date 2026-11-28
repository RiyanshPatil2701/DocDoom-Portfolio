// Selected DocDoom-authored excerpts from:
// app/src/main/cpp/native_image_compressor.cpp
//
// The native engine is my C++/JNI integration and processing pipeline.
// libpng/libjpeg-turbo/zlib provide upstream codec primitives; their source
// implementation is not copied into this sample.

// 1) Error/resource cleanup for the PNG reader/writer context.
static void docDoomCleanupPng(DocDoomPngContext* c) {
    if (!c) return;
    if (c->reader) png_destroy_read_struct(
        &c->reader, c->readInfo ? &c->readInfo : nullptr, nullptr
    );
    if (c->writer) png_destroy_write_struct(
        &c->writer, c->writeInfo ? &c->writeInfo : nullptr
    );
    if (c->inputFile) { fclose(c->inputFile); c->inputFile = nullptr; }
    if (c->outputFile) { fclose(c->outputFile); c->outputFile = nullptr; }
    free(c->rows);
    free(c->pixels);
    c->rows = nullptr;
    c->pixels = nullptr;
}

// 2) Custom, single-pass RGB precision reduction. Fully transparent pixels
// keep their alpha value; rounded quantization avoids systematic darkening.
static void docDoomQuantizePixels(
        unsigned char* pixels, size_t count, int quality, int channels
) {
    const int q = std::clamp(quality, 20, 100);
    // 20 -> 3 bits/channel; 100 -> 8 bits/channel.
    const int bits = 3 + ((q - 20) * 5 + 40) / 80;
    const int shift = 8 - std::clamp(bits, 3, 8);
    if (shift == 0) return;

    const unsigned char mask = static_cast<unsigned char>(0xFFu << shift);
    const int halfStep = 1 << (shift - 1);
    for (size_t i = 0; i < count; ++i) {
        unsigned char* p = pixels + i * channels;
        if (channels == 4 && p[3] == 0) {
            p[0] = p[1] = p[2] = 0;
            continue;
        }
        p[0] = static_cast<unsigned char>(std::min(255, (p[0] + halfStep) & mask));
        p[1] = static_cast<unsigned char>(std::min(255, (p[1] + halfStep) & mask));
        p[2] = static_cast<unsigned char>(std::min(255, (p[2] + halfStep) & mask));
    }
}

// 3) Guard decoded pixel storage before allocating the image buffer.
const size_t pixelCount = static_cast<size_t>(width) * static_cast<size_t>(height);
const int channels = hasAlpha ? 4 : 3;
if (pixelCount > (256ULL * 1024ULL * 1024ULL) / channels) {
    png_error(reader, "PNG exceeds decoded memory limit");
}

// 4) The PNG path writes to a temporary output, then compares file sizes.
// If compression does not make the file smaller, it copies the original
// input to the requested output instead of returning a larger "compressed" file.
