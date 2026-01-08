package com.oplus.aiunit.vision;

/* compiled from: FloatAnimation.java */
/* loaded from: classes9.dex */
public final class y28 extends lx0 {
    public final float f;
    public final float g;
    public float h;

    public y28(float f, float f2, int i) {
        this.f = f;
        this.g = f2;
        this.h = f;
        this.d = (int) (((float) ((long) i)) * 60.0f * 0.001f);
    }

    @Override // com.oplus.aiunit.vision.lx0
    public final void c(float f) {
        float f2 = this.g;
        float f3 = this.f;
        this.h = kw5.a(f2, f3, f, f3);
    }
}
