package com.oplus.aiunit.vision;

import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IPv6Config.kt */
/* loaded from: classes6.dex */
public final class ija {

    /* renamed from: a  reason: collision with root package name */
    public boolean f5519a = true;
    public final long b = 0;
    public final String c = "";
    public final String d = "";
    public String e = "IPv6";

    @JvmOverloads
    public ija() {
        cx7.a("", "channelId", "", "buildNumber", "IPv6", "ipv6ConfigCode");
    }

    public final boolean a() {
        return this.f5519a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ija)) {
            return false;
        }
        ija ija = (ija) obj;
        if (this.f5519a != ija.f5519a || this.b != ija.b || !Intrinsics.areEqual(this.c, ija.c) || !Intrinsics.areEqual(this.d, ija.d) || !Intrinsics.areEqual(this.e, ija.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        boolean z = this.f5519a;
        if (z) {
            z = true;
        }
        int i3 = z ? 1 : 0;
        int i4 = z ? 1 : 0;
        int i5 = z ? 1 : 0;
        int a2 = u8b.a(this.b, i3 * 31, 31);
        int i6 = 0;
        String str = this.c;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i7 = (a2 + i) * 31;
        String str2 = this.d;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i8 = (i7 + i2) * 31;
        String str3 = this.e;
        if (str3 != null) {
            i6 = str3.hashCode();
        }
        return i8 + i6;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("IPv6Config(useIpv6Switcher=");
        sb.append(this.f5519a);
        sb.append(", ipv6ConfigId=");
        sb.append(this.b);
        sb.append(", channelId=");
        sb.append(this.c);
        sb.append(", buildNumber=");
        sb.append(this.d);
        sb.append(", ipv6ConfigCode=");
        return vdo.a(sb, this.e, ")");
    }
}
