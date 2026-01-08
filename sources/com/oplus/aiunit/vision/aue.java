package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PasserbyStack.kt */
/* loaded from: classes10.dex */
public final class aue {

    /* renamed from: a  reason: collision with root package name */
    public final String f2093a;
    public final zqj b;
    public final int c;
    public final int d;
    public final List<vkb> e;
    public final int f;

    public aue(String str, zqj zqj, int i, int i2, List<vkb> list, int i3) {
        Intrinsics.checkNotNullParameter(zqj, TtmlNode.TAG_METADATA);
        Intrinsics.checkNotNullParameter(list, "layerInfoList");
        this.f2093a = str;
        this.b = zqj;
        this.c = i;
        this.d = i2;
        this.e = list;
        this.f = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof aue)) {
            return false;
        }
        aue aue = (aue) obj;
        if (Intrinsics.areEqual(this.f2093a, aue.f2093a) && Intrinsics.areEqual(this.b, aue.b) && this.c == aue.c && this.d == aue.d && Intrinsics.areEqual(this.e, aue.e) && this.f == aue.f) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        String str = this.f2093a;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int hashCode = this.b.hashCode();
        return Integer.hashCode(this.f) + ra3.a(this.e, l65.a(this.d, l65.a(this.c, (hashCode + (i * 31)) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PasserbySaveEntry(maskBitmapPath=");
        sb.append(this.f2093a);
        sb.append(", metadata=");
        sb.append(this.b);
        sb.append(", maskWidth=");
        sb.append(this.c);
        sb.append(", maskHeight=");
        sb.append(this.d);
        sb.append(", layerInfoList=");
        sb.append(this.e);
        sb.append(", groupId=");
        return kj1.a(sb, this.f, ')');
    }
}
