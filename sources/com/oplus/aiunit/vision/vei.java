package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* compiled from: Range.kt */
/* loaded from: classes10.dex */
public final class vei {

    /* renamed from: a  reason: collision with root package name */
    public int f11210a;
    public int b;

    public vei() {
        this(-1, -1);
    }

    public final boolean a(vei vei) {
        Intrinsics.checkNotNullParameter(vei, "range");
        if (vei.c() || (this.f11210a <= vei.f11210a && this.b >= vei.b)) {
            return true;
        }
        return false;
    }

    public final boolean b(int i) {
        if (c() || i < this.f11210a || i > this.b) {
            return false;
        }
        return true;
    }

    public final boolean c() {
        int i = this.f11210a;
        int i2 = this.b;
        if (i > i2 || i == -1 || i2 == -1) {
            return true;
        }
        return false;
    }

    public final int d() {
        if (c()) {
            return 0;
        }
        return (this.b - this.f11210a) + 1;
    }

    public final IntRange e() {
        return new IntRange(this.f11210a, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(this.f11210a);
        sb.append(", ");
        return kj1.a(sb, this.b, ']');
    }

    public vei(int i, int i2) {
        this.f11210a = i;
        this.b = i2;
    }
}
