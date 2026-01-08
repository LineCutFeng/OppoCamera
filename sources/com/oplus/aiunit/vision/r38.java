package com.oplus.aiunit.vision;

import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BlurViewHelper.kt */
/* loaded from: classes8.dex */
public final class r38 {

    /* renamed from: a  reason: collision with root package name */
    public final int f9260a;
    public final int b;
    public boolean c = true;
    public float[] d = null;

    public r38(int i, int i2) {
        this.f9260a = i;
        this.b = i2;
    }

    public final boolean equals(Object obj) {
        r38 r38;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof r38) && this.f9260a == (r38 = (r38) obj).f9260a && this.b == r38.b && this.c == r38.c && Intrinsics.areEqual(this.d, r38.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = rd5.a(this.c, l65.a(this.b, Integer.hashCode(this.f9260a) * 31, 31), 31);
        float[] fArr = this.d;
        if (fArr == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(fArr);
        }
        return a2 + i;
    }

    public final String toString() {
        return "FloatingViewParams(firstBackgroundColor=" + this.f9260a + ", secondBackgroundColor=" + this.b + ", needAnimation=" + this.c + ", radii=" + Arrays.toString(this.d) + ')';
    }
}
