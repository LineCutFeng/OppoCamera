package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.httpdns.IpInfo;

/* compiled from: DnsNearX.kt */
/* loaded from: classes6.dex */
public final class lp5 {

    /* renamed from: a  reason: collision with root package name */
    public final String f6862a;
    public final long b;
    public final int c;
    public final int d;

    public lp5(int i, int i2, long j, String str) {
        Intrinsics.checkNotNullParameter(str, IpInfo.COLUMN_IP);
        this.f6862a = str;
        this.b = j;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lp5)) {
            return false;
        }
        lp5 lp5 = (lp5) obj;
        if (Intrinsics.areEqual(this.f6862a, lp5.f6862a) && this.b == lp5.b && this.c == lp5.c && this.d == lp5.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f6862a;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        long j = this.b;
        return (((((i * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DnsInfo(ip=");
        sb.append(this.f6862a);
        sb.append(", ttl=");
        sb.append(this.b);
        sb.append(", weight=");
        sb.append(this.c);
        sb.append(", port=");
        return cic.a(sb, this.d, ")");
    }
}
