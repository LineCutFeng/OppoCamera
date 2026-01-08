package com.oplus.aiunit.vision;

import android.util.Size;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.gallery.photoeditor.editingvvm.watermark.WatermarkUiBeanId;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkUiBean.kt */
/* loaded from: classes10.dex */
public final class w0o {
    public boolean A;

    /* renamed from: a  reason: collision with root package name */
    public WatermarkUiBeanId f11517a;
    public boolean b;
    public final String c;
    public final int d;
    public final int e;
    public final String f;
    public final boolean g;
    public final int h;
    public final int i;
    public final String j;
    public final int k;
    public final int l;
    public final int m;
    public boolean n;
    public jsn o;
    public final Size p;
    public List<sl6> q;
    public List<sl6> r;
    public List<sl6> s;
    public List<sl6> t;
    public ArrayList<tyl> u;
    public ArrayList<tyl> v;
    public final int w;
    public final int x;
    public boolean y;
    public boolean z;

    public w0o() {
        this(null, null, 0, 0, null, false, 0, 0, null, 0, 0, 0, 0, 0, false, false, false, 134217727);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0o)) {
            return false;
        }
        w0o w0o = (w0o) obj;
        if (this.f11517a == w0o.f11517a && this.b == w0o.b && Intrinsics.areEqual(this.c, w0o.c) && this.d == w0o.d && this.e == w0o.e && Intrinsics.areEqual(this.f, w0o.f) && this.g == w0o.g && this.h == w0o.h && this.i == w0o.i && Intrinsics.areEqual(this.j, w0o.j) && this.k == w0o.k && this.l == w0o.l && this.m == w0o.m && this.n == w0o.n && Intrinsics.areEqual(this.o, w0o.o) && Intrinsics.areEqual(this.p, w0o.p) && Intrinsics.areEqual(this.q, w0o.q) && Intrinsics.areEqual(this.r, w0o.r) && Intrinsics.areEqual(this.s, w0o.s) && Intrinsics.areEqual(this.t, w0o.t) && Intrinsics.areEqual(this.u, w0o.u) && Intrinsics.areEqual(this.v, w0o.v) && this.w == w0o.w && this.x == w0o.x && this.y == w0o.y && this.z == w0o.z && this.A == w0o.A) {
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
        int a2 = rd5.a(this.b, this.f11517a.hashCode() * 31, 31);
        int i11 = 0;
        String str = this.c;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a3 = l65.a(this.e, l65.a(this.d, (a2 + i) * 31, 31), 31);
        String str2 = this.f;
        if (str2 == null) {
            i2 = 0;
        } else {
            i2 = str2.hashCode();
        }
        int a4 = l65.a(this.i, l65.a(this.h, rd5.a(this.g, (a3 + i2) * 31, 31), 31), 31);
        String str3 = this.j;
        if (str3 == null) {
            i3 = 0;
        } else {
            i3 = str3.hashCode();
        }
        int a5 = rd5.a(this.n, l65.a(this.m, l65.a(this.l, l65.a(this.k, (a4 + i3) * 31, 31), 31), 31), 31);
        jsn jsn = this.o;
        if (jsn == null) {
            i4 = 0;
        } else {
            i4 = jsn.hashCode();
        }
        int i12 = (a5 + i4) * 31;
        Size size = this.p;
        if (size == null) {
            i5 = 0;
        } else {
            i5 = size.hashCode();
        }
        int i13 = (i12 + i5) * 31;
        List<sl6> list = this.q;
        if (list == null) {
            i6 = 0;
        } else {
            i6 = list.hashCode();
        }
        int i14 = (i13 + i6) * 31;
        List<sl6> list2 = this.r;
        if (list2 == null) {
            i7 = 0;
        } else {
            i7 = list2.hashCode();
        }
        int i15 = (i14 + i7) * 31;
        List<sl6> list3 = this.s;
        if (list3 == null) {
            i8 = 0;
        } else {
            i8 = list3.hashCode();
        }
        int i16 = (i15 + i8) * 31;
        List<sl6> list4 = this.t;
        if (list4 == null) {
            i9 = 0;
        } else {
            i9 = list4.hashCode();
        }
        int i17 = (i16 + i9) * 31;
        ArrayList<tyl> arrayList = this.u;
        if (arrayList == null) {
            i10 = 0;
        } else {
            i10 = arrayList.hashCode();
        }
        int i18 = (i17 + i10) * 31;
        ArrayList<tyl> arrayList2 = this.v;
        if (arrayList2 != null) {
            i11 = arrayList2.hashCode();
        }
        return Boolean.hashCode(this.A) + rd5.a(this.z, rd5.a(this.y, l65.a(this.x, l65.a(this.w, (i18 + i11) * 31, 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkUiBean(id=");
        sb.append(this.f11517a);
        sb.append(", needShowPrivacyDialog=");
        sb.append(this.b);
        sb.append(", privacyContentText=");
        sb.append(this.c);
        sb.append(", privacyLastSelectPosition=");
        sb.append(this.d);
        sb.append(", springLastSelectPosition=");
        sb.append(this.e);
        sb.append(", springCustomInfo=");
        sb.append(this.f);
        sb.append(", springOnlySave=");
        sb.append(this.g);
        sb.append(", iconSelectedViewId=");
        sb.append(this.h);
        sb.append(", iconSelectedPosition=");
        sb.append(this.i);
        sb.append(", normalCustomInfo=");
        sb.append(this.j);
        sb.append(", iconUnselectedViewId=");
        sb.append(this.k);
        sb.append(", iconUnselectedPosition=");
        sb.append(this.l);
        sb.append(", iconClickViewId=");
        sb.append(this.m);
        sb.append(", isSupportFormatForHassel=");
        sb.append(this.n);
        sb.append(", currentWatermarkInfo=");
        sb.append(this.o);
        sb.append(", textureSize=");
        sb.append(this.p);
        sb.append(", watermarkTypeList=");
        sb.append(this.q);
        sb.append(", displayInfoMenuData=");
        sb.append(this.r);
        sb.append(", privacyWatermarkMenuData=");
        sb.append(this.s);
        sb.append(", springWatermarkMenuData=");
        sb.append(this.t);
        sb.append(", positionMenuDate=");
        sb.append(this.u);
        sb.append(", fontSizeMenuDate=");
        sb.append(this.v);
        sb.append(", springItemIndex=");
        sb.append(this.w);
        sb.append(", springItemTextId=");
        sb.append(this.x);
        sb.append(", isNormalListVisible=");
        sb.append(this.y);
        sb.append(", isNormalWatermarkVisible=");
        sb.append(this.z);
        sb.append(", isDefaultNormalWatermark=");
        return lg2.c(sb, this.A, ')');
    }

    public w0o(WatermarkUiBeanId watermarkUiBeanId, String str, int i, int i2, String str2, boolean z, int i3, int i4, String str3, int i5, int i6, int i7, int i8, int i9, boolean z2, boolean z3, boolean z4, int i10) {
        WatermarkUiBeanId watermarkUiBeanId2 = (i10 & 1) != 0 ? WatermarkUiBeanId.NONE : watermarkUiBeanId;
        String str4 = (i10 & 4) != 0 ? null : str;
        int i11 = (i10 & 8) != 0 ? 0 : i;
        int i12 = (i10 & 16) != 0 ? 0 : i2;
        String str5 = (i10 & 32) != 0 ? null : str2;
        boolean z5 = (i10 & 64) != 0 ? true : z;
        int i13 = (i10 & 128) != 0 ? 0 : i3;
        int i14 = (i10 & 256) != 0 ? 0 : i4;
        String str6 = (i10 & 512) != 0 ? null : str3;
        int i15 = (i10 & 1024) != 0 ? 0 : i5;
        int i16 = (i10 & 2048) != 0 ? 0 : i6;
        int i17 = (i10 & 4096) != 0 ? 0 : i7;
        int i18 = (i10 & 4194304) != 0 ? -1 : i8;
        int i19 = (i10 & 8388608) != 0 ? 0 : i9;
        boolean z6 = (i10 & 16777216) != 0 ? false : z2;
        boolean z7 = (i10 & CastModeFlagInfo.MODE_SINGLE_APP_CAST) != 0 ? false : z3;
        boolean z8 = (i10 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? true : z4;
        Intrinsics.checkNotNullParameter(watermarkUiBeanId2, "id");
        this.f11517a = watermarkUiBeanId2;
        this.b = false;
        this.c = str4;
        this.d = i11;
        this.e = i12;
        this.f = str5;
        this.g = z5;
        this.h = i13;
        this.i = i14;
        this.j = str6;
        this.k = i15;
        this.l = i16;
        this.m = i17;
        this.n = false;
        this.o = null;
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = i18;
        this.x = i19;
        this.y = z6;
        this.z = z7;
        this.A = z8;
    }
}
