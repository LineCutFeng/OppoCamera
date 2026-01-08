package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OLiveEditData.kt */
/* loaded from: classes10.dex */
public final class m1e {

    /* renamed from: a  reason: collision with root package name */
    public final Bitmap f7005a;
    public final pqd b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;

    public m1e(Bitmap bitmap, pqd pqd, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(pqd, "thumbnailItem");
        this.f7005a = bitmap;
        this.b = pqd;
        this.c = z;
        this.d = z2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = z6;
    }

    public final boolean a() {
        return this.c;
    }

    public final boolean b() {
        return this.f;
    }

    public final pqd c() {
        return this.b;
    }

    public final boolean d() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m1e)) {
            return false;
        }
        m1e m1e = (m1e) obj;
        if (Intrinsics.areEqual(this.f7005a, m1e.f7005a) && Intrinsics.areEqual(this.b, m1e.b) && this.c == m1e.c && this.d == m1e.d && this.e == m1e.e && this.f == m1e.f && this.g == m1e.g && this.h == m1e.h) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        Bitmap bitmap = this.f7005a;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int hashCode = this.b.hashCode();
        return Boolean.hashCode(this.h) + rd5.a(this.g, rd5.a(this.f, rd5.a(this.e, rd5.a(this.d, rd5.a(this.c, (hashCode + (i * 31)) * 31, 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OliveSaveData(originalBitmapWithoutWatermark=");
        sb.append(this.f7005a);
        sb.append(", thumbnailItem=");
        sb.append(this.b);
        sb.append(", hasImageCoverChanged=");
        sb.append(this.c);
        sb.append(", isRestoreToOriginalCoverAction=");
        sb.append(this.d);
        sb.append(", hasSupportRestoreOriginalExt=");
        sb.append(this.e);
        sb.append(", oliveEnable=");
        sb.append(this.f);
        sb.append(", oliveSoundEnable=");
        sb.append(this.g);
        sb.append(", slowMotionEnable=");
        return lg2.c(sb, this.h, ')');
    }
}
