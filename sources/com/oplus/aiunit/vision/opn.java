package com.oplus.aiunit.vision;

import android.os.Build;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WatermarkInfo.kt */
/* loaded from: classes9.dex */
public final class opn {

    /* renamed from: a  reason: collision with root package name */
    public final String f8158a;
    public final String b;
    public final String c;
    public final String d;
    public final pjk e;
    public final double[] f;
    public final con g;

    public opn() {
        this((String) null, (String) null, (String) null, (String) null, (pjk) null, (double[]) null, 127);
    }

    public static opn a(opn opn, String str, String str2, String str3, double[] dArr, con con, int i) {
        String str4;
        String str5;
        String str6;
        String str7;
        double[] dArr2;
        con con2;
        pjk pjk = null;
        if ((i & 1) != 0) {
            str4 = opn.f8158a;
        } else {
            str4 = null;
        }
        if ((i & 2) != 0) {
            str5 = opn.b;
        } else {
            str5 = str;
        }
        if ((i & 4) != 0) {
            str6 = opn.c;
        } else {
            str6 = str2;
        }
        if ((i & 8) != 0) {
            str7 = opn.d;
        } else {
            str7 = str3;
        }
        if ((i & 16) != 0) {
            pjk = opn.e;
        }
        if ((i & 32) != 0) {
            dArr2 = opn.f;
        } else {
            dArr2 = dArr;
        }
        if ((i & 64) != 0) {
            con2 = opn.g;
        } else {
            con2 = con;
        }
        return new opn(str4, str5, str6, str7, pjk, dArr2, con2);
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(opn.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.oplus.gallery.framework.abilities.watermark.file.WatermarkContent");
        opn opn = (opn) obj;
        if (!Intrinsics.areEqual(this.b, opn.b) || !Intrinsics.areEqual(this.c, opn.c) || !Intrinsics.areEqual(this.d, opn.d) || !Intrinsics.areEqual(this.e, opn.e)) {
            return false;
        }
        double[] dArr = this.f;
        if (dArr != null) {
            double[] dArr2 = opn.f;
            if (dArr2 == null || !Arrays.equals(dArr, dArr2)) {
                return false;
            }
        } else if (opn.f != null) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int i;
        int i2;
        int i3;
        int i4;
        int i5 = 0;
        String str = this.b;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i6 = i * 31;
        String str2 = this.c;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i7 = (i6 + i2) * 31;
        String str3 = this.d;
        if (str3 != null) {
            i3 = str3.hashCode();
        } else {
            i3 = 0;
        }
        int i8 = (i7 + i3) * 31;
        pjk pjk = this.e;
        if (pjk != null) {
            i4 = pjk.hashCode();
        } else {
            i4 = 0;
        }
        int i9 = (i8 + i4) * 31;
        double[] dArr = this.f;
        if (dArr != null) {
            i5 = Arrays.hashCode(dArr);
        }
        return i9 + i5;
    }

    public final String toString() {
        return "WatermarkContent(make=" + this.f8158a + ", deviceName=" + this.b + ", location=" + this.c + ", time=" + this.d + ", shootingInfo=" + this.e + ", locationArray=" + Arrays.toString(this.f) + ", cameraAddress=" + this.g + ')';
    }

    public opn(String str, String str2, String str3, String str4, pjk pjk, double[] dArr, con con) {
        this.f8158a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = pjk;
        this.f = dArr;
        this.g = con;
    }

    public /* synthetic */ opn(String str, String str2, String str3, String str4, pjk pjk, double[] dArr, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? Build.MODEL : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4, (i & 16) != 0 ? new pjk(0) : pjk, (i & 32) != 0 ? new double[]{Double.NaN, Double.NaN} : dArr, (con) null);
    }
}
