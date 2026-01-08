package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: AllnetDnsConfig.kt */
/* loaded from: classes6.dex */
public final class sp0 {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f10027a;
    public final String b;
    public final String c;
    public final String d;

    public sp0(boolean z, String str, String str2, String str3, xp0 xp0) {
        cx7.a(str, "region", str2, "appId", str3, "appSecret");
        this.f10027a = z;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public final boolean equals(Object obj) {
        sp0 sp0;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sp0) || this.f10027a != (sp0 = (sp0) obj).f10027a || !Intrinsics.areEqual(this.b, sp0.b) || !Intrinsics.areEqual(this.c, sp0.c) || !Intrinsics.areEqual(this.d, sp0.d)) {
            return false;
        }
        sp0.getClass();
        if (Intrinsics.areEqual((Object) null, (Object) null)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        boolean z = this.f10027a;
        if (z) {
            z = true;
        }
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        int i6 = z ? 1 : 0;
        int i7 = i4 * 31;
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i8 = (i7 + i) * 31;
        String str2 = this.c;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i9 = (i8 + i2) * 31;
        String str3 = this.d;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        return ((i9 + i3) * 31) + 0;
    }

    public final String toString() {
        return "AllnetDnsConfig(enable=" + this.f10027a + ", region=" + this.b + ", appId=" + this.c + ", appSecret=" + this.d + ", extDnsCallback=" + ((Object) null) + ")";
    }

    public /* synthetic */ sp0(boolean z, String str, String str2, String str3, int i) {
        this(z, str, (i & 4) != 0 ? "" : str2, (i & 8) != 0 ? "" : str3, (xp0) null);
    }
}
