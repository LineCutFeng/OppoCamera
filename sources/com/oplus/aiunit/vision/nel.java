package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.ShapeStroke;
import com.airbnb.lottie.model.layer.a;

/* compiled from: StrokeContent.java */
/* loaded from: classes.dex */
public final class nel extends kw1 {
    public final a o;
    public final String p;
    public final boolean q;
    public final hk4 r;
    @Nullable
    public kan s;

    public nel(g1c g1c, a aVar, ShapeStroke shapeStroke) {
        super(g1c, aVar, shapeStroke.g.toPaintCap(), shapeStroke.h.toPaintJoin(), shapeStroke.i, shapeStroke.e, shapeStroke.f, shapeStroke.c, shapeStroke.b);
        this.o = aVar;
        this.p = shapeStroke.f463a;
        this.q = shapeStroke.j;
        oq1<Integer, Integer> a2 = shapeStroke.d.a();
        this.r = (hk4) a2;
        a2.a(this);
        aVar.b(a2);
    }

    @Override // com.oplus.aiunit.vision.kw1, com.oplus.aiunit.vision.nw5
    public final void c(Canvas canvas, Matrix matrix, int i) {
        if (!this.q) {
            hk4 hk4 = this.r;
            int l = hk4.l(hk4.b(), hk4.d());
            mgb mgb = this.i;
            mgb.setColor(l);
            kan kan = this.s;
            if (kan != null) {
                mgb.setColorFilter((ColorFilter) kan.f());
            }
            super.c(canvas, matrix, i);
        }
    }

    @Override // com.oplus.aiunit.vision.kw1, com.oplus.aiunit.vision.zeb
    public final void g(@Nullable r1c r1c, Object obj) {
        super.g(r1c, obj);
        Integer num = m1c.b;
        hk4 hk4 = this.r;
        if (obj == num) {
            hk4.k(r1c);
        } else if (obj == m1c.E) {
            kan kan = this.s;
            a aVar = this.o;
            if (kan != null) {
                aVar.m(kan);
            }
            if (r1c == null) {
                this.s = null;
                return;
            }
            kan kan2 = new kan(r1c, null);
            this.s = kan2;
            kan2.a(this);
            aVar.b(hk4);
        }
    }

    @Override // com.oplus.aiunit.vision.es4
    public final String getName() {
        return this.p;
    }
}
