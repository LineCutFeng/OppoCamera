package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: Size.kt */
/* loaded from: classes8.dex */
public class h3b {
    public static final h3b c = new h3b(0, 0);

    /* renamed from: a  reason: collision with root package name */
    public final int f4901a;
    public final int b;

    public h3b() {
        this(0, 0);
    }

    public int a() {
        return this.b;
    }

    public int b() {
        return this.f4901a;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.cobox.math3d.geometry.IntSize");
        h3b h3b = (h3b) obj;
        if (b() == h3b.b() && a() == h3b.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return a() + (b() * 31);
    }

    public final String toString() {
        return nx9.a("IntSize(", b(), ", ", a(), ")");
    }

    public h3b(int i, int i2) {
        this.f4901a = i;
        this.b = i2;
    }
}
