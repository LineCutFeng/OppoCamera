package com.oplus.aiunit.vision;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CallStat.kt */
/* loaded from: classes6.dex */
public final class uw2 {

    /* renamed from: a  reason: collision with root package name */
    public boolean f11001a;
    public boolean b;
    public final qm4 c;
    public final j1a d;
    public final mci e;

    public uw2(qm4 qm4, j1a j1a, mci mci) {
        Intrinsics.checkNotNullParameter(qm4, "commonStat");
        Intrinsics.checkNotNullParameter(j1a, "httpStat");
        Intrinsics.checkNotNullParameter(mci, "quicStat");
        this.c = qm4;
        this.d = j1a;
        this.e = mci;
    }

    public final void a(LinkedHashMap linkedHashMap) {
        qm4 qm4 = this.c;
        linkedHashMap.put("target_ip", qm4.g);
        linkedHashMap.put("package_name", qm4.f9059a);
        linkedHashMap.put("net_type", qm4.b);
        linkedHashMap.put("time_stamp", String.valueOf(qm4.c));
        linkedHashMap.put("client_version", qm4.d);
        linkedHashMap.put("isConnected", String.valueOf(qm4.h));
    }

    public final void b(LinkedHashMap linkedHashMap) {
        j1a j1a = this.d;
        linkedHashMap.put("domain", j1a.f5716a);
        linkedHashMap.put("path_segment", j1a.b);
        linkedHashMap.put("is_success", String.valueOf(j1a.c));
        String sb = j1a.f.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "httpStat.errorMessage.toString()");
        linkedHashMap.put("error_message", sb);
        linkedHashMap.put("protocol", this.c.i);
    }

    public final void c(LinkedHashMap linkedHashMap) {
        mci mci = this.e;
        linkedHashMap.put("domain", mci.f7123a);
        linkedHashMap.put("path_segment", mci.b);
        linkedHashMap.put("is_success", String.valueOf(mci.c));
        String sb = mci.j.toString();
        Intrinsics.checkNotNullExpressionValue(sb, "quicStat.quicErrorMessage.toString()");
        linkedHashMap.put("error_message", sb);
        linkedHashMap.put("rtt_cost", String.valueOf(mci.k));
    }

    public final qm4 d() {
        return this.c;
    }

    public final j1a e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw2)) {
            return false;
        }
        uw2 uw2 = (uw2) obj;
        if (!Intrinsics.areEqual(this.c, uw2.c) || !Intrinsics.areEqual(this.d, uw2.d) || !Intrinsics.areEqual(this.e, uw2.e)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        qm4 qm4 = this.c;
        if (qm4 != null) {
            i = qm4.hashCode();
        } else {
            i = 0;
        }
        int i4 = i * 31;
        j1a j1a = this.d;
        if (j1a != null) {
            i2 = j1a.hashCode();
        } else {
            i2 = 0;
        }
        int i5 = (i4 + i2) * 31;
        mci mci = this.e;
        if (mci != null) {
            i3 = mci.hashCode();
        }
        return i5 + i3;
    }

    public final String toString() {
        return "CallStat(commonStat=" + this.c + ", httpStat=" + this.d + ", quicStat=" + this.e + ")";
    }
}
