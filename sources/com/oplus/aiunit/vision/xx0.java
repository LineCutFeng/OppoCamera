package com.oplus.aiunit.vision;

import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.Size;
import android.view.animation.Interpolator;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AnimationKeyParams.kt */
/* loaded from: classes9.dex */
public final class xx0<T> {

    /* renamed from: a  reason: collision with root package name */
    public final long f12306a;
    public final long b;
    public final T[] c;
    public final Integer d;
    public final Interpolator e;
    public final Size f;
    public final Drawable g;
    public final float h;
    public final float i;
    public final int j;

    public /* synthetic */ xx0(long j, long j2, Object[] objArr, Integer num, Interpolator interpolator, Size size, BitmapDrawable bitmapDrawable, float f, float f2, int i, int i2) {
        this((i2 & 1) != 0 ? 0 : j, (i2 & 2) != 0 ? 0 : j2, objArr, (i2 & 8) != 0 ? null : num, (i2 & 16) != 0 ? null : interpolator, (i2 & 32) != 0 ? null : size, (i2 & 64) != 0 ? null : bitmapDrawable, (i2 & 128) != 0 ? 0.0f : f, (i2 & 256) != 0 ? 0.0f : f2, (i2 & 512) != 0 ? 0 : i);
    }

    public static xx0 a(xx0 xx0, Object[] objArr) {
        long j = xx0.f12306a;
        long j2 = xx0.b;
        Integer num = xx0.d;
        Interpolator interpolator = xx0.e;
        Size size = xx0.f;
        Drawable drawable = xx0.g;
        float f = xx0.h;
        float f2 = xx0.i;
        int i = xx0.j;
        Intrinsics.checkNotNullParameter(objArr, "animations");
        return new xx0(j, j2, objArr, num, interpolator, size, drawable, f, f2, i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xx0)) {
            return false;
        }
        xx0 xx0 = (xx0) obj;
        if (this.f12306a == xx0.f12306a && this.b == xx0.b && Intrinsics.areEqual(this.c, xx0.c) && Intrinsics.areEqual(this.d, xx0.d) && Intrinsics.areEqual(this.e, xx0.e) && Intrinsics.areEqual(this.f, xx0.f) && Intrinsics.areEqual(this.g, xx0.g) && Float.compare(this.h, xx0.h) == 0 && Float.compare(this.i, xx0.i) == 0 && this.j == xx0.j) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int hashCode = (Arrays.hashCode(this.c) + u8b.a(this.b, Long.hashCode(this.f12306a) * 31, 31)) * 31;
        int i4 = 0;
        Integer num = this.d;
        if (num == null) {
            i = 0;
        } else {
            i = num.hashCode();
        }
        int i5 = (hashCode + i) * 31;
        Interpolator interpolator = this.e;
        if (interpolator == null) {
            i2 = 0;
        } else {
            i2 = interpolator.hashCode();
        }
        int i6 = (i5 + i2) * 31;
        Size size = this.f;
        if (size == null) {
            i3 = 0;
        } else {
            i3 = size.hashCode();
        }
        int i7 = (i6 + i3) * 31;
        Drawable drawable = this.g;
        if (drawable != null) {
            i4 = drawable.hashCode();
        }
        return Integer.hashCode(this.j) + ym4.a(this.i, ym4.a(this.h, (i7 + i4) * 31, 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AnimationKeyParams(duration=");
        sb.append(this.f12306a);
        sb.append(", startDelay=");
        sb.append(this.b);
        sb.append(", animations=");
        sb.append(Arrays.toString(this.c));
        sb.append(", endPosition=");
        sb.append(this.d);
        sb.append(", interpolator=");
        sb.append(this.e);
        sb.append(", itemSize=");
        sb.append(this.f);
        sb.append(", thumbnail=");
        sb.append(this.g);
        sb.append(", thumbnailCornerRadiusX=");
        sb.append(this.h);
        sb.append(", thumbnailCornerRadiusY=");
        sb.append(this.i);
        sb.append(", interruptDistance=");
        return kj1.a(sb, this.j, ')');
    }

    public xx0(long j, long j2, T[] tArr, Integer num, Interpolator interpolator, Size size, Drawable drawable, float f, float f2, int i) {
        Intrinsics.checkNotNullParameter(tArr, "animations");
        this.f12306a = j;
        this.b = j2;
        this.c = tArr;
        this.d = num;
        this.e = interpolator;
        this.f = size;
        this.g = drawable;
        this.h = f;
        this.i = f2;
        this.j = i;
    }
}
