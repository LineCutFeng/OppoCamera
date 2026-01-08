package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.oq1;
import com.oplus.aiunit.vision.q9n;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ContentGroup.java */
/* loaded from: classes.dex */
public final class ns4 implements nw5, jue, oq1.a, zeb {

    /* renamed from: a  reason: collision with root package name */
    public final mgb f7743a;
    public final RectF b;
    public final Matrix c;
    public final Path d;
    public final RectF e;
    public final String f;
    public final boolean g;
    public final List<es4> h;
    public final g1c i;
    @Nullable
    public ArrayList j;
    @Nullable
    public final jqm k;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ns4(com.oplus.aiunit.vision.g1c r8, com.airbnb.lottie.model.layer.a r9, com.oplus.aiunit.vision.l5k r10) {
        /*
            r7 = this;
            java.lang.String r3 = r10.f6628a
            boolean r4 = r10.c
            java.util.ArrayList r5 = new java.util.ArrayList
            java.util.List<com.oplus.aiunit.vision.ys4> r10 = r10.b
            int r0 = r10.size()
            r5.<init>(r0)
            r0 = 0
            r1 = r0
        L_0x0011:
            int r2 = r10.size()
            if (r1 >= r2) goto L_0x0029
            java.lang.Object r2 = r10.get(r1)
            com.oplus.aiunit.vision.ys4 r2 = (com.oplus.aiunit.vision.ys4) r2
            com.oplus.aiunit.vision.es4 r2 = r2.a(r8, r9)
            if (r2 == 0) goto L_0x0026
            r5.add(r2)
        L_0x0026:
            int r1 = r1 + 1
            goto L_0x0011
        L_0x0029:
            int r1 = r10.size()
            if (r0 >= r1) goto L_0x0040
            java.lang.Object r1 = r10.get(r0)
            com.oplus.aiunit.vision.ys4 r1 = (com.oplus.aiunit.vision.ys4) r1
            boolean r2 = r1 instanceof com.oplus.aiunit.vision.rw0
            if (r2 == 0) goto L_0x003d
            com.oplus.aiunit.vision.rw0 r1 = (com.oplus.aiunit.vision.rw0) r1
            r6 = r1
            goto L_0x0042
        L_0x003d:
            int r0 = r0 + 1
            goto L_0x0029
        L_0x0040:
            r10 = 0
            r6 = r10
        L_0x0042:
            r0 = r7
            r1 = r8
            r2 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ns4.<init>(com.oplus.aiunit.vision.g1c, com.airbnb.lottie.model.layer.a, com.oplus.aiunit.vision.l5k):void");
    }

    @Override // com.oplus.aiunit.vision.nw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Matrix matrix2 = this.c;
        matrix2.set(matrix);
        jqm jqm = this.k;
        if (jqm != null) {
            matrix2.preConcat(jqm.d());
        }
        RectF rectF2 = this.e;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        List<es4> list = this.h;
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                es4 es4 = list.get(size);
                if (es4 instanceof nw5) {
                    ((nw5) es4).a(rectF2, matrix2, z);
                    rectF.union(rectF2);
                }
            } else {
                return;
            }
        }
    }

    public final List<jue> b() {
        if (this.j == null) {
            this.j = new ArrayList();
            int i = 0;
            while (true) {
                List<es4> list = this.h;
                if (i >= list.size()) {
                    break;
                }
                es4 es4 = list.get(i);
                if (es4 instanceof jue) {
                    this.j.add((jue) es4);
                }
                i++;
            }
        }
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.nw5
    public final void c(Canvas canvas, Matrix matrix, int i) {
        boolean z;
        int i2;
        if (!this.g) {
            Matrix matrix2 = this.c;
            matrix2.set(matrix);
            jqm jqm = this.k;
            if (jqm != null) {
                matrix2.preConcat(jqm.d());
                oq1<Integer, Integer> oq1 = jqm.j;
                if (oq1 == null) {
                    i2 = 100;
                } else {
                    i2 = oq1.f().intValue();
                }
                i = (int) ((((((float) i2) / 100.0f) * ((float) i)) / 255.0f) * 255.0f);
            }
            boolean z2 = this.i.p;
            boolean z3 = false;
            List<es4> list = this.h;
            if (z2) {
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i3 >= list.size()) {
                        z = false;
                        break;
                    }
                    if ((list.get(i3) instanceof nw5) && (i4 = i4 + 1) >= 2) {
                        z = true;
                        break;
                    }
                    i3++;
                }
                if (z && i != 255) {
                    z3 = true;
                }
            }
            if (z3) {
                RectF rectF = this.b;
                rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                a(rectF, matrix2, true);
                mgb mgb = this.f7743a;
                mgb.setAlpha(i);
                q9n.a aVar = q9n.f8881a;
                canvas.saveLayer(rectF, mgb);
                jgb.a();
            }
            if (z3) {
                i = 255;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                es4 es4 = list.get(size);
                if (es4 instanceof nw5) {
                    ((nw5) es4).c(canvas, matrix2, i);
                }
            }
            if (z3) {
                canvas.restore();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.oq1.a
    public final void d() {
        this.i.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.es4
    public final void e(List<es4> list, List<es4> list2) {
        int size = list.size();
        List<es4> list3 = this.h;
        ArrayList arrayList = new ArrayList(list3.size() + size);
        arrayList.addAll(list);
        for (int size2 = list3.size() - 1; size2 >= 0; size2--) {
            es4 es4 = list3.get(size2);
            es4.e(arrayList, list3.subList(0, size2));
            arrayList.add(es4);
        }
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void f(xeb xeb, int i, ArrayList arrayList, xeb xeb2) {
        String str = this.f;
        if (xeb.c(i, str) || "__container".equals(str)) {
            if (!"__container".equals(str)) {
                xeb2.getClass();
                xeb xeb3 = new xeb(xeb2);
                xeb3.f12076a.add(str);
                if (xeb.a(i, str)) {
                    xeb xeb4 = new xeb(xeb3);
                    xeb4.b = this;
                    arrayList.add(xeb4);
                }
                xeb2 = xeb3;
            }
            if (xeb.d(i, str)) {
                int b = xeb.b(i, str) + i;
                int i2 = 0;
                while (true) {
                    List<es4> list = this.h;
                    if (i2 < list.size()) {
                        es4 es4 = list.get(i2);
                        if (es4 instanceof zeb) {
                            ((zeb) es4).f(xeb, b, arrayList, xeb2);
                        }
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void g(@Nullable r1c r1c, Object obj) {
        jqm jqm = this.k;
        if (jqm != null) {
            jqm.c(r1c, obj);
        }
    }

    @Override // com.oplus.aiunit.vision.es4
    public final String getName() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.jue
    public final Path getPath() {
        Matrix matrix = this.c;
        matrix.reset();
        jqm jqm = this.k;
        if (jqm != null) {
            matrix.set(jqm.d());
        }
        Path path = this.d;
        path.reset();
        if (this.g) {
            return path;
        }
        List<es4> list = this.h;
        for (int size = list.size() - 1; size >= 0; size--) {
            es4 es4 = list.get(size);
            if (es4 instanceof jue) {
                path.addPath(((jue) es4).getPath(), matrix);
            }
        }
        return path;
    }

    public ns4(g1c g1c, a aVar, String str, boolean z, ArrayList arrayList, @Nullable rw0 rw0) {
        this.f7743a = new mgb();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Path();
        this.e = new RectF();
        this.f = str;
        this.i = g1c;
        this.g = z;
        this.h = arrayList;
        if (rw0 != null) {
            jqm jqm = new jqm(rw0);
            this.k = jqm;
            jqm.a(aVar);
            jqm.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            es4 es4 = (es4) arrayList.get(size);
            if (es4 instanceof j99) {
                arrayList2.add((j99) es4);
            }
        }
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 >= 0) {
                ((j99) arrayList2.get(size2)).b(arrayList.listIterator(arrayList.size()));
            } else {
                return;
            }
        }
    }
}
