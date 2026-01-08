package com.oplus.aiunit.vision;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: MultiLocation.java */
/* loaded from: classes8.dex */
public abstract class pbd extends ayb {
    public final Object b = new Object();
    public final ArrayList<b> c = new ArrayList<>();
    public final CopyOnWriteArrayList<a> d = new CopyOnWriteArrayList<>();
    public int e = 0;

    /* compiled from: MultiLocation.java */
    /* loaded from: classes8.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f8419a = 0;
        public eq4 b;
        public long c;

        public final boolean equals(Object obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            eq4 eq4 = ((a) obj).b;
            eq4 eq42 = this.b;
            if (eq42 == null || eq4 == null) {
                return false;
            }
            String a2 = eq42.a(true);
            String a3 = eq4.a(true);
            if (!TextUtils.equals(this.b.g(), eq4.g())) {
                return false;
            }
            if (TextUtils.equals(a2, a3) || (TextUtils.isEmpty(a2) && TextUtils.isEmpty(a3))) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            int i;
            int i2 = (this.f8419a + 31) * 31;
            eq4 eq4 = this.b;
            if (eq4 == null) {
                i = 0;
            } else {
                i = eq4.hashCode();
            }
            return i2 + i;
        }

        @NonNull
        public final String toString() {
            if (this.b != null) {
                return "AddrInfo{" + this.b.c() + "/" + this.b.g() + "/" + this.b.a(true) + "/" + this.b.d(true) + "}, mCount = " + this.f8419a;
            }
            return "AddrInfo, mAddress is null, mCount = " + this.f8419a;
        }
    }

    /* compiled from: MultiLocation.java */
    /* loaded from: classes8.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final double f8420a;
        public final double b;
        public int c = 0;
        public long d = 0;

        public b(double d, double d2) {
            this.f8420a = d;
            this.b = d2;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            if (Double.compare(this.f8420a, bVar.f8420a) == 0 && Double.compare(this.b, bVar.b) == 0) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            long doubleToLongBits = Double.doubleToLongBits(this.f8420a);
            int i = ((this.c + 31) * 31) + ((int) (doubleToLongBits ^ (doubleToLongBits >>> 32)));
            long doubleToLongBits2 = Double.doubleToLongBits(this.b);
            return (i * 31) + ((int) (doubleToLongBits2 ^ (doubleToLongBits2 >>> 32)));
        }

        @NonNull
        public final String toString() {
            return "GeoPos{" + this.f8420a + "," + this.b + "}, mCount = " + this.c;
        }
    }

    public final void c() {
        synchronized (this.b) {
            this.d.clear();
            this.c.clear();
        }
        this.e = 0;
    }
}
