package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.wmb;
import com.oplus.gallery.foundation.liftandshift.data.LnSDetectStatus;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LnSDetectResult.kt */
/* loaded from: classes9.dex */
public final class opb {

    /* renamed from: a  reason: collision with root package name */
    public final LnSDetectStatus f8153a;
    public final ppb b;

    public opb(LnSDetectStatus lnSDetectStatus, wmb.m mVar) {
        Intrinsics.checkNotNullParameter(lnSDetectStatus, "lnSDetectStatus");
        this.f8153a = lnSDetectStatus;
        this.b = mVar;
    }

    public final boolean equals(Object obj) {
        opb opb;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof opb) && this.f8153a == (opb = (opb) obj).f8153a && Intrinsics.areEqual(this.b, opb.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f8153a.hashCode() * 31;
        ppb ppb = this.b;
        if (ppb == null) {
            i = 0;
        } else {
            i = ppb.hashCode();
        }
        return hashCode + i;
    }

    public final String toString() {
        return "LnSDetectResult(lnSDetectStatus=" + this.f8153a + ", lnSDetectResultData=" + this.b + ')';
    }
}
