package com.oplus.aiunit.vision;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HttpStatConfig.kt */
/* loaded from: classes6.dex */
public final class k1a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f6122a;
    public final a8l b;
    public final int c;

    @JvmOverloads
    public k1a() {
        this(false, 7);
    }

    public final boolean equals(Object obj) {
        k1a k1a;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k1a) || this.f6122a != (k1a = (k1a) obj).f6122a || !Intrinsics.areEqual(this.b, k1a.b) || this.c != k1a.c) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        boolean z = this.f6122a;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = i2 * 31;
        a8l a8l = this.b;
        if (a8l != null) {
            i = a8l.hashCode();
        } else {
            i = 0;
        }
        return ((i5 + i) * 31) + this.c;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HttpStatConfig(enable=");
        sb.append(this.f6122a);
        sb.append(", statisticCaller=");
        sb.append(this.b);
        sb.append(", sampleRatio=");
        return cic.a(sb, this.c, ")");
    }

    @JvmOverloads
    public k1a(boolean z, a8l a8l, int i) {
        this.f6122a = z;
        this.b = a8l;
        this.c = i;
    }

    public /* synthetic */ k1a(boolean z, int i) {
        this((i & 1) != 0 ? true : z, null, (i & 4) == 0 ? 0 : 1);
    }
}
