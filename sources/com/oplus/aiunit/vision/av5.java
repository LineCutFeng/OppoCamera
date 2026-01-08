package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.RectF;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LnSData.kt */
/* loaded from: classes9.dex */
public final class av5 {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f2101a;
    public final float b;
    public final float c;
    public final RectF d;
    public final PointF e;
    public final PointF f;
    public PointF g;
    public final Uri h;

    public av5(Bitmap bitmap, float f, float f2, RectF rectF, PointF pointF, PointF pointF2, PointF pointF3, Uri uri) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(rectF, "bitmapPositionOnScreen");
        Intrinsics.checkNotNullParameter(pointF, "downLocationRatio");
        Intrinsics.checkNotNullParameter(pointF2, "downPos");
        Intrinsics.checkNotNullParameter(pointF3, "movePos");
        Intrinsics.checkNotNullParameter(uri, "fileUri");
        this.f2101a = bitmap;
        this.b = f;
        this.c = f2;
        this.d = rectF;
        this.e = pointF;
        this.f = pointF2;
        this.g = pointF3;
        this.h = uri;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof av5)) {
            return false;
        }
        av5 av5 = (av5) obj;
        if (Intrinsics.areEqual(this.f2101a, av5.f2101a) && Float.compare(this.b, av5.b) == 0 && Float.compare(this.c, av5.c) == 0 && Intrinsics.areEqual(this.d, av5.d) && Intrinsics.areEqual(this.e, av5.e) && Intrinsics.areEqual(this.f, av5.f) && Intrinsics.areEqual(this.g, av5.g) && Intrinsics.areEqual(this.h, av5.h)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int a2 = ym4.a(this.c, ym4.a(this.b, this.f2101a.hashCode() * 31, 31), 31);
        int hashCode = this.e.hashCode();
        int hashCode2 = this.f.hashCode();
        int hashCode3 = this.g.hashCode();
        return this.h.hashCode() + ((hashCode3 + ((hashCode2 + ((hashCode + ((this.d.hashCode() + a2) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DragItem(bitmap=" + this.f2101a + ", startScale=" + this.b + ", maxLength=" + this.c + ", bitmapPositionOnScreen=" + this.d + ", downLocationRatio=" + this.e + ", downPos=" + this.f + ", movePos=" + this.g + ", fileUri=" + this.h + ')';
    }
}
