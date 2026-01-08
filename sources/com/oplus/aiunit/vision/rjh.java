package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.codec.extend.BitmapStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.CropRegionStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.FaceCoordStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.FrontDepthStruct;
import com.oplus.gallery.foundation.codec.extend.portraitblur.RearDepthStruct;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortraitBlurSaveData.kt */
/* loaded from: classes10.dex */
public final class rjh {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f9509a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final Float e;
    public final Float f;
    public final String g;
    public final CropRegionStruct h;
    public final BitmapStruct i;
    public final FaceCoordStruct j;
    public final BitmapStruct k;
    public final BitmapStruct l;
    public final BitmapStruct m;
    public final BitmapStruct n;
    public final BitmapStruct o;
    public final BitmapStruct p;
    public final BitmapStruct q;
    public final FrontDepthStruct r;
    public final RearDepthStruct s;
    public final byte[] t;
    public final byte[] u;

    public rjh(boolean z, boolean z2, boolean z3, boolean z4, Float f, Float f2, String str, CropRegionStruct cropRegionStruct, BitmapStruct bitmapStruct, FaceCoordStruct faceCoordStruct, BitmapStruct bitmapStruct2, BitmapStruct bitmapStruct3, BitmapStruct bitmapStruct4, BitmapStruct bitmapStruct5, BitmapStruct bitmapStruct6, BitmapStruct bitmapStruct7, BitmapStruct bitmapStruct8, FrontDepthStruct frontDepthStruct, RearDepthStruct rearDepthStruct, byte[] bArr, byte[] bArr2) {
        this.f9509a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = f;
        this.f = f2;
        this.g = str;
        this.h = cropRegionStruct;
        this.i = bitmapStruct;
        this.j = faceCoordStruct;
        this.k = bitmapStruct2;
        this.l = bitmapStruct3;
        this.m = bitmapStruct4;
        this.n = bitmapStruct5;
        this.o = bitmapStruct6;
        this.p = bitmapStruct7;
        this.q = bitmapStruct8;
        this.r = frontDepthStruct;
        this.s = rearDepthStruct;
        this.t = bArr;
        this.u = bArr2;
    }

    public final boolean equals(Object obj) {
        rjh rjh;
        if (this == obj) {
            return true;
        }
        if ((obj instanceof rjh) && this.f9509a == (rjh = (rjh) obj).f9509a && this.b == rjh.b && this.c == rjh.c && this.d == rjh.d && Intrinsics.areEqual((Object) this.e, (Object) rjh.e) && Intrinsics.areEqual((Object) this.f, (Object) rjh.f) && Intrinsics.areEqual(this.g, rjh.g) && Intrinsics.areEqual(this.h, rjh.h) && Intrinsics.areEqual(this.i, rjh.i) && Intrinsics.areEqual(this.j, rjh.j) && Intrinsics.areEqual(this.k, rjh.k) && Intrinsics.areEqual(this.l, rjh.l) && Intrinsics.areEqual(this.m, rjh.m) && Intrinsics.areEqual(this.n, rjh.n) && Intrinsics.areEqual(this.o, rjh.o) && Intrinsics.areEqual(this.p, rjh.p) && Intrinsics.areEqual(this.q, rjh.q) && Intrinsics.areEqual(this.r, rjh.r) && Intrinsics.areEqual(this.s, rjh.s) && Intrinsics.areEqual(this.t, rjh.t) && Intrinsics.areEqual(this.u, rjh.u)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int a2 = rd5.a(this.d, rd5.a(this.c, rd5.a(this.b, Boolean.hashCode(this.f9509a) * 31, 31), 31), 31);
        int i17 = 0;
        Float f = this.e;
        if (f == null) {
            i = 0;
        } else {
            i = f.hashCode();
        }
        int i18 = (a2 + i) * 31;
        Float f2 = this.f;
        if (f2 == null) {
            i2 = 0;
        } else {
            i2 = f2.hashCode();
        }
        int i19 = (i18 + i2) * 31;
        String str = this.g;
        if (str == null) {
            i3 = 0;
        } else {
            i3 = str.hashCode();
        }
        int i20 = (i19 + i3) * 31;
        CropRegionStruct cropRegionStruct = this.h;
        if (cropRegionStruct == null) {
            i4 = 0;
        } else {
            i4 = cropRegionStruct.hashCode();
        }
        int i21 = (i20 + i4) * 31;
        BitmapStruct bitmapStruct = this.i;
        if (bitmapStruct == null) {
            i5 = 0;
        } else {
            i5 = bitmapStruct.hashCode();
        }
        int i22 = (i21 + i5) * 31;
        FaceCoordStruct faceCoordStruct = this.j;
        if (faceCoordStruct == null) {
            i6 = 0;
        } else {
            i6 = faceCoordStruct.hashCode();
        }
        int i23 = (i22 + i6) * 31;
        BitmapStruct bitmapStruct2 = this.k;
        if (bitmapStruct2 == null) {
            i7 = 0;
        } else {
            i7 = bitmapStruct2.hashCode();
        }
        int i24 = (i23 + i7) * 31;
        BitmapStruct bitmapStruct3 = this.l;
        if (bitmapStruct3 == null) {
            i8 = 0;
        } else {
            i8 = bitmapStruct3.hashCode();
        }
        int i25 = (i24 + i8) * 31;
        BitmapStruct bitmapStruct4 = this.m;
        if (bitmapStruct4 == null) {
            i9 = 0;
        } else {
            i9 = bitmapStruct4.hashCode();
        }
        int i26 = (i25 + i9) * 31;
        BitmapStruct bitmapStruct5 = this.n;
        if (bitmapStruct5 == null) {
            i10 = 0;
        } else {
            i10 = bitmapStruct5.hashCode();
        }
        int i27 = (i26 + i10) * 31;
        BitmapStruct bitmapStruct6 = this.o;
        if (bitmapStruct6 == null) {
            i11 = 0;
        } else {
            i11 = bitmapStruct6.hashCode();
        }
        int i28 = (i27 + i11) * 31;
        BitmapStruct bitmapStruct7 = this.p;
        if (bitmapStruct7 == null) {
            i12 = 0;
        } else {
            i12 = bitmapStruct7.hashCode();
        }
        int i29 = (i28 + i12) * 31;
        BitmapStruct bitmapStruct8 = this.q;
        if (bitmapStruct8 == null) {
            i13 = 0;
        } else {
            i13 = bitmapStruct8.hashCode();
        }
        int i30 = (i29 + i13) * 31;
        FrontDepthStruct frontDepthStruct = this.r;
        if (frontDepthStruct == null) {
            i14 = 0;
        } else {
            i14 = frontDepthStruct.hashCode();
        }
        int i31 = (i30 + i14) * 31;
        RearDepthStruct rearDepthStruct = this.s;
        if (rearDepthStruct == null) {
            i15 = 0;
        } else {
            i15 = rearDepthStruct.hashCode();
        }
        int i32 = (i31 + i15) * 31;
        byte[] bArr = this.t;
        if (bArr == null) {
            i16 = 0;
        } else {
            i16 = Arrays.hashCode(bArr);
        }
        int i33 = (i32 + i16) * 31;
        byte[] bArr2 = this.u;
        if (bArr2 != null) {
            i17 = Arrays.hashCode(bArr2);
        }
        return i33 + i17;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PortraitBlurSaveData(isPortraitBlurAndFilterEffect=");
        sb.append(this.f9509a);
        sb.append(", isNeedWritePortraitTag=");
        sb.append(this.b);
        sb.append(", isNeedSavePortraitAndFilterInfo=");
        sb.append(this.c);
        sb.append(", isFront=");
        sb.append(this.d);
        sb.append(", aperture=");
        sb.append(this.e);
        sb.append(", blurStrength=");
        sb.append(this.f);
        sb.append(", cameraModel=");
        sb.append(this.g);
        sb.append(", cropRect=");
        sb.append(this.h);
        sb.append(", originalBitmap=");
        sb.append(this.i);
        sb.append(", faceCoordData=");
        sb.append(this.j);
        sb.append(", frontDepthBitmap=");
        sb.append(this.k);
        sb.append(", rearDepthBitmap=");
        sb.append(this.l);
        sb.append(", rearSpotlightBitmap=");
        sb.append(this.m);
        sb.append(", frontSegmentationBitmap=");
        sb.append(this.n);
        sb.append(", frontHairBitmap=");
        sb.append(this.o);
        sb.append(", frontMatterBitmap=");
        sb.append(this.p);
        sb.append(", frontNegativeBitmap=");
        sb.append(this.q);
        sb.append(", frontDepthData=");
        sb.append(this.r);
        sb.append(", rearDepthData=");
        sb.append(this.s);
        sb.append(", filter=");
        tb.b(this.t, sb, ", filterPhotoInfo=");
        sb.append(Arrays.toString(this.u));
        sb.append(')');
        return sb.toString();
    }
}
