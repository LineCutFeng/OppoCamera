package com.bumptech.glide.load;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.bumptech.glide.load.ImageHeaderParser;
import com.oplus.aiunit.vision.iji;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.zh2;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* compiled from: ImageHeaderParserUtils.java */
/* loaded from: classes5.dex */
public final class a {
    public static int a(@NonNull k61 k61, @Nullable InputStream inputStream, @NonNull List list) {
        if (inputStream == null) {
            return -1;
        }
        if (!inputStream.markSupported()) {
            inputStream = new iji(inputStream, k61);
        }
        inputStream.mark(BmLocated.ALIGN_LEFT_TOP);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                int b = ((ImageHeaderParser) list.get(i)).b(inputStream, k61);
                if (b != -1) {
                    return b;
                }
            } finally {
                inputStream.reset();
            }
        }
        return -1;
    }

    /* JADX INFO: finally extract failed */
    @NonNull
    public static ImageHeaderParser.ImageType b(@NonNull k61 k61, @Nullable InputStream inputStream, @NonNull List list) {
        if (inputStream == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        if (!inputStream.markSupported()) {
            inputStream = new iji(inputStream, k61);
        }
        inputStream.mark(BmLocated.ALIGN_LEFT_TOP);
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageHeaderParser.ImageType a2 = ((ImageHeaderParser) list.get(i)).a(inputStream);
                inputStream.reset();
                if (a2 != ImageHeaderParser.ImageType.UNKNOWN) {
                    return a2;
                }
            } catch (Throwable th) {
                inputStream.reset();
                throw th;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }

    /* JADX INFO: finally extract failed */
    @NonNull
    public static ImageHeaderParser.ImageType c(@NonNull List<ImageHeaderParser> list, @Nullable ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
        int size = list.size();
        for (int i = 0; i < size; i++) {
            try {
                ImageHeaderParser.ImageType d = list.get(i).d(byteBuffer);
                zh2.c(byteBuffer);
                if (d != ImageHeaderParser.ImageType.UNKNOWN) {
                    return d;
                }
            } catch (Throwable th) {
                zh2.c(byteBuffer);
                throw th;
            }
        }
        return ImageHeaderParser.ImageType.UNKNOWN;
    }
}
