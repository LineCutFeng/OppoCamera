package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Typeface;
import android.util.Size;
import com.oplus.gallery.framework.abilities.watermark.file.WatermarkPattern;
import com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle;
import java.util.Iterator;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class jsn {
    public static final a n = new a();
    public static nwn o;

    /* renamed from: a  reason: collision with root package name */
    public final rpn f6031a;
    public final nwn b;
    public final qpn c;
    public final Size d;
    public final opn e;
    public final c4i f;
    public final lgi g;
    public final k4l h;
    public final Typeface i;
    public final t90 j;
    public final v90 k;
    public final boolean l;
    public final boolean m;

    /* compiled from: WatermarkInfo.kt */
    /* loaded from: classes9.dex */
    public static final class a {
        public static boolean a(JSONArray jSONArray, JSONArray jSONArray2) {
            if (jSONArray == null && jSONArray2 == null) {
                return true;
            }
            if ((jSONArray == null && jSONArray2 != null) || ((jSONArray != null && jSONArray2 == null) || jSONArray == null || jSONArray2 == null || jSONArray.length() != jSONArray2.length())) {
                return false;
            }
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                Object obj = jSONArray.get(i);
                Object obj2 = jSONArray2.get(i);
                if (!(obj instanceof JSONObject) || !(obj2 instanceof JSONObject)) {
                    if (!(obj instanceof JSONArray) || !(obj2 instanceof JSONArray)) {
                        if (!Intrinsics.areEqual(obj, obj2)) {
                            return false;
                        }
                    } else if (!a((JSONArray) obj, (JSONArray) obj2)) {
                        return false;
                    }
                } else if (!b((JSONObject) obj, (JSONObject) obj2)) {
                    return false;
                }
            }
            return true;
        }

        public static boolean b(JSONObject jSONObject, JSONObject jSONObject2) {
            if (jSONObject == null && jSONObject2 == null) {
                return true;
            }
            if ((jSONObject == null && jSONObject2 != null) || ((jSONObject != null && jSONObject2 == null) || jSONObject == null || jSONObject2 == null || jSONObject.length() != jSONObject2.length())) {
                return false;
            }
            Iterator<String> keys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
            while (keys.hasNext()) {
                String next = keys.next();
                if (!jSONObject2.has(next)) {
                    return false;
                }
                Object obj = jSONObject.get(next);
                Object obj2 = jSONObject2.get(next);
                if (!(obj instanceof JSONObject) || !(obj2 instanceof JSONObject)) {
                    if (!(obj instanceof JSONArray) || !(obj2 instanceof JSONArray)) {
                        if (!Intrinsics.areEqual(obj, obj2)) {
                            return false;
                        }
                    } else if (!a((JSONArray) obj, (JSONArray) obj2)) {
                        return false;
                    }
                } else if (!b((JSONObject) obj, (JSONObject) obj2)) {
                    return false;
                }
            }
            return true;
        }

        /* JADX WARNING: Removed duplicated region for block: B:112:0x00fc  */
        /* JADX WARNING: Removed duplicated region for block: B:127:0x011c  */
        /* JADX WARNING: Removed duplicated region for block: B:132:0x0126  */
        /* JADX WARNING: Removed duplicated region for block: B:137:0x0130  */
        /* JADX WARNING: Removed duplicated region for block: B:163:0x0166  */
        /* JADX WARNING: Removed duplicated region for block: B:164:0x0169  */
        /* JADX WARNING: Removed duplicated region for block: B:166:0x016c  */
        /* JADX WARNING: Removed duplicated region for block: B:167:0x016f  */
        /* JADX WARNING: Removed duplicated region for block: B:169:0x0172 A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:171:0x0177  */
        /* JADX WARNING: Removed duplicated region for block: B:172:0x017a  */
        /* JADX WARNING: Removed duplicated region for block: B:174:0x017d  */
        /* JADX WARNING: Removed duplicated region for block: B:175:0x0180  */
        /* JADX WARNING: Removed duplicated region for block: B:178:0x0187  */
        /* JADX WARNING: Removed duplicated region for block: B:189:0x019f  */
        /* JADX WARNING: Removed duplicated region for block: B:190:0x01a2  */
        /* JADX WARNING: Removed duplicated region for block: B:192:0x01a5  */
        /* JADX WARNING: Removed duplicated region for block: B:195:0x01ae A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:199:0x01b6 A[ADDED_TO_REGION] */
        /* JADX WARNING: Removed duplicated region for block: B:205:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public static boolean c(com.oplus.aiunit.vision.jsn r9, com.oplus.aiunit.vision.jsn r10) {
            /*
            // Method dump skipped, instructions count: 449
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jsn.a.c(com.oplus.aiunit.vision.jsn, com.oplus.aiunit.vision.jsn):boolean");
        }
    }

    /* compiled from: WatermarkInfo.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class b {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f6032a;

        static {
            int[] iArr = new int[WatermarkPattern.values().length];
            try {
                iArr[WatermarkPattern.PATTERN_FRAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_STREET.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_LONELY_PLANET.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_COLOR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[WatermarkPattern.PATTERN_SPRING_FESTIVAL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f6032a = iArr;
        }
    }

    public jsn() {
        this(null, null, null, null, null, null, null, null, null, false, 8191);
    }

    public static jsn a(jsn jsn, rpn rpn, nwn nwn, qpn qpn, Size size, opn opn, c4i c4i, lgi lgi, k4l k4l, Typeface typeface, t90 t90, v90 v90, boolean z, int i) {
        rpn rpn2 = (i & 1) != 0 ? jsn.f6031a : rpn;
        nwn nwn2 = (i & 2) != 0 ? jsn.b : nwn;
        qpn qpn2 = (i & 4) != 0 ? jsn.c : qpn;
        Size size2 = (i & 8) != 0 ? jsn.d : size;
        opn opn2 = (i & 16) != 0 ? jsn.e : opn;
        c4i c4i2 = (i & 32) != 0 ? jsn.f : c4i;
        lgi lgi2 = (i & 64) != 0 ? jsn.g : lgi;
        k4l k4l2 = (i & 128) != 0 ? jsn.h : k4l;
        Typeface typeface2 = (i & 256) != 0 ? jsn.i : typeface;
        t90 t902 = (i & 512) != 0 ? jsn.j : t90;
        v90 v902 = (i & 1024) != 0 ? jsn.k : v90;
        boolean z2 = (i & 2048) != 0 ? jsn.l : z;
        boolean z3 = (i & 4096) != 0 ? jsn.m : false;
        jsn.getClass();
        return new jsn(rpn2, nwn2, qpn2, size2, opn2, c4i2, lgi2, k4l2, typeface2, t902, v902, z2, z3);
    }

    public final t90 b() {
        return this.j;
    }

    public final v90 c() {
        return this.k;
    }

    public final nwn d() {
        return this.b;
    }

    public final Size e() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jsn)) {
            return false;
        }
        jsn jsn = (jsn) obj;
        if (Intrinsics.areEqual(this.f6031a, jsn.f6031a) && Intrinsics.areEqual(this.b, jsn.b) && Intrinsics.areEqual(this.c, jsn.c) && Intrinsics.areEqual(this.d, jsn.d) && Intrinsics.areEqual(this.e, jsn.e) && Intrinsics.areEqual(this.f, jsn.f) && Intrinsics.areEqual(this.g, jsn.g) && Intrinsics.areEqual(this.h, jsn.h) && Intrinsics.areEqual(this.i, jsn.i) && Intrinsics.areEqual(this.j, jsn.j) && Intrinsics.areEqual(this.k, jsn.k) && this.l == jsn.l && this.m == jsn.m) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        if (this.b == null || !j() || this.j == null) {
            return false;
        }
        return true;
    }

    public final boolean g() {
        WatermarkPattern watermarkPattern;
        boolean z;
        String str;
        if (j()) {
            t90 t90 = this.j;
            if (t90 == null || (str = t90.b) == null || !WatermarkMasterStyle.Companion.isHasselFrame(str)) {
                return false;
            }
            return true;
        }
        nwn nwn = this.b;
        if (nwn != null) {
            watermarkPattern = nwn.f7819a;
        } else {
            watermarkPattern = null;
        }
        if (watermarkPattern == WatermarkPattern.PATTERN_FRAME) {
            rpn rpn = this.f6031a;
            if (rpn == null || !rpn.f9571a) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        WatermarkPattern watermarkPattern;
        String str;
        if (j()) {
            t90 t90 = this.j;
            if (t90 == null || (str = t90.b) == null || !WatermarkMasterStyle.Companion.isTextStyle(str)) {
                return false;
            }
            return true;
        }
        nwn nwn = this.b;
        if (nwn != null) {
            watermarkPattern = nwn.f7819a;
        } else {
            watermarkPattern = null;
        }
        if (watermarkPattern == WatermarkPattern.PATTERN_NORMAL) {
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
        int i11 = 0;
        rpn rpn = this.f6031a;
        if (rpn == null) {
            i = 0;
        } else {
            i = rpn.hashCode();
        }
        int i12 = i * 31;
        nwn nwn = this.b;
        if (nwn == null) {
            i2 = 0;
        } else {
            i2 = nwn.hashCode();
        }
        int i13 = (i12 + i2) * 31;
        qpn qpn = this.c;
        if (qpn == null) {
            i3 = 0;
        } else {
            i3 = qpn.hashCode();
        }
        int i14 = (i13 + i3) * 31;
        Size size = this.d;
        if (size == null) {
            i4 = 0;
        } else {
            i4 = size.hashCode();
        }
        int i15 = (i14 + i4) * 31;
        opn opn = this.e;
        if (opn == null) {
            i5 = 0;
        } else {
            i5 = opn.hashCode();
        }
        int i16 = (i15 + i5) * 31;
        c4i c4i = this.f;
        if (c4i == null) {
            i6 = 0;
        } else {
            i6 = c4i.hashCode();
        }
        int i17 = (i16 + i6) * 31;
        lgi lgi = this.g;
        if (lgi == null) {
            i7 = 0;
        } else {
            i7 = lgi.hashCode();
        }
        int i18 = (i17 + i7) * 31;
        k4l k4l = this.h;
        if (k4l == null) {
            i8 = 0;
        } else {
            i8 = k4l.hashCode();
        }
        int i19 = (i18 + i8) * 31;
        Typeface typeface = this.i;
        if (typeface == null) {
            i9 = 0;
        } else {
            i9 = typeface.hashCode();
        }
        int i20 = (i19 + i9) * 31;
        t90 t90 = this.j;
        if (t90 == null) {
            i10 = 0;
        } else {
            i10 = t90.hashCode();
        }
        int i21 = (i20 + i10) * 31;
        v90 v90 = this.k;
        if (v90 != null) {
            i11 = v90.hashCode();
        }
        return Boolean.hashCode(this.m) + rd5.a(this.l, (i21 + i11) * 31, 31);
    }

    public final boolean i() {
        if (this.b != null) {
            return true;
        }
        return false;
    }

    public final boolean j() {
        WatermarkPattern watermarkPattern;
        nwn nwn = this.b;
        if (nwn != null) {
            watermarkPattern = nwn.f7819a;
        } else {
            watermarkPattern = null;
        }
        if (watermarkPattern == WatermarkPattern.PATTERN_AI_MASTER) {
            return true;
        }
        return false;
    }

    public final boolean k(String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        String str2;
        String str3;
        boolean z6;
        WatermarkMasterStyle watermarkMasterStyle;
        opn opn = this.e;
        if (opn == null || (str2 = opn.f8158a) == null) {
            str2 = "";
        }
        boolean areEqual = Intrinsics.areEqual(str2, str);
        WatermarkMasterStyle.Companion companion = WatermarkMasterStyle.Companion;
        v90 v90 = this.k;
        if (v90 != null) {
            str3 = v90.b;
        } else {
            str3 = null;
        }
        boolean isBrandSeriesStyle = companion.isBrandSeriesStyle(str3);
        if (v90 == null || (watermarkMasterStyle = v90.d) == null) {
            z6 = true;
        } else {
            z6 = watermarkMasterStyle.isStyleAvailable(z, z2, z3, z4, z5);
        }
        if (v90 == null || ((!areEqual && isBrandSeriesStyle) || !z6)) {
            return false;
        }
        return true;
    }

    public final boolean l() {
        rpn rpn = this.f6031a;
        if (rpn == null || !rpn.f9571a) {
            return false;
        }
        return true;
    }

    public final boolean m(Context context) {
        boolean z;
        boolean z2;
        boolean z3;
        if (context == null) {
            return false;
        }
        opn opn = this.e;
        if (opn == null || !ssn.c(opn, context)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            if (opn == null || !ssn.d(opn, context)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2) {
                if (opn == null || !ssn.e(opn, context)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void n() {
        String str;
        Boolean bool;
        String str2;
        Boolean bool2;
        double[] dArr;
        String str3;
        pjk pjk;
        boolean z;
        WatermarkPattern watermarkPattern;
        StringBuilder sb = new StringBuilder("DeviceName:");
        rpn rpn = this.f6031a;
        if (rpn != null) {
            str = rpn.b;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", IsHasselDevice:");
        if (rpn != null) {
            bool = Boolean.valueOf(rpn.f9571a);
        } else {
            bool = null;
        }
        sb.append(bool);
        sb.append(", Pattern:");
        nwn nwn = this.b;
        if (nwn == null || (watermarkPattern = nwn.f7819a) == null) {
            str2 = null;
        } else {
            str2 = watermarkPattern.name();
        }
        sb.append(str2);
        sb.append(", ShootInfoValid:");
        opn opn = this.e;
        if (opn == null || (pjk = opn.e) == null) {
            bool2 = null;
        } else {
            if (pjk.a().length() > 0) {
                z = true;
            } else {
                z = false;
            }
            bool2 = Boolean.valueOf(z);
        }
        sb.append(bool2);
        sb.append(", LatLngValid:");
        if (opn != null) {
            dArr = opn.f;
        } else {
            dArr = null;
        }
        sb.append(ai8.e(dArr));
        sb.append(", Location:");
        que que = que.b;
        if (opn != null) {
            str3 = opn.c;
        } else {
            str3 = null;
        }
        sb.append(que.a(str3));
        kg8.e("WatermarkInfo", sb.toString(), null);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("WatermarkInfo(");
        String[] strArr = new String[11];
        strArr[0] = "device=" + this.f6031a;
        StringBuilder sb2 = new StringBuilder("params=");
        boolean t = bi8.t();
        opn opn = null;
        nwn nwn = this.b;
        if (!t) {
            if (nwn != null) {
                nwn = nwn.a(nwn, null, false, false, false, null, null, null, 0, Double.NaN, Double.NaN, 1279);
            } else {
                nwn = null;
            }
        }
        sb2.append(nwn);
        strArr[1] = sb2.toString();
        strArr[2] = "customInfo=" + this.c;
        strArr[3] = "photoSize=" + this.d;
        StringBuilder sb3 = new StringBuilder("content=");
        boolean t2 = bi8.t();
        opn opn2 = this.e;
        if (t2) {
            opn = opn2;
        } else if (opn2 != null) {
            opn = opn.a(opn2, null, que.b.a(opn2.c), null, new double[]{Double.NaN, Double.NaN}, null, 27);
        }
        sb3.append(opn);
        strArr[4] = sb3.toString();
        strArr[5] = "privacyWatermarkParams=" + this.f;
        strArr[6] = "realmeWatermarkInfo=" + this.g;
        strArr[7] = "springFestivalParams=" + this.h;
        strArr[8] = "watermarkTextTypeface=" + this.i;
        strArr[9] = "aiWatermarkFileExtendInfo=" + this.j;
        strArr[10] = "aiWatermarkMasterParams=" + this.k;
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt.listOfNotNull((Object[]) strArr), ", ", null, null, 0, null, null, 62, null));
        sb.append(")");
        String sb4 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb4, "toString(...)");
        return sb4;
    }

    public jsn(rpn rpn, nwn nwn, qpn qpn, Size size, opn opn, c4i c4i, lgi lgi, k4l k4l, Typeface typeface, t90 t90, v90 v90, boolean z, boolean z2) {
        this.f6031a = rpn;
        this.b = nwn;
        this.c = qpn;
        this.d = size;
        this.e = opn;
        this.f = c4i;
        this.g = lgi;
        this.h = k4l;
        this.i = typeface;
        this.j = t90;
        this.k = v90;
        this.l = z;
        this.m = z2;
    }

    public /* synthetic */ jsn(rpn rpn, nwn nwn, qpn qpn, Size size, opn opn, lgi lgi, k4l k4l, t90 t90, v90 v90, boolean z, int i) {
        this((i & 1) != 0 ? null : rpn, (i & 2) != 0 ? null : nwn, (i & 4) != 0 ? null : qpn, (i & 8) != 0 ? null : size, (i & 16) != 0 ? null : opn, null, (i & 64) != 0 ? null : lgi, (i & 128) != 0 ? null : k4l, null, (i & 512) != 0 ? null : t90, (i & 1024) != 0 ? null : v90, false, (i & 4096) != 0 ? true : z);
    }
}
