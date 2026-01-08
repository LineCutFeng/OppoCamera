package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: SecurityShareRequest.kt */
/* loaded from: classes8.dex */
public final class ipj {

    /* renamed from: a  reason: collision with root package name */
    public final qlc f5593a;
    public final boolean b;
    public final boolean c;

    public ipj(qlc qlc, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(qlc, "mediaItem");
        this.f5593a = qlc;
        this.b = z;
        this.c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ipj)) {
            return false;
        }
        ipj ipj = (ipj) obj;
        if (Intrinsics.areEqual(this.f5593a, ipj.f5593a) && this.b == ipj.b && this.c == ipj.c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + rd5.a(this.b, this.f5593a.hashCode() * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SecurityShareRequest(mediaItem=");
        sb.append(this.f5593a);
        sb.append(", isEraseLocation=");
        sb.append(this.b);
        sb.append(", isEraseShotInfo=");
        return lg2.c(sb, this.c, ')');
    }
}
