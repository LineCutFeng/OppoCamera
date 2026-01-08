package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: GlProgram.kt */
/* loaded from: classes12.dex */
public final class u4k {

    /* renamed from: a  reason: collision with root package name */
    public final int f10643a;
    public final String b;

    public u4k(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.f10643a = i;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        u4k u4k;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof u4k) && this.f10643a == (u4k = (u4k) obj).f10643a && Intrinsics.areEqual(this.b, u4k.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f10643a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShaderParamKey(type=");
        sb.append(this.f10643a);
        sb.append(", name=");
        return q15.a(sb, this.b, ')');
    }
}
