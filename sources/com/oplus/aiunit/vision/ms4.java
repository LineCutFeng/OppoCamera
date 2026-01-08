package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.pq1;
import com.oplus.aiunit.vision.s9n;
import com.oplus.anim.model.layer.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ContentGroup.java */
/* loaded from: classes7.dex */
public final class ms4 implements mw5, iue, pq1.a, yeb {

    /* renamed from: a  reason: collision with root package name */
    public final lgb f7311a;
    public final RectF b;
    public final Matrix c;
    public final Path d;
    public final RectF e;
    public final String f;
    public final boolean g;
    public final List<ds4> h;
    public final az6 i;
    @Nullable
    public ArrayList j;
    @Nullable
    public final iqm k;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ms4(com.oplus.aiunit.vision.az6 r8, com.oplus.anim.model.layer.a r9, com.oplus.aiunit.vision.k5k r10, com.oplus.aiunit.vision.ky6 r11) {
        /*
            r7 = this;
            java.lang.String r3 = r10.f6161a
            boolean r4 = r10.c
            java.util.ArrayList r5 = new java.util.ArrayList
            java.util.List<com.oplus.aiunit.vision.xs4> r10 = r10.b
            int r0 = r10.size()
            r5.<init>(r0)
            r0 = 0
            r1 = r0
        L_0x0011:
            int r2 = r10.size()
            if (r1 >= r2) goto L_0x0029
            java.lang.Object r2 = r10.get(r1)
            com.oplus.aiunit.vision.xs4 r2 = (com.oplus.aiunit.vision.xs4) r2
            com.oplus.aiunit.vision.ds4 r2 = r2.a(r8, r11, r9)
            if (r2 == 0) goto L_0x0026
            r5.add(r2)
        L_0x0026:
            int r1 = r1 + 1
            goto L_0x0011
        L_0x0029:
            int r11 = r10.size()
            if (r0 >= r11) goto L_0x0040
            java.lang.Object r11 = r10.get(r0)
            com.oplus.aiunit.vision.xs4 r11 = (com.oplus.aiunit.vision.xs4) r11
            boolean r1 = r11 instanceof com.oplus.aiunit.vision.qw0
            if (r1 == 0) goto L_0x003d
            com.oplus.aiunit.vision.qw0 r11 = (com.oplus.aiunit.vision.qw0) r11
            r6 = r11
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
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ms4.<init>(com.oplus.aiunit.vision.az6, com.oplus.anim.model.layer.a, com.oplus.aiunit.vision.k5k, com.oplus.aiunit.vision.ky6):void");
    }

    @Override // com.oplus.aiunit.vision.mw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        Matrix matrix2 = this.c;
        matrix2.set(matrix);
        iqm iqm = this.k;
        if (iqm != null) {
            matrix2.preConcat(iqm.d());
        }
        RectF rectF2 = this.e;
        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
        List<ds4> list = this.h;
        int size = list.size();
        while (true) {
            size--;
            if (size >= 0) {
                ds4 ds4 = list.get(size);
                if (ds4 instanceof mw5) {
                    ((mw5) ds4).a(rectF2, matrix2, z);
                    rectF.union(rectF2);
                }
            } else {
                return;
            }
        }
    }

    public final List<iue> b() {
        if (this.j == null) {
            this.j = new ArrayList();
            int i = 0;
            while (true) {
                List<ds4> list = this.h;
                if (i >= list.size()) {
                    break;
                }
                ds4 ds4 = list.get(i);
                if (ds4 instanceof iue) {
                    this.j.add((iue) ds4);
                }
                i++;
            }
        }
        return this.j;
    }

    @Override // com.oplus.aiunit.vision.mw5
    public final void c(Canvas canvas, Matrix matrix, int i) {
        boolean z;
        int i2;
        if (!this.g) {
            Matrix matrix2 = this.c;
            matrix2.set(matrix);
            iqm iqm = this.k;
            if (iqm != null) {
                matrix2.preConcat(iqm.d());
                pq1<Integer, Integer> pq1 = iqm.j;
                if (pq1 == null) {
                    i2 = 100;
                } else {
                    i2 = pq1.f().intValue();
                }
                i = (int) ((((((float) i2) / 100.0f) * ((float) i)) / 255.0f) * 255.0f);
            }
            boolean z2 = this.i.u;
            boolean z3 = false;
            List<ds4> list = this.h;
            if (z2) {
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    if (i3 >= list.size()) {
                        z = false;
                        break;
                    }
                    if ((list.get(i3) instanceof mw5) && (i4 = i4 + 1) >= 2) {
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
                lgb lgb = this.f7311a;
                lgb.setAlpha(i);
                s9n.a aVar = s9n.f9815a;
                canvas.saveLayer(rectF, lgb);
                hgb.a();
            }
            if (z3) {
                i = 255;
            }
            for (int size = list.size() - 1; size >= 0; size--) {
                ds4 ds4 = list.get(size);
                if (ds4 instanceof mw5) {
                    ((mw5) ds4).c(canvas, matrix2, i);
                }
            }
            if (z3) {
                canvas.restore();
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        this.i.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final void e(List<ds4> list, List<ds4> list2) {
        int size = list.size();
        List<ds4> list3 = this.h;
        ArrayList arrayList = new ArrayList(list3.size() + size);
        arrayList.addAll(list);
        for (int size2 = list3.size() - 1; size2 >= 0; size2--) {
            ds4 ds4 = list3.get(size2);
            ds4.e(arrayList, list3.subList(0, size2));
            arrayList.add(ds4);
        }
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        iqm iqm = this.k;
        if (iqm != null) {
            iqm.c(a07, obj);
        }
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final String getName() {
        return this.f;
    }

    @Override // com.oplus.aiunit.vision.iue
    public final Path getPath() {
        Matrix matrix = this.c;
        matrix.reset();
        iqm iqm = this.k;
        if (iqm != null) {
            matrix.set(iqm.d());
        }
        Path path = this.d;
        path.reset();
        if (this.g) {
            return path;
        }
        List<ds4> list = this.h;
        for (int size = list.size() - 1; size >= 0; size--) {
            ds4 ds4 = list.get(size);
            if (ds4 instanceof iue) {
                path.addPath(((iue) ds4).getPath(), matrix);
            }
        }
        return path;
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void h(web web, int i, ArrayList arrayList, web web2) {
        String str = this.f;
        if (web.c(i, str) || "__container".equals(str)) {
            if (!"__container".equals(str)) {
                web2.getClass();
                web web3 = new web(web2);
                web3.f11664a.add(str);
                if (web.a(i, str)) {
                    web web4 = new web(web3);
                    web4.b = this;
                    arrayList.add(web4);
                }
                web2 = web3;
            }
            if (web.d(i, str)) {
                int b = web.b(i, str) + i;
                int i2 = 0;
                while (true) {
                    List<ds4> list = this.h;
                    if (i2 < list.size()) {
                        ds4 ds4 = list.get(i2);
                        if (ds4 instanceof yeb) {
                            ((yeb) ds4).h(web, b, arrayList, web2);
                        }
                        i2++;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public ms4(az6 az6, a aVar, String str, boolean z, ArrayList arrayList, @Nullable qw0 qw0) {
        this.f7311a = new lgb();
        this.b = new RectF();
        this.c = new Matrix();
        this.d = new Path();
        this.e = new RectF();
        this.f = str;
        this.i = az6;
        this.g = z;
        this.h = arrayList;
        if (qw0 != null) {
            iqm iqm = new iqm(qw0);
            this.k = iqm;
            iqm.a(aVar);
            iqm.b(this);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            ds4 ds4 = (ds4) arrayList.get(size);
            if (ds4 instanceof i99) {
                arrayList2.add((i99) ds4);
            }
        }
        int size2 = arrayList2.size();
        while (true) {
            size2--;
            if (size2 >= 0) {
                ((i99) arrayList2.get(size2)).b(arrayList.listIterator(arrayList.size()));
            } else {
                return;
            }
        }
    }
}
