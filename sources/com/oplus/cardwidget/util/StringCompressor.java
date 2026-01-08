package com.oplus.cardwidget.util;

import android.util.Base64;
import com.oplus.aiunit.vision.vp1;
import java.io.ByteArrayOutputStream;
import java.util.zip.Deflater;
import java.util.zip.Inflater;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\u0007J\u000e\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/cardwidget/util/StringCompressor;", "", "()V", "COMPRESS_SIZE", "", "DECOMPRESS_SIZE", "TAG", "", "decompress", "compressed", "encompress", "uncompressSrc", "com.oplus.card.widget.cardwidget"}, k = 1, mv = {1, 5, 1}, xi = 48)
/* loaded from: classes7.dex */
public final class StringCompressor {
    private static final int COMPRESS_SIZE = 512;
    private static final int DECOMPRESS_SIZE = 1024;
    public static final StringCompressor INSTANCE = new StringCompressor();
    private static final String TAG = "StringCompressor";

    private StringCompressor() {
    }

    public final String decompress(String str) {
        Intrinsics.checkNotNullParameter(str, "compressed");
        Logger.INSTANCE.d(TAG, Intrinsics.stringPlus("+ deCompress src size is ", Integer.valueOf(str.length())));
        byte[] decode = Base64.decode(str, 1);
        Inflater inflater = new Inflater();
        inflater.setInput(decode);
        byte[] bArr = new byte[1024];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        while (!inflater.finished()) {
            try {
                byteArrayOutputStream.write(bArr, 0, inflater.inflate(bArr));
            } catch (Throwable th) {
                Throwable c = vp1.c(th);
                if (c == null) {
                    return null;
                }
                Logger.INSTANCE.e(TAG, Intrinsics.stringPlus("deCompress has error: ", c.getMessage()));
                return null;
            }
        }
        inflater.end();
        return byteArrayOutputStream.toString();
    }

    public final String encompress(String str) {
        Intrinsics.checkNotNullParameter(str, "uncompressSrc");
        Logger.INSTANCE.d(TAG, Intrinsics.stringPlus("- enCompress source size is ", Integer.valueOf(str.length())));
        Deflater deflater = new Deflater(9);
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
        deflater.setInput(bytes);
        deflater.finish();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(512);
        byte[] bArr = new byte[512];
        while (!deflater.finished()) {
            byteArrayOutputStream.write(bArr, 0, deflater.deflate(bArr));
        }
        deflater.end();
        String encodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 1);
        Intrinsics.checkNotNullExpressionValue(encodeToString, "encodeToString(output.to…ray(), Base64.NO_PADDING)");
        return encodeToString;
    }
}
