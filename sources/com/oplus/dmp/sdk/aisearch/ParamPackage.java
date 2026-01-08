package com.oplus.dmp.sdk.aisearch;

import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.u8b;

/* loaded from: classes5.dex */
public final class ParamPackage {
    private final long current;
    private final long percent;
    private final long total;

    public ParamPackage(long j, long j2, long j3) {
        this.current = j;
        this.percent = j2;
        this.total = j3;
    }

    public static /* synthetic */ ParamPackage copy$default(ParamPackage paramPackage, long j, long j2, long j3, int i, Object obj) {
        if ((i & 1) != 0) {
            j = paramPackage.current;
        }
        if ((i & 2) != 0) {
            j2 = paramPackage.percent;
        }
        if ((i & 4) != 0) {
            j3 = paramPackage.total;
        }
        return paramPackage.copy(j, j2, j3);
    }

    public final long component1() {
        return this.current;
    }

    public final long component2() {
        return this.percent;
    }

    public final long component3() {
        return this.total;
    }

    public final ParamPackage copy(long j, long j2, long j3) {
        return new ParamPackage(j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ParamPackage)) {
            return false;
        }
        ParamPackage paramPackage = (ParamPackage) obj;
        if (this.current == paramPackage.current && this.percent == paramPackage.percent && this.total == paramPackage.total) {
            return true;
        }
        return false;
    }

    public final long getCurrent() {
        return this.current;
    }

    public final long getPercent() {
        return this.percent;
    }

    public final long getTotal() {
        return this.total;
    }

    public int hashCode() {
        return Long.hashCode(this.total) + u8b.a(this.percent, Long.hashCode(this.current) * 31, 31);
    }

    public String toString() {
        long j = this.current;
        long j2 = this.percent;
        long j3 = this.total;
        StringBuilder a2 = gq.a("ParamPackage(current=", j, ", percent=");
        a2.append(j2);
        a2.append(", total=");
        a2.append(j3);
        a2.append(")");
        return a2.toString();
    }
}
