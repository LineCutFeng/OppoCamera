package com.oplus.aiunit.vision;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareGalleryRes.kt */
/* loaded from: classes10.dex */
public final class i7k {

    /* renamed from: a  reason: collision with root package name */
    public Drawable f5378a;
    public Drawable b;
    public Drawable c;
    public Drawable d;
    public Drawable e;

    public i7k() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i7k)) {
            return false;
        }
        i7k i7k = (i7k) obj;
        if (Intrinsics.areEqual(this.f5378a, i7k.f5378a) && Intrinsics.areEqual(this.b, i7k.b) && Intrinsics.areEqual(this.c, i7k.c) && Intrinsics.areEqual(this.d, i7k.d) && Intrinsics.areEqual(this.e, i7k.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        Drawable drawable = this.f5378a;
        int i5 = 0;
        if (drawable == null) {
            i = 0;
        } else {
            i = drawable.hashCode();
        }
        int i6 = i * 31;
        Drawable drawable2 = this.b;
        if (drawable2 == null) {
            i2 = 0;
        } else {
            i2 = drawable2.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        Drawable drawable3 = this.c;
        if (drawable3 == null) {
            i3 = 0;
        } else {
            i3 = drawable3.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        Drawable drawable4 = this.d;
        if (drawable4 == null) {
            i4 = 0;
        } else {
            i4 = drawable4.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        Drawable drawable5 = this.e;
        if (drawable5 != null) {
            i5 = drawable5.hashCode();
        }
        return i9 + i5;
    }

    public final String toString() {
        return "ShareGalleryRes(videoDurationBackground=" + this.f5378a + ", oliveOn=" + this.b + ", oliveOff=" + this.c + ", checkBtnDrawable=" + this.d + ", placeHolderDrawable=" + this.e + ')';
    }

    public i7k(int i) {
        this.f5378a = null;
        this.b = null;
        this.c = null;
        this.d = null;
        this.e = null;
    }
}
