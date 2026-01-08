package com.oplus.aiunit.vision;

import android.graphics.Bitmap;

/* compiled from: BitmapTexture.java */
/* loaded from: classes10.dex */
public final class q52 extends rm4 {
    public Bitmap H;
    public dsa I;

    public q52(Bitmap bitmap) {
        super(0);
        if (bitmap != null) {
            bitmap.isRecycled();
        }
        this.H = bitmap;
    }

    @Override // com.oplus.aiunit.vision.rm4
    public final void C(dsa dsa) {
        if (dsa != null && dsa.f == null) {
            dsa.h();
        }
    }

    @Override // com.oplus.aiunit.vision.rm4
    public final dsa D() {
        dsa dsa = this.I;
        if (dsa != null) {
            return dsa;
        }
        Bitmap bitmap = this.H;
        if (bitmap != null) {
            return new dsa(bitmap, null);
        }
        return null;
    }

    @Override // com.oplus.aiunit.vision.w6n
    public final Bitmap w() {
        return this.H;
    }

    @Override // com.oplus.aiunit.vision.w6n
    public final void v(Bitmap bitmap) {
    }
}
