package com.oplus.aiunit.vision;

import android.graphics.RectF;
import android.util.Size;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: VideoWatermarkEffect.kt */
/* loaded from: classes10.dex */
public final class dln {

    /* renamed from: a  reason: collision with root package name */
    public final String f3325a;
    public final Size b;
    public final RectF c;

    public dln(String str, Size size, RectF rectF) {
        Intrinsics.checkNotNullParameter(str, "hollowWatermarkFilePath");
        Intrinsics.checkNotNullParameter(size, "hollowWatermarkSize");
        Intrinsics.checkNotNullParameter(rectF, "videoDisplayRectF");
        this.f3325a = str;
        this.b = size;
        this.c = rectF;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dln)) {
            return false;
        }
        dln dln = (dln) obj;
        if (Intrinsics.areEqual(this.f3325a, dln.f3325a) && Intrinsics.areEqual(this.b, dln.b) && Intrinsics.areEqual(this.c, dln.c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.b.hashCode();
        return this.c.hashCode() + ((hashCode + (this.f3325a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("hollowWatermarkFilePath:");
        xr4.c(que.b, this.f3325a, sb, ", hollowWatermarkSize:");
        sb.append(this.b);
        sb.append(", videoDisplayRectF:");
        sb.append(this.c);
        return sb.toString();
    }
}
