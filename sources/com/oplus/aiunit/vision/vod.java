package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OLiveEditData.kt */
/* loaded from: classes10.dex */
public final class vod {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f11359a;
    public final long b;
    public final Bitmap c;
    public final Object d;

    public /* synthetic */ vod(Bitmap bitmap, long j) {
        this(bitmap, j, null, null);
    }

    public final boolean a() {
        boolean z;
        boolean z2;
        Bitmap bitmap = this.f11359a;
        if (bitmap == null || bitmap.isRecycled()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Bitmap bitmap2 = this.c;
            if (bitmap2 == null || !bitmap2.isRecycled()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vod)) {
            return false;
        }
        vod vod = (vod) obj;
        if (Intrinsics.areEqual(this.f11359a, vod.f11359a) && this.b == vod.b && Intrinsics.areEqual(this.c, vod.c) && Intrinsics.areEqual(this.d, vod.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3 = 0;
        Bitmap bitmap = this.f11359a;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int a2 = u8b.a(this.b, i * 31, 31);
        Bitmap bitmap2 = this.c;
        if (bitmap2 == null) {
            i2 = 0;
        } else {
            i2 = bitmap2.hashCode();
        }
        int i4 = (a2 + i2) * 31;
        Object obj = this.d;
        if (obj != null) {
            i3 = obj.hashCode();
        }
        return i4 + i3;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OLiveCoverItem(bitmap=");
        sb.append(this.f11359a);
        sb.append(", timeMs=");
        sb.append(this.b);
        sb.append(", gainBitmap=");
        sb.append(this.c);
        sb.append(", hdrMeta=");
        return hsd.a(sb, this.d, ')');
    }

    public vod(Bitmap bitmap, long j, Bitmap bitmap2, Object obj) {
        this.f11359a = bitmap;
        this.b = j;
        this.c = bitmap2;
        this.d = obj;
    }
}
