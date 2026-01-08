package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: CallStat.kt */
/* loaded from: classes6.dex */
public final class mci {

    /* renamed from: a  reason: collision with root package name */
    public String f7123a;
    public final String b;
    public boolean c;
    public long d;
    public long e;
    public long f;
    public long g;
    public long h;
    public long i;
    public final StringBuilder j;
    public long k;

    public mci() {
        this(null, null, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mci)) {
            return false;
        }
        mci mci = (mci) obj;
        if (Intrinsics.areEqual(this.f7123a, mci.f7123a) && Intrinsics.areEqual(this.b, mci.b) && this.c == mci.c && this.d == mci.d && this.e == mci.e && this.f == mci.f && this.g == mci.g && this.h == mci.h && this.i == mci.i && Intrinsics.areEqual(this.j, mci.j) && this.k == mci.k) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        String str = this.f7123a;
        int i3 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i4 = i * 31;
        String str2 = this.b;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        boolean z = this.c;
        if (z) {
            z = true;
        }
        int i6 = z ? 1 : 0;
        int i7 = z ? 1 : 0;
        int i8 = z ? 1 : 0;
        long j = this.d;
        long j2 = this.e;
        long j3 = this.f;
        long j4 = this.g;
        long j5 = this.h;
        long j6 = this.i;
        int i9 = (((((((((((((i5 + i6) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31) + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        StringBuilder sb = this.j;
        if (sb != null) {
            i3 = sb.hashCode();
        }
        long j7 = this.k;
        return ((i9 + i3) * 31) + ((int) (j7 ^ (j7 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("QuicStat(quicDomain=");
        sb.append(this.f7123a);
        sb.append(", quicPath=");
        sb.append(this.b);
        sb.append(", isQuicSuccess=");
        sb.append(this.c);
        sb.append(", quicStartTime=");
        sb.append(this.d);
        sb.append(", quicEndTime=");
        sb.append(this.e);
        sb.append(", quicDnsTime=");
        sb.append(this.f);
        sb.append(", quicConnectTime=");
        sb.append(this.g);
        sb.append(", quicHeaderTime=");
        sb.append(this.h);
        sb.append(", quicBodyTime=");
        sb.append(this.i);
        sb.append(", quicErrorMessage=");
        sb.append((Object) this.j);
        sb.append(", quicRtt=");
        return tmc.a(sb, this.k, ")");
    }

    public mci(String str, String str2, int i) {
        str = (i & 1) != 0 ? "" : str;
        str2 = (i & 2) != 0 ? "" : str2;
        boolean z = (i & 4) != 0;
        StringBuilder sb = (i & 512) != 0 ? new StringBuilder() : null;
        Intrinsics.checkNotNullParameter(str, "quicDomain");
        Intrinsics.checkNotNullParameter(str2, "quicPath");
        Intrinsics.checkNotNullParameter(sb, "quicErrorMessage");
        this.f7123a = str;
        this.b = str2;
        this.c = z;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = 0;
        this.i = 0;
        this.j = sb;
        this.k = 0;
    }
}
