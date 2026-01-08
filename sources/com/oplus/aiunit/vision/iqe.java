package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PagingEnvironment.kt */
/* loaded from: classes9.dex */
public final class iqe<KEY, DATA> {

    /* renamed from: a  reason: collision with root package name */
    public final hqe f5603a;
    public final yha<KEY, DATA> b;
    public final xha<Unit> c;
    public final xha<Unit> d;
    public final wha<DATA> e;
    public final List<bbe<KEY, DATA>> f;
    public final gqe<DATA> g;

    public iqe(hqe hqe, yha yha, xha xha, xha xha2, wha wha, ArrayList arrayList, gqe gqe) {
        Intrinsics.checkNotNullParameter(hqe, "pagingConfig");
        Intrinsics.checkNotNullParameter(yha, "pagingSource");
        Intrinsics.checkNotNullParameter(xha, "workExecutor");
        Intrinsics.checkNotNullParameter(xha2, "notificationExecutor");
        Intrinsics.checkNotNullParameter(wha, "pagingDiffer");
        Intrinsics.checkNotNullParameter(arrayList, "resultListeners");
        Intrinsics.checkNotNullParameter(gqe, "cacheManager");
        this.f5603a = hqe;
        this.b = yha;
        this.c = xha;
        this.d = xha2;
        this.e = wha;
        this.f = arrayList;
        this.g = gqe;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iqe)) {
            return false;
        }
        iqe iqe = (iqe) obj;
        if (Intrinsics.areEqual(this.f5603a, iqe.f5603a) && Intrinsics.areEqual(this.b, iqe.b) && Intrinsics.areEqual(this.c, iqe.c) && Intrinsics.areEqual(this.d, iqe.d) && Intrinsics.areEqual(this.e, iqe.e) && Intrinsics.areEqual(this.f, iqe.f) && Intrinsics.areEqual(this.g, iqe.g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        int hashCode2 = this.c.hashCode();
        int hashCode3 = this.d.hashCode();
        int hashCode4 = this.e.hashCode();
        return this.g.hashCode() + ra3.a(this.f, (hashCode4 + ((hashCode3 + ((hashCode2 + ((hashCode + (this.f5603a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31, 31);
    }

    public final String toString() {
        return "PagingEnvironment(pagingConfig=" + this.f5603a + ", pagingSource=" + this.b + ", workExecutor=" + this.c + ", notificationExecutor=" + this.d + ", pagingDiffer=" + this.e + ", resultListeners=" + this.f + ", cacheManager=" + this.g + ')';
    }
}
