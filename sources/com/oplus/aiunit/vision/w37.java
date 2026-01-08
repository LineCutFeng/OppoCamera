package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.eliminate.engine.EliminateState;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EliminateStatus.kt */
/* loaded from: classes10.dex */
public final class w37 {

    /* renamed from: a  reason: collision with root package name */
    public final EliminateState f11539a;
    public final List<vkb> b;
    public final int c;
    public final int d;
    public final boolean e;

    public w37() {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    public w37(EliminateState eliminateState, ArrayList arrayList, int i, int i2, boolean z, int i3) {
        ArrayList emptyList = (i3 & 2) != 0 ? CollectionsKt.emptyList() : arrayList;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        z = (i3 & 16) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(eliminateState, "eliminateState");
        Intrinsics.checkNotNullParameter(emptyList, "layerInfoList");
        this.f11539a = eliminateState;
        this.b = emptyList;
        this.c = i;
        this.d = i2;
        this.e = z;
    }

    public final boolean equals(Object obj) {
        w37 w37;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof w37) && this.f11539a == (w37 = (w37) obj).f11539a && Intrinsics.areEqual(this.b, w37.b) && this.c == w37.c && this.d == w37.d && this.e == w37.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + l65.a(this.d, l65.a(this.c, ra3.a(this.b, this.f11539a.hashCode() * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EliminateStatus(eliminateState=");
        sb.append(this.f11539a);
        sb.append(", layerInfoList=");
        sb.append(this.b);
        sb.append(", completeProgress=");
        sb.append(this.c);
        sb.append(", preCompleteEffectDuration=");
        sb.append(this.d);
        sb.append(", isEliminateAllPasserby=");
        return lg2.c(sb, this.e, ')');
    }
}
