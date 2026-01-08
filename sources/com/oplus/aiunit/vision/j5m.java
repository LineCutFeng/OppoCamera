package com.oplus.aiunit.vision;

import android.graphics.ColorSpace;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkOperationRecord.kt */
/* loaded from: classes10.dex */
public final class j5m {

    /* renamed from: a  reason: collision with root package name */
    public final int f5761a;
    public final int b;
    public final ColorSpace c;
    public final String d;

    public j5m(int i, int i2, ColorSpace colorSpace, String str) {
        Intrinsics.checkNotNullParameter(str, "filePath");
        this.f5761a = i;
        this.b = i2;
        this.c = colorSpace;
        this.d = str;
    }

    public final boolean equals(Object obj) {
        j5m j5m;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof j5m) && this.f5761a == (j5m = (j5m) obj).f5761a && this.b == j5m.b && Intrinsics.areEqual(this.c, j5m.c) && Intrinsics.areEqual(this.d, j5m.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.b, Integer.hashCode(this.f5761a) * 31, 31);
        ColorSpace colorSpace = this.c;
        if (colorSpace == null) {
            i = 0;
        } else {
            i = colorSpace.hashCode();
        }
        return this.d.hashCode() + ((a2 + i) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ThumbnailInfo(width=");
        sb.append(this.f5761a);
        sb.append(", height=");
        sb.append(this.b);
        sb.append(", colorSpace=");
        sb.append(this.c);
        sb.append(", filePath=");
        return q15.a(sb, this.d, ')');
    }
}
