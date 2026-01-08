package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GpsLocation.kt */
/* loaded from: classes8.dex */
public final class igh {

    /* renamed from: a  reason: collision with root package name */
    public final long f5487a;
    public final long b;
    public final List<Integer> c;

    public igh(long j, long j2, List<Integer> list) {
        Intrinsics.checkNotNullParameter(list, "poiIdList");
        this.f5487a = j;
        this.b = j2;
        this.c = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof igh)) {
            return false;
        }
        igh igh = (igh) obj;
        if (this.f5487a == igh.f5487a && this.b == igh.b && Intrinsics.areEqual(this.c, igh.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + u8b.a(this.b, Long.hashCode(this.f5487a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PoiGridInfo(gpsKey=");
        sb.append(this.f5487a);
        sb.append(", galleryId=");
        sb.append(this.b);
        sb.append(", poiIdList=");
        return irl.a(sb, this.c, ')');
    }
}
