package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: COEOptions.kt */
/* loaded from: classes4.dex */
public final class wi2 {

    /* renamed from: a  reason: collision with root package name */
    public final int f11703a;
    public final String b;
    public final int c;

    public wi2() {
        this(0);
    }

    public final boolean equals(Object obj) {
        wi2 wi2;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof wi2) && this.f11703a == (wi2 = (wi2) obj).f11703a && Intrinsics.areEqual(this.b, wi2.b) && this.c == wi2.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.f11703a) * 31;
        String str = this.b;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        return Integer.hashCode(this.c) + ((hashCode + i) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("COEOptions(caps=");
        sb.append(this.f11703a);
        sb.append(", renderThreadName=");
        sb.append(this.b);
        sb.append(", vrsLevel=");
        return cic.a(sb, this.c, ")");
    }

    public wi2(int i) {
        this.f11703a = 0;
        this.b = null;
        this.c = 0;
    }
}
