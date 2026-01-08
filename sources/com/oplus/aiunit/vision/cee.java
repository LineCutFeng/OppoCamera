package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatingRecordWithInvoker.kt */
/* loaded from: classes10.dex */
public final class cee {

    /* renamed from: a  reason: collision with root package name */
    public final yde f2759a;
    public final String b;

    public cee(yde yde, String str) {
        Intrinsics.checkNotNullParameter(yde, "operatingRecord");
        Intrinsics.checkNotNullParameter(str, "invokerType");
        this.f2759a = yde;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cee)) {
            return false;
        }
        cee cee = (cee) obj;
        if (Intrinsics.areEqual(this.f2759a, cee.f2759a) && Intrinsics.areEqual(this.b, cee.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f2759a.hashCode() * 31);
    }

    public final String toString() {
        return "operatingRecord = " + this.f2759a + ", invokerType = " + this.b;
    }
}
