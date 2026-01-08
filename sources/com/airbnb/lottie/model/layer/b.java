package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.fwl;
import com.oplus.aiunit.vision.g1c;
import com.oplus.aiunit.vision.gnd;
import com.oplus.aiunit.vision.gua;
import com.oplus.aiunit.vision.jgb;
import com.oplus.aiunit.vision.kan;
import com.oplus.aiunit.vision.m1c;
import com.oplus.aiunit.vision.oq1;
import com.oplus.aiunit.vision.p0c;
import com.oplus.aiunit.vision.q9n;
import com.oplus.aiunit.vision.r1c;
import com.oplus.aiunit.vision.r5k;
import com.oplus.aiunit.vision.rzk;
import com.oplus.aiunit.vision.uv0;
import com.oplus.aiunit.vision.xeb;
import com.oplus.aiunit.vision.y0c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: CompositionLayer.java */
/* loaded from: classes.dex */
public final class b extends a {
    @Nullable
    public oq1<Float, Float> y;
    public final ArrayList z = new ArrayList();
    public final RectF A = new RectF();
    public final RectF B = new RectF();
    public final Paint C = new Paint();

    /* compiled from: CompositionLayer.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f470a;

        static {
            int[] iArr = new int[Layer.MatteType.values().length];
            f470a = iArr;
            try {
                iArr[Layer.MatteType.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f470a[Layer.MatteType.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public b(g1c g1c, Layer layer, List<Layer> list, y0c y0c) {
        super(g1c, layer);
        int i;
        a aVar;
        a aVar2;
        uv0 uv0 = layer.s;
        if (uv0 != null) {
            oq1<Float, Float> a2 = uv0.a();
            this.y = a2;
            b(a2);
            this.y.a(this);
        } else {
            this.y = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(y0c.i.size());
        int size = list.size() - 1;
        a aVar3 = null;
        while (true) {
            if (size >= 0) {
                Layer layer2 = list.get(size);
                switch (a.C0009a.f469a[layer2.e.ordinal()]) {
                    case 1:
                        aVar2 = new r5k(g1c, layer2);
                        break;
                    case 2:
                        aVar2 = new b(g1c, layer2, y0c.c.get(layer2.g), y0c);
                        break;
                    case 3:
                        aVar2 = new rzk(g1c, layer2);
                        break;
                    case 4:
                        aVar2 = new gua(g1c, layer2);
                        break;
                    case 5:
                        aVar2 = new gnd(g1c, layer2);
                        break;
                    case 6:
                        aVar2 = new fwl(g1c, layer2);
                        break;
                    default:
                        StringBuilder sb = new StringBuilder("Unknown layer type ");
                        sb.append(layer2.e);
                        p0c.b(sb.toString());
                        aVar2 = null;
                        break;
                }
                if (aVar2 != null) {
                    longSparseArray.put(aVar2.n.d, aVar2);
                    if (aVar3 != null) {
                        aVar3.q = aVar2;
                        aVar3 = null;
                    } else {
                        this.z.add(0, aVar2);
                        int i2 = a.f470a[layer2.u.ordinal()];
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
            if (!(aVar4 == null || (aVar = (a) longSparseArray.get(aVar4.n.f)) == null)) {
                aVar4.r = aVar;
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.nw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        super.a(rectF, matrix, z);
        ArrayList arrayList = this.z;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.A;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((a) arrayList.get(size)).a(rectF2, this.l, true);
            rectF.union(rectF2);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.zeb
    public final void g(@Nullable r1c r1c, Object obj) {
        super.g(r1c, obj);
        if (obj != m1c.C) {
            return;
        }
        if (r1c == null) {
            oq1<Float, Float> oq1 = this.y;
            if (oq1 != null) {
                oq1.k(null);
                return;
            }
            return;
        }
        kan kan = new kan(r1c, null);
        this.y = kan;
        kan.a(this);
        b(this.y);
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void j(Canvas canvas, Matrix matrix, int i) {
        boolean z;
        boolean z2;
        RectF rectF = this.B;
        Layer layer = this.n;
        rectF.set(0.0f, 0.0f, (float) layer.o, (float) layer.p);
        matrix.mapRect(rectF);
        boolean z3 = this.m.p;
        ArrayList arrayList = this.z;
        if (!z3 || arrayList.size() <= 1 || i == 255) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            Paint paint = this.C;
            paint.setAlpha(i);
            q9n.a aVar = q9n.f8881a;
            canvas.saveLayer(rectF, paint);
            jgb.a();
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!rectF.isEmpty()) {
                z2 = canvas.clipRect(rectF);
            } else {
                z2 = true;
            }
            if (z2) {
                ((a) arrayList.get(size)).c(canvas, matrix, i);
            }
        }
        canvas.restore();
        jgb.a();
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void n(xeb xeb, int i, ArrayList arrayList, xeb xeb2) {
        int i2 = 0;
        while (true) {
            ArrayList arrayList2 = this.z;
            if (i2 < arrayList2.size()) {
                ((a) arrayList2.get(i2)).f(xeb, i, arrayList, xeb2);
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void o(boolean z) {
        super.o(z);
        Iterator it = this.z.iterator();
        while (it.hasNext()) {
            ((a) it.next()).o(z);
        }
    }

    @Override // com.airbnb.lottie.model.layer.a
    public final void p(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        super.p(f);
        oq1<Float, Float> oq1 = this.y;
        Layer layer = this.n;
        if (oq1 != null) {
            y0c y0c = this.m.b;
            f = ((oq1.f().floatValue() * layer.b.m) - layer.b.k) / ((y0c.l - y0c.k) + 0.01f);
        }
        if (this.y == null) {
            y0c y0c2 = layer.b;
            f -= layer.n / (y0c2.l - y0c2.k);
        }
        float f2 = layer.m;
        if (f2 != 0.0f) {
            f /= f2;
        }
        ArrayList arrayList = this.z;
        int size = arrayList.size();
        while (true) {
            size--;
            if (size >= 0) {
                ((a) arrayList.get(size)).p(f);
            } else {
                return;
            }
        }
    }
}
