package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CropRect.kt */
/* loaded from: classes10.dex */
public final class vy4 {

    /* renamed from: a  reason: collision with root package name */
    public final int f11470a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public int[] f;
    public float g;
    public int[] h;
    public Bitmap i;

    public vy4(int i, int i2, int i3, int i4, int i5, Bitmap bitmap, int i6) {
        float f;
        if ((i6 & 64) != 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        bitmap = (i6 & 256) != 0 ? null : bitmap;
        this.f11470a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = null;
        this.g = f;
        this.h = null;
        this.i = bitmap;
    }

    public final boolean equals(Object obj) {
        vy4 vy4;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof vy4) && this.f11470a == (vy4 = (vy4) obj).f11470a && this.b == vy4.b && this.c == vy4.c && this.d == vy4.d && this.e == vy4.e && Intrinsics.areEqual(this.f, vy4.f) && Float.compare(this.g, vy4.g) == 0 && Intrinsics.areEqual(this.h, vy4.h) && Intrinsics.areEqual(this.i, vy4.i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int a2 = l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Integer.hashCode(this.f11470a) * 31, 31), 31), 31), 31);
        int[] iArr = this.f;
        int i3 = 0;
        if (iArr == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(iArr);
        }
        int a3 = ym4.a(this.g, (a2 + i) * 31, 31);
        int[] iArr2 = this.h;
        if (iArr2 == null) {
            i2 = 0;
        } else {
            i2 = Arrays.hashCode(iArr2);
        }
        int i4 = (a3 + i2) * 31;
        Bitmap bitmap = this.i;
        if (bitmap != null) {
            i3 = bitmap.hashCode();
        }
        return i4 + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("CropRect(x=");
        sb.append(this.f11470a);
        sb.append(", y=");
        sb.append(this.b);
        sb.append(", width=");
        sb.append(this.c);
        sb.append(", height=");
        sb.append(this.d);
        sb.append(", offset=");
        sb.append(this.e);
        sb.append(", originalCropPosInfos=");
        dl2.b(this.f, sb, ", originalScaleRatio=");
        sb.append(this.g);
        sb.append(", cloudPreCropInfo=");
        dl2.b(this.h, sb, ", originalScaleBitmap=");
        return lg2.b(sb, this.i, ')');
    }
}
