package com.oplus.aiunit.vision;

/* compiled from: Smoother4.java */
/* loaded from: classes10.dex */
public final class ezk {

    /* renamed from: a  reason: collision with root package name */
    public float f3904a = 0.0f;
    public float b = 0.0f;
    public float c = 0.0f;
    public float d = 0.0f;
    public float e = 0.0f;
    public float f = 0.0f;
    public float g = 0.0f;
    public float h = 0.0f;
    public boolean i = false;

    public final boolean a() {
        if (this.i) {
            this.f3904a = this.e;
            this.b = this.f;
            this.c = this.g;
            this.d = this.h;
            return false;
        }
        float f = this.f3904a;
        float a2 = kw5.a(this.e, f, 0.2f, f);
        float f2 = this.b;
        float a3 = kw5.a(this.f, f2, 0.2f, f2);
        float f3 = this.c;
        float a4 = kw5.a(this.g, f3, 0.2f, f3);
        float f4 = this.d;
        float a5 = kw5.a(this.h, f4, 0.2f, f4);
        if (Float.compare(f, a2) == 0 && Float.compare(this.b, a3) == 0 && Float.compare(this.c, a4) == 0 && Float.compare(this.d, a5) == 0) {
            this.f3904a = this.e;
            this.b = this.f;
            this.c = this.g;
            this.d = this.h;
            return false;
        }
        this.f3904a = a2;
        this.b = a3;
        this.c = a4;
        this.d = a5;
        if (Math.abs(this.g - this.c) + Math.abs(this.h - this.d) + Math.abs(this.e - this.f3904a) + Math.abs(this.f - a3) > 0.01f) {
            return true;
        }
        this.f3904a = this.e;
        this.b = this.f;
        this.c = this.g;
        this.d = this.h;
        return false;
    }
}
