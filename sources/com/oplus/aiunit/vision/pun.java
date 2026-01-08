package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.util.Size;
import com.oplus.gallery.business_lib.template.editor.data.ItemStatus;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterUiBeanId;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;

/* compiled from: WatermarkMasterUIBean.kt */
/* loaded from: classes10.dex */
public final class pun {
    public String A;
    public String B;
    public boolean C;
    public final boolean D;

    /* renamed from: a  reason: collision with root package name */
    public WatermarkMasterUiBeanId f8696a;
    public boolean b;
    public boolean c;
    public final String d;
    public final int e;
    public Boolean f;
    public jsn g;
    public final Size h;
    public final int i;
    public final int j;
    public List<r0o> k;
    public List<pzn> l;
    public List<sl6> m;
    public final v90 n;
    public String o;
    public String p;
    public String q;
    public ItemStatus r;
    public float s;
    public final String t;
    public Bitmap u;
    public final Size v;
    public final AppUiResponder.b w;
    public String x;
    public String y;
    public String z;

    public pun() {
        this(null, null, 0, 0, null, null, null, null, false, LockFreeTaskQueueCore.MAX_CAPACITY_MASK);
    }

    public static pun a(pun pun) {
        WatermarkMasterUiBeanId watermarkMasterUiBeanId = pun.f8696a;
        boolean z = pun.b;
        boolean z2 = pun.c;
        String str = pun.d;
        int i = pun.e;
        Boolean bool = pun.f;
        jsn jsn = pun.g;
        Size size = pun.h;
        int i2 = pun.i;
        int i3 = pun.j;
        List<r0o> list = pun.k;
        List<pzn> list2 = pun.l;
        List<sl6> list3 = pun.m;
        v90 v90 = pun.n;
        String str2 = pun.o;
        String str3 = pun.p;
        String str4 = pun.q;
        ItemStatus itemStatus = pun.r;
        float f = pun.s;
        String str5 = pun.t;
        Bitmap bitmap = pun.u;
        Size size2 = pun.v;
        AppUiResponder.b bVar = pun.w;
        String str6 = pun.x;
        String str7 = pun.y;
        String str8 = pun.z;
        String str9 = pun.A;
        String str10 = pun.B;
        boolean z3 = pun.C;
        boolean z4 = pun.D;
        Intrinsics.checkNotNullParameter(watermarkMasterUiBeanId, "id");
        Intrinsics.checkNotNullParameter(itemStatus, "watermarkStyleStatus");
        return new pun(watermarkMasterUiBeanId, z, z2, str, i, bool, jsn, size, i2, i3, list, list2, list3, v90, str2, str3, str4, itemStatus, f, str5, bitmap, size2, bVar, str6, str7, str8, str9, str10, z3, z4);
    }

    public final void b(WatermarkMasterUiBeanId watermarkMasterUiBeanId) {
        Intrinsics.checkNotNullParameter(watermarkMasterUiBeanId, "<set-?>");
        this.f8696a = watermarkMasterUiBeanId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pun)) {
            return false;
        }
        pun pun = (pun) obj;
        if (this.f8696a == pun.f8696a && this.b == pun.b && this.c == pun.c && Intrinsics.areEqual(this.d, pun.d) && this.e == pun.e && Intrinsics.areEqual(this.f, pun.f) && Intrinsics.areEqual(this.g, pun.g) && Intrinsics.areEqual(this.h, pun.h) && this.i == pun.i && this.j == pun.j && Intrinsics.areEqual(this.k, pun.k) && Intrinsics.areEqual(this.l, pun.l) && Intrinsics.areEqual(this.m, pun.m) && Intrinsics.areEqual(this.n, pun.n) && Intrinsics.areEqual(this.o, pun.o) && Intrinsics.areEqual(this.p, pun.p) && Intrinsics.areEqual(this.q, pun.q) && this.r == pun.r && Float.compare(this.s, pun.s) == 0 && Intrinsics.areEqual(this.t, pun.t) && Intrinsics.areEqual(this.u, pun.u) && Intrinsics.areEqual(this.v, pun.v) && Intrinsics.areEqual(this.w, pun.w) && Intrinsics.areEqual(this.x, pun.x) && Intrinsics.areEqual(this.y, pun.y) && Intrinsics.areEqual(this.z, pun.z) && Intrinsics.areEqual(this.A, pun.A) && Intrinsics.areEqual(this.B, pun.B) && this.C == pun.C && this.D == pun.D) {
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
        int i17;
        int i18;
        int i19;
        int a2 = rd5.a(this.c, rd5.a(this.b, this.f8696a.hashCode() * 31, 31), 31);
        int i20 = 0;
        String str = this.d;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int a3 = l65.a(this.e, (a2 + i) * 31, 31);
        Boolean bool = this.f;
        if (bool == null) {
            i2 = 0;
        } else {
            i2 = bool.hashCode();
        }
        int i21 = (a3 + i2) * 31;
        jsn jsn = this.g;
        if (jsn == null) {
            i3 = 0;
        } else {
            i3 = jsn.hashCode();
        }
        int i22 = (i21 + i3) * 31;
        Size size = this.h;
        if (size == null) {
            i4 = 0;
        } else {
            i4 = size.hashCode();
        }
        int a4 = l65.a(this.j, l65.a(this.i, (i22 + i4) * 31, 31), 31);
        List<r0o> list = this.k;
        if (list == null) {
            i5 = 0;
        } else {
            i5 = list.hashCode();
        }
        int i23 = (a4 + i5) * 31;
        List<pzn> list2 = this.l;
        if (list2 == null) {
            i6 = 0;
        } else {
            i6 = list2.hashCode();
        }
        int i24 = (i23 + i6) * 31;
        List<sl6> list3 = this.m;
        if (list3 == null) {
            i7 = 0;
        } else {
            i7 = list3.hashCode();
        }
        int i25 = (i24 + i7) * 31;
        v90 v90 = this.n;
        if (v90 == null) {
            i8 = 0;
        } else {
            i8 = v90.hashCode();
        }
        int i26 = (i25 + i8) * 31;
        String str2 = this.o;
        if (str2 == null) {
            i9 = 0;
        } else {
            i9 = str2.hashCode();
        }
        int i27 = (i26 + i9) * 31;
        String str3 = this.p;
        if (str3 == null) {
            i10 = 0;
        } else {
            i10 = str3.hashCode();
        }
        int i28 = (i27 + i10) * 31;
        String str4 = this.q;
        if (str4 == null) {
            i11 = 0;
        } else {
            i11 = str4.hashCode();
        }
        int a5 = ym4.a(this.s, (this.r.hashCode() + ((i28 + i11) * 31)) * 31, 31);
        String str5 = this.t;
        if (str5 == null) {
            i12 = 0;
        } else {
            i12 = str5.hashCode();
        }
        int i29 = (a5 + i12) * 31;
        Bitmap bitmap = this.u;
        if (bitmap == null) {
            i13 = 0;
        } else {
            i13 = bitmap.hashCode();
        }
        int i30 = (i29 + i13) * 31;
        Size size2 = this.v;
        if (size2 == null) {
            i14 = 0;
        } else {
            i14 = size2.hashCode();
        }
        int i31 = (i30 + i14) * 31;
        AppUiResponder.b bVar = this.w;
        if (bVar == null) {
            i15 = 0;
        } else {
            i15 = bVar.hashCode();
        }
        int i32 = (i31 + i15) * 31;
        String str6 = this.x;
        if (str6 == null) {
            i16 = 0;
        } else {
            i16 = str6.hashCode();
        }
        int i33 = (i32 + i16) * 31;
        String str7 = this.y;
        if (str7 == null) {
            i17 = 0;
        } else {
            i17 = str7.hashCode();
        }
        int i34 = (i33 + i17) * 31;
        String str8 = this.z;
        if (str8 == null) {
            i18 = 0;
        } else {
            i18 = str8.hashCode();
        }
        int i35 = (i34 + i18) * 31;
        String str9 = this.A;
        if (str9 == null) {
            i19 = 0;
        } else {
            i19 = str9.hashCode();
        }
        int i36 = (i35 + i19) * 31;
        String str10 = this.B;
        if (str10 != null) {
            i20 = str10.hashCode();
        }
        return Boolean.hashCode(this.D) + rd5.a(this.C, (i36 + i20) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkMasterUIBean(id=");
        sb.append(this.f8696a);
        sb.append(", needShowPrivacyDialog=");
        sb.append(this.b);
        sb.append(", needShowRestrictType=");
        sb.append(this.c);
        sb.append(", privacyContentText=");
        sb.append(this.d);
        sb.append(", privacyLastSelectPosition=");
        sb.append(this.e);
        sb.append(", isSupportFormatForHassel=");
        sb.append(this.f);
        sb.append(", currentWatermarkInfo=");
        sb.append(this.g);
        sb.append(", textureSize=");
        sb.append(this.h);
        sb.append(", selectTypeId=");
        sb.append(this.i);
        sb.append(", animType=");
        sb.append(this.j);
        sb.append(", watermarkTypeListViewData=");
        sb.append(this.k);
        sb.append(", watermarkStyleListViewData=");
        sb.append(this.l);
        sb.append(", privacyWatermarkListViewData=");
        sb.append(this.m);
        sb.append(", watermarkCameraResult=");
        sb.append(this.n);
        sb.append(", watermarkStyleId=");
        sb.append(this.o);
        sb.append(", seriesId=");
        sb.append(this.p);
        sb.append(", typeButtonId=");
        sb.append(this.q);
        sb.append(", watermarkStyleStatus=");
        sb.append(this.r);
        sb.append(", watermarkStyleProgress=");
        sb.append(this.s);
        sb.append(", videoStyleId=");
        sb.append(this.t);
        sb.append(", cameraPreviewBitmap=");
        sb.append(this.u);
        sb.append(", cameraPreviewSize=");
        sb.append(this.v);
        sb.append(", appUiConfig=");
        sb.append(this.w);
        sb.append(", applyStyleId=");
        sb.append(this.x);
        sb.append(", restrictTitle=");
        sb.append(this.y);
        sb.append(", restrictDescription=");
        sb.append(this.z);
        sb.append(", restrictDescription1=");
        sb.append(this.A);
        sb.append(", restrictDescription2=");
        sb.append(this.B);
        sb.append(", isFromWatermarkDownloadLoader=");
        sb.append(this.C);
        sb.append(", needMergeUserConfig=");
        return lg2.c(sb, this.D, ')');
    }

    public pun(WatermarkMasterUiBeanId watermarkMasterUiBeanId, boolean z, boolean z2, String str, int i, Boolean bool, jsn jsn, Size size, int i2, int i3, List<r0o> list, List<pzn> list2, List<sl6> list3, v90 v90, String str2, String str3, String str4, ItemStatus itemStatus, float f, String str5, Bitmap bitmap, Size size2, AppUiResponder.b bVar, String str6, String str7, String str8, String str9, String str10, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(watermarkMasterUiBeanId, "id");
        Intrinsics.checkNotNullParameter(itemStatus, "watermarkStyleStatus");
        this.f8696a = watermarkMasterUiBeanId;
        this.b = z;
        this.c = z2;
        this.d = str;
        this.e = i;
        this.f = bool;
        this.g = jsn;
        this.h = size;
        this.i = i2;
        this.j = i3;
        this.k = list;
        this.l = list2;
        this.m = list3;
        this.n = v90;
        this.o = str2;
        this.p = str3;
        this.q = str4;
        this.r = itemStatus;
        this.s = f;
        this.t = str5;
        this.u = bitmap;
        this.v = size2;
        this.w = bVar;
        this.x = str6;
        this.y = str7;
        this.z = str8;
        this.A = str9;
        this.B = str10;
        this.C = z3;
        this.D = z4;
    }

    public /* synthetic */ pun(WatermarkMasterUiBeanId watermarkMasterUiBeanId, String str, int i, int i2, String str2, ItemStatus itemStatus, String str3, String str4, boolean z, int i3) {
        this((i3 & 1) != 0 ? WatermarkMasterUiBeanId.NONE : watermarkMasterUiBeanId, false, false, (i3 & 8) != 0 ? null : str, (i3 & 16) != 0 ? 0 : i, null, null, null, (i3 & 256) != 0 ? 0 : i2, (i3 & 512) != 0 ? -1 : 0, null, null, null, null, (i3 & 16384) != 0 ? null : str2, null, null, (131072 & i3) != 0 ? ItemStatus.DEFAULT : itemStatus, 0.0f, (524288 & i3) != 0 ? null : str3, null, null, null, (8388608 & i3) != 0 ? null : str4, (16777216 & i3) != 0 ? "" : null, (33554432 & i3) != 0 ? "" : null, (67108864 & i3) != 0 ? "" : null, (134217728 & i3) != 0 ? "" : null, false, (i3 & 536870912) != 0 ? false : z);
    }
}
