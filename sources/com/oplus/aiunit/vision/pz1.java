package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Batch.kt */
/* loaded from: classes9.dex */
public final class pz1 {

    /* renamed from: a  reason: collision with root package name */
    public final List<cq1> f8754a;
    public final List<cq1> b;
    public final List<cq1> c;
    public final List<cq1> d;

    public pz1() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz1)) {
            return false;
        }
        pz1 pz1 = (pz1) obj;
        if (Intrinsics.areEqual(this.f8754a, pz1.f8754a) && Intrinsics.areEqual(this.b, pz1.b) && Intrinsics.areEqual(this.c, pz1.c) && Intrinsics.areEqual(this.d, pz1.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.d.hashCode() + ra3.a(this.c, ra3.a(this.b, this.f8754a.hashCode() * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BatchScanData[imageNotScanned:");
        nd5.a(this.f8754a, sb, "|imageScanned:");
        nd5.a(this.b, sb, "|videoNotScanned:");
        nd5.a(this.c, sb, "|videoScanned:");
        sb.append(this.d.size());
        sb.append(']');
        return sb.toString();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.cq1> */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.cq1> */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.cq1> */
    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.cq1> */
    /* JADX WARN: Multi-variable type inference failed */
    public pz1(List<? extends cq1> list, List<? extends cq1> list2, List<? extends cq1> list3, List<? extends cq1> list4) {
        Intrinsics.checkNotNullParameter(list, "imageNotScanned");
        Intrinsics.checkNotNullParameter(list2, "imageScanned");
        Intrinsics.checkNotNullParameter(list3, "videoNotScanned");
        Intrinsics.checkNotNullParameter(list4, "videoScanned");
        this.f8754a = list;
        this.b = list2;
        this.c = list3;
        this.d = list4;
    }

    public /* synthetic */ pz1(int i) {
        this(CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }
}
