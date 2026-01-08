package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditingImagePack.kt */
/* loaded from: classes10.dex */
public final class z86 {

    /* renamed from: a  reason: collision with root package name */
    public Bitmap f12888a;
    public jsn b;
    public final Bitmap c;
    public vod d;

    public z86() {
        this(0);
    }

    public final jsn a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z86)) {
            return false;
        }
        z86 z86 = (z86) obj;
        if (Intrinsics.areEqual(this.f12888a, z86.f12888a) && Intrinsics.areEqual(this.b, z86.b) && Intrinsics.areEqual(this.c, z86.c) && Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.d, z86.d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        Bitmap bitmap = this.f12888a;
        int i4 = 0;
        if (bitmap == null) {
            i = 0;
        } else {
            i = bitmap.hashCode();
        }
        int i5 = i * 31;
        jsn jsn = this.b;
        if (jsn == null) {
            i2 = 0;
        } else {
            i2 = jsn.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        Bitmap bitmap2 = this.c;
        if (bitmap2 == null) {
            i3 = 0;
        } else {
            i3 = bitmap2.hashCode();
        }
        int i7 = (((i6 + i3) * 31) + 0) * 31;
        vod vod = this.d;
        if (vod != null) {
            i4 = vod.hashCode();
        }
        return i7 + i4;
    }

    public final String toString() {
        return "EditingImagePack(captureBitmap=" + this.f12888a + ", watermarkInfo=" + this.b + ", watermarkBitmap=" + this.c + ", portraitBlurInfo=null, oliveOriginalCoverItem=" + this.d + ')';
    }

    public z86(int i) {
        this.f12888a = null;
        this.b = null;
        this.c = null;
        this.d = null;
    }
}
