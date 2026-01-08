package com.oplus.aiunit.vision;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AppTraceConfig.kt */
/* loaded from: classes6.dex */
public final class c51 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f2649a = true;
    public final long b = 0;
    public String c = "AppTrace";

    @JvmOverloads
    public c51() {
        Intrinsics.checkNotNullParameter("AppTrace", "traceConfigCode");
    }

    public final boolean a() {
        return this.f2649a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c51)) {
            return false;
        }
        c51 c51 = (c51) obj;
        if (this.f2649a == c51.f2649a && this.b == c51.b && Intrinsics.areEqual(this.c, c51.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        boolean z = this.f2649a;
        if (z) {
            z = true;
        }
        int i2 = z ? 1 : 0;
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        long j = this.b;
        int i5 = ((i2 * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.c;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        return i5 + i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AppTraceConfig(enableTrace=");
        sb.append(this.f2649a);
        sb.append(", traceConfigId=");
        sb.append(this.b);
        sb.append(", traceConfigCode=");
        return vdo.a(sb, this.c, ")");
    }
}
