package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.FrameBackgroundColor;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.ChangeBackgroundType;
import com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.EditAction;
import com.oplus.ocs.ipu.watermark.masterwatermark.MasterWatermarkJsonReader;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkPersonalizedEditUiBean.kt */
/* loaded from: classes10.dex */
public final class vsn {

    /* renamed from: a  reason: collision with root package name */
    public final Integer f11405a;
    public final EditAction b;
    public final Integer c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public final Integer h;
    public final Integer i;
    public final FrameBackgroundColor j;
    public final String k;
    public final String l;
    public final String m;
    public final String n;
    public final ChangeBackgroundType o;
    public final List<String> p;
    public final Integer q;
    public final List<Float> r;
    public final List<Float> s;
    public final List<rxn> t;

    public vsn() {
        throw null;
    }

    public vsn(Integer num, EditAction editAction, Integer num2, String str, String str2, String str3, Integer num3, Integer num4, FrameBackgroundColor frameBackgroundColor, String str4, String str5, String str6, ChangeBackgroundType changeBackgroundType, List list, Integer num5, List list2, List list3, ArrayList arrayList, int i) {
        Integer num6 = (i & 1) != 0 ? null : num;
        Integer num7 = (i & 4) != 0 ? null : num2;
        String str7 = "";
        String str8 = (i & 8) != 0 ? str7 : str;
        str7 = (i & 16) == 0 ? str2 : str7;
        String str9 = (i & 32) != 0 ? null : str3;
        Integer num8 = (i & 128) != 0 ? null : num3;
        Integer num9 = (i & 256) != 0 ? null : num4;
        FrameBackgroundColor frameBackgroundColor2 = (i & 512) != 0 ? null : frameBackgroundColor;
        String str10 = (i & 2048) != 0 ? null : str4;
        String str11 = (i & 4096) != 0 ? null : str5;
        String str12 = (i & 8192) != 0 ? null : str6;
        ChangeBackgroundType changeBackgroundType2 = (i & 16384) != 0 ? ChangeBackgroundType.DEFAULT : changeBackgroundType;
        List list4 = (i & 32768) != 0 ? null : list;
        Integer num10 = (i & 65536) != 0 ? null : num5;
        List list5 = (i & 131072) != 0 ? null : list2;
        List list6 = (i & 262144) != 0 ? null : list3;
        ArrayList arrayList2 = (i & 524288) != 0 ? null : arrayList;
        Intrinsics.checkNotNullParameter(editAction, "editAction");
        Intrinsics.checkNotNullParameter(str8, "content");
        Intrinsics.checkNotNullParameter(str7, MasterWatermarkJsonReader.ElementContentChild.AI_CONTENT);
        Intrinsics.checkNotNullParameter(changeBackgroundType2, "changeBackgroundType");
        this.f11405a = num6;
        this.b = editAction;
        this.c = num7;
        this.d = str8;
        this.e = str7;
        this.f = str9;
        this.g = null;
        this.h = num8;
        this.i = num9;
        this.j = frameBackgroundColor2;
        this.k = null;
        this.l = str10;
        this.m = str11;
        this.n = str12;
        this.o = changeBackgroundType2;
        this.p = list4;
        this.q = num10;
        this.r = list5;
        this.s = list6;
        this.t = arrayList2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vsn)) {
            return false;
        }
        vsn vsn = (vsn) obj;
        if (Intrinsics.areEqual(this.f11405a, vsn.f11405a) && this.b == vsn.b && Intrinsics.areEqual(this.c, vsn.c) && Intrinsics.areEqual(this.d, vsn.d) && Intrinsics.areEqual(this.e, vsn.e) && Intrinsics.areEqual(this.f, vsn.f) && Intrinsics.areEqual(this.g, vsn.g) && Intrinsics.areEqual(this.h, vsn.h) && Intrinsics.areEqual(this.i, vsn.i) && this.j == vsn.j && Intrinsics.areEqual(this.k, vsn.k) && Intrinsics.areEqual(this.l, vsn.l) && Intrinsics.areEqual(this.m, vsn.m) && Intrinsics.areEqual(this.n, vsn.n) && this.o == vsn.o && Intrinsics.areEqual(this.p, vsn.p) && Intrinsics.areEqual(this.q, vsn.q) && Intrinsics.areEqual(this.r, vsn.r) && Intrinsics.areEqual(this.s, vsn.s) && Intrinsics.areEqual(this.t, vsn.t)) {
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
        int i16 = 0;
        Integer num = this.f11405a;
        if (num == null) {
            i = 0;
        } else {
            i = num.hashCode();
        }
        int hashCode = (this.b.hashCode() + (i * 31)) * 31;
        Integer num2 = this.c;
        if (num2 == null) {
            i2 = 0;
        } else {
            i2 = num2.hashCode();
        }
        int b = nl.b(this.e, nl.b(this.d, (hashCode + i2) * 31, 31), 31);
        String str = this.f;
        if (str == null) {
            i3 = 0;
        } else {
            i3 = str.hashCode();
        }
        int i17 = (b + i3) * 31;
        String str2 = this.g;
        if (str2 == null) {
            i4 = 0;
        } else {
            i4 = str2.hashCode();
        }
        int i18 = (i17 + i4) * 31;
        Integer num3 = this.h;
        if (num3 == null) {
            i5 = 0;
        } else {
            i5 = num3.hashCode();
        }
        int i19 = (i18 + i5) * 31;
        Integer num4 = this.i;
        if (num4 == null) {
            i6 = 0;
        } else {
            i6 = num4.hashCode();
        }
        int i20 = (i19 + i6) * 31;
        FrameBackgroundColor frameBackgroundColor = this.j;
        if (frameBackgroundColor == null) {
            i7 = 0;
        } else {
            i7 = frameBackgroundColor.hashCode();
        }
        int i21 = (i20 + i7) * 31;
        String str3 = this.k;
        if (str3 == null) {
            i8 = 0;
        } else {
            i8 = str3.hashCode();
        }
        int i22 = (i21 + i8) * 31;
        String str4 = this.l;
        if (str4 == null) {
            i9 = 0;
        } else {
            i9 = str4.hashCode();
        }
        int i23 = (i22 + i9) * 31;
        String str5 = this.m;
        if (str5 == null) {
            i10 = 0;
        } else {
            i10 = str5.hashCode();
        }
        int i24 = (i23 + i10) * 31;
        String str6 = this.n;
        if (str6 == null) {
            i11 = 0;
        } else {
            i11 = str6.hashCode();
        }
        int hashCode2 = (this.o.hashCode() + ((i24 + i11) * 31)) * 31;
        List<String> list = this.p;
        if (list == null) {
            i12 = 0;
        } else {
            i12 = list.hashCode();
        }
        int i25 = (hashCode2 + i12) * 31;
        Integer num5 = this.q;
        if (num5 == null) {
            i13 = 0;
        } else {
            i13 = num5.hashCode();
        }
        int i26 = (i25 + i13) * 31;
        List<Float> list2 = this.r;
        if (list2 == null) {
            i14 = 0;
        } else {
            i14 = list2.hashCode();
        }
        int i27 = (i26 + i14) * 31;
        List<Float> list3 = this.s;
        if (list3 == null) {
            i15 = 0;
        } else {
            i15 = list3.hashCode();
        }
        int i28 = (i27 + i15) * 31;
        List<rxn> list4 = this.t;
        if (list4 != null) {
            i16 = list4.hashCode();
        }
        return i28 + i16;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkJson(itemId=");
        sb.append(this.f11405a);
        sb.append(", editAction=");
        sb.append(this.b);
        sb.append(", textSourceType=");
        sb.append(this.c);
        sb.append(", content=");
        sb.append(this.d);
        sb.append(", aiContent=");
        sb.append(this.e);
        sb.append(", logoBitmap=");
        sb.append(this.f);
        sb.append(", bitmapResId=");
        sb.append(this.g);
        sb.append(", position=");
        sb.append(this.h);
        sb.append(", textSize=");
        sb.append(this.i);
        sb.append(", backgroundColor=");
        sb.append(this.j);
        sb.append(", styleName=");
        sb.append(this.k);
        sb.append(", color=");
        sb.append(this.l);
        sb.append(", colorP3=");
        sb.append(this.m);
        sb.append(", textureResPath=");
        sb.append(this.n);
        sb.append(", changeBackgroundType=");
        sb.append(this.o);
        sb.append(", colors=");
        sb.append(this.p);
        sb.append(", gradientOrientation=");
        sb.append(this.q);
        sb.append(", gradientPositions=");
        sb.append(this.r);
        sb.append(", coordinateArray=");
        sb.append(this.s);
        sb.append(", themeEditBeanList=");
        return irl.a(sb, this.t, ')');
    }
}
