package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIGraffitiParamsBean.kt */
/* loaded from: classes10.dex */
public final class mc {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f7110a;
    public final Bitmap b;
    public final Integer c;
    public final Integer d;

    public mc(Bitmap bitmap, Bitmap bitmap2, Integer num, Integer num2) {
        this.f7110a = bitmap;
        this.b = bitmap2;
        this.c = num;
        this.d = num2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mc)) {
            return false;
        }
        mc mcVar = (mc) obj;
        if (Intrinsics.areEqual(this.f7110a, mcVar.f7110a) && Intrinsics.areEqual(this.b, mcVar.b) && Intrinsics.areEqual(this.c, mcVar.c) && Intrinsics.areEqual(this.d, mcVar.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4 = 0;
        Bitmap bitmap = this.f7110a;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int i5 = i * 31;
        Bitmap bitmap2 = this.b;
        if (bitmap2 == null) {
            i2 = 0;
        } else {
            i2 = bitmap2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        Integer num = this.c;
        if (num == null) {
            i3 = 0;
        } else {
            i3 = num.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        Integer num2 = this.d;
        if (num2 != null) {
            i4 = num2.hashCode();
        }
        return i7 + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AIGraffitiParamsBean(originBitmap=");
        sb.append(this.f7110a);
        sb.append(", graffitiBitmap=");
        sb.append(this.b);
        sb.append(", width=");
        sb.append(this.c);
        sb.append(", height=");
        return wr3.b(sb, this.d, ')');
    }

    public mc() {
        this(null, null, 1, 1);
    }
}
