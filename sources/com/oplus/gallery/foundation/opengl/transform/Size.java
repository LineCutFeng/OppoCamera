package com.oplus.gallery.foundation.opengl.transform;

/* loaded from: classes9.dex */
public class Size {
    private float mHeight;
    private float mWidth;

    public Size() {
    }

    public final float getHeight() {
        return this.mHeight;
    }

    public final float getWidth() {
        return this.mWidth;
    }

    public final void set(float f, float f2) {
        this.mWidth = f;
        this.mHeight = f2;
    }

    public Size(float f, float f2) {
        this.mWidth = f;
        this.mHeight = f2;
    }
}
