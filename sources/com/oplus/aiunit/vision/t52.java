package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.a;
import com.bumptech.glide.c;

/* compiled from: BitmapTransformation.java */
/* loaded from: classes5.dex */
public abstract class t52 implements mum<Bitmap> {
    @Override // com.oplus.aiunit.vision.mum
    @NonNull
    public final zwi a(@NonNull c cVar, @NonNull zwi zwi, int i, int i2) {
        if (l9n.h(i, i2)) {
            u42 u42 = a.a(cVar).f1249a;
            Bitmap bitmap = (Bitmap) zwi.get();
            if (i == Integer.MIN_VALUE) {
                i = bitmap.getWidth();
            }
            if (i2 == Integer.MIN_VALUE) {
                i2 = bitmap.getHeight();
            }
            Bitmap c = c(u42, bitmap, i, i2);
            if (bitmap.equals(c)) {
                return zwi;
            }
            return h52.b(c, u42);
        }
        throw new IllegalArgumentException(nx9.a("Cannot apply transformation on width: ", i, " or height: ", i2, " less than or equal to zero and not Target.SIZE_ORIGINAL"));
    }

    public abstract Bitmap c(@NonNull u42 u42, @NonNull Bitmap bitmap, int i, int i2);
}
