package com.oplus.aiunit.vision;

/* compiled from: FloatPropertyHolder.java */
/* loaded from: classes11.dex */
public abstract class i38<T> {
    public float c;
    public boolean d = false;

    /* renamed from: a  reason: collision with root package name */
    public final String f5332a = "floatValue";
    public final float b = 1.0f;

    public abstract float a(z2n z2n);

    public final void b(float f) {
        this.c = f;
        this.d = true;
    }

    public void d(z2n z2n) {
        if (!this.d) {
            this.c = a(z2n);
        }
    }

    public void c(z2n z2n) {
    }
}
