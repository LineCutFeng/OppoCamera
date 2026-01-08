package com.oplus.gallery.searchpage;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import com.oplus.aiunit.vision.co7;
import com.oplus.aiunit.vision.iwh;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.m5m;
import com.oplus.aiunit.vision.m6m;
import com.oplus.aiunit.vision.o5o;
import com.oplus.aiunit.vision.pbb;
import com.oplus.aiunit.vision.qlc;
import com.oplus.aiunit.vision.r42;
import com.oplus.aiunit.vision.t5o;
import com.oplus.aiunit.vision.vlc;
import com.oplus.aiunit.vision.w42;
import com.oplus.aiunit.vision.wd8;
import java.util.Iterator;
import java.util.List;

/* compiled from: SearchRecommendCoverLoader.java */
/* loaded from: classes10.dex */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public final e f15366a;
    public int h;
    public List<pbb> i;
    public final t5o j;
    public final b k;
    public String l;
    public final Context m;
    public final int c = m6m.d(0);
    public int d = 0;
    public int e = 0;
    public int f = 0;
    public int g = 0;
    public final a[] b = new a[88];

    /* compiled from: SearchRecommendCoverLoader.java */
    /* loaded from: classes10.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final byte[] f15367a = new byte[0];
        public qlc b;
        public int c;
        public Bitmap d;
        public r42 e;
    }

    /* compiled from: SearchRecommendCoverLoader.java */
    /* loaded from: classes10.dex */
    public interface b {
    }

    /* compiled from: SearchRecommendCoverLoader.java */
    /* loaded from: classes10.dex */
    public class c extends r42 {
        public final int d;
        public final qlc e;

        public c(int i, qlc qlc) {
            this.d = i;
            this.e = qlc;
        }

        @Override // com.oplus.aiunit.vision.r42
        public final void i(Bitmap bitmap) {
            f.this.f15366a.obtainMessage(0, this).sendToTarget();
        }

        @Override // com.oplus.aiunit.vision.r42
        public final void k(Bitmap bitmap) {
            w42.g(bitmap);
        }

        @Override // com.oplus.aiunit.vision.r42
        public final o5o n(wd8 wd8) {
            int i;
            String name = co7.class.getName();
            qlc qlc = this.e;
            boolean equals = name.equals(qlc.g());
            f fVar = f.this;
            if (equals) {
                i = 8;
            } else {
                i = fVar.c;
            }
            return fVar.j.i(new m5m(fVar.m, qlc, i), this);
        }
    }

    public f(Activity activity, iwh iwh, h hVar) {
        this.m = activity;
        this.j = iwh;
        this.k = hVar;
        this.f15366a = new e(activity.getMainLooper());
    }

    public static void g(List list) {
        if (list != null && list.size() != 0) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                pbb pbb = (pbb) it.next();
                qlc qlc = pbb.f8417a;
                if (qlc != null) {
                    pbb.h = (float) qlc.K();
                    pbb.i = pbb.f8417a.o();
                }
            }
        }
    }

    public final void a(int i) {
        r42 r42;
        if (i >= this.f && i <= this.g) {
            kg8.B("SearchRecommendCoverLoader", this.l + "-cancelSlotImage, slotIndex " + i);
            a aVar = this.b[i % 88];
            if (aVar != null && (r42 = aVar.e) != null) {
                r42.f();
            }
        }
    }

    public final void b(int i) {
        a[] aVarArr = this.b;
        int i2 = i % 88;
        a aVar = aVarArr[i2];
        if (aVar == null) {
            kg8.I("SearchRecommendCoverLoader", this.l + "-freeSlotContent, entry is null!");
            return;
        }
        kg8.B("SearchRecommendCoverLoader", this.l + "-freeSlotContent, slotIndex is " + i);
        synchronized (aVar.f15367a) {
            r42 r42 = aVar.e;
            if (r42 != null) {
                r42.j();
            }
        }
        aVarArr[i2] = null;
    }

    public final void c(int i) {
        pbb pbb;
        int i2;
        kg8.B("SearchRecommendCoverLoader", this.l + "-prepareSlotContent, slotIndex is " + i);
        List<pbb> list = this.i;
        if (list != null && !list.isEmpty() && i < list.size() && (pbb = list.get(i)) != null) {
            qlc qlc = pbb.f8417a;
            a aVar = new a();
            aVar.b = qlc;
            if (qlc == null) {
                i2 = 0;
            } else {
                i2 = vlc.g(qlc);
            }
            aVar.c = i2;
            aVar.e = new c(i, aVar.b);
            this.b[i % 88] = aVar;
        }
    }

    public final void d() {
        int max = Math.max(this.g - this.e, 0 - this.f);
        for (int i = 0; i < max; i++) {
            e(this.e + i);
            e(-1 - i);
        }
    }

    public final boolean e(int i) {
        if (i >= this.f && i < this.g) {
            a aVar = this.b[i % 88];
            if (aVar == null || aVar.b == null) {
                kg8.K("SearchRecommendCoverLoader", this.l + "-requestSlotImage, entry is null, slotIndex is " + i, null);
            } else {
                aVar.e.l();
                if (aVar.e.f9270a == 1) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void f() {
        this.d = 0;
        int i = this.e;
        for (int i2 = 0; i2 < i; i2++) {
            if (e(i2)) {
                this.d++;
            }
        }
        if (this.d == 0) {
            d();
            return;
        }
        int max = Math.max(this.g - this.e, 0 - this.f);
        for (int i3 = 0; i3 < max; i3++) {
            a(this.e + i3);
            a(-1 - i3);
        }
    }
}
