package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.pq1;
import com.oplus.anim.model.layer.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* compiled from: RepeaterContent.java */
/* loaded from: classes7.dex */
public final class fui implements mw5, iue, i99, pq1.a, afb {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f4287a = new Matrix();
    public final Path b = new Path();
    public final az6 c;
    public final a d;
    public final String e;
    public final boolean f;
    public final d38 g;
    public final d38 h;
    public final iqm i;
    public ms4 j;

    public fui(az6 az6, a aVar, dui dui) {
        this.c = az6;
        this.d = aVar;
        this.e = dui.f3423a;
        this.f = dui.e;
        pq1<Float, Float> a2 = dui.b.a();
        this.g = (d38) a2;
        aVar.b(a2);
        a2.a(this);
        pq1<Float, Float> a3 = dui.c.a();
        this.h = (d38) a3;
        aVar.b(a3);
        a3.a(this);
        qw0 qw0 = dui.d;
        qw0.getClass();
        iqm iqm = new iqm(qw0);
        this.i = iqm;
        iqm.a(aVar);
        iqm.b(this);
    }

    @Override // com.oplus.aiunit.vision.mw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        this.j.a(rectF, matrix, z);
    }

    @Override // com.oplus.aiunit.vision.i99
    public final void b(ListIterator<ds4> listIterator) {
        if (this.j == null) {
            while (listIterator.hasPrevious() && listIterator.previous() != this) {
            }
            ArrayList arrayList = new ArrayList();
            while (listIterator.hasPrevious()) {
                arrayList.add(listIterator.previous());
                listIterator.remove();
            }
            Collections.reverse(arrayList);
            this.j = new ms4(this.c, this.d, "Repeater", this.f, arrayList, null);
        }
    }

    @Override // com.oplus.aiunit.vision.mw5
    public final void c(Canvas canvas, Matrix matrix, int i) {
        float floatValue = this.g.f().floatValue();
        float floatValue2 = this.h.f().floatValue();
        iqm iqm = this.i;
        float floatValue3 = iqm.m.f().floatValue() / 100.0f;
        float floatValue4 = iqm.n.f().floatValue() / 100.0f;
        int i2 = (int) floatValue;
        while (true) {
            i2--;
            if (i2 >= 0) {
                Matrix matrix2 = this.f4287a;
                matrix2.set(matrix);
                float f = (float) i2;
                matrix2.preConcat(iqm.e(f + floatValue2));
                PointF pointF = w0d.f11513a;
                this.j.c(canvas, matrix2, (int) ((((floatValue4 - floatValue3) * (f / floatValue)) + floatValue3) * ((float) i)));
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        this.c.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final void e(List<ds4> list, List<ds4> list2) {
        this.j.e(list, list2);
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        if (!this.i.c(a07, obj)) {
            if (obj == cz6.u) {
                this.g.k(a07);
            } else if (obj == cz6.v) {
                this.h.k(a07);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final String getName() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.iue
    public final Path getPath() {
        Path path = this.j.getPath();
        Path path2 = this.b;
        path2.reset();
        float floatValue = this.g.f().floatValue();
        float floatValue2 = this.h.f().floatValue();
        int i = (int) floatValue;
        while (true) {
            i--;
            if (i < 0) {
                return path2;
            }
            Matrix matrix = this.f4287a;
            matrix.set(this.i.e(((float) i) + floatValue2));
            path2.addPath(path, matrix);
        }
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void h(web web, int i, ArrayList arrayList, web web2) {
        w0d.d(web, i, arrayList, web2, this);
        for (int i2 = 0; i2 < this.j.h.size(); i2++) {
            ds4 ds4 = this.j.h.get(i2);
            if (ds4 instanceof afb) {
                w0d.d(web, i, arrayList, web2, (afb) ds4);
            }
        }
    }
}
