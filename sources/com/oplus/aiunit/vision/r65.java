package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import java.util.GregorianCalendar;

/* compiled from: DateTimeSelector.java */
/* loaded from: classes9.dex */
public final class r65 {
    public static final int[] g = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

    /* renamed from: a  reason: collision with root package name */
    public final za1 f9295a;
    public final ab1 b;
    public final xa1 c;
    public final ya1 d;
    public final v48 e;
    public final va3 f;

    /* compiled from: DateTimeSelector.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public String f9296a;
        public final String[] b;

        public a(int i, Resources resources) {
            this.b = resources.getStringArray(i);
        }

        public final boolean a(String str) {
            String[] strArr = this.b;
            for (String str2 : strArr) {
                if (str2.toLowerCase().contains(str.toLowerCase())) {
                    this.f9296a = str2;
                    return true;
                }
            }
            return false;
        }

        public final boolean b(String str) {
            String[] strArr = this.b;
            for (String str2 : strArr) {
                if (str2.toLowerCase().equalsIgnoreCase(str.toLowerCase())) {
                    this.f9296a = str2;
                    return true;
                }
            }
            return false;
        }

        public final int c(int i, String str) {
            int i2 = -1;
            for (String str2 : this.b) {
                i2 = str.indexOf(str2, i);
                if (i2 >= 0) {
                    break;
                }
            }
            return i2;
        }

        public final boolean d(String str) {
            String[] strArr = this.b;
            for (String str2 : strArr) {
                if (str2.toLowerCase().startsWith(str.toLowerCase())) {
                    this.f9296a = str2;
                    return true;
                }
            }
            return false;
        }
    }

    /* compiled from: DateTimeSelector.java */
    /* loaded from: classes9.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public long f9297a;
        public long b;
        public String c;
    }

    public r65(Context context) {
        this.e = new v48(context);
        this.f = new va3(context);
        this.b = new ab1(context);
        this.c = new xa1(context);
        this.f9295a = new za1(context);
        this.d = new ya1(context);
    }

    public static int a(GregorianCalendar gregorianCalendar) {
        int i = gregorianCalendar.get(1);
        int i2 = gregorianCalendar.get(2);
        boolean isLeapYear = gregorianCalendar.isLeapYear(i);
        int[] iArr = g;
        if (!isLeapYear || i2 != 1) {
            return iArr[i2];
        }
        return iArr[i2] + 1;
    }

    public static boolean b(int i, int i2, int i3) {
        int i4;
        if (c(i2)) {
            int[] iArr = g;
            int i5 = i2 - 1;
            i4 = iArr[i5];
            if (d(i) && i % 4 == 0 && i5 == 1) {
                i4 = iArr[i5] + 1;
            }
        } else {
            i4 = 31;
        }
        if (i3 < 1 || i3 > i4) {
            return false;
        }
        return true;
    }

    public static boolean c(int i) {
        if (i < 1 || i > 12) {
            return false;
        }
        return true;
    }

    public static boolean d(int i) {
        if (i < 1970 || i > 2099) {
            return false;
        }
        return true;
    }
}
