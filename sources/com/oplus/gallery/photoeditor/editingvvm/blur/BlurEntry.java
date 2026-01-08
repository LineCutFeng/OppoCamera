package com.oplus.gallery.photoeditor.editingvvm.blur;

import android.graphics.RectF;

/* loaded from: classes10.dex */
public final class BlurEntry {

    /* renamed from: a  reason: collision with root package name */
    public final BlurAttr f14772a;
    public final int b;
    public float c;
    public float d;
    public float e;
    public float f;
    public RectF g;
    public int h;
    public final int i;

    /* loaded from: classes10.dex */
    public enum BlurAttr {
        RADIAL(0.0f, 1.0f),
        GRADIENT(0.0f, 1.0f);
        
        private final float mMaxValue;
        private final float mMinValue;

        BlurAttr(float f, float f2) {
            this.mMinValue = f;
            this.mMaxValue = f2;
        }
    }

    public BlurEntry(BlurAttr blurAttr, int i, int i2) {
        this.f14772a = blurAttr;
        this.b = i;
        this.i = i2;
        this.h = i2;
    }

    public final void a(float f, float f2, float f3, float f4, RectF rectF, int i) {
        this.c = f;
        this.d = f2;
        this.e = f3;
        this.f = f4;
        this.g = rectF;
        this.h = i;
    }
}
