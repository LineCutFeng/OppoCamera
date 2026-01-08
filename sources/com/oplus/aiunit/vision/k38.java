package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: Size.kt */
/* loaded from: classes8.dex */
public class k38 {
    public static final k38 c = new k38(0);

    /* renamed from: a  reason: collision with root package name */
    public final float f6138a;
    public final float b;

    public k38() {
        this(0);
    }

    public float a() {
        return this.b;
    }

    public float b() {
        return this.f6138a;
    }

    public final boolean equals(Object obj) {
        boolean z;
        boolean z2;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k38)) {
            return false;
        }
        k38 k38 = (k38) obj;
        if (b() == k38.b()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        if (a() == k38.a()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z2) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(a()) + (Float.hashCode(b()) * 31);
    }

    public final String toString() {
        float b = b();
        float a2 = a();
        return "FloatSize(" + b + ", " + a2 + ")";
    }

    public k38(float f, float f2) {
        this.f6138a = f;
        this.b = f2;
        boolean z = false;
        if (!(Float.isNaN(b()) || Float.isNaN(a()))) {
            if (!(b() == 0.0f ? true : z)) {
                a();
            }
        }
    }

    public /* synthetic */ k38(int i) {
        this(Float.NaN, Float.NaN);
    }

    public k38(int i, int i2) {
        this((float) i, (float) i2);
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public k38(h3b h3b) {
        this((float) h3b.b(), (float) h3b.a());
        Intrinsics.checkNotNullParameter(h3b, "size");
    }
}
