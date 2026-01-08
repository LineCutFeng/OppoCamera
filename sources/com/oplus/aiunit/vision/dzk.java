package com.oplus.aiunit.vision;

/* compiled from: Smoother.java */
/* loaded from: classes10.dex */
public final class dzk {

    /* renamed from: a  reason: collision with root package name */
    public final float f3488a;
    public final float b;
    public float c = 0.0f;
    public float d = 0.0f;
    public boolean e = false;

    public dzk(float f, float f2) {
        this.f3488a = f;
        this.b = f2;
    }

    public final boolean a() {
        if (this.e) {
            this.c = this.d;
            return false;
        }
        float f = this.c;
        float f2 = ((this.d - f) * this.f3488a) + f;
        if (Float.compare(f2, f) == 0) {
            this.c = this.d;
            return false;
        }
        this.c = f2;
        if (Math.abs(this.d - f2) > this.b) {
            return true;
        }
        this.c = this.d;
        return false;
    }
}
