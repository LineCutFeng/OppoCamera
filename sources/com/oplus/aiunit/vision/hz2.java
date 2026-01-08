package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlCanvas.kt */
/* loaded from: classes9.dex */
public class hz2 {

    /* renamed from: a  reason: collision with root package name */
    public final int f5283a;
    public final int b;
    public final int c;
    public final String d;
    public final int e;

    public hz2(int i, int i2, String str, int i3, int i4) {
        this.f5283a = i;
        this.b = i2;
        this.c = i3;
        this.d = str;
        this.e = i4;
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
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.foundation.opengl2.canvas.CanvasKey");
        hz2 hz2 = (hz2) obj;
        if (Intrinsics.areEqual(this.d, hz2.d) && this.f5283a == hz2.f5283a && this.b == hz2.b && this.c == hz2.c && this.e == hz2.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.d;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return (((((((i * 31) + this.f5283a) * 31) + this.b) * 31) + this.c) * 31) + this.e;
    }
}
