package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OLiveEditData.kt */
/* loaded from: classes10.dex */
public final class pqd {

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f8614a;
    public final long b;

    public pqd(Bitmap bitmap, long j) {
        this.f8614a = bitmap;
        this.b = j;
    }

    public final Bitmap a() {
        return this.f8614a;
    }

    public final long b() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pqd)) {
            return false;
        }
        pqd pqd = (pqd) obj;
        if (Intrinsics.areEqual(this.f8614a, pqd.f8614a) && this.b == pqd.b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        Bitmap bitmap = this.f8614a;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        return Long.hashCode(this.b) + (i * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OLiveThumbnailItem(bitmap=");
        sb.append(this.f8614a);
        sb.append(", timeMs=");
        return mu7.a(sb, this.b, ')');
    }
}
