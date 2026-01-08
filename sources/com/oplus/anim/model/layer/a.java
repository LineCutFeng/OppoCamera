package com.oplus.anim.model.layer;

import android.graphics.BlurMaskFilter;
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
import com.oplus.aiunit.vision.a07;
import com.oplus.aiunit.vision.az6;
import com.oplus.aiunit.vision.by5;
import com.oplus.aiunit.vision.d38;
import com.oplus.aiunit.vision.ds4;
import com.oplus.aiunit.vision.hgb;
import com.oplus.aiunit.vision.iqm;
import com.oplus.aiunit.vision.lgb;
import com.oplus.aiunit.vision.mac;
import com.oplus.aiunit.vision.mw5;
import com.oplus.aiunit.vision.n72;
import com.oplus.aiunit.vision.nhc;
import com.oplus.aiunit.vision.pdj;
import com.oplus.aiunit.vision.pq1;
import com.oplus.aiunit.vision.pve;
import com.oplus.aiunit.vision.qw0;
import com.oplus.aiunit.vision.vdo;
import com.oplus.aiunit.vision.web;
import com.oplus.aiunit.vision.yeb;
import com.oplus.anim.model.content.Mask;
import com.oplus.anim.model.layer.Layer;
import com.oplus.anim.model.layer.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* compiled from: BaseLayer.java */
/* loaded from: classes7.dex */
public abstract class a implements mw5, pq1.a, yeb {
    @Nullable
    public BlurMaskFilter B;
    public final lgb g;
    public final az6 o;
    public final Layer p;
    @Nullable
    public final mac q;
    @Nullable
    public d38 r;
    @Nullable
    public a s;
    @Nullable
    public a t;
    public List<a> u;
    public final iqm w;
    public boolean x;
    public boolean y;
    @Nullable
    public lgb z;

    /* renamed from: a  reason: collision with root package name */
    public final Path f13222a = new Path();
    public final Matrix b = new Matrix();
    public final Matrix c = new Matrix();
    public final lgb d = new lgb(1);
    public final lgb e = new lgb(PorterDuff.Mode.DST_IN, 0);
    public final lgb f = new lgb(PorterDuff.Mode.DST_OUT, 0);
    public final lgb h = new lgb(PorterDuff.Mode.CLEAR);
    public final RectF i = new RectF();
    public final RectF j = new RectF();
    public final RectF k = new RectF();
    public final RectF l = new RectF();
    public final RectF m = new RectF();
    public final Matrix n = new Matrix();
    public final ArrayList v = new ArrayList();
    public float A = 0.0f;

    /* compiled from: BaseLayer.java */
    /* renamed from: com.oplus.anim.model.layer.a$a  reason: collision with other inner class name */
    /* loaded from: classes7.dex */
    public static /* synthetic */ class C0615a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13223a;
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
            f13223a = iArr2;
            try {
                iArr2[Layer.LayerType.SHAPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f13223a[Layer.LayerType.PRE_COMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f13223a[Layer.LayerType.SOLID.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f13223a[Layer.LayerType.IMAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f13223a[Layer.LayerType.NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f13223a[Layer.LayerType.TEXT.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f13223a[Layer.LayerType.UNKNOWN.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
        }
    }

    public a(az6 az6, Layer layer) {
        boolean z = true;
        lgb lgb = new lgb(1);
        this.g = lgb;
        this.x = true;
        this.o = az6;
        this.p = layer;
        vdo.a(new StringBuilder(), layer.c, "#draw");
        if (layer.u == Layer.MatteType.INVERT) {
            lgb.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        } else {
            lgb.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        }
        qw0 qw0 = layer.i;
        qw0.getClass();
        iqm iqm = new iqm(qw0);
        this.w = iqm;
        iqm.b(this);
        List<Mask> list = layer.h;
        if (list != null && !list.isEmpty()) {
            mac mac = new mac(list);
            this.q = mac;
            Iterator it = mac.f7096a.iterator();
            while (it.hasNext()) {
                ((pq1) it.next()).a(this);
            }
            Iterator it2 = this.q.b.iterator();
            while (it2.hasNext()) {
                pq1<?, ?> pq1 = (pq1) it2.next();
                b(pq1);
                pq1.a(this);
            }
        }
        Layer layer2 = this.p;
        if (!layer2.t.isEmpty()) {
            d38 d38 = new d38(layer2.t);
            this.r = d38;
            d38.b = true;
            d38.a(new pq1.a() { // from class: com.oplus.aiunit.vision.rq1
                @Override // com.oplus.aiunit.vision.pq1.a
                public final void d() {
                    boolean z2;
                    a aVar = a.this;
                    if (aVar.r.l() == 1.0f) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (z2 != aVar.x) {
                        aVar.x = z2;
                        aVar.o.invalidateSelf();
                    }
                }
            });
            z = this.r.f().floatValue() != 1.0f ? false : z;
            if (z != this.x) {
                this.x = z;
                this.o.invalidateSelf();
            }
            b(this.r);
        } else if (true != this.x) {
            this.x = true;
            this.o.invalidateSelf();
        }
    }

    @Override // com.oplus.aiunit.vision.mw5
    @CallSuper
    public void a(RectF rectF, Matrix matrix, boolean z) {
        this.i.set(0.0f, 0.0f, 0.0f, 0.0f);
        i();
        Matrix matrix2 = this.n;
        matrix2.set(matrix);
        if (z) {
            List<a> list = this.u;
            if (list != null) {
                int size = list.size();
                while (true) {
                    size--;
                    if (size < 0) {
                        break;
                    }
                    matrix2.preConcat(this.u.get(size).w.d());
                }
            } else {
                a aVar = this.t;
                if (aVar != null) {
                    matrix2.preConcat(aVar.w.d());
                }
            }
        }
        matrix2.preConcat(this.w.d());
    }

    public final void b(@Nullable pq1<?, ?> pq1) {
        if (pq1 != null) {
            this.v.add(pq1);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:107:0x031a  */
    @Override // com.oplus.aiunit.vision.mw5
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(android.graphics.Canvas r19, android.graphics.Matrix r20, int r21) {
        /*
        // Method dump skipped, instructions count: 928
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.anim.model.layer.a.c(android.graphics.Canvas, android.graphics.Matrix, int):void");
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        this.o.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.yeb
    @CallSuper
    public void f(@Nullable a07 a07, Object obj) {
        this.w.c(a07, obj);
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final String getName() {
        return this.p.c;
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void h(web web, int i, ArrayList arrayList, web web2) {
        a aVar = this.s;
        Layer layer = this.p;
        if (aVar != null) {
            String str = aVar.p.c;
            web2.getClass();
            web web3 = new web(web2);
            web3.f11664a.add(str);
            if (web.a(i, this.s.p.c)) {
                a aVar2 = this.s;
                web web4 = new web(web3);
                web4.b = aVar2;
                arrayList.add(web4);
            }
            if (web.d(i, layer.c)) {
                this.s.q(web, web.b(i, this.s.p.c) + i, arrayList, web3);
            }
        }
        if (web.c(i, layer.c)) {
            String str2 = layer.c;
            if (!"__container".equals(str2)) {
                web2.getClass();
                web web5 = new web(web2);
                web5.f11664a.add(str2);
                if (web.a(i, str2)) {
                    web web6 = new web(web5);
                    web6.b = this;
                    arrayList.add(web6);
                }
                web2 = web5;
            }
            if (web.d(i, str2)) {
                q(web, web.b(i, str2) + i, arrayList, web2);
            }
        }
    }

    public final void i() {
        if (this.u == null) {
            if (this.t == null) {
                this.u = Collections.emptyList();
                return;
            }
            this.u = new ArrayList();
            for (a aVar = this.t; aVar != null; aVar = aVar.t) {
                this.u.add(aVar);
            }
        }
    }

    public final void j(Canvas canvas) {
        RectF rectF = this.i;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.h);
        hgb.a();
    }

    public abstract void k(Canvas canvas, Matrix matrix, int i);

    @Nullable
    public n72 l() {
        return this.p.w;
    }

    @Nullable
    public by5 m() {
        return this.p.x;
    }

    public final boolean n() {
        mac mac = this.q;
        if (mac == null || mac.f7096a.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void o() {
        pve pve = this.o.f2156a.f6532a;
        String str = this.p.c;
        if (pve.f8710a) {
            HashMap hashMap = pve.c;
            nhc nhc = (nhc) hashMap.get(str);
            if (nhc == null) {
                nhc = new nhc();
                hashMap.put(str, nhc);
            }
            int i = nhc.f7600a + 1;
            nhc.f7600a = i;
            if (i == Integer.MAX_VALUE) {
                nhc.f7600a = i / 2;
            }
            if (str.equals("__container")) {
                for (pve.a aVar : pve.b) {
                    aVar.a();
                }
            }
        }
    }

    public final void p(pq1<?, ?> pq1) {
        this.v.remove(pq1);
    }

    public void r(boolean z) {
        if (z && this.z == null) {
            this.z = new lgb();
        }
        this.y = z;
    }

    public void s(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        iqm iqm = this.w;
        pq1<Integer, Integer> pq1 = iqm.j;
        if (pq1 != null) {
            pq1.j(f);
        }
        pq1<?, Float> pq12 = iqm.m;
        if (pq12 != null) {
            pq12.j(f);
        }
        pq1<?, Float> pq13 = iqm.n;
        if (pq13 != null) {
            pq13.j(f);
        }
        pq1<PointF, PointF> pq14 = iqm.f;
        if (pq14 != null) {
            pq14.j(f);
        }
        pq1<?, PointF> pq15 = iqm.g;
        if (pq15 != null) {
            pq15.j(f);
        }
        pq1<pdj, pdj> pq16 = iqm.h;
        if (pq16 != null) {
            pq16.j(f);
        }
        pq1<Float, Float> pq17 = iqm.i;
        if (pq17 != null) {
            pq17.j(f);
        }
        d38 d38 = iqm.k;
        if (d38 != null) {
            d38.j(f);
        }
        d38 d382 = iqm.l;
        if (d382 != null) {
            d382.j(f);
        }
        int i = 0;
        mac mac = this.q;
        if (mac != null) {
            int i2 = 0;
            while (true) {
                ArrayList arrayList = mac.f7096a;
                if (i2 >= arrayList.size()) {
                    break;
                }
                ((pq1) arrayList.get(i2)).j(f);
                i2++;
            }
        }
        d38 d383 = this.r;
        if (d383 != null) {
            d383.j(f);
        }
        a aVar = this.s;
        if (aVar != null) {
            aVar.s(f);
        }
        while (true) {
            ArrayList arrayList2 = this.v;
            if (i < arrayList2.size()) {
                ((pq1) arrayList2.get(i)).j(f);
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final void e(List<ds4> list, List<ds4> list2) {
    }

    public void q(web web, int i, ArrayList arrayList, web web2) {
    }
}
