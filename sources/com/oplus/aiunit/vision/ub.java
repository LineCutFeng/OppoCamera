package com.oplus.aiunit.vision;

import android.graphics.PointF;
import android.graphics.Rect;
import androidx.core.view.accessibility.AccessibilityEventCompat;
import com.google.gson.annotations.SerializedName;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.TriggerEvent;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AIFaceInfoMirror.kt */
/* loaded from: classes8.dex */
public final class ub {
    @SerializedName("maxPupilEdgeOffset")
    private final float A;
    @SerializedName("mouthOpenOuterScore")
    private final float B;
    @SerializedName("expreClass")
    private final int C;
    @SerializedName("error")
    private final int D;
    @SerializedName("message")
    private final String E;
    @SerializedName("fileWidth")
    private final int F;
    @SerializedName("fileHeight")
    private final int G;
    @SerializedName("faceFeature")

    /* renamed from: a  reason: collision with root package name */
    private final byte[] f10729a;
    @SerializedName("faceEmb")
    private final float[] b;
    @SerializedName("age")
    private final Integer c;
    @SerializedName("faceRect")
    private Rect d;
    @SerializedName("faceLandmark")
    private PointF[] e;
    @SerializedName("isEyeOpen")
    private final boolean f;
    @SerializedName("eyeOpenWidth")
    private final float g;
    @SerializedName("pitch")
    private final float h;
    @SerializedName("yaw")
    private final float i;
    @SerializedName("roll")
    private final float j;
    @SerializedName("facePixelMean")
    private final float k;
    @SerializedName("faceTotalAttiScore")
    private float l;
    @SerializedName("faceExpressionScore")
    private final float m;
    @SerializedName("faceHappyScore")
    private final float n;
    @SerializedName("faceVisible")
    private final byte[] o;
    @SerializedName("faceQuality")
    private final int p;
    @SerializedName("orgWidth")
    private final int q;
    @SerializedName("orgHeight")
    private final int r;
    @SerializedName("autoEdit")
    private boolean s;
    @SerializedName(TriggerEvent.NOTIFICATION_TAG)
    private String t;
    @SerializedName("mouthOpenInnerScore")
    private final float u;
    @SerializedName("visMouthRatio")
    private final float v;
    @SerializedName("avgPupilCenterOffset")
    private final float w;
    @SerializedName("avgPupilAvgCorner")
    private final float x;
    @SerializedName("mouthDownHScore")
    private final float y;
    @SerializedName("maxPupilCenterOffset")
    private final float z;

    public ub() {
        this(null, null, null, null, null, false, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, null, 0, 0, 0, null, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0, null, 0, 0, -1, 1);
    }

    public final boolean a() {
        return this.s;
    }

    public final float b() {
        return this.x;
    }

    public final float c() {
        return this.w;
    }

    public final int d() {
        return this.D;
    }

    public final float e() {
        return this.g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ub)) {
            return false;
        }
        ub ubVar = (ub) obj;
        if (Intrinsics.areEqual(this.f10729a, ubVar.f10729a) && Intrinsics.areEqual(this.b, ubVar.b) && Intrinsics.areEqual(this.c, ubVar.c) && Intrinsics.areEqual(this.d, ubVar.d) && Intrinsics.areEqual(this.e, ubVar.e) && this.f == ubVar.f && Float.compare(this.g, ubVar.g) == 0 && Float.compare(this.h, ubVar.h) == 0 && Float.compare(this.i, ubVar.i) == 0 && Float.compare(this.j, ubVar.j) == 0 && Float.compare(this.k, ubVar.k) == 0 && Float.compare(this.l, ubVar.l) == 0 && Float.compare(this.m, ubVar.m) == 0 && Float.compare(this.n, ubVar.n) == 0 && Intrinsics.areEqual(this.o, ubVar.o) && this.p == ubVar.p && this.q == ubVar.q && this.r == ubVar.r && this.s == ubVar.s && Intrinsics.areEqual(this.t, ubVar.t) && Float.compare(this.u, ubVar.u) == 0 && Float.compare(this.v, ubVar.v) == 0 && Float.compare(this.w, ubVar.w) == 0 && Float.compare(this.x, ubVar.x) == 0 && Float.compare(this.y, ubVar.y) == 0 && Float.compare(this.z, ubVar.z) == 0 && Float.compare(this.A, ubVar.A) == 0 && Float.compare(this.B, ubVar.B) == 0 && this.C == ubVar.C && this.D == ubVar.D && Intrinsics.areEqual(this.E, ubVar.E) && this.F == ubVar.F && this.G == ubVar.G) {
            return true;
        }
        return false;
    }

    public final float f() {
        return this.m;
    }

    public final PointF[] g() {
        return this.e;
    }

    public final float h() {
        return this.k;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        byte[] bArr = this.f10729a;
        int i7 = 0;
        if (bArr == null) {
            i = 0;
        } else {
            i = Arrays.hashCode(bArr);
        }
        int i8 = i * 31;
        float[] fArr = this.b;
        if (fArr == null) {
            i2 = 0;
        } else {
            i2 = Arrays.hashCode(fArr);
        }
        int i9 = (i8 + i2) * 31;
        Integer num = this.c;
        if (num == null) {
            i3 = 0;
        } else {
            i3 = num.hashCode();
        }
        int i10 = (i9 + i3) * 31;
        Rect rect = this.d;
        if (rect == null) {
            i4 = 0;
        } else {
            i4 = rect.hashCode();
        }
        int i11 = (i10 + i4) * 31;
        PointF[] pointFArr = this.e;
        if (pointFArr == null) {
            i5 = 0;
        } else {
            i5 = Arrays.hashCode(pointFArr);
        }
        int a2 = ym4.a(this.n, ym4.a(this.m, ym4.a(this.l, ym4.a(this.k, ym4.a(this.j, ym4.a(this.i, ym4.a(this.h, ym4.a(this.g, rd5.a(this.f, (i11 + i5) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31);
        byte[] bArr2 = this.o;
        if (bArr2 == null) {
            i6 = 0;
        } else {
            i6 = Arrays.hashCode(bArr2);
        }
        int a3 = l65.a(this.D, l65.a(this.C, ym4.a(this.B, ym4.a(this.A, ym4.a(this.z, ym4.a(this.y, ym4.a(this.x, ym4.a(this.w, ym4.a(this.v, ym4.a(this.u, nl.b(this.t, rd5.a(this.s, l65.a(this.r, l65.a(this.q, l65.a(this.p, (a2 + i6) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
        String str = this.E;
        if (str != null) {
            i7 = str.hashCode();
        }
        return Integer.hashCode(this.G) + l65.a(this.F, (a3 + i7) * 31, 31);
    }

    public final int i() {
        return this.p;
    }

    public final Rect j() {
        return this.d;
    }

    public final float k() {
        return this.l;
    }

    public final byte[] l() {
        return this.o;
    }

    public final float m() {
        return this.z;
    }

    public final float n() {
        return this.A;
    }

    public final float o() {
        return this.y;
    }

    public final float p() {
        return this.B;
    }

    public final int q() {
        return this.r;
    }

    public final int r() {
        return this.q;
    }

    public final float s() {
        return this.h;
    }

    public final float t() {
        return this.j;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AIFaceInfoMirror(faceFeature=");
        tb.b(this.f10729a, sb, ", faceEmb=");
        zd8.a(this.b, sb, ", age=");
        sb.append(this.c);
        sb.append(", faceRect=");
        sb.append(this.d);
        sb.append(", faceLandmark=");
        sb.append(Arrays.toString(this.e));
        sb.append(", isEyeOpen=");
        sb.append(this.f);
        sb.append(", eyeOpenWidth=");
        sb.append(this.g);
        sb.append(", pitch=");
        sb.append(this.h);
        sb.append(", yaw=");
        sb.append(this.i);
        sb.append(", roll=");
        sb.append(this.j);
        sb.append(", facePixelMean=");
        sb.append(this.k);
        sb.append(", faceTotalAttiScore=");
        sb.append(this.l);
        sb.append(", faceExpressionScore=");
        sb.append(this.m);
        sb.append(", faceHappyScore=");
        sb.append(this.n);
        sb.append(", faceVisible=");
        tb.b(this.o, sb, ", faceQuality=");
        sb.append(this.p);
        sb.append(", orgWidth=");
        sb.append(this.q);
        sb.append(", orgHeight=");
        sb.append(this.r);
        sb.append(", autoEdit=");
        sb.append(this.s);
        sb.append(", tag=");
        sb.append(this.t);
        sb.append(", mouthOpenInnerScore=");
        sb.append(this.u);
        sb.append(", visMouthRatio=");
        sb.append(this.v);
        sb.append(", avgPupilCenterOffset=");
        sb.append(this.w);
        sb.append(", avgPupilAvgCorner=");
        sb.append(this.x);
        sb.append(", mouthDownHScore=");
        sb.append(this.y);
        sb.append(", maxPupilCenterOffset=");
        sb.append(this.z);
        sb.append(", maxPupilEdgeOffset=");
        sb.append(this.A);
        sb.append(", mouthOpenOuterScore=");
        sb.append(this.B);
        sb.append(", expreClass=");
        sb.append(this.C);
        sb.append(", error=");
        sb.append(this.D);
        sb.append(", messages=");
        sb.append(this.E);
        sb.append(", fileWidth=");
        sb.append(this.F);
        sb.append(", fileHeight=");
        return kj1.a(sb, this.G, ')');
    }

    public final String u() {
        return this.t;
    }

    public final float v() {
        return this.v;
    }

    public final float w() {
        return this.i;
    }

    public ub(byte[] bArr, float[] fArr, Integer num, Rect rect, PointF[] pointFArr, boolean z, float f, float f2, float f3, float f4, float f5, float f6, byte[] bArr2, int i, int i2, int i3, String str, float f7, float f8, float f9, float f10, float f11, float f12, float f13, float f14, int i4, String str2, int i5, int i6, int i7, int i8) {
        byte[] bArr3 = (i7 & 1) != 0 ? null : bArr;
        float[] fArr2 = (i7 & 2) != 0 ? null : fArr;
        int i9 = (i7 & 4) != 0 ? 0 : num;
        Rect rect2 = (i7 & 8) != 0 ? null : rect;
        PointF[] pointFArr2 = (i7 & 16) != 0 ? null : pointFArr;
        boolean z2 = true;
        if ((i7 & 32) == 0) {
            z2 = z;
        }
        float f15 = (i7 & 64) != 0 ? 0.0f : f;
        float f16 = (i7 & 128) != 0 ? 0.0f : f2;
        float f17 = (i7 & 256) != 0 ? 0.0f : f3;
        float f18 = (i7 & 512) != 0 ? 0.0f : f4;
        float f19 = (i7 & 1024) != 0 ? 0.0f : f5;
        float f20 = (i7 & 4096) != 0 ? 0.0f : f6;
        byte[] bArr4 = (i7 & 16384) != 0 ? null : bArr2;
        int i10 = (i7 & 32768) != 0 ? 0 : i;
        int i11 = (i7 & 65536) != 0 ? 0 : i2;
        int i12 = (i7 & 131072) != 0 ? 0 : i3;
        String str3 = (i7 & 524288) != 0 ? "" : str;
        float f21 = (i7 & 1048576) != 0 ? 0.0f : f7;
        float f22 = (i7 & 2097152) != 0 ? 0.0f : f8;
        float f23 = (i7 & 4194304) != 0 ? 0.0f : f9;
        float f24 = (i7 & 8388608) != 0 ? 0.0f : f10;
        float f25 = (i7 & 16777216) != 0 ? 0.0f : f11;
        float f26 = (i7 & CastModeFlagInfo.MODE_SINGLE_APP_CAST) != 0 ? 0.0f : f12;
        float f27 = (i7 & AccessibilityEventCompat.TYPE_VIEW_TARGETED_BY_SCROLL) != 0 ? 0.0f : f13;
        float f28 = (i7 & 134217728) != 0 ? 0.0f : f14;
        int i13 = (i7 & 268435456) != 0 ? 0 : i4;
        String str4 = (i7 & 1073741824) != 0 ? "" : str2;
        int i14 = (i7 & Integer.MIN_VALUE) != 0 ? 0 : i5;
        int i15 = (i8 & 1) != 0 ? 0 : i6;
        Intrinsics.checkNotNullParameter(str3, TriggerEvent.NOTIFICATION_TAG);
        this.f10729a = bArr3;
        this.b = fArr2;
        this.c = i9;
        this.d = rect2;
        this.e = pointFArr2;
        this.f = z2;
        this.g = f15;
        this.h = f16;
        this.i = f17;
        this.j = f18;
        this.k = f19;
        this.l = 0.0f;
        this.m = f20;
        this.n = 0.0f;
        this.o = bArr4;
        this.p = i10;
        this.q = i11;
        this.r = i12;
        this.s = false;
        this.t = str3;
        this.u = f21;
        this.v = f22;
        this.w = f23;
        this.x = f24;
        this.y = f25;
        this.z = f26;
        this.A = f27;
        this.B = f28;
        this.C = i13;
        this.D = 0;
        this.E = str4;
        this.F = i14;
        this.G = i15;
    }
}
