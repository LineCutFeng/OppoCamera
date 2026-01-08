package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.foundation.util.collections.ExtraMap;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SWConfig.kt */
/* loaded from: classes8.dex */
public final class x8j {

    /* renamed from: a  reason: collision with root package name */
    public final String f12011a;
    public final TimeNodeType b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;
    public final int l;
    public final int m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final int r;
    public final int s;
    public final boolean t;
    public final int u;
    public final ExtraMap v;

    public x8j(String str, TimeNodeType timeNodeType, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, boolean z, boolean z2, boolean z3, boolean z4, int i12, int i13, int i14) {
        int i15;
        boolean z5;
        String str2 = (i14 & 1) != 0 ? "INVALID" : str;
        TimeNodeType timeNodeType2 = (i14 & 2) != 0 ? TimeNodeType.DAY : timeNodeType;
        int i16 = (i14 & 4) != 0 ? 1 : i;
        int i17 = (i14 & 8) != 0 ? 1 : i2;
        int i18 = (i14 & 16) != 0 ? 0 : i3;
        int i19 = (i14 & 32) != 0 ? 0 : i4;
        int i20 = (i14 & 64) != 0 ? 0 : i5;
        int i21 = (i14 & 128) != 0 ? 0 : i6;
        int i22 = (i14 & 256) != 0 ? 0 : i7;
        int i23 = (i14 & 512) != 0 ? 0 : i8;
        int i24 = (i14 & 1024) != 0 ? 0 : i9;
        int i25 = (i14 & 2048) != 0 ? 0 : i10;
        int i26 = (i14 & 4096) != 0 ? -1 : i11;
        boolean z6 = (i14 & 8192) != 0 ? true : z;
        boolean z7 = (i14 & 16384) != 0 ? false : z2;
        boolean z8 = (i14 & 32768) != 0 ? true : z3;
        boolean z9 = (i14 & 65536) != 0 ? false : z4;
        if ((i14 & 131072) != 0) {
            z5 = false;
            i15 = m6m.d(0);
        } else {
            z5 = false;
            i15 = i12;
        }
        int i27 = (i14 & 262144) != 0 ? 1 : i13;
        z5 = (i14 & 524288) != 0 ? true : z5;
        Intrinsics.checkNotNullParameter(str2, "type");
        Intrinsics.checkNotNullParameter(timeNodeType2, "nodeType");
        this.f12011a = str2;
        this.b = timeNodeType2;
        this.c = i16;
        this.d = i17;
        this.e = i18;
        this.f = i19;
        this.g = i20;
        this.h = i21;
        this.i = i22;
        this.j = i23;
        this.k = i24;
        this.l = i25;
        this.m = i26;
        this.n = z6;
        this.o = z7;
        this.p = z8;
        this.q = z9;
        this.r = i15;
        this.s = i27;
        this.t = z5;
        this.u = i16 * i17;
        this.v = new ExtraMap();
    }

    public final String a() {
        return "type:" + this.f12011a + ",nodeType:" + this.b + ",[" + this.d + " x " + this.c + "],[" + this.f + " x " + this.g + "],itemCountEachPage:" + this.e + ",active:" + this.h + ",block:" + this.k + ",data:" + this.l + ",bIndex:" + this.m + ",min:" + this.i + ",max:" + this.j + ",supBlock:" + this.o + ",supDiff:" + this.q + ",supportWrite:" + this.n + ",thumbnailType:" + this.r + ",recommendCacheMultiple:" + this.s + ",enablePool:" + this.t;
    }

    public final String toString() {
        return this.f12011a;
    }
}
