package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResultInfo.kt */
/* loaded from: classes10.dex */
public final class bz4 {

    /* renamed from: a  reason: collision with root package name */
    public final e60 f2594a;
    public final vy4 b;

    public bz4(e60 e60, vy4 vy4) {
        Intrinsics.checkNotNullParameter(e60, "aiIDStatus");
        this.f2594a = e60;
        this.b = vy4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bz4)) {
            return false;
        }
        bz4 bz4 = (bz4) obj;
        if (Intrinsics.areEqual(this.f2594a, bz4.f2594a) && Intrinsics.areEqual(this.b, bz4.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f2594a.hashCode() * 31;
        vy4 vy4 = this.b;
        if (vy4 == null) {
            i = 0;
        } else {
            i = vy4.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "CropResult(aiIDStatus=" + this.f2594a + ", cropRect=" + this.b + ')';
    }
}
