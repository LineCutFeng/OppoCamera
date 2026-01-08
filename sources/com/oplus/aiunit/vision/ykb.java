package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: MaskEliminateRequester.kt */
/* loaded from: classes10.dex */
public final class ykb {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f12586a;
    public final Bitmap b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final Bitmap f;
    public final List<vkb> g;
    public final int h;

    public ykb(Bitmap bitmap, Bitmap bitmap2, boolean z, boolean z2, boolean z3, Bitmap bitmap3, List<vkb> list, int i) {
        Intrinsics.checkNotNullParameter(bitmap, "completeMask");
        Intrinsics.checkNotNullParameter(list, "layerInfoList");
        this.f12586a = bitmap;
        this.b = bitmap2;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = bitmap3;
        this.g = list;
        this.h = i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ykb)) {
            return false;
        }
        ykb ykb = (ykb) obj;
        if (Intrinsics.areEqual(this.f12586a, ykb.f12586a) && Intrinsics.areEqual(this.b, ykb.b) && this.c == ykb.c && this.d == ykb.d && this.e == ykb.e && Intrinsics.areEqual(this.f, ykb.f) && Intrinsics.areEqual(this.g, ykb.g) && this.h == ykb.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int hashCode = this.f12586a.hashCode() * 31;
        int i2 = 0;
        Bitmap bitmap = this.b;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int a2 = rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, (hashCode + i) * 31, 31), 31), 31);
        Bitmap bitmap2 = this.f;
        if (bitmap2 != null) {
            i2 = bitmap2.hashCode();
        }
        return Integer.hashCode(this.h) + ra3.a(this.g, (a2 + i2) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LayerRecognizeResult(completeMask=");
        sb.append(this.f12586a);
        sb.append(", personMask=");
        sb.append(this.b);
        sb.append(", isOnlyPreComplete=");
        sb.append(this.c);
        sb.append(", isCompleteResultExpand=");
        sb.append(this.d);
        sb.append(", isRefuseEliminate=");
        sb.append(this.e);
        sb.append(", textMask=");
        sb.append(this.f);
        sb.append(", layerInfoList=");
        sb.append(this.g);
        sb.append(", completeMaskArea=");
        return kj1.a(sb, this.h, ')');
    }

    public /* synthetic */ ykb(Bitmap bitmap, Bitmap bitmap2, boolean z, boolean z2, Bitmap bitmap3, List list, int i) {
        this(bitmap, bitmap2, z, z2, false, (i & 32) != 0 ? null : bitmap3, (i & 64) != 0 ? CollectionsKt.listOf(new vkb(0, null, false, 127)) : list, 0);
    }
}
