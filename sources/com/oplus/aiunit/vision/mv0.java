package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: Stat.kt */
/* loaded from: classes4.dex */
public final class mv0 {

    /* renamed from: a  reason: collision with root package name */
    public final String f7341a;
    public final long b;
    public final long c;
    public final long d;

    public mv0(long j, long j2, long j3, String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        this.f7341a = str;
        this.b = j;
        this.c = j2;
        this.d = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mv0)) {
            return false;
        }
        mv0 mv0 = (mv0) obj;
        if (Intrinsics.areEqual(this.f7341a, mv0.f7341a) && this.b == mv0.b && this.c == mv0.c && this.d == mv0.d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + u8b.a(this.c, u8b.a(this.b, this.f7341a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimStat(name=");
        sb.append(this.f7341a);
        sb.append(", startTime=");
        sb.append(this.b);
        sb.append(", endTime=");
        sb.append(this.c);
        sb.append(", duration=");
        return tmc.a(sb, this.d, ")");
    }
}
