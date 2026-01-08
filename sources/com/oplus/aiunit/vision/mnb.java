package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LineTextData.kt */
/* loaded from: classes5.dex */
public final class mnb {

    /* renamed from: a  reason: collision with root package name */
    public final int f7245a;
    public final int b;
    public final int c;
    public final nxl d;
    public final ArrayList<nxl> e;
    public final String f;
    public final int g;
    public final int h;

    public mnb(int i, int i2, int i3, nxl nxl, ArrayList<nxl> arrayList, String str, int i4, int i5) {
        Intrinsics.checkNotNullParameter(nxl, "boundPointData");
        Intrinsics.checkNotNullParameter(arrayList, "textPointDataList");
        Intrinsics.checkNotNullParameter(str, "text");
        this.f7245a = i;
        this.b = i2;
        this.c = i3;
        this.d = nxl;
        this.e = arrayList;
        this.f = str;
        this.g = i4;
        this.h = i5;
    }

    public final boolean equals(Object obj) {
        mnb mnb;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof mnb) && this.f7245a == (mnb = (mnb) obj).f7245a && this.b == mnb.b && this.c == mnb.c && Intrinsics.areEqual(this.d, mnb.d) && Intrinsics.areEqual(this.e, mnb.e) && Intrinsics.areEqual(this.f, mnb.f) && this.g == mnb.g && this.h == mnb.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f7245a) * 31, 31), 31);
        int hashCode = this.e.hashCode();
        return Integer.hashCode(this.h) + l65.a(this.g, nl.b(this.f, (hashCode + ((this.d.hashCode() + a2) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("============ line text data ===========lineIndex=");
        sb.append(this.f7245a);
        sb.append("\nstartTextIndex=");
        sb.append(this.b);
        sb.append("\nendTextIndex=");
        sb.append(this.c);
        sb.append("\ntext='");
        sb.append(this.f);
        sb.append("'\nparagraphId=");
        sb.append(this.g);
        sb.append("\nrowId=");
        return cic.a(sb, this.h, "\n\n");
    }
}
