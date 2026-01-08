package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yu2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OLiveContentGetOptions.kt */
/* loaded from: classes9.dex */
public final class uod extends rxi {
    public final boolean r;
    public yu2 s;

    public uod() {
        this(false, 3);
    }

    @Override // com.oplus.aiunit.vision.rxi
    public final yu2 a() {
        return this.s;
    }

    public final boolean equals(Object obj) {
        uod uod;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof uod) && this.r == (uod = (uod) obj).r && Intrinsics.areEqual(this.s, uod.s)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.s.hashCode() + (Boolean.hashCode(this.r) * 31);
    }

    @Override // com.oplus.aiunit.vision.rxi
    public final String toString() {
        return "OLiveContentGetOptions(isReadCacheOnly=" + this.r + ", inCacheOperation=" + this.s + ')';
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public uod(boolean z, int i) {
        super(0, 0, 0, null, null, null, 63);
        z = (i & 1) != 0 ? false : z;
        yu2.g gVar = (i & 2) != 0 ? yu2.g.b : null;
        Intrinsics.checkNotNullParameter(gVar, "inCacheOperation");
        this.r = z;
        this.s = gVar;
    }
}
