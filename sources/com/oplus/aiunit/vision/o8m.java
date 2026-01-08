package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.LongSparseArray;
import com.oplus.aiunit.vision.flf;
import com.oplus.aiunit.vision.w42;
import com.oplus.gallery.photoeditor.gl.widget.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: TileImageView.java */
/* loaded from: classes10.dex */
public final class o8m extends zv8 {
    public static final w42.c Y = w42.b(new lhh("tile", ((long) 4194304) * 128, Long.MAX_VALUE, 0, 1.0f, 0));
    public int B;
    public int C;
    public float D;
    public float E;
    public a F;
    public int H;
    public int O;
    public boolean P;
    public int Q;
    public boolean R;
    public ArrayList<Thread> T;
    public boolean U;
    public egj o;
    public float p;
    public float q;
    public int r;
    public final LongSparseArray<b> s = new LongSparseArray<>();
    public final d t = new d();
    public final d u = new d();
    public final d v = new d();
    public final RectF w = new RectF();
    public final RectF x = new RectF();
    public final Rect y = new Rect();
    public final Rect[] z = {new Rect(), new Rect()};
    public final e A = new e();
    public int G = 0;
    public final int S = 1;
    public boolean V = false;
    public boolean W = false;
    public boolean X = false;

    /* compiled from: TileImageView.java */
    /* loaded from: classes10.dex */
    public interface a {
        int a();

        int b();

        dsa c(qja qja, int i, int i2, int i3, int i4, w42.c cVar);

        egj d();

        dsa e(int i, int i2, int i3, int i4, w42.c cVar);

        int f();
    }

    /* compiled from: TileImageView.java */
    /* loaded from: classes10.dex */
    public class b extends rm4 {
        public int I;
        public int J;
        public int K;
        public b L;
        public dsa M;
        public volatile int N = 1;
        public int H = 0;

        public b(int i, int i2, int i3) {
            this.I = i;
            this.J = i2;
            this.K = i3;
        }

        @Override // com.oplus.aiunit.vision.rm4
        public final void C(dsa dsa) {
            if (dsa != null) {
                Bitmap bitmap = dsa.f;
                if (bitmap != null) {
                    v(bitmap);
                } else {
                    dsa.h();
                }
            }
        }

        @Override // com.oplus.aiunit.vision.rm4
        public final dsa D() {
            o8m o8m = o8m.this;
            int i = o8m.m - this.I;
            int i2 = this.K;
            p(Math.min(1024, (i >> i2) + 0), Math.min(1024, ((o8m.n - this.J) >> i2) + 0));
            dsa dsa = this.M;
            this.M = null;
            this.N = 1;
            return dsa;
        }

        @Override // com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.j4a
        public final int f() {
            return 1024;
        }

        @Override // com.oplus.aiunit.vision.zy1, com.oplus.aiunit.vision.j4a
        public final int j() {
            return 1024;
        }

        @Override // com.oplus.aiunit.vision.w6n
        public final void v(Bitmap bitmap) {
            o8m.Y.e(bitmap);
        }

        @Override // com.oplus.aiunit.vision.w6n
        public final Bitmap w() {
            o8m o8m = o8m.this;
            int i = o8m.m - this.I;
            int i2 = this.K;
            p(Math.min(1024, (i >> i2) + 0), Math.min(1024, ((o8m.n - this.J) >> i2) + 0));
            Bitmap bitmap = this.M.f;
            this.N = 1;
            return bitmap;
        }
    }

    /* compiled from: TileImageView.java */
    /* loaded from: classes10.dex */
    public class c extends Thread {
        public static final /* synthetic */ int h = 0;

        /* renamed from: a  reason: collision with root package name */
        public final boolean f7940a;
        public qja c;
        public final Object b = new Object();
        public int d = 0;
        public int e = 0;
        public boolean f = false;

        public c(boolean z) {
            this.f7940a = z;
        }

        public final void a() {
            if (this.f7940a) {
                synchronized (this.b) {
                    qja qja = this.c;
                    if (qja != null) {
                        BuildersKt.launch(y41.f12395a, tfj.b(Dispatchers.INSTANCE), CoroutineStart.DEFAULT, new rub(qja, 1));
                    }
                    this.c = null;
                    a aVar = o8m.this.F;
                    if (aVar != null && (aVar instanceof flf)) {
                        flf flf = (flf) aVar;
                    }
                }
            }
        }

        @Override // java.lang.Thread
        public final void interrupt() {
            this.f = true;
            super.interrupt();
        }

        /* JADX WARNING: Code restructure failed: missing block: B:13:0x0020, code lost:
            if (r3.X == false) goto L_0x0035;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void run() {
            /*
            // Method dump skipped, instructions count: 321
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o8m.c.run():void");
        }
    }

    /* compiled from: TileImageView.java */
    /* loaded from: classes10.dex */
    public static class d {

        /* renamed from: a  reason: collision with root package name */
        public final HashMap<b, b> f7941a = new HashMap<>();
        public b b = null;

        public final void a() {
            this.f7941a.clear();
            this.b = null;
        }

        public final b b() {
            b bVar = this.b;
            if (bVar != null) {
                this.b = bVar.L;
                bVar.L = null;
                this.f7941a.remove(bVar);
            }
            return bVar;
        }

        public final boolean c(b bVar) {
            boolean z = false;
            if (bVar != null) {
                HashMap<b, b> hashMap = this.f7941a;
                if (!hashMap.containsKey(bVar)) {
                    hashMap.put(bVar, bVar);
                    b bVar2 = this.b;
                    if (bVar2 == null) {
                        z = true;
                    }
                    bVar.L = bVar2;
                    this.b = bVar;
                }
            }
            return z;
        }
    }

    /* compiled from: TileImageView.java */
    /* loaded from: classes10.dex */
    public class e extends a.AbstractC0968a {
        public volatile boolean c = false;

        public e() {
        }

        @Override // com.oplus.gallery.photoeditor.gl.widget.a.AbstractC0968a
        public final boolean b(uf8 uf8) {
            b b;
            int i = 1;
            do {
                synchronized (o8m.this) {
                    b = o8m.this.u.b();
                }
                if (b == null) {
                    break;
                }
                synchronized (b) {
                    if (!b.u()) {
                        b.x(uf8);
                        i--;
                    }
                }
            } while (i > 0);
            if (b == null) {
                this.c = false;
            }
            return this.c;
        }
    }

    static {
        CopyOnWriteArrayList<lhh> copyOnWriteArrayList = w42.f11548a;
    }

    public o8m(q8h q8h) {
    }

    public static boolean M(o8m o8m, b bVar) {
        boolean z;
        int i;
        Bitmap bitmap;
        synchronized (o8m) {
            if (bVar.N != 2) {
                return false;
            }
            bVar.N = 4;
            try {
                dsa e2 = o8m.this.F.e(bVar.H, bVar.K, bVar.I, bVar.J, Y);
                bVar.M = e2;
                if (!(e2 == null || (bitmap = e2.f) == null)) {
                    bVar.M.i(w85.l(bitmap));
                }
            } catch (Throwable th) {
                kg8.K("Tile", "fail to decode tile", th);
            }
            dsa dsa = bVar.M;
            if (dsa == null || dsa.f == null) {
                z = false;
            } else {
                z = true;
            }
            synchronized (o8m) {
                if (bVar.N == 32) {
                    bVar.N = 64;
                    dsa dsa2 = bVar.M;
                    if (dsa2 != null) {
                        Y.e(dsa2.f);
                        bVar.M = null;
                    }
                    o8m.t.c(bVar);
                    return false;
                }
                if (z) {
                    i = 8;
                } else {
                    i = 16;
                }
                bVar.N = i;
                return z;
            }
        }
    }

    public static boolean P(b bVar, uf8 uf8, RectF rectF, RectF rectF2) {
        b bVar2;
        while (!bVar.u()) {
            int i = bVar.K + 1;
            o8m o8m = o8m.this;
            if (i == o8m.B) {
                bVar2 = null;
            } else {
                int i2 = 1024 << i;
                bVar2 = o8m.R(bVar.H, (bVar.I / i2) * i2, (bVar.J / i2) * i2, i);
            }
            if (bVar2 == null) {
                return false;
            }
            if (bVar.I == bVar2.I) {
                rectF.left /= 2.0f;
                rectF.right /= 2.0f;
            } else {
                rectF.left = (rectF.left + 1024.0f) / 2.0f;
                rectF.right = (rectF.right + 1024.0f) / 2.0f;
            }
            if (bVar.J == bVar2.J) {
                rectF.top /= 2.0f;
                rectF.bottom /= 2.0f;
            } else {
                rectF.top = (rectF.top + 1024.0f) / 2.0f;
                rectF.bottom = (rectF.bottom + 1024.0f) / 2.0f;
            }
            bVar = bVar2;
        }
        rectF.offset(0.0f, 0.0f);
        if (bVar.getTarget() == 36197 && !bVar.C) {
            return false;
        }
        bVar.m(uf8, rectF, rectF2);
        return true;
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void G(uf8 uf8) {
        int i;
        this.Q = 1;
        this.P = true;
        int i2 = this.G;
        int i3 = this.r;
        if (i3 != 0) {
            i = 2;
        } else {
            i = 0;
        }
        if (i != 0) {
            uf8.l(i);
            int s = s() / 2;
            int p = p() / 2;
            uf8.e((float) s, (float) p);
            uf8.m((float) i3);
            uf8.e((float) (-s), (float) (-p));
        }
        try {
            a aVar = this.F;
            if (aVar != null && (aVar instanceof flf)) {
                flf flf = (flf) aVar;
                flf.a[] aVarArr = flf.f4192a;
            }
            if (i2 == this.B || T()) {
                egj egj = this.o;
                if (egj != null) {
                    egj.a(uf8, this.H, this.O, Math.round(((float) this.m) * this.p), Math.round(((float) this.n) * this.p));
                    egj egj2 = this.o;
                    if (egj2 instanceof m52) {
                        ((m52) egj2).getClass();
                    }
                    if (T() || (this.o instanceof r29)) {
                        t();
                    }
                }
            } else {
                egj egj3 = this.o;
                if (egj3 != null) {
                    egj3.c();
                }
                V(uf8);
            }
            if (!this.P) {
                t();
            } else if (!this.U) {
                this.U = true;
                int size = this.s.size();
                for (int i4 = 0; i4 < size; i4++) {
                    b valueAt = this.s.valueAt(i4);
                    if (valueAt != null) {
                        synchronized (valueAt) {
                            if (!valueAt.u()) {
                                if (valueAt.N == 8) {
                                    X(valueAt);
                                } else {
                                    W(valueAt);
                                }
                            }
                        }
                    }
                }
            }
        } finally {
            if (i != 0) {
                uf8.j();
            }
        }
    }

    public final void N(int i, int i2, int i3) {
        b b2;
        b R = R(0, i, i2, i3);
        boolean z = true;
        if (R == null) {
            synchronized (this) {
                b2 = this.t.b();
                if (b2 != null) {
                    b2.N = 1;
                    b2.H = 0;
                    b2.I = i;
                    b2.J = i2;
                    b2.K = i3;
                    b2.t();
                } else {
                    b2 = new b(i, i2, i3);
                }
                if (this.V) {
                    z = false;
                }
                b2.v = z;
            }
            this.s.put(((((long) i2) | (((((long) 0) << 16) | ((long) i)) << 16)) << 16) | ((long) i3), b2);
        } else if (R.N == 2) {
            R.N = 1;
        }
    }

    public final void O() {
        ArrayList<Thread> arrayList = this.T;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                if (arrayList.get(i) != null) {
                    arrayList.get(i).interrupt();
                }
            }
            this.T.clear();
            this.T = null;
        }
    }

    public final void Q(Rect rect, float f, float f2, int i, float f3, int i2) {
        int i3;
        double radians = Math.toRadians((double) (-i2));
        double s = (double) s();
        double p = (double) p();
        double cos = Math.cos(radians);
        double sin = Math.sin(radians);
        double d2 = cos * s;
        double d3 = sin * p;
        double d4 = sin * s;
        double d5 = cos * p;
        float ceil = (float) ((int) Math.ceil(Math.max(Math.abs(d2 - d3), Math.abs(d2 + d3))));
        float f4 = 2.0f * f3;
        int floor = (int) Math.floor((double) (f - (ceil / f4)));
        float ceil2 = (float) ((int) Math.ceil(Math.max(Math.abs(d4 + d5), Math.abs(d4 - d5))));
        int floor2 = (int) Math.floor((double) (f2 - (ceil2 / f4)));
        int ceil3 = (int) Math.ceil((double) ((ceil / f3) + ((float) floor)));
        int ceil4 = (int) Math.ceil((double) ((ceil2 / f3) + ((float) floor2)));
        int i4 = 1024 << i;
        int i5 = 0;
        if (i4 == 0) {
            i3 = 0;
        } else {
            int max = Math.max(0, (floor / i4) * i4);
            i3 = Math.max(0, (floor2 / i4) * i4);
            i5 = max;
        }
        rect.set(i5, i3, Math.min(this.m, ceil3), Math.min(this.n, ceil4));
    }

    public final b R(int i, int i2, int i3, int i4) {
        return this.s.get(((((long) i3) | (((((long) i) << 16) | ((long) i2)) << 16)) << 16) | ((long) i4));
    }

    public final b S(int i, int i2, int i3) {
        b R;
        b R2 = R(this.C, i, i2, i3);
        if (R2 != null && R2.u()) {
            return R2;
        }
        for (int i4 = 0; i4 < 6; i4++) {
            if (!(i4 == this.G || this.C == i4 || (R = R(i4, i, i2, i3)) == null || !R.u())) {
                return R;
            }
        }
        return null;
    }

    public final boolean T() {
        if (r3d.f9262a) {
            egj egj = this.o;
            if (egj instanceof g9m) {
                ((g9m) egj).getClass();
                return true;
            }
        } else {
            egj egj2 = this.o;
            if ((egj2 instanceof m52) && ((m52) egj2).e()) {
                return true;
            }
        }
        return false;
    }

    public final void U(float f, float f2, float f3, int i) {
        int i2;
        int i3;
        int i4;
        int s = s();
        int p = p();
        float f4 = 1.0f / f3;
        int i5 = 0;
        while (i5 < 31 && ((float) (1 << i5)) <= f4) {
            i5++;
        }
        int intValue = ((Integer) tgc.f(Integer.valueOf(i5 - 1), 0, Integer.valueOf(this.B))).intValue();
        this.G = intValue;
        if (intValue != this.B) {
            Rect rect = this.y;
            Q(rect, f, f2, intValue, f3, i);
            this.H = Math.round(((((float) rect.left) - f) * f3) + (((float) s) / 2.0f));
            this.O = Math.round(((((float) rect.top) - f2) * f3) + (((float) p) / 2.0f));
            i2 = this.G;
            if (((float) (1 << i2)) * f3 > 0.75f) {
                i2--;
            }
        } else {
            this.H = Math.round((((float) s) / 2.0f) - (f * f3));
            this.O = Math.round((((float) p) / 2.0f) - (f2 * f3));
            i2 = intValue - this.z.length;
        }
        float f5 = 1.0f / this.q;
        int i6 = 0;
        while (i6 < 31 && ((float) (1 << i6)) <= f5) {
            i6++;
        }
        int max = Math.max(0, Math.min(((Integer) tgc.f(Integer.valueOf(i6 - 1), 0, Integer.valueOf(this.B))).intValue(), Math.min(i2, this.B - this.z.length)));
        int i7 = this.B;
        if (i7 > 0) {
            i3 = Math.min(this.z.length + max, i7);
        } else {
            i3 = 0;
        }
        Rect[] rectArr = this.z;
        int i8 = max;
        while (i8 < i3) {
            int i9 = i8 + 1;
            Q(rectArr[i8 - max], f, f2, i8, 1.0f / ((float) (1 << i9)), i);
            i8 = i9;
        }
        if (i % 90 == 0) {
            synchronized (this) {
                this.v.a();
                this.u.a();
                int i10 = 0;
                this.U = false;
                int size = this.s.size();
                while (i10 < size) {
                    b valueAt = this.s.valueAt(i10);
                    if (valueAt != null && ((i4 = valueAt.K) < max || i4 >= i3 || !rectArr[i4 - max].contains(valueAt.I, valueAt.J))) {
                        this.s.removeAt(i10);
                        i10--;
                        size--;
                        Y(valueAt);
                    }
                    i10++;
                }
                for (int i11 = max; i11 < i3; i11++) {
                    int i12 = 1024 << i11;
                    Rect rect2 = rectArr[i11 - max];
                    int i13 = rect2.bottom;
                    for (int i14 = rect2.top; i14 < i13; i14 += i12) {
                        int i15 = rect2.right;
                        for (int i16 = rect2.left; i16 < i15; i16 += i12) {
                            N(i16, i14, i11);
                        }
                    }
                }
            }
            t();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:91:0x01cc, code lost:
        if (P(r15, r20, r11, r12) != false) goto L_0x0203;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void V(com.oplus.aiunit.vision.uf8 r20) {
        /*
        // Method dump skipped, instructions count: 532
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.o8m.V(com.oplus.aiunit.vision.uf8):void");
    }

    public final synchronized void W(b bVar) {
        if (bVar.N == 1) {
            bVar.N = 2;
            if (this.v.c(bVar)) {
                try {
                    notifyAll();
                } catch (Exception e2) {
                    kg8.M("TileImageView", e2);
                }
            }
        }
    }

    public final void X(b bVar) {
        com.oplus.gallery.photoeditor.gl.widget.a aVar;
        synchronized (this) {
            this.u.c(bVar);
        }
        if (!this.A.c && (aVar = this.g) != null) {
            this.A.c = true;
            aVar.b(this.A);
        }
    }

    public final synchronized void Y(b bVar) {
        if (bVar != null) {
            if (bVar.N == 4) {
                bVar.N = 32;
                return;
            }
            bVar.N = 64;
            dsa dsa = bVar.M;
            if (dsa != null) {
                Bitmap bitmap = dsa.f;
                if (bitmap != null) {
                    Y.e(bitmap);
                }
                bVar.M = null;
            }
            this.t.c(bVar);
        }
    }

    public final void Z() {
        if (this.T != null) {
            for (int i = 0; i < this.T.size(); i++) {
                try {
                    Thread thread = this.T.get(i);
                    if (thread != null) {
                        ((c) thread).a();
                    }
                } catch (Exception e2) {
                    kg8.M("TileImageView", e2);
                    return;
                }
            }
        }
    }

    public final boolean a0(float f, float f2, float f3, float f4, int i) {
        if (this.D == f && this.E == f2 && this.p == f3 && this.r == i) {
            return false;
        }
        this.D = f;
        this.E = f2;
        this.p = f3;
        this.q = f4;
        this.r = i;
        U(f, f2, f3, i);
        t();
        return true;
    }

    @Override // com.oplus.aiunit.vision.hg8
    public final void z(boolean z, int i, int i2, int i3, int i4) {
        if (z) {
            U(this.D, this.E, this.p, this.r);
        }
    }
}
