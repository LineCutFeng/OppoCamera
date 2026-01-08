package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: HealthManualBean.kt */
/* loaded from: classes8.dex */
public final class gw9 {

    /* renamed from: a  reason: collision with root package name */
    public final String f4817a;
    public final int b;

    public gw9(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "data");
        this.f4817a = str;
        this.b = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gw9)) {
            return false;
        }
        gw9 gw9 = (gw9) obj;
        if (Intrinsics.areEqual(this.f4817a, gw9.f4817a) && this.b == gw9.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f4817a.hashCode() * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("HealthManualBean(data=");
        sb.append(this.f4817a);
        sb.append(", mediaType=");
        return kj1.a(sb, this.b, ')');
    }
}
