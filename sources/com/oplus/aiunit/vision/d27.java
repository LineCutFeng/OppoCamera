package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IEliminateRequester.kt */
/* loaded from: classes10.dex */
public final class d27 {

    /* renamed from: a  reason: collision with root package name */
    public final yyl f3092a;
    public final Bitmap b;
    public final u17 c;
    public final qre d;
    public final Bitmap e;
    public final xte f;
    public final boolean g;

    public d27(yyl yyl, Bitmap bitmap, u17 u17, qre qre, Bitmap bitmap2, xte xte, boolean z) {
        Intrinsics.checkNotNullParameter(yyl, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_TEXTURE);
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.f3092a = yyl;
        this.b = bitmap;
        this.c = u17;
        this.d = qre;
        this.e = bitmap2;
        this.f = xte;
        this.g = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d27)) {
            return false;
        }
        d27 d27 = (d27) obj;
        if (Intrinsics.areEqual(this.f3092a, d27.f3092a) && Intrinsics.areEqual(this.b, d27.b) && Intrinsics.areEqual(this.c, d27.c) && Intrinsics.areEqual(this.d, d27.d) && Intrinsics.areEqual(this.e, d27.e) && Intrinsics.areEqual(this.f, d27.f) && this.g == d27.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int a2 = mi.a(this.b, this.f3092a.hashCode() * 31, 31);
        int i4 = 0;
        u17 u17 = this.c;
        if (u17 == null) {
            i = 0;
        } else {
            i = u17.hashCode();
        }
        int i5 = (a2 + i) * 31;
        qre qre = this.d;
        if (qre == null) {
            i2 = 0;
        } else {
            i2 = qre.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        Bitmap bitmap = this.e;
        if (bitmap == null) {
            i3 = 0;
        } else {
            i3 = bitmap.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        xte xte = this.f;
        if (xte != null) {
            i4 = xte.hashCode();
        }
        return Boolean.hashCode(this.g) + ((i7 + i4) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EliminateRequesterParams(texture=");
        sb.append(this.f3092a);
        sb.append(", bitmap=");
        sb.append(this.b);
        sb.append(", path=");
        sb.append(this.c);
        sb.append(", panoramicSegmentationInfo=");
        sb.append(this.d);
        sb.append(", textBitmap=");
        sb.append(this.e);
        sb.append(", passerbyInfo=");
        sb.append(this.f);
        sb.append(", isEliminateAllPasserby=");
        return lg2.c(sb, this.g, ')');
    }
}
