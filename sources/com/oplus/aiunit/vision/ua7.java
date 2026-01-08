package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.sa7;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EntityCombiner.kt */
/* loaded from: classes7.dex */
public final class ua7 {

    /* renamed from: a  reason: collision with root package name */
    public final int f10723a;
    public final int b;
    public final int c;
    public final sa7.a d;

    public ua7(int i, int i2, int i3, sa7.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "seg");
        this.f10723a = i;
        this.b = i2;
        this.c = i3;
        this.d = aVar;
    }

    public final boolean equals(Object obj) {
        ua7 ua7;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof ua7) && this.f10723a == (ua7 = (ua7) obj).f10723a && this.b == ua7.b && this.c == ua7.c && Intrinsics.areEqual(this.d, ua7.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f10723a) * 31, 31), 31);
    }

    public final String toString() {
        return "Interval(start=" + this.f10723a + ", end=" + this.b + ", weight=" + this.c + ", seg=" + this.d + ")";
    }
}
