package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageQualityEnhanceResult.kt */
/* loaded from: classes10.dex */
public final class iva {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f5646a;
    public final int b;
    public final int c;
    public final String d;
    public final String e;

    public iva() {
        this(0, 0, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iva)) {
            return false;
        }
        iva iva = (iva) obj;
        if (Intrinsics.areEqual(this.f5646a, iva.f5646a) && this.b == iva.b && this.c == iva.c && Intrinsics.areEqual(this.d, iva.d) && Intrinsics.areEqual(this.e, iva.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        Bitmap bitmap = this.f5646a;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int a2 = l65.a(this.c, l65.a(this.b, i * 31, 31), 31);
        String str = this.d;
        if (str == null) {
            i2 = 0;
        } else {
            i2 = str.hashCode();
        }
        int i4 = (a2 + i2) * 31;
        String str2 = this.e;
        if (str2 != null) {
            i3 = str2.hashCode();
        }
        return i4 + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ImageQualityEnhanceResult(outBitmap=");
        sb.append(this.f5646a);
        sb.append(", code=");
        sb.append(this.b);
        sb.append(", specificCode=");
        sb.append(this.c);
        sb.append(", msg=");
        sb.append(this.d);
        sb.append(", jsonStr=");
        return q15.a(sb, this.e, ')');
    }

    public iva(int i, int i2, String str, int i3) {
        i = (i3 & 2) != 0 ? -1 : i;
        i2 = (i3 & 4) != 0 ? -1 : i2;
        str = (i3 & 8) != 0 ? null : str;
        this.f5646a = null;
        this.b = i;
        this.c = i2;
        this.d = str;
        this.e = null;
    }
}
