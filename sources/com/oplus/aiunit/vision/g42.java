package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BitmapFactory.kt */
@SourceDebugExtension({"SMAP\nBitmapFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BitmapFactory.kt\ncom/oplus/gallery/foundation/util/ext/BitmapFactoryKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,41:1\n1#2:42\n*E\n"})
/* loaded from: classes9.dex */
public final class g42 {
    public static final String a(BitmapFactory.Options options) {
        String str = null;
        if (options == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder("Options( inBitmap=");
        Bitmap bitmap = options.inBitmap;
        if (bitmap != null) {
            Intrinsics.checkNotNull(bitmap);
            str = bitmap + "( width=" + bitmap.getWidth() + ", height=" + bitmap.getHeight() + ", config=" + bitmap.getConfig() + " )";
        }
        sb.append(str);
        sb.append(", inMutable=");
        sb.append(options.inMutable);
        sb.append(", inJustDecodeBounds=");
        sb.append(options.inJustDecodeBounds);
        sb.append(", inSampleSize=");
        sb.append(options.inSampleSize);
        sb.append(", inPreferredConfig=");
        sb.append(options.inPreferredConfig);
        sb.append(", inPreferredColorSpace=");
        sb.append(options.inPreferredColorSpace);
        sb.append(", inPremultiplied=");
        sb.append(options.inPremultiplied);
        sb.append(", inDensity=");
        sb.append(options.inDensity);
        sb.append(", inTargetDensity=");
        sb.append(options.inTargetDensity);
        sb.append(", inScreenDensity=");
        sb.append(options.inScreenDensity);
        sb.append(", inScaled=");
        sb.append(options.inScaled);
        sb.append(", outWidth=");
        sb.append(options.outWidth);
        sb.append(", outHeight=");
        sb.append(options.outHeight);
        sb.append(", outMimeType=");
        sb.append(options.outMimeType);
        sb.append(", outConfig=");
        sb.append(options.outConfig);
        sb.append(", outColorSpace=");
        sb.append(options.outColorSpace);
        sb.append(" )");
        return sb.toString();
    }
}
