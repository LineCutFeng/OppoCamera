package com.oplus.aiunit.vision;

/* compiled from: Vector.java */
/* loaded from: classes11.dex */
public final class uan {

    /* renamed from: a  reason: collision with root package name */
    public float f10727a;
    public float b;

    public uan(float f, float f2) {
        this.f10727a = f;
        this.b = f2;
    }

    public final void a(uan uan) {
        this.f10727a += uan.f10727a;
        this.b += uan.b;
    }

    public final void b(float f) {
        this.f10727a *= f;
        this.b *= f;
    }

    public final void c(uan uan) {
        this.f10727a = uan.f10727a;
        this.b = uan.b;
    }

    public final void d() {
        this.f10727a = 0.0f;
        this.b = 0.0f;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(this.f10727a);
        sb.append(",");
        return j61.a(sb, this.b, ")");
    }
}
