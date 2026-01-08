package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* compiled from: FitCenter.java */
/* loaded from: classes5.dex */
public final class a28 extends t52 {
    public static final byte[] b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(heb.f5032a);

    @Override // com.oplus.aiunit.vision.heb
    public final void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(b);
    }

    @Override // com.oplus.aiunit.vision.t52
    public final Bitmap c(@NonNull u42 u42, @NonNull Bitmap bitmap, int i, int i2) {
        return num.b(u42, bitmap, i, i2);
    }

    @Override // com.oplus.aiunit.vision.heb
    public final boolean equals(Object obj) {
        return obj instanceof a28;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final int hashCode() {
        return 1572326941;
    }
}
