package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SaveFileTaskInfo.kt */
/* loaded from: classes10.dex */
public final class obj {

    /* renamed from: a  reason: collision with root package name */
    public final p1l f7972a;
    public final boolean b;
    public final boolean c;
    public final int d;
    public final Bitmap e;
    public final String f;

    public obj(p1l p1l, boolean z, boolean z2, int i, Bitmap bitmap, String str) {
        Intrinsics.checkNotNullParameter(p1l, "sourceBitmapProfile");
        this.f7972a = p1l;
        this.b = z;
        this.c = z2;
        this.d = i;
        this.e = bitmap;
        this.f = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof obj)) {
            return false;
        }
        obj obj2 = (obj) obj;
        if (Intrinsics.areEqual(this.f7972a, obj2.f7972a) && this.b == obj2.b && this.c == obj2.c && this.d == obj2.d && Intrinsics.areEqual(this.e, obj2.e) && Intrinsics.areEqual(this.f, obj2.f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.d, rd5.a(this.c, rd5.a(this.b, this.f7972a.hashCode() * 31, 31), 31), 31);
        int i2 = 0;
        Bitmap bitmap = this.e;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int i3 = (a2 + i) * 31;
        String str = this.f;
        if (str != null) {
            i2 = str.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SaveFileTaskInfo(sourceBitmapProfile=");
        sb.append(this.f7972a);
        sb.append(", recycleOriginPicture=");
        sb.append(this.b);
        sb.append(", deleteOriginPictureAfterEdited=");
        sb.append(this.c);
        sb.append(", quality=");
        sb.append(this.d);
        sb.append(", bitmap=");
        sb.append(this.e);
        sb.append(", modelType=");
        return q15.a(sb, this.f, ')');
    }
}
