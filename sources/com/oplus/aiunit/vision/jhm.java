package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.OpenEndRange;

/* compiled from: Timestamp.kt */
/* loaded from: classes8.dex */
public final class jhm extends ihm implements ClosedRange<ehm>, OpenEndRange<ehm> {
    public final ghm d = new ghm(this.b.u2() + 1);

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jhm(ehm ehm, ehm ehm2) {
        super(ehm, ehm2, new ghm(33333));
        Intrinsics.checkNotNullParameter(ehm, "start");
        Intrinsics.checkNotNullParameter(ehm2, "endInclusive");
        jhm jhm = hhm.f5082a;
    }

    /* renamed from: b */
    public final boolean contains(ehm ehm) {
        Intrinsics.checkNotNullParameter(ehm, "value");
        if (ehm.q1(this.f5505a) < 0 || ehm.q1(this.b) > 0) {
            return false;
        }
        return true;
    }

    @Override // java.lang.Object
    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(jhm.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.cobox.misc.TimestampRange");
        jhm jhm = (jhm) obj;
        if (!Intrinsics.areEqual(this.f5505a, jhm.f5505a)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.b, jhm.b)) {
            return false;
        }
        return true;
    }

    /* Return type fixed from 'java.lang.Comparable' to match base method */
    @Override // kotlin.ranges.OpenEndRange
    public final ehm getEndExclusive() {
        return this.d;
    }

    /* Return type fixed from 'java.lang.Comparable' to match base method */
    @Override // kotlin.ranges.ClosedRange
    public final ehm getEndInclusive() {
        return this.b;
    }

    /* Return type fixed from 'java.lang.Comparable' to match base method */
    @Override // kotlin.ranges.ClosedRange
    public final ehm getStart() {
        return this.f5505a;
    }

    @Override // java.lang.Object
    public final int hashCode() {
        return this.b.hashCode() + (this.f5505a.hashCode() * 31);
    }

    @Override // kotlin.ranges.ClosedRange
    public final boolean isEmpty() {
        if (this.b.q1(this.f5505a) < 0) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Object
    public final String toString() {
        return "TimestampRange(first=" + this.f5505a + ", last=" + this.b + ")";
    }
}
