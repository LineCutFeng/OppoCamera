package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ehm;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;

/* compiled from: Timestamp.kt */
/* loaded from: classes8.dex */
public final class ghm implements ehm {

    /* renamed from: a  reason: collision with root package name */
    public long f4591a;

    public ghm(long j) {
        this.f4591a = j;
    }

    @Override // com.oplus.aiunit.vision.ehm
    public final int F2() {
        return Intrinsics.compare(this.f4591a, 0);
    }

    @Override // com.oplus.aiunit.vision.ehm
    public final ehm Q(long j) {
        return new ghm(this.f4591a + j);
    }

    public final ghm a(long j) {
        this.f4591a = j / ((long) 1000);
        return this;
    }

    @Override // com.oplus.aiunit.vision.ehm
    public final long c() {
        return this.f4591a / ((long) 1000);
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        if (!(obj instanceof ehm) || obj == ehm.c.f3696a || obj == ehm.a.f3694a || obj == ehm.b.f3695a || this.f4591a != ((ehm) obj).u2()) {
            return false;
        }
        return true;
    }

    @Override // com.oplus.aiunit.vision.ehm
    public final ehm m(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, "other");
        return new ghm(this.f4591a - ehm.u2());
    }

    @Override // com.oplus.aiunit.vision.ehm
    public final ehm m2(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, "other");
        return new ghm(ehm.u2() + this.f4591a);
    }

    @Override // com.oplus.aiunit.vision.ehm
    /* renamed from: q1 */
    public final int compareTo(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, "other");
        return Intrinsics.compare(this.f4591a, ehm.u2());
    }

    @Override // com.oplus.aiunit.vision.ehm
    public final long r3() {
        return this.f4591a * ((long) 1000);
    }

    @Override // java.lang.Object
    public final String toString() {
        long j = this.f4591a;
        long j2 = (long) 1000;
        long j3 = j / j2;
        long j4 = j3 / j2;
        long j5 = (long) 60;
        long j6 = j4 / j5;
        long j7 = j6 / j5;
        long j8 = j % j2;
        long j9 = j3 % j2;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        return gg8.b(new Object[]{Long.valueOf(j7), Long.valueOf(j6 % j5), Long.valueOf(j4 % j5), Long.valueOf(j9), Long.valueOf(j8), Long.valueOf(this.f4591a)}, 6, "%d:%02d:%02d.%03d.%03d/%d", "format(...)");
    }

    @Override // com.oplus.aiunit.vision.ehm
    public final long u2() {
        return this.f4591a;
    }
}
