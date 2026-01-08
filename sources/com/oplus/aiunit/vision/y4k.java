package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShaderSourceDesc.kt */
/* loaded from: classes8.dex */
public final class y4k {

    /* renamed from: a  reason: collision with root package name */
    public final String f12404a;
    public final String b;

    public y4k(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "vertShader");
        Intrinsics.checkNotNullParameter(str2, "fragShader");
        this.f12404a = str;
        this.b = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y4k)) {
            return false;
        }
        y4k y4k = (y4k) obj;
        if (Intrinsics.areEqual(this.f12404a, y4k.f12404a) && Intrinsics.areEqual(this.b, y4k.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f12404a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ShaderSourceDesc(vertShader=");
        sb.append(this.f12404a);
        sb.append(", fragShader=");
        return vdo.a(sb, this.b, ")");
    }
}
