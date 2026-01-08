package com.oplus.aiunit.vision;

import java.util.Iterator;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: StateMachine.kt */
/* loaded from: classes10.dex */
public final class uxk implements Iterator<sxk>, KMappedMarker {

    /* renamed from: a  reason: collision with root package name */
    public final int f11021a;
    public final sxk b;
    public boolean c;
    public sxk d;

    public uxk(sxk sxk, sxk sxk2, int i) {
        Intrinsics.checkNotNullParameter(sxk, "first");
        Intrinsics.checkNotNullParameter(sxk2, "last");
        this.f11021a = i;
        this.b = sxk2;
        boolean z = true;
        if (i <= 0 ? sxk.compareTo(sxk2) < 0 : sxk.compareTo(sxk2) > 0) {
            z = false;
        }
        this.c = z;
        this.d = !z ? sxk2 : sxk;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // java.util.Iterator
    public final sxk next() {
        sxk sxk = this.d;
        if (!Intrinsics.areEqual(sxk, this.b)) {
            this.d = this.d.b(this.f11021a);
        } else if (this.c) {
            this.c = false;
        } else {
            throw new NoSuchElementException();
        }
        return sxk;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
