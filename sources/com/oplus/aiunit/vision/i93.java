package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.Log;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: CenterInside.java */
/* loaded from: classes5.dex */
public final class i93 extends t52 {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(heb.f5032a);

    @Override // com.oplus.aiunit.vision.heb
    public final void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // com.oplus.aiunit.vision.t52
    public final Bitmap c(@NonNull u42 u42, @NonNull Bitmap bitmap, int i, int i2) {
        Paint paint = num.f7784a;
        if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
            if (Log.isLoggable("TransformationUtils", 2)) {
                Log.v("TransformationUtils", "requested target size too big for input, fit centering instead");
            }
            return num.b(u42, bitmap, i, i2);
        } else if (!Log.isLoggable("TransformationUtils", 2)) {
            return bitmap;
        } else {
            Log.v("TransformationUtils", "requested target size larger or equal to input, returning input");
            return bitmap;
        }
    }

    @Override // com.oplus.aiunit.vision.heb
    public final boolean equals(Object obj) {
        return obj instanceof i93;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final int hashCode() {
        return -670243078;
    }
}
