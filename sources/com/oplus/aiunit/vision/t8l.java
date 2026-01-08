package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: StdId.kt */
/* loaded from: classes11.dex */
public final class t8l {

    /* renamed from: a  reason: collision with root package name */
    public final String f10252a;
    public final String b;

    public t8l(String str, String str2) {
        this.f10252a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t8l)) {
            return false;
        }
        t8l t8l = (t8l) obj;
        if (!Intrinsics.areEqual(this.f10252a, t8l.f10252a) || !Intrinsics.areEqual(this.b, t8l.b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2 = 0;
        String str = this.f10252a;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StdId(duid=");
        sb.append(this.f10252a);
        sb.append(", ouid=");
        return vdo.a(sb, this.b, ")");
    }
}
