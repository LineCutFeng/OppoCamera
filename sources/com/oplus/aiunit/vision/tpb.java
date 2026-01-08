package com.oplus.aiunit.vision;

import android.util.Size;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LnSDrawableData.kt */
/* loaded from: classes8.dex */
public final class tpb {

    /* renamed from: a  reason: collision with root package name */
    public final int f10454a;
    public final Size b;
    public final List<zob> c;

    public tpb(int i, Size size, ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(size, "baseResSize");
        Intrinsics.checkNotNullParameter(arrayList, "children");
        this.f10454a = i;
        this.b = size;
        this.c = arrayList;
    }

    public final boolean equals(Object obj) {
        tpb tpb;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof tpb) && this.f10454a == (tpb = (tpb) obj).f10454a && Intrinsics.areEqual(this.b, tpb.b) && Intrinsics.areEqual(this.c, tpb.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (Integer.hashCode(this.f10454a) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LnSDrawableData(version=");
        sb.append(this.f10454a);
        sb.append(", baseResSize=");
        sb.append(this.b);
        sb.append(", children=");
        return irl.a(sb, this.c, ')');
    }
}
