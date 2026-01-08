package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.util.Size;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LnSDetectResult.kt */
/* loaded from: classes9.dex */
public final class prb {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f8628a;
    public final RectF b;
    public final List<Point> c;
    public final Size d;

    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: java.util.List<? extends android.graphics.Point> */
    /* JADX WARN: Multi-variable type inference failed */
    public prb(Bitmap bitmap, RectF rectF, List<? extends Point> list, Size size) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(rectF, "itemRectF");
        Intrinsics.checkNotNullParameter(list, "contourPointList");
        Intrinsics.checkNotNullParameter(size, "thumbImageSize");
        this.f8628a = bitmap;
        this.b = rectF;
        this.c = list;
        this.d = size;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof prb)) {
            return false;
        }
        prb prb = (prb) obj;
        if (Intrinsics.areEqual(this.f8628a, prb.f8628a) && Intrinsics.areEqual(this.b, prb.b) && Intrinsics.areEqual(this.c, prb.c) && Intrinsics.areEqual(this.d, prb.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.d.hashCode() + ra3.a(this.c, (hashCode + (this.f8628a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "LnSResultItem(bitmap=" + this.f8628a + ", itemRectF=" + this.b + ", contourPointList=" + this.c + ", thumbImageSize=" + this.d + ')';
    }
}
