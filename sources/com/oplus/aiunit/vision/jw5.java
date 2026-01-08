package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.a;
import com.bumptech.glide.c;
import java.security.MessageDigest;

/* compiled from: DrawableTransformation.java */
/* loaded from: classes5.dex */
public final class jw5 implements mum<Drawable> {
    public final mum<Bitmap> b;
    public final boolean c;

    public jw5(mum<Bitmap> mum, boolean z) {
        this.b = mum;
        this.c = z;
    }

    @Override // com.oplus.aiunit.vision.mum
    @NonNull
    public final zwi a(@NonNull c cVar, @NonNull zwi zwi, int i, int i2) {
        u42 u42 = a.a(cVar).f1249a;
        Drawable drawable = (Drawable) zwi.get();
        h52 a2 = iw5.a(u42, drawable, i, i2);
        if (a2 != null) {
            zwi a3 = this.b.a(cVar, a2, i, i2);
            if (!a3.equals(a2)) {
                return new wlb(cVar.getResources(), a3);
            }
            a3.recycle();
            return zwi;
        } else if (!this.c) {
            return zwi;
        } else {
            throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
        }
    }

    @Override // com.oplus.aiunit.vision.heb
    public final void b(@NonNull MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // com.oplus.aiunit.vision.heb
    public final boolean equals(Object obj) {
        if (obj instanceof jw5) {
            return this.b.equals(((jw5) obj).b);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final int hashCode() {
        return this.b.hashCode();
    }
}
