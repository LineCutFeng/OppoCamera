package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.transform.TouchType;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TransformParams.kt */
/* loaded from: classes10.dex */
public final class ddj {

    /* renamed from: a  reason: collision with root package name */
    public final TouchType f3212a;
    public final float b;
    public final float c;
    public final float d;
    public final float e;
    public final kdj f;

    public ddj(TouchType touchType, float f, float f2, float f3, float f4, kdj kdj) {
        Intrinsics.checkNotNullParameter(touchType, "type");
        this.f3212a = touchType;
        this.b = f;
        this.c = f2;
        this.d = f3;
        this.e = f4;
        this.f = kdj;
    }

    public final boolean equals(Object obj) {
        ddj ddj;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ddj) && this.f3212a == (ddj = (ddj) obj).f3212a && Float.compare(this.b, ddj.b) == 0 && Float.compare(this.c, ddj.c) == 0 && Float.compare(this.d, ddj.d) == 0 && Float.compare(this.e, ddj.e) == 0 && Intrinsics.areEqual(this.f, ddj.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = ym4.a(this.e, ym4.a(this.d, ym4.a(this.c, ym4.a(this.b, this.f3212a.hashCode() * 31, 31), 31), 31), 31);
        kdj kdj = this.f;
        if (kdj == null) {
            i = 0;
        } else {
            i = kdj.hashCode();
        }
        return a2 + i;
    }

    public final String toString() {
        return "ScaleAndRotateParam(type=" + this.f3212a + ", pivotX=" + this.b + ", pivotY=" + this.c + ", angle=" + this.d + ", scale=" + this.e + ", detector=" + this.f + ')';
    }
}
