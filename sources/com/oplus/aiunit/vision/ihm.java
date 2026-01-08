package com.oplus.aiunit.vision;

import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;

/* compiled from: Timestamp.kt */
/* loaded from: classes8.dex */
public class ihm implements Iterable<ehm>, KMappedMarker {

    /* renamed from: a  reason: collision with root package name */
    public final ehm f5505a;
    public final ehm b;
    public final ehm c;

    /* compiled from: Timestamp.kt */
    /* loaded from: classes8.dex */
    public static final class a implements Iterator<ehm>, KMappedMarker {

        /* renamed from: a  reason: collision with root package name */
        public final long f5506a;
        public final /* synthetic */ ihm b;

        public a(ihm ihm) {
            this.b = ihm;
            this.f5506a = ihm.f5505a.u2();
        }

        @Override // java.util.Iterator
        public final boolean hasNext() {
            if (this.f5506a < this.b.b.u2()) {
                return true;
            }
            return false;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        @Override // java.util.Iterator
        public final ehm next() {
            jhm jhm = hhm.f5082a;
            return new ghm(this.b.c.u2() + this.f5506a);
        }

        @Override // java.util.Iterator
        public final void remove() {
            throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public ihm(ehm ehm, ehm ehm2, ghm ghm) {
        Intrinsics.checkNotNullParameter(ehm, "start");
        Intrinsics.checkNotNullParameter(ehm2, "endInclusive");
        Intrinsics.checkNotNullParameter(ghm, "step");
        this.f5505a = ehm;
        this.b = ehm2;
        this.c = ghm;
    }

    @Override // java.lang.Iterable
    public final Iterator<ehm> iterator() {
        return new a(this);
    }
}
