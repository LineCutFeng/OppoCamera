package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.a;
import com.bumptech.glide.c;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.security.MessageDigest;

/* compiled from: GifDrawableTransformation.java */
/* loaded from: classes5.dex */
public final class k19 implements mum<GifDrawable> {
    public final mum<Bitmap> b;

    public k19(mum<Bitmap> mum) {
        im5.b(mum);
        this.b = mum;
    }

    @Override // com.oplus.aiunit.vision.mum
    @NonNull
    public final zwi a(@NonNull c cVar, @NonNull zwi zwi, int i, int i2) {
        GifDrawable gifDrawable = (GifDrawable) zwi.get();
        h52 h52 = new h52(gifDrawable.f1270a.f1271a.l, a.a(cVar).f1249a);
        mum<Bitmap> mum = this.b;
        zwi a2 = mum.a(cVar, h52, i, i2);
        if (!h52.equals(a2)) {
            h52.recycle();
        }
        gifDrawable.f1270a.f1271a.c(mum, (Bitmap) a2.get());
        return zwi;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final void b(@NonNull MessageDigest messageDigest) {
        this.b.b(messageDigest);
    }

    @Override // com.oplus.aiunit.vision.heb
    public final boolean equals(Object obj) {
        if (obj instanceof k19) {
            return this.b.equals(((k19) obj).b);
        }
        return false;
    }

    @Override // com.oplus.aiunit.vision.heb
    public final int hashCode() {
        return this.b.hashCode();
    }
}
