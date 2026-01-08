package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.RectF;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LayerInfo.kt */
/* loaded from: classes10.dex */
public final class vkb {

    /* renamed from: a  reason: collision with root package name */
    public int f11305a;
    public Bitmap b;
    public Bitmap c;
    public List<float[]> d;
    public RectF e;
    public boolean f;
    public boolean g;

    public vkb() {
        this(0, null, false, 127);
    }

    public static vkb a(vkb vkb, boolean z, int i) {
        int i2;
        Bitmap bitmap;
        Bitmap bitmap2;
        List<float[]> list;
        RectF rectF;
        boolean z2 = false;
        if ((i & 1) != 0) {
            i2 = vkb.f11305a;
        } else {
            i2 = 0;
        }
        if ((i & 2) != 0) {
            bitmap = vkb.b;
        } else {
            bitmap = null;
        }
        if ((i & 4) != 0) {
            bitmap2 = vkb.c;
        } else {
            bitmap2 = null;
        }
        if ((i & 8) != 0) {
            list = vkb.d;
        } else {
            list = null;
        }
        if ((i & 16) != 0) {
            rectF = vkb.e;
        } else {
            rectF = null;
        }
        if ((i & 32) != 0) {
            z2 = vkb.f;
        }
        if ((i & 64) != 0) {
            z = vkb.g;
        }
        vkb.getClass();
        return new vkb(i2, bitmap, bitmap2, list, rectF, z2, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vkb)) {
            return false;
        }
        vkb vkb = (vkb) obj;
        if (this.f11305a == vkb.f11305a && Intrinsics.areEqual(this.b, vkb.b) && Intrinsics.areEqual(this.c, vkb.c) && Intrinsics.areEqual(this.d, vkb.d) && Intrinsics.areEqual(this.e, vkb.e) && this.f == vkb.f && this.g == vkb.g) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int hashCode = Integer.hashCode(this.f11305a) * 31;
        Bitmap bitmap = this.b;
        int i4 = 0;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int i5 = (hashCode + i) * 31;
        Bitmap bitmap2 = this.c;
        if (bitmap2 == null) {
            i2 = 0;
        } else {
            i2 = bitmap2.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        List<float[]> list = this.d;
        if (list == null) {
            i3 = 0;
        } else {
            i3 = list.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        RectF rectF = this.e;
        if (rectF != null) {
            i4 = rectF.hashCode();
        }
        return Boolean.hashCode(this.g) + rd5.a(this.f, (i7 + i4) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LayerInfo(id=");
        sb.append(this.f11305a);
        sb.append(", contentBitmap=");
        sb.append(this.b);
        sb.append(", maskBitmap=");
        sb.append(this.c);
        sb.append(", points=");
        sb.append(this.d);
        sb.append(", maskRect=");
        sb.append(this.e);
        sb.append(", isPasserby=");
        sb.append(this.f);
        sb.append(", isEliminated=");
        return lg2.c(sb, this.g, ')');
    }

    public vkb(int i, Bitmap bitmap, Bitmap bitmap2, List<float[]> list, RectF rectF, boolean z, boolean z2) {
        this.f11305a = i;
        this.b = bitmap;
        this.c = bitmap2;
        this.d = list;
        this.e = rectF;
        this.f = z;
        this.g = z2;
    }

    public /* synthetic */ vkb(int i, Bitmap bitmap, boolean z, int i2) {
        this((i2 & 1) != 0 ? 0 : i, (i2 & 2) != 0 ? null : bitmap, null, null, null, (i2 & 32) != 0 ? false : z, false);
    }
}
