package com.oplus.aiunit.vision;

import com.oplus.andes.photos.kit.search.common.DataObserver$Operation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OperateMediaDataGroup.kt */
/* loaded from: classes7.dex */
public final class pde {

    /* renamed from: a  reason: collision with root package name */
    public final DataObserver$Operation f8445a;
    public final List<gjc> b;
    public final List<gjc> c;
    public int d;
    public long e;
    public final o35 f;

    public pde(DataObserver$Operation dataObserver$Operation, List list, ArrayList arrayList, int i, long j, o35 o35) {
        Intrinsics.checkNotNullParameter(dataObserver$Operation, "operation");
        Intrinsics.checkNotNullParameter(list, "mediaDataEntries");
        Intrinsics.checkNotNullParameter(arrayList, "mediaDataEntriesOfDB");
        this.f8445a = dataObserver$Operation;
        this.b = list;
        this.c = arrayList;
        this.d = i;
        this.e = j;
        this.f = o35;
    }

    public final boolean equals(Object obj) {
        pde pde;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof pde) && this.f8445a == (pde = (pde) obj).f8445a && Intrinsics.areEqual(this.b, pde.b) && Intrinsics.areEqual(this.c, pde.c) && this.d == pde.d && this.e == pde.e && Intrinsics.areEqual(this.f, pde.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = u8b.a(this.e, l65.a(this.d, ra3.a(this.c, ra3.a(this.b, this.f8445a.hashCode() * 31, 31), 31), 31), 31);
        o35 o35 = this.f;
        if (o35 == null) {
            i = 0;
        } else {
            i = o35.hashCode();
        }
        return a2 + i;
    }

    public final String toString() {
        int i = this.d;
        long j = this.e;
        return "OperateMediaDataGroup(operation=" + this.f8445a + ", mediaDataEntries=" + this.b + ", retryTimes=" + i + ", lastSynTime=" + j + ")";
    }
}
