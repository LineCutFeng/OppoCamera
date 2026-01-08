package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SuperTextProperties.kt */
/* loaded from: classes9.dex */
public final class cjl {
    public static final byte[] h = {101, 110, 116, 120};
    public static final byte[] i = {116, 101, 120, 116};
    public static final byte[] j = {-1, -16};
    public static final byte[] k = {-1, -15};
    public static final byte[] l = {-86, 4};
    public static final byte[] m = {-86, 5};
    public static final byte[] n = {-86, 6};
    public static final float[] o = {0.0f, 0.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f, 1.0f};

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f2823a;
    public boolean b;
    public float[] c;
    public Bitmap d;
    public int e;
    public int f;
    public bjl[] g;

    public cjl() {
        this(0);
    }

    public final void a(int i2) {
        if (!this.b && this.g == null) {
            this.g = new bjl[]{new bjl(l, 50, 32, 1), new bjl(m, 82, 4, 1), new bjl(n, 86, i2, 1)};
            this.f = 86 + i2 + 4 + 4;
        }
    }

    public final cjl b() {
        bjl[] bjlArr;
        Bitmap bitmap = this.f2823a;
        boolean z = this.b;
        float[] fArr = (float[]) this.c.clone();
        Bitmap bitmap2 = this.d;
        int i2 = this.e;
        int i3 = this.f;
        bjl[] bjlArr2 = this.g;
        if (bjlArr2 != null) {
            bjlArr = (bjl[]) bjlArr2.clone();
        } else {
            bjlArr = null;
        }
        Intrinsics.checkNotNullParameter(fArr, "correctVertex");
        return new cjl(bitmap, z, fArr, bitmap2, i2, i3, bjlArr);
    }

    public final boolean equals(Object obj) {
        bjl[] bjlArr;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cjl)) {
            return false;
        }
        cjl cjl = (cjl) obj;
        if (!Intrinsics.areEqual(this.f2823a, cjl.f2823a) || this.b != cjl.b || !Arrays.equals(this.c, cjl.c) || !Intrinsics.areEqual(this.d, cjl.d) || this.e != cjl.e || this.f != cjl.f) {
            return false;
        }
        bjl[] bjlArr2 = this.g;
        if (bjlArr2 == null || (bjlArr = cjl.g) != null || Arrays.equals(bjlArr2, bjlArr)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i2;
        int i3;
        Bitmap bitmap = this.f2823a;
        int i4 = 0;
        if (bitmap != null) {
            i2 = bitmap.hashCode();
        } else {
            i2 = 0;
        }
        int a2 = ij8.a(this.c, rd5.a(this.b, i2 * 31, 31), 31);
        Bitmap bitmap2 = this.d;
        if (bitmap2 != null) {
            i3 = bitmap2.hashCode();
        } else {
            i3 = 0;
        }
        int i5 = (((((a2 + i3) * 31) + this.e) * 31) + this.f) * 31;
        bjl[] bjlArr = this.g;
        if (bjlArr != null) {
            i4 = Arrays.hashCode(bjlArr);
        }
        return i5 + i4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SuperTextProperties(effectBitmap=");
        sb.append(this.f2823a);
        sb.append(", isSuperText=");
        sb.append(this.b);
        sb.append(", correctVertex=");
        zd8.a(this.c, sb, ", originBitmap=");
        sb.append(this.d);
        sb.append(", effectType=");
        sb.append(this.e);
        sb.append(", sotOffset=");
        sb.append(this.f);
        sb.append(", dataBlockInfos=");
        sb.append(Arrays.toString(this.g));
        sb.append(')');
        return sb.toString();
    }

    public cjl(Bitmap bitmap, boolean z, float[] fArr, Bitmap bitmap2, int i2, int i3, bjl[] bjlArr) {
        Intrinsics.checkNotNullParameter(fArr, "correctVertex");
        this.f2823a = bitmap;
        this.b = z;
        this.c = fArr;
        this.d = bitmap2;
        this.e = i2;
        this.f = i3;
        this.g = bjlArr;
    }

    public /* synthetic */ cjl(int i2) {
        this(null, false, o, null, 0, 0, null);
    }
}
