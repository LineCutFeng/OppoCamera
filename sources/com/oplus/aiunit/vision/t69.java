package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import com.oplus.gallery.standard_lib.codec.glide.load.resource.gif.RotatableGifDrawable;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Glide.kt */
/* loaded from: classes10.dex */
public final class t69 {

    /* renamed from: a  reason: collision with root package name */
    public static final d2c f10226a = new d2c(null, 10485760, Long.MAX_VALUE, 8.0f);

    public static RotatableGifDrawable a(Context context, InputStream inputStream, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(inputStream, "stream");
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[4096];
        while (true) {
            int read = inputStream.read(bArr);
            i2 = 0;
            if (-1 == read) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (byteArray == null) {
            return null;
        }
        t19 t19 = new t19();
        t19.g(byteArray);
        r19 b = t19.b();
        Intrinsics.checkNotNullExpressionValue(b, "parseHeader(...)");
        if (b.c <= 0) {
            Log.e("GlideGifDecoder", "decoder, frames num is 0.");
            return null;
        }
        if (Log.isLoggable("GlideGifDecoder", 3)) {
            StringBuilder sb = new StringBuilder("decoder, frameCount=");
            sb.append(b.c);
            sb.append(", w*h=");
            sb.append(b.f);
            sb.append(" * ");
            ci5.a(sb, b.g, "GlideGifDecoder");
        }
        d2c d2c = f10226a;
        w09 w09 = new w09(d2c);
        ByteBuffer wrap = ByteBuffer.wrap(byteArray);
        int min = Math.min(b.g / 3168, b.f / VideoUtils.VIDEO_RESOLUTION_1440);
        if (min != 0) {
            i2 = Integer.highestOneBit(min);
        }
        v6l v6l = new v6l(w09, b, wrap, Math.max(1, i2));
        v6l.d();
        Bitmap b2 = v6l.b();
        if (b2 == null) {
            return null;
        }
        if (Log.isLoggable("GlideGifDecoder", 3)) {
            Log.d("GlideGifDecoder", "decoder, firstFrame=" + b2);
        }
        Intrinsics.checkNotNull(b2);
        return new RotatableGifDrawable(context, v6l, d2c, i, b2);
    }
}
