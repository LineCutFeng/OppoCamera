package com.oplus.aiunit.vision;

import android.graphics.Rect;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FilterPhotoInfo.kt */
/* loaded from: classes10.dex */
public final class rz7 {

    /* renamed from: a  reason: collision with root package name */
    public float f9701a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public String h;
    public Float i;
    public Float j;
    public Float k;
    public final Rect[] l;

    public rz7() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rz7)) {
            return false;
        }
        rz7 rz7 = (rz7) obj;
        if (Float.compare(this.f9701a, rz7.f9701a) == 0 && this.b == rz7.b && this.c == rz7.c && this.d == rz7.d && this.e == rz7.e && this.f == rz7.f && this.g == rz7.g && Intrinsics.areEqual(this.h, rz7.h) && Intrinsics.areEqual((Object) this.i, (Object) rz7.i) && Intrinsics.areEqual((Object) this.j, (Object) rz7.j) && Intrinsics.areEqual((Object) this.k, (Object) rz7.k) && Intrinsics.areEqual(this.l, rz7.l)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int a2 = l65.a(this.g, l65.a(this.f, l65.a(this.e, l65.a(this.d, l65.a(this.c, l65.a(this.b, Float.hashCode(this.f9701a) * 31, 31), 31), 31), 31), 31), 31);
        String str = this.h;
        int i5 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i6 = (a2 + i) * 31;
        Float f = this.i;
        if (f == null) {
            i2 = 0;
        } else {
            i2 = f.hashCode();
        }
        int i7 = (i6 + i2) * 31;
        Float f2 = this.j;
        if (f2 == null) {
            i3 = 0;
        } else {
            i3 = f2.hashCode();
        }
        int i8 = (i7 + i3) * 31;
        Float f3 = this.k;
        if (f3 == null) {
            i4 = 0;
        } else {
            i4 = f3.hashCode();
        }
        int i9 = (i8 + i4) * 31;
        Rect[] rectArr = this.l;
        if (rectArr != null) {
            i5 = Arrays.hashCode(rectArr);
        }
        return i9 + i5;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FilterPhotoInfo(version=");
        sb.append(this.f9701a);
        sb.append(", filterIntensity=");
        sb.append(this.b);
        sb.append(", srcOrientation=");
        sb.append(this.c);
        sb.append(", srcMirror=");
        sb.append(this.d);
        sb.append(", softLightEnable=");
        sb.append(this.e);
        sb.append(", softLightType=");
        sb.append(this.f);
        sb.append(", filterEnable=");
        sb.append(this.g);
        sb.append(", filterType=");
        sb.append(this.h);
        sb.append(", colorTemperature=");
        sb.append(this.i);
        sb.append(", luxIndex=");
        sb.append(this.j);
        sb.append(", filterSaturation=");
        sb.append(this.k);
        sb.append(", faceList=");
        return q15.a(sb, Arrays.toString(this.l), ')');
    }

    public rz7(int i) {
        this.f9701a = 0.0f;
        this.b = 100;
        this.c = 0;
        this.d = 0;
        this.e = 0;
        this.f = 0;
        this.g = 0;
        this.h = null;
        this.i = null;
        this.j = null;
        this.k = null;
        this.l = null;
    }
}
