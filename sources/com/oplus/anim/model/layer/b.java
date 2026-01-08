package com.oplus.anim.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.oplus.aiunit.vision.a07;
import com.oplus.aiunit.vision.az6;
import com.oplus.aiunit.vision.cz6;
import com.oplus.aiunit.vision.fnd;
import com.oplus.aiunit.vision.fua;
import com.oplus.aiunit.vision.gwl;
import com.oplus.aiunit.vision.hgb;
import com.oplus.aiunit.vision.jan;
import com.oplus.aiunit.vision.ky6;
import com.oplus.aiunit.vision.l0c;
import com.oplus.aiunit.vision.pq1;
import com.oplus.aiunit.vision.q5k;
import com.oplus.aiunit.vision.qzk;
import com.oplus.aiunit.vision.s9n;
import com.oplus.aiunit.vision.tv0;
import com.oplus.aiunit.vision.web;
import com.oplus.anim.model.layer.Layer;
import com.oplus.anim.model.layer.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: CompositionLayer.java */
/* loaded from: classes7.dex */
public final class b extends a {
    @Nullable
    public pq1<Float, Float> C;
    @Nullable
    public Boolean H;
    @Nullable
    public Boolean I;
    public final ArrayList D = new ArrayList();
    public final RectF E = new RectF();
    public final RectF F = new RectF();
    public final Paint G = new Paint();
    public boolean J = true;

    /* compiled from: CompositionLayer.java */
    /* loaded from: classes7.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f13224a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f13224a = iArr;
            try {
                iArr[Layer.MatteType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13224a[Layer.MatteType.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(az6 az6, Layer layer, List<Layer> list, ky6 ky6) {
        super(az6, layer);
        int i;
        a aVar;
        a aVar2;
        tv0 tv0 = layer.s;
        if (tv0 != null) {
            pq1<Float, Float> a2 = tv0.a();
            this.C = a2;
            b(a2);
            this.C.a(this);
        } else {
            this.C = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(ky6.i.size());
        int size = list.size() - 1;
        a aVar3 = null;
        while (true) {
            if (size >= 0) {
                Layer layer2 = list.get(size);
                switch (a.C0615a.f13223a[layer2.e.ordinal()]) {
                    case 1:
                        aVar2 = new q5k(ky6, az6, this, layer2);
                        break;
                    case 2:
                        aVar2 = new b(az6, layer2, ky6.c.get(layer2.g), ky6);
                        break;
                    case 3:
                        aVar2 = new qzk(az6, layer2);
                        break;
                    case 4:
                        aVar2 = new fua(az6, layer2);
                        break;
                    case 5:
                        aVar2 = new fnd(az6, layer2);
                        break;
                    case 6:
                        aVar2 = new gwl(az6, layer2);
                        break;
                    default:
                        StringBuilder sb = new StringBuilder("Unknown layer type ");
                        sb.append(layer2.e);
                        l0c.b(sb.toString());
                        aVar2 = null;
                        break;
                }
                if (aVar2 != null) {
                    longSparseArray.put(aVar2.p.d, aVar2);
                    if (aVar3 != null) {
                        aVar3.s = aVar2;
                        aVar3 = null;
                    } else {
                        this.D.add(0, aVar2);
                        int i2 = a.f13224a[layer2.u.ordinal()];
                        if (i2 == 1 || i2 == 2) {
                            aVar3 = aVar2;
                        }
                    }
                }
                size--;
            }
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            a aVar4 = (a) longSparseArray.get(longSparseArray.keyAt(i));
            if (!(aVar4 == null || (aVar = (a) longSparseArray.get(aVar4.p.f)) == null)) {
                aVar4.t = aVar;
            }
        }
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.mw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        ArrayList arrayList = this.D;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.E;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((a) arrayList.get(size)).a(rectF2, this.n, true);
            rectF.union(rectF2);
        }
    }

    @Override // com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        super.f(a07, obj);
        if (obj != cz6.E) {
            return;
        }
        if (a07 == null) {
            pq1<Float, Float> pq1 = this.C;
            if (pq1 != null) {
                pq1.k(null);
                return;
            }
            return;
        }
        jan jan = new jan(a07, null);
        this.C = jan;
        jan.a(this);
        b(this.C);
    }

    @Override // com.oplus.anim.model.layer.a
    public final void k(Canvas canvas, Matrix matrix, int i) {
        boolean z;
        boolean z2;
        boolean z3;
        RectF rectF = this.F;
        Layer layer = this.p;
        rectF.set(0.0f, 0.0f, layer.o, layer.p);
        matrix.mapRect(rectF);
        boolean z4 = this.o.u;
        ArrayList arrayList = this.D;
        if (!z4 || arrayList.size() <= 1 || i == 255) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Paint paint = this.G;
            paint.setAlpha(i);
            s9n.a aVar = s9n.f9815a;
            canvas.saveLayer(rectF, paint);
            hgb.a();
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (this.J || !"__container".equals(layer.c)) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (z2 || rectF.isEmpty()) {
                z3 = true;
            } else {
                z3 = canvas.clipRect(rectF);
            }
            if (z3) {
                ((a) arrayList.get(size)).c(canvas, matrix, i);
            }
        }
        canvas.restore();
        hgb.a();
    }

    @Override // com.oplus.anim.model.layer.a
    public final void q(web web, int i, ArrayList arrayList, web web2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.D;
            if (i2 < arrayList2.size()) {
                ((a) arrayList2.get(i2)).h(web, i, arrayList, web2);
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.anim.model.layer.a
    public final void r(boolean z) {
        super.r(z);
        Iterator it = this.D.iterator();
        while (it.hasNext()) {
            ((a) it.next()).r(z);
        }
    }

    @Override // com.oplus.anim.model.layer.a
    public final void s(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        super.s(f);
        pq1<Float, Float> pq1 = this.C;
        Layer layer = this.p;
        if (pq1 != null) {
            ky6 ky6 = this.o.f2156a;
            f = ((pq1.f().floatValue() * layer.b.m) - layer.b.k) / ((ky6.l - ky6.k) + 0.01f);
        }
        if (this.C == null) {
            ky6 ky62 = layer.b;
            f -= layer.n / (ky62.l - ky62.k);
        }
        if (layer.m != 0.0f && !"__container".equals(layer.c)) {
            f /= layer.m;
        }
        ArrayList arrayList = this.D;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                ((a) arrayList.get(size)).s(f);
            } else {
                return;
            }
        }
    }

    public final boolean t() {
        if (this.I == null) {
            ArrayList arrayList = this.D;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                a aVar = (a) arrayList.get(size);
                if (aVar instanceof q5k) {
                    if (aVar.n()) {
                        this.I = Boolean.TRUE;
                        return true;
                    }
                } else if ((aVar instanceof b) && ((b) aVar).t()) {
                    this.I = Boolean.TRUE;
                    return true;
                }
            }
            this.I = Boolean.FALSE;
        }
        return this.I.booleanValue();
    }
}
