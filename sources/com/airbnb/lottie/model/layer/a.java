package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.Mask;
import com.airbnb.lottie.model.layer.Layer;
import com.oplus.aiunit.vision.e38;
import com.oplus.aiunit.vision.es4;
import com.oplus.aiunit.vision.g1c;
import com.oplus.aiunit.vision.jgb;
import com.oplus.aiunit.vision.jqm;
import com.oplus.aiunit.vision.mgb;
import com.oplus.aiunit.vision.nac;
import com.oplus.aiunit.vision.nw5;
import com.oplus.aiunit.vision.ohc;
import com.oplus.aiunit.vision.oq1;
import com.oplus.aiunit.vision.ove;
import com.oplus.aiunit.vision.qdj;
import com.oplus.aiunit.vision.r1c;
import com.oplus.aiunit.vision.rw0;
import com.oplus.aiunit.vision.sq1;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.xeb;
import com.oplus.aiunit.vision.zeb;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: BaseLayer.java */
/* loaded from: classes.dex */
public abstract class a implements nw5, oq1.a, zeb {
    public final mgb f;
    public final g1c m;
    public final Layer n;
    @Nullable
    public final nac o;
    @Nullable
    public e38 p;
    @Nullable
    public a q;
    @Nullable
    public a r;
    public List<a> s;
    public final jqm u;
    public boolean v;
    public boolean w;
    @Nullable
    public mgb x;

    /* renamed from: a  reason: collision with root package name */
    public final Path f468a = new Path();
    public final Matrix b = new Matrix();
    public final mgb c = new mgb(1);
    public final mgb d = new mgb(PorterDuff.Mode.DST_IN, 0);
    public final mgb e = new mgb(PorterDuff.Mode.DST_OUT, 0);
    public final mgb g = new mgb(PorterDuff.Mode.CLEAR);
    public final RectF h = new RectF();
    public final RectF i = new RectF();
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public final Matrix l = new Matrix();
    public final ArrayList t = new ArrayList();

    /* compiled from: BaseLayer.java */
    /* renamed from: com.airbnb.lottie.model.layer.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class C0009a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f469a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[Mask.MaskMode.values().length];
            b = iArr;
            try {
                iArr[Mask.MaskMode.MASK_MODE_NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[Mask.MaskMode.MASK_MODE_SUBTRACT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[Mask.MaskMode.MASK_MODE_INTERSECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[Mask.MaskMode.MASK_MODE_ADD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[Layer.LayerType.values().length];
            f469a = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f469a[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f469a[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f469a[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f469a[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f469a[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f469a[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public a(g1c g1c, Layer layer) {
        boolean z = true;
        mgb mgb = new mgb(1);
        this.f = mgb;
        this.v = true;
        this.m = g1c;
        this.n = layer;
        vdo.a(new StringBuilder(), layer.c, "#draw");
        if (layer.u == Layer.MatteType.INVERT) {
            mgb.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            mgb.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        rw0 rw0 = layer.i;
        rw0.getClass();
        jqm jqm = new jqm(rw0);
        this.u = jqm;
        jqm.b(this);
        List<Mask> list = layer.h;
        if (list != null && !list.isEmpty()) {
            nac nac = new nac(list);
            this.o = nac;
            Iterator it = nac.f7511a.iterator();
            while (it.hasNext()) {
                ((oq1) it.next()).a(this);
            }
            Iterator it2 = this.o.b.iterator();
            while (it2.hasNext()) {
                oq1<?, ?> oq1 = (oq1) it2.next();
                b(oq1);
                oq1.a(this);
            }
        }
        Layer layer2 = this.n;
        if (!layer2.t.isEmpty()) {
            e38 e38 = new e38(layer2.t);
            this.p = e38;
            e38.b = true;
            e38.a(new sq1(this));
            z = this.p.f().floatValue() != 1.0f ? false : z;
            if (z != this.v) {
                this.v = z;
                this.m.invalidateSelf();
            }
            b(this.p);
        } else if (true != this.v) {
            this.v = true;
            this.m.invalidateSelf();
        }
    }

    @Override // com.oplus.aiunit.vision.nw5
    @CallSuper
    public void a(RectF rectF, Matrix matrix, boolean z) {
        this.h.set(0.0f, 0.0f, 0.0f, 0.0f);
        h();
        Matrix matrix2 = this.l;
        matrix2.set(matrix);
        if (z) {
            List<a> list = this.s;
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    matrix2.preConcat(this.s.get(size).u.d());
                }
            } else {
                a aVar = this.r;
                if (aVar != null) {
                    matrix2.preConcat(aVar.u.d());
                }
            }
        }
        matrix2.preConcat(this.u.d());
    }

    public final void b(@Nullable oq1<?, ?> oq1) {
        if (oq1 != null) {
            this.t.add(oq1);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:99:0x02fe  */
    @Override // com.oplus.aiunit.vision.nw5
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(android.graphics.Canvas r19, android.graphics.Matrix r20, int r21) {
        /*
        // Method dump skipped, instructions count: 900
        */
        throw new UnsupportedOperationException("Method not decompiled: com.airbnb.lottie.model.layer.a.c(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    @Override // com.oplus.aiunit.vision.oq1.a
    public final void d() {
        this.m.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void f(xeb xeb, int i, ArrayList arrayList, xeb xeb2) {
        a aVar = this.q;
        Layer layer = this.n;
        if (aVar != null) {
            String str = aVar.n.c;
            xeb2.getClass();
            xeb xeb3 = new xeb(xeb2);
            xeb3.f12076a.add(str);
            if (xeb.a(i, this.q.n.c)) {
                a aVar2 = this.q;
                xeb xeb4 = new xeb(xeb3);
                xeb4.b = aVar2;
                arrayList.add(xeb4);
            }
            if (xeb.d(i, layer.c)) {
                this.q.n(xeb, xeb.b(i, this.q.n.c) + i, arrayList, xeb3);
            }
        }
        if (xeb.c(i, layer.c)) {
            String str2 = layer.c;
            if (!"__container".equals(str2)) {
                xeb2.getClass();
                xeb xeb5 = new xeb(xeb2);
                xeb5.f12076a.add(str2);
                if (xeb.a(i, str2)) {
                    xeb xeb6 = new xeb(xeb5);
                    xeb6.b = this;
                    arrayList.add(xeb6);
                }
                xeb2 = xeb5;
            }
            if (xeb.d(i, str2)) {
                n(xeb, xeb.b(i, str2) + i, arrayList, xeb2);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zeb
    @CallSuper
    public void g(@Nullable r1c r1c, Object obj) {
        this.u.c(r1c, obj);
    }

    @Override // com.oplus.aiunit.vision.es4
    public final String getName() {
        return this.n.c;
    }

    public final void h() {
        if (this.s == null) {
            if (this.r == null) {
                this.s = Collections.emptyList();
                return;
            }
            this.s = new ArrayList();
            for (a aVar = this.r; aVar != null; aVar = aVar.r) {
                this.s.add(aVar);
            }
        }
    }

    public final void i(Canvas canvas) {
        RectF rectF = this.h;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.g);
        jgb.a();
    }

    public abstract void j(Canvas canvas, Matrix matrix, int i);

    public final boolean k() {
        nac nac = this.o;
        if (nac == null || nac.f7511a.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void l() {
        ove ove = this.m.b.f12345a;
        String str = this.n.c;
        if (ove.f8244a) {
            HashMap hashMap = ove.c;
            ohc ohc = (ohc) hashMap.get(str);
            if (ohc == null) {
                ohc = new ohc();
                hashMap.put(str, ohc);
            }
            int i = ohc.f8055a + 1;
            ohc.f8055a = i;
            if (i == Integer.MAX_VALUE) {
                ohc.f8055a = i / 2;
            }
            if (str.equals("__container")) {
                for (ove.a aVar : ove.b) {
                    aVar.a();
                }
            }
        }
    }

    public final void m(oq1<?, ?> oq1) {
        this.t.remove(oq1);
    }

    public void o(boolean z) {
        if (z && this.x == null) {
            this.x = new mgb();
        }
        this.w = z;
    }

    public void p(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        jqm jqm = this.u;
        oq1<Integer, Integer> oq1 = jqm.j;
        if (oq1 != null) {
            oq1.j(f);
        }
        oq1<?, Float> oq12 = jqm.m;
        if (oq12 != null) {
            oq12.j(f);
        }
        oq1<?, Float> oq13 = jqm.n;
        if (oq13 != null) {
            oq13.j(f);
        }
        oq1<PointF, PointF> oq14 = jqm.f;
        if (oq14 != null) {
            oq14.j(f);
        }
        oq1<?, PointF> oq15 = jqm.g;
        if (oq15 != null) {
            oq15.j(f);
        }
        oq1<qdj, qdj> oq16 = jqm.h;
        if (oq16 != null) {
            oq16.j(f);
        }
        oq1<Float, Float> oq17 = jqm.i;
        if (oq17 != null) {
            oq17.j(f);
        }
        e38 e38 = jqm.k;
        if (e38 != null) {
            e38.j(f);
        }
        e38 e382 = jqm.l;
        if (e382 != null) {
            e382.j(f);
        }
        int i = 0;
        nac nac = this.o;
        if (nac != null) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList = nac.f7511a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((oq1) arrayList.get(i2)).j(f);
                i2++;
            }
        }
        float f2 = this.n.m;
        if (f2 != 0.0f) {
            f /= f2;
        }
        e38 e383 = this.p;
        if (e383 != null) {
            e383.j(f / f2);
        }
        a aVar = this.q;
        if (aVar != null) {
            aVar.p(aVar.n.m * f);
        }
        while (true) {
            ArrayList arrayList2 = this.t;
            if (i < arrayList2.size()) {
                ((oq1) arrayList2.get(i)).j(f);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.es4
    public final void e(List<es4> list, List<es4> list2) {
    }

    public void n(xeb xeb, int i, ArrayList arrayList, xeb xeb2) {
    }
}
