package com.oplus.aiunit.vision;

/* compiled from: LinearlyAnimation.java */
/* loaded from: classes9.dex */
public final class pnb extends lx0 {
    public final int f;
    public final int g;
    public int h;

    public pnb(int i, int i2, int i3) {
        this.f = i;
        this.g = i2;
        this.h = i;
        this.d = (int) (((float) ((long) i3)) * 60.0f * 0.001f);
    }

    @Override // com.oplus.aiunit.vision.lx0
    public final void c(float f) {
        int i = this.f;
        this.h = (int) ((((float) (this.g - i)) * f) + ((float) i));
    }
}
