package com.oplus.aiunit.vision;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import androidx.annotation.Nullable;
import com.oplus.anim.model.content.ShapeStroke;
import com.oplus.anim.model.layer.a;

/* compiled from: StrokeContent.java */
/* loaded from: classes7.dex */
public final class mel extends lw1 {
    public final a r;
    public final String s;
    public final boolean t;
    public final gk4 u;
    @Nullable
    public jan v;

    public mel(az6 az6, a aVar, ShapeStroke shapeStroke) {
        super(az6, aVar, shapeStroke.g.toPaintCap(), shapeStroke.h.toPaintJoin(), shapeStroke.i, shapeStroke.e, shapeStroke.f, shapeStroke.c, shapeStroke.b);
        this.r = aVar;
        this.s = shapeStroke.f13217a;
        this.t = shapeStroke.j;
        pq1<Integer, Integer> a2 = shapeStroke.d.a();
        this.u = (gk4) a2;
        a2.a(this);
        aVar.b(a2);
    }

    @Override // com.oplus.aiunit.vision.lw1, com.oplus.aiunit.vision.mw5
    public final void c(Canvas canvas, Matrix matrix, int i) {
        if (!this.t) {
            gk4 gk4 = this.u;
            int l = gk4.l(gk4.b(), gk4.d());
            lgb lgb = this.i;
            lgb.setColor(l);
            jan jan = this.v;
            if (jan != null) {
                lgb.setColorFilter((ColorFilter) jan.f());
            }
            super.c(canvas, matrix, i);
        }
    }

    @Override // com.oplus.aiunit.vision.lw1, com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        super.f(a07, obj);
        Integer num = cz6.b;
        gk4 gk4 = this.u;
        if (obj == num) {
            gk4.k(a07);
        } else if (obj == cz6.K) {
            jan jan = this.v;
            a aVar = this.r;
            if (jan != null) {
                aVar.p(jan);
            }
            if (a07 == null) {
                this.v = null;
                return;
            }
            jan jan2 = new jan(a07, null);
            this.v = jan2;
            jan2.a(this);
            aVar.b(gk4);
        }
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final String getName() {
        return this.s;
    }
}
