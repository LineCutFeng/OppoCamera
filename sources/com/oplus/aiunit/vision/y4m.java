package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterUiBean.kt */
/* loaded from: classes10.dex */
public final class y4m {

    /* renamed from: a  reason: collision with root package name */
    public final int f12405a;
    public final Bitmap b;

    public y4m(int i, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.f12405a = i;
        this.b = bitmap;
    }

    public final boolean equals(Object obj) {
        y4m y4m;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof y4m) && this.f12405a == (y4m = (y4m) obj).f12405a && Intrinsics.areEqual(this.b, y4m.b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.f12405a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThumbnailBean(index=");
        sb.append(this.f12405a);
        sb.append(", bitmap=");
        return lg2.b(sb, this.b, ')');
    }
}
