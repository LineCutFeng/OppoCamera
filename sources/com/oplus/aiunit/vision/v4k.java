package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlProgram.kt */
/* loaded from: classes9.dex */
public final class v4k {

    /* renamed from: a  reason: collision with root package name */
    public final int f11099a;
    public final String b;

    public v4k(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.f11099a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        v4k v4k;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof v4k) && this.f11099a == (v4k = (v4k) obj).f11099a && Intrinsics.areEqual(this.b, v4k.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f11099a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShaderParamKey(type=");
        sb.append(this.f11099a);
        sb.append(", name=");
        return q15.a(sb, this.b, ')');
    }
}
