package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.aiunit.vision.r65;
import com.oplus.gallery.framework.datatmp.R$array;
import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;

/* compiled from: ChineseDateTime.java */
/* loaded from: classes9.dex */
public final class va3 {
    public static r65.a A;
    public static r65.a B;
    public static r65.a C;
    public static r65.a D;
    public static r65.a E;
    public static r65.a F;
    public static r65.a G;
    public static r65.a H;
    public static r65.a I;
    public static r65.a J;
    public static r65.a K;
    public static r65.a L;
    public static r65.a M;
    public static r65.a N;
    public static r65.a O;
    public static r65.a P;
    public static r65.a Q;
    public static r65.a[] R;
    public static r65.a[] S;
    public static r65.a[] T;
    public static r65.a[] U;
    public static r65.a[] V;
    public static r65.a c;
    public static r65.a d;
    public static r65.a e;
    public static r65.a f;
    public static r65.a g;
    public static r65.a h;
    public static r65.a i;
    public static r65.a j;
    public static r65.a k;
    public static r65.a l;
    public static r65.a m;
    public static r65.a n;
    public static r65.a o;
    public static r65.a p;
    public static r65.a q;
    public static r65.a r;
    public static r65.a s;
    public static r65.a t;
    public static r65.a u;
    public static r65.a v;
    public static r65.a w;
    public static r65.a x;
    public static r65.a y;
    public static r65.a z;

    /* renamed from: a  reason: collision with root package name */
    public final wa3 f11162a;
    public mfb b;

    public va3(Context context) {
        Resources resources = context.getResources();
        if (c == null) {
            c = new r65.a(R$array.model_cn_day, resources);
        }
        if (d == null) {
            d = new r65.a(R$array.model_cn_month, resources);
        }
        if (e == null) {
            e = new r65.a(R$array.model_cn_year, resources);
        }
        if (f == null) {
            f = new r65.a(R$array.model_cn_monday, resources);
        }
        if (g == null) {
            g = new r65.a(R$array.model_cn_tuesday, resources);
        }
        if (h == null) {
            h = new r65.a(R$array.model_cn_wednesday, resources);
        }
        if (i == null) {
            i = new r65.a(R$array.model_cn_thursday, resources);
        }
        if (j == null) {
            j = new r65.a(R$array.model_cn_friday, resources);
        }
        if (k == null) {
            k = new r65.a(R$array.model_cn_saturday, resources);
        }
        if (l == null) {
            l = new r65.a(R$array.model_cn_sunday, resources);
        }
        if (m == null) {
            m = new r65.a(R$array.model_cn_weekend, resources);
        }
        if (n == null) {
            n = new r65.a(R$array.model_cn_january, resources);
        }
        if (o == null) {
            o = new r65.a(R$array.model_cn_february, resources);
        }
        if (p == null) {
            p = new r65.a(R$array.model_cn_march, resources);
        }
        if (q == null) {
            q = new r65.a(R$array.model_cn_april, resources);
        }
        if (r == null) {
            r = new r65.a(R$array.model_cn_may, resources);
        }
        if (s == null) {
            s = new r65.a(R$array.model_cn_june, resources);
        }
        if (t == null) {
            t = new r65.a(R$array.model_cn_july, resources);
        }
        if (u == null) {
            u = new r65.a(R$array.model_cn_august, resources);
        }
        if (v == null) {
            v = new r65.a(R$array.model_cn_september, resources);
        }
        if (w == null) {
            w = new r65.a(R$array.model_cn_october, resources);
        }
        if (x == null) {
            x = new r65.a(R$array.model_cn_november, resources);
        }
        if (y == null) {
            y = new r65.a(R$array.model_cn_december, resources);
        }
        if (D == null) {
            D = new r65.a(R$array.model_cn_last_month, resources);
        }
        if (C == null) {
            C = new r65.a(R$array.model_cn_this_month, resources);
        }
        if (F == null) {
            F = new r65.a(R$array.model_cn_last_week, resources);
        }
        if (E == null) {
            E = new r65.a(R$array.model_cn_this_week, resources);
        }
        if (I == null) {
            I = new r65.a(R$array.model_cn_previous_day, resources);
        }
        if (H == null) {
            H = new r65.a(R$array.model_cn_last_day, resources);
        }
        if (G == null) {
            G = new r65.a(R$array.model_cn_this_day, resources);
        }
        if (z == null) {
            z = new r65.a(R$array.model_this_year, resources);
        }
        if (A == null) {
            A = new r65.a(R$array.model_last_year, resources);
        }
        if (B == null) {
            B = new r65.a(R$array.model_previous_year, resources);
        }
        if (J == null) {
            J = new r65.a(R$array.model_morning_six_to_nine, resources);
        }
        if (K == null) {
            K = new r65.a(R$array.model_morning_nine_to_twelve, resources);
        }
        if (B == null) {
            B = new r65.a(R$array.model_previous_year, resources);
        }
        if (L == null) {
            L = new r65.a(R$array.model_noon, resources);
        }
        if (M == null) {
            M = new r65.a(R$array.model_afternoon, resources);
        }
        if (N == null) {
            N = new r65.a(R$array.model_night, resources);
        }
        if (O == null) {
            O = new r65.a(R$array.model_at_night, resources);
        }
        if (P == null) {
            P = new r65.a(R$array.model_early_morning, resources);
        }
        if (Q == null) {
            Q = new r65.a(R$array.model_recent, resources);
        }
        if (U == null) {
            U = new r65.a[]{c, d, e};
        }
        if (T == null) {
            T = new r65.a[]{l, f, g, h, i, j, k, m};
        }
        if (R == null) {
            R = new r65.a[]{J, K, L, M, N, O, P};
        }
        if (S == null) {
            S = new r65.a[]{n, o, p, q, r, s, t, u, v, w, x, y};
        }
        if (V == null) {
            V = new r65.a[]{B, A, z, D, C, F, E, I, H, G, Q};
        }
        this.f11162a = new wa3(resources);
    }

    public static void a(ArrayList arrayList, r65.a aVar) {
        String[] strArr = aVar.b;
        if (strArr != null && strArr.length != 0) {
            Collections.addAll(arrayList, strArr);
        }
    }

    public static void b(GregorianCalendar gregorianCalendar, int... iArr) {
        for (int i2 : iArr) {
            if (i2 == 5 || i2 == 6) {
                gregorianCalendar.set(i2, 1);
            } else {
                gregorianCalendar.set(i2, 0);
            }
        }
    }

    public static int c(int i2, int i3, int i4) {
        int i5 = -1;
        if (-1 >= i2) {
            i5 = i2;
        }
        if (i3 >= i2 || i3 <= i5) {
            i3 = i5;
        }
        if (i4 >= i2 || i4 <= i3) {
            return i3;
        }
        return i4;
    }
}
