package com.oplus.aiunit.vision;

/* compiled from: Smoother.kt */
/* loaded from: classes8.dex */
public final class fzk {

    /* renamed from: a  reason: collision with root package name */
    public float f4353a;
    public float b;

    public final boolean a() {
        boolean z;
        if (Math.abs(this.b - this.f4353a) < 0.05f) {
            this.f4353a = this.b;
            return false;
        }
        float f = this.f4353a;
        float f2 = this.b;
        float a2 = kw5.a(f2, f, 0.5f, f);
        if (a2 == f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            this.f4353a = f2;
            return false;
        }
        this.f4353a = a2;
        return true;
    }
}
