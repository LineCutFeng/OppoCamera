package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperatingStatus.kt */
/* loaded from: classes10.dex */
public final class xde {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f12068a;
    public final boolean b;
    public final oa3 c;

    public xde() {
        this(0);
    }

    public final boolean equals(Object obj) {
        xde xde;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof xde) && this.f12068a == (xde = (xde) obj).f12068a && this.b == xde.b && Intrinsics.areEqual(this.c, xde.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = rd5.a(this.b, Boolean.hashCode(this.f12068a) * 31, 31);
        oa3 oa3 = this.c;
        if (oa3 == null) {
            i = 0;
        } else {
            i = oa3.hashCode();
        }
        return a2 + i;
    }

    public final String toString() {
        return "OperatingMemo(hasRecovery=" + this.f12068a + ", hasRecoverEffects=" + this.b + ", recoverDataSource=" + this.c + ')';
    }

    public /* synthetic */ xde(int i) {
        this(false, false, null);
    }

    public xde(boolean z, boolean z2, oa3 oa3) {
        this.f12068a = z;
        this.b = z2;
        this.c = oa3;
    }
}
