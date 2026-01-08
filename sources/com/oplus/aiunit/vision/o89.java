package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OutputData.kt */
/* loaded from: classes11.dex */
public final class o89 {

    /* renamed from: a  reason: collision with root package name */
    public final long f7935a;
    public final int b;
    public final int c;
    public final Bitmap.Config d;
    public final ColorSpace e;

    public o89(long j, int i, int i2, Bitmap.Config config, ColorSpace colorSpace) {
        this.f7935a = j;
        this.b = i;
        this.c = i2;
        this.d = config;
        this.e = colorSpace;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o89)) {
            return false;
        }
        o89 o89 = (o89) obj;
        if (this.f7935a == o89.f7935a && this.b == o89.b && this.c == o89.c && this.d == o89.d && Intrinsics.areEqual(this.e, o89.e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int a2 = l65.a(this.c, l65.a(this.b, Long.hashCode(this.f7935a) * 31, 31), 31);
        int i2 = 0;
        Bitmap.Config config = this.d;
        if (config == null) {
            i = 0;
        } else {
            i = config.hashCode();
        }
        int i3 = (a2 + i) * 31;
        ColorSpace colorSpace = this.e;
        if (colorSpace != null) {
            i2 = colorSpace.hashCode();
        }
        return i3 + i2;
    }

    public final String toString() {
        return "GrabImageData(timeUs=" + this.f7935a + ", width=" + this.b + ", videoType=" + this.c + ", config=" + this.d + ", colorSpace=" + this.e + ')';
    }
}
