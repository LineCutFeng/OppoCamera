package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.framework.abilities.watermark.FrameBackgroundColor;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditUiBeanId;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkPersonalizedEditUiBean.kt */
/* loaded from: classes10.dex */
public final class rxn {

    /* renamed from: a  reason: collision with root package name */
    public WatermarkPersonalizedEditUiBeanId f9687a;
    public String b;
    public FrameBackgroundColor c;
    public List<FrameBackgroundColor> d;
    public Bitmap e;
    public int f;
    public rwn g;
    public int h;
    public final int i;
    public List<rwn> j;
    public List<qxn> k;
    public boolean l;
    public int m;
    public List<oxn> n;
    public final oxn o;
    public int p;
    public int q;
    public List<pwn> r;
    public rde s;
    public vsn t;
    public Bitmap u;
    public final Size v;
    public final AppUiResponder.b w;
    public List<String> x;
    public boolean y;
    public final boolean z;

    public rxn() {
        this(null, 67108863);
    }

    public final void a(WatermarkPersonalizedEditUiBeanId watermarkPersonalizedEditUiBeanId) {
        Intrinsics.checkNotNullParameter(watermarkPersonalizedEditUiBeanId, "<set-?>");
        this.f9687a = watermarkPersonalizedEditUiBeanId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof rxn)) {
            return false;
        }
        rxn rxn = (rxn) obj;
        if (this.f9687a == rxn.f9687a && Intrinsics.areEqual(this.b, rxn.b) && this.c == rxn.c && Intrinsics.areEqual(this.d, rxn.d) && Intrinsics.areEqual(this.e, rxn.e) && this.f == rxn.f && Intrinsics.areEqual(this.g, rxn.g) && this.h == rxn.h && this.i == rxn.i && Intrinsics.areEqual(this.j, rxn.j) && Intrinsics.areEqual(this.k, rxn.k) && this.l == rxn.l && this.m == rxn.m && Intrinsics.areEqual(this.n, rxn.n) && Intrinsics.areEqual(this.o, rxn.o) && this.p == rxn.p && this.q == rxn.q && Intrinsics.areEqual(this.r, rxn.r) && Intrinsics.areEqual(this.s, rxn.s) && Intrinsics.areEqual(this.t, rxn.t) && Intrinsics.areEqual(this.u, rxn.u) && Intrinsics.areEqual(this.v, rxn.v) && Intrinsics.areEqual(this.w, rxn.w) && Intrinsics.areEqual(this.x, rxn.x) && this.y == rxn.y && this.z == rxn.z) {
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
        int hashCode = this.f9687a.hashCode() * 31;
        String str = this.b;
        int i14 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a2 = ra3.a(this.d, (this.c.hashCode() + ((hashCode + i) * 31)) * 31, 31);
        Bitmap bitmap = this.e;
        if (bitmap == null) {
            i2 = 0;
        } else {
            i2 = bitmap.hashCode();
        }
        int a3 = l65.a(this.f, (a2 + i2) * 31, 31);
        rwn rwn = this.g;
        if (rwn == null) {
            i3 = 0;
        } else {
            i3 = rwn.hashCode();
        }
        int a4 = l65.a(this.i, l65.a(this.h, (a3 + i3) * 31, 31), 31);
        List<rwn> list = this.j;
        if (list == null) {
            i4 = 0;
        } else {
            i4 = list.hashCode();
        }
        int i15 = (a4 + i4) * 31;
        List<qxn> list2 = this.k;
        if (list2 == null) {
            i5 = 0;
        } else {
            i5 = list2.hashCode();
        }
        int a5 = l65.a(this.m, rd5.a(this.l, (i15 + i5) * 31, 31), 31);
        List<oxn> list3 = this.n;
        if (list3 == null) {
            i6 = 0;
        } else {
            i6 = list3.hashCode();
        }
        int i16 = (a5 + i6) * 31;
        oxn oxn = this.o;
        if (oxn == null) {
            i7 = 0;
        } else {
            i7 = oxn.hashCode();
        }
        int a6 = l65.a(this.q, l65.a(this.p, (i16 + i7) * 31, 31), 31);
        List<pwn> list4 = this.r;
        if (list4 == null) {
            i8 = 0;
        } else {
            i8 = list4.hashCode();
        }
        int i17 = (a6 + i8) * 31;
        rde rde = this.s;
        if (rde == null) {
            i9 = 0;
        } else {
            i9 = rde.hashCode();
        }
        int i18 = (i17 + i9) * 31;
        vsn vsn = this.t;
        if (vsn == null) {
            i10 = 0;
        } else {
            i10 = vsn.hashCode();
        }
        int i19 = (i18 + i10) * 31;
        Bitmap bitmap2 = this.u;
        if (bitmap2 == null) {
            i11 = 0;
        } else {
            i11 = bitmap2.hashCode();
        }
        int i20 = (i19 + i11) * 31;
        Size size = this.v;
        if (size == null) {
            i12 = 0;
        } else {
            i12 = size.hashCode();
        }
        int i21 = (i20 + i12) * 31;
        AppUiResponder.b bVar = this.w;
        if (bVar == null) {
            i13 = 0;
        } else {
            i13 = bVar.hashCode();
        }
        int i22 = (i21 + i13) * 31;
        List<String> list5 = this.x;
        if (list5 != null) {
            i14 = list5.hashCode();
        }
        return Boolean.hashCode(this.z) + rd5.a(this.y, (i22 + i14) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkPersonalizedEditUiBean(id=");
        sb.append(this.f9687a);
        sb.append(", watermarkStyleId=");
        sb.append(this.b);
        sb.append(", frameBackgroundColor=");
        sb.append(this.c);
        sb.append(", styleSupportBgColors=");
        sb.append(this.d);
        sb.append(", colorfulBgBitmap=");
        sb.append(this.e);
        sb.append(", deletePosition=");
        sb.append(this.f);
        sb.append(", addPictureItem=");
        sb.append(this.g);
        sb.append(", picSelectedPosition=");
        sb.append(this.h);
        sb.append(", textSelectedPosition=");
        sb.append(this.i);
        sb.append(", pictureEditList=");
        sb.append(this.j);
        sb.append(", textureEditList=");
        sb.append(this.k);
        sb.append(", isAllSolidColor=");
        sb.append(this.l);
        sb.append(", textureSelectedPosition=");
        sb.append(this.m);
        sb.append(", textEditList=");
        sb.append(this.n);
        sb.append(", customTextItem=");
        sb.append(this.o);
        sb.append(", compositionSelectedPosition=");
        sb.append(this.p);
        sb.append(", compositionTextSize=");
        sb.append(this.q);
        sb.append(", compositionEditList=");
        sb.append(this.r);
        sb.append(", operatingAnimatorUpdater=");
        sb.append(this.s);
        sb.append(", changeJson=");
        sb.append(this.t);
        sb.append(", cameraPreviewBitmap=");
        sb.append(this.u);
        sb.append(", cameraPreviewSize=");
        sb.append(this.v);
        sb.append(", appUiConfig=");
        sb.append(this.w);
        sb.append(", greetings=");
        sb.append(this.x);
        sb.append(", isFromWatermarkPersonalizedEdit=");
        sb.append(this.y);
        sb.append(", addWatermarkUnderway=");
        return lg2.c(sb, this.z, ')');
    }

    public rxn(WatermarkPersonalizedEditUiBeanId watermarkPersonalizedEditUiBeanId, int i) {
        watermarkPersonalizedEditUiBeanId = (i & 1) != 0 ? WatermarkPersonalizedEditUiBeanId.NONE : watermarkPersonalizedEditUiBeanId;
        FrameBackgroundColor frameBackgroundColor = (i & 4) != 0 ? FrameBackgroundColor.WHITE : null;
        ArrayList arrayList = (i & 8) != 0 ? new ArrayList() : null;
        int i2 = -1;
        int i3 = (i & 32) != 0 ? -1 : 0;
        int i4 = (i & 128) != 0 ? -1 : 0;
        int i5 = (i & 256) != 0 ? -1 : 0;
        i2 = (i & 4096) == 0 ? 0 : i2;
        int i6 = (32768 & i) != 0 ? 3 : 0;
        boolean z = true;
        int i7 = (65536 & i) != 0 ? 1 : 0;
        z = (i & CastModeFlagInfo.MODE_SINGLE_APP_CAST) == 0 ? false : z;
        Intrinsics.checkNotNullParameter(watermarkPersonalizedEditUiBeanId, "id");
        Intrinsics.checkNotNullParameter(frameBackgroundColor, "frameBackgroundColor");
        Intrinsics.checkNotNullParameter(arrayList, "styleSupportBgColors");
        this.f9687a = watermarkPersonalizedEditUiBeanId;
        this.b = null;
        this.c = frameBackgroundColor;
        this.d = arrayList;
        this.e = null;
        this.f = i3;
        this.g = null;
        this.h = i4;
        this.i = i5;
        this.j = null;
        this.k = null;
        this.l = false;
        this.m = i2;
        this.n = null;
        this.o = null;
        this.p = i6;
        this.q = i7;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = null;
        this.y = false;
        this.z = z;
    }
}
