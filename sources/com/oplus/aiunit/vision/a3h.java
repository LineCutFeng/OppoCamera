package com.oplus.aiunit.vision;

import android.content.Context;
import android.view.Display;
import android.view.WindowManager;
import androidx.collection.ArraySet;
import com.oplus.aiunit.vision.gb3;
import java.util.HashMap;

/* compiled from: PhysicalAnimator.java */
/* loaded from: classes11.dex */
public final class a3h implements gb3.a {

    /* renamed from: a  reason: collision with root package name */
    public final ArraySet<jn1> f1773a = new ArraySet<>(1);
    public final ArraySet<jn1> b = new ArraySet<>(1);
    public boolean c = false;
    public HashMap<jn1, yx0> d;
    public HashMap<jn1, qy0> e;
    public gb3 f;
    public y5o g;
    public c92 h;

    public a3h(Context context) {
        this.f = null;
        gb3 gb3 = new gb3();
        this.f = gb3;
        gb3.d = this;
        float f = (context.getResources().getDisplayMetrics().density * 55.0f) + 0.5f;
        an4.c = f;
        an4.b = 0.1f / f;
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        if (defaultDisplay != null) {
            an4.f1998a = 1.0f / defaultDisplay.getRefreshRate();
        }
        this.g = new y5o();
        this.h = d(new uan(0.0f, 0.0f), 0, 5, 0.0f, 0.0f, "Ground");
    }

    public static void e(jn1 jn1) {
        HashMap<String, i38> hashMap = jn1.f;
        if (hashMap != null) {
            for (i38 i38 : hashMap.values()) {
                if (i38 != null) {
                    i38.c(jn1.h);
                }
            }
        }
    }

    public final void a(jn1 jn1, yx0 yx0) {
        if (this.d == null) {
            this.d = new HashMap<>(1);
        }
        this.d.put(jn1, yx0);
    }

    public final void b(jn1 jn1, qy0 qy0) {
        if (this.e == null) {
            this.e = new HashMap<>(1);
        }
        this.e.put(jn1, qy0);
    }

    public final void c(jn1 jn1) {
        Object obj;
        Object obj2;
        jn1.g = this;
        jn1.s();
        jn1.k(jn1.g.h);
        int i = 0;
        while (true) {
            ArraySet<jn1> arraySet = this.b;
            if (i < arraySet.size()) {
                jn1 valueAt = arraySet.valueAt(i);
                if (!(valueAt == null || (obj = valueAt.l) == null || (obj2 = jn1.l) == null || obj != obj2 || valueAt.i() != jn1.i())) {
                    boolean remove = arraySet.remove(valueAt);
                    if (remove) {
                        valueAt.n();
                    }
                    if (remove) {
                        i--;
                    }
                }
                i++;
            } else {
                arraySet.add(jn1);
                return;
            }
        }
    }

    public final c92 d(uan uan, int i, int i2, float f, float f2, String str) {
        y5o y5o = this.g;
        y5o.getClass();
        c92 c92 = new c92(uan, i, i2, f, f2);
        c92.x = str;
        c92.j = null;
        c92 c922 = y5o.f12420a;
        c92.k = c922;
        if (c922 != null) {
            c922.j = c92;
        }
        y5o.f12420a = c92;
        y5o.c++;
        return c92;
    }
}
