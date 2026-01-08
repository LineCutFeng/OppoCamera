package com.oplus.aiunit.vision;

/* compiled from: FloatValueHolder.java */
/* loaded from: classes11.dex */
public final class n38 extends i38<z2n> {
    public float e = 0.0f;

    @Override // com.oplus.aiunit.vision.i38
    public final float a(z2n z2n) {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.i38
    public final void c(z2n z2n) {
        this.e = z2n.h.f2947a * this.b;
    }

    @Override // com.oplus.aiunit.vision.i38
    public final void d(z2n z2n) {
        super.d(z2n);
        z2n.e.f10727a = this.c;
    }
}
