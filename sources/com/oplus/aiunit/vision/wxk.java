package com.oplus.aiunit.vision;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.ranges.ClosedRange;

/* compiled from: StateMachine.kt */
/* loaded from: classes10.dex */
public final class wxk implements ClosedRange<sxk>, Iterable<sxk>, KMappedMarker {

    /* renamed from: a  reason: collision with root package name */
    public final sxk f11900a;
    public final sxk b;
    public final int c;

    public wxk(sxk sxk, sxk sxk2, int i) {
        Intrinsics.checkNotNullParameter(sxk, "start");
        Intrinsics.checkNotNullParameter(sxk2, "endInclusive");
        this.f11900a = sxk;
        this.b = sxk2;
        this.c = i;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Comparable] */
    @Override // kotlin.ranges.ClosedRange
    public final boolean contains(sxk sxk) {
        return ClosedRange.DefaultImpls.contains(this, sxk);
    }

    /* Return type fixed from 'java.lang.Comparable' to match base method */
    @Override // kotlin.ranges.ClosedRange
    public final sxk getEndInclusive() {
        return this.b;
    }

    /* Return type fixed from 'java.lang.Comparable' to match base method */
    @Override // kotlin.ranges.ClosedRange
    public final sxk getStart() {
        return this.f11900a;
    }

    @Override // kotlin.ranges.ClosedRange
    public final boolean isEmpty() {
        return ClosedRange.DefaultImpls.isEmpty(this);
    }

    @Override // java.lang.Iterable
    public final Iterator<sxk> iterator() {
        return new uxk(this.f11900a, this.b, this.c);
    }
}
