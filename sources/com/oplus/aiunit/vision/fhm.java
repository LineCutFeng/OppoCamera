package com.oplus.aiunit.vision;

import com.heytap.httpdns.dnsList.AddressInfo;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Timestamp.kt */
/* loaded from: classes9.dex */
public final class fhm implements Comparable<fhm> {
    public static final fhm b = new fhm(-1);
    public static final fhm c = new fhm(Long.MAX_VALUE);
    public static final fhm d = new fhm(0);

    /* renamed from: a  reason: collision with root package name */
    public final long f4147a;

    public fhm(long j) {
        this.f4147a = j;
    }

    /* renamed from: a */
    public final int compareTo(fhm fhm) {
        Intrinsics.checkNotNullParameter(fhm, "other");
        return Intrinsics.compare(this.f4147a, fhm.f4147a);
    }

    public fhm(fhm fhm) {
        Intrinsics.checkNotNullParameter(fhm, AddressInfo.COLUMN_TIMESTAMP);
        this.f4147a = fhm.f4147a;
    }
}
