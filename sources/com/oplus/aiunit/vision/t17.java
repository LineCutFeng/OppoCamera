package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: IEliminateEngine.kt */
/* loaded from: classes10.dex */
public final class t17 {

    /* renamed from: a  reason: collision with root package name */
    public final qre f10173a;
    public final Bitmap b;
    public final u17 c;
    public final xte d;
    public final boolean e;

    public t17() {
        this(null, null, null, null, false);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t17)) {
            return false;
        }
        t17 t17 = (t17) obj;
        if (Intrinsics.areEqual(this.f10173a, t17.f10173a) && Intrinsics.areEqual(this.b, t17.b) && Intrinsics.areEqual(this.c, t17.c) && Intrinsics.areEqual(this.d, t17.d) && this.e == t17.e) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        qre qre = this.f10173a;
        if (qre == null) {
            i = 0;
        } else {
            i = qre.hashCode();
        }
        int i5 = i * 31;
        Bitmap bitmap = this.b;
        if (bitmap == null) {
            i2 = 0;
        } else {
            i2 = bitmap.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        u17 u17 = this.c;
        if (u17 == null) {
            i3 = 0;
        } else {
            i3 = u17.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        xte xte = this.d;
        if (xte != null) {
            i4 = xte.hashCode();
        }
        return Boolean.hashCode(this.e) + ((i7 + i4) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("EliminateOptionsParams(panoramicSegmentationInfo=");
        sb.append(this.f10173a);
        sb.append(", textBitmap=");
        sb.append(this.b);
        sb.append(", eliminatePath=");
        sb.append(this.c);
        sb.append(", passerbyInfo=");
        sb.append(this.d);
        sb.append(", isEliminateAllPasserby=");
        return lg2.c(sb, this.e, ')');
    }

    public t17(qre qre, Bitmap bitmap, u17 u17, xte xte, boolean z) {
        this.f10173a = qre;
        this.b = bitmap;
        this.c = u17;
        this.d = xte;
        this.e = z;
    }
}
