package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DriverAlgoData.kt */
/* loaded from: classes9.dex */
public final class ow5 {

    /* renamed from: a  reason: collision with root package name */
    public final io0 f8254a;
    public final fh1 b;

    public ow5(io0 io0, fh1 fh1) {
        Intrinsics.checkNotNullParameter(io0, "algoSource");
        Intrinsics.checkNotNullParameter(fh1, "effectUsage");
        this.f8254a = io0;
        this.b = fh1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ow5)) {
            return false;
        }
        ow5 ow5 = (ow5) obj;
        if (Intrinsics.areEqual(this.f8254a, ow5.f8254a) && Intrinsics.areEqual(this.b, ow5.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.f8254a.hashCode() * 31);
    }

    public final String toString() {
        return "DriverAlgoData(algoSource=" + this.f8254a + ", effectUsage=" + this.b + ')';
    }
}
