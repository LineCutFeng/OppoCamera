package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.oq1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;

/* compiled from: RepeaterContent.java */
/* loaded from: classes.dex */
public final class gui implements nw5, jue, j99, oq1.a, bfb {

    /* renamed from: a  reason: collision with root package name */
    public final Matrix f4760a = new Matrix();
    public final Path b = new Path();
    public final g1c c;
    public final a d;
    public final String e;
    public final boolean f;
    public final e38 g;
    public final e38 h;
    public final jqm i;
    public ns4 j;

    public gui(g1c g1c, a aVar, eui eui) {
        this.c = g1c;
        this.d = aVar;
        this.e = eui.f3855a;
        this.f = eui.e;
        oq1<Float, Float> a2 = eui.b.a();
        this.g = (e38) a2;
        aVar.b(a2);
        a2.a(this);
        oq1<Float, Float> a3 = eui.c.a();
        this.h = (e38) a3;
        aVar.b(a3);
        a3.a(this);
        rw0 rw0 = eui.d;
        rw0.getClass();
        jqm jqm = new jqm(rw0);
        this.i = jqm;
        jqm.a(aVar);
        jqm.b(this);
    }

    @Override // com.oplus.aiunit.vision.nw5
    public final void a(RectF rectF, Matrix matrix, boolean z) {
        this.j.a(rectF, matrix, z);
    }

    @Override // com.oplus.aiunit.vision.j99
    public final void b(ListIterator<es4> listIterator) {
        if (this.j == null) {
            while (listIterator.hasPrevious() && listIterator.previous() != this) {
            }
            ArrayList arrayList = new ArrayList();
            while (listIterator.hasPrevious()) {
                arrayList.add(listIterator.previous());
                listIterator.remove();
            }
            Collections.reverse(arrayList);
            this.j = new ns4(this.c, this.d, "Repeater", this.f, arrayList, null);
        }
    }

    @Override // com.oplus.aiunit.vision.nw5
    public final void c(Canvas canvas, Matrix matrix, int i) {
        float floatValue = this.g.f().floatValue();
        float floatValue2 = this.h.f().floatValue();
        jqm jqm = this.i;
        float floatValue3 = jqm.m.f().floatValue() / 100.0f;
        float floatValue4 = jqm.n.f().floatValue() / 100.0f;
        int i2 = (int) floatValue;
        while (true) {
            i2--;
            if (i2 >= 0) {
                Matrix matrix2 = this.f4760a;
                matrix2.set(matrix);
                float f = (float) i2;
                matrix2.preConcat(jqm.e(f + floatValue2));
                PointF pointF = x0d.f11925a;
                this.j.c(canvas, matrix2, (int) ((((floatValue4 - floatValue3) * (f / floatValue)) + floatValue3) * ((float) i)));
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.oq1.a
    public final void d() {
        this.c.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.es4
    public final void e(List<es4> list, List<es4> list2) {
        this.j.e(list, list2);
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void f(xeb xeb, int i, ArrayList arrayList, xeb xeb2) {
        x0d.d(xeb, i, arrayList, xeb2, this);
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void g(@Nullable r1c r1c, Object obj) {
        if (!this.i.c(r1c, obj)) {
            if (obj == m1c.s) {
                this.g.k(r1c);
            } else if (obj == m1c.t) {
                this.h.k(r1c);
            }
        }
    }

    @Override // com.oplus.aiunit.vision.es4
    public final String getName() {
        return this.e;
    }

    @Override // com.oplus.aiunit.vision.jue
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
            Matrix matrix = this.f4760a;
            matrix.set(this.i.e(((float) i) + floatValue2));
            path2.addPath(path, matrix);
        }
    }
}
