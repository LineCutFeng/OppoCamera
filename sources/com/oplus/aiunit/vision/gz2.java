package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlCanvas.kt */
/* loaded from: classes12.dex */
public class gz2 {

    /* renamed from: a  reason: collision with root package name */
    public final int f4860a;
    public final int b;
    public final int c;
    public final String d;
    public final int e;

    public gz2(int i, int i2, String str, int i3, int i4) {
        this.f4860a = i;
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
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.tbluniformeditor.common.opengl2.canvas.CanvasKey");
        gz2 gz2 = (gz2) obj;
        if (Intrinsics.areEqual(this.d, gz2.d) && this.f4860a == gz2.f4860a && this.b == gz2.b && this.c == gz2.c && this.e == gz2.e) {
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
        return (((((((i * 31) + this.f4860a) * 31) + this.b) * 31) + this.c) * 31) + this.e;
    }
}
