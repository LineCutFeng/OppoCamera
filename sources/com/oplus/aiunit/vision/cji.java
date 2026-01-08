package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.oq1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RectangleContent.java */
/* loaded from: classes.dex */
public final class cji implements oq1.a, bfb, jue {
    public final String c;
    public final boolean d;
    public final g1c e;
    public final oq1<?, PointF> f;
    public final oq1<?, PointF> g;
    public final e38 h;
    public boolean j;

    /* renamed from: a  reason: collision with root package name */
    public final Path f2820a = new Path();
    public final RectF b = new RectF();
    public final qo4 i = new qo4();

    public cji(g1c g1c, a aVar, eji eji) {
        this.c = eji.f3713a;
        this.d = eji.e;
        this.e = g1c;
        oq1<PointF, PointF> a2 = eji.b.a();
        this.f = a2;
        oq1<PointF, PointF> a3 = eji.c.a();
        this.g = a3;
        oq1<?, ?> a4 = eji.d.a();
        this.h = (e38) a4;
        aVar.b(a2);
        aVar.b(a3);
        aVar.b(a4);
        a2.a(this);
        a3.a(this);
        a4.a(this);
    }

    @Override // com.oplus.aiunit.vision.oq1.a
    public final void d() {
        this.j = false;
        this.e.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.es4
    public final void e(List<es4> list, List<es4> list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i < arrayList.size()) {
                es4 es4 = (es4) arrayList.get(i);
                if (es4 instanceof p1n) {
                    p1n p1n = (p1n) es4;
                    if (p1n.c == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                        this.i.f9082a.add(p1n);
                        p1n.b(this);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void f(xeb xeb, int i, ArrayList arrayList, xeb xeb2) {
        x0d.d(xeb, i, arrayList, xeb2, this);
    }

    @Override // com.oplus.aiunit.vision.zeb
    public final void g(@Nullable r1c r1c, Object obj) {
        if (obj == m1c.j) {
            this.g.k(r1c);
        } else if (obj == m1c.l) {
            this.f.k(r1c);
        } else if (obj == m1c.k) {
            this.h.k(r1c);
        }
    }

    @Override // com.oplus.aiunit.vision.es4
    public final String getName() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.jue
    public final Path getPath() {
        float f;
        boolean z = this.j;
        Path path = this.f2820a;
        if (z) {
            return path;
        }
        path.reset();
        if (this.d) {
            this.j = true;
            return path;
        }
        PointF f2 = this.g.f();
        float f3 = f2.x / 2.0f;
        float f4 = f2.y / 2.0f;
        e38 e38 = this.h;
        if (e38 == null) {
            f = 0.0f;
        } else {
            f = e38.l();
        }
        float min = Math.min(f3, f4);
        if (f > min) {
            f = min;
        }
        PointF f5 = this.f.f();
        path.moveTo(f5.x + f3, (f5.y - f4) + f);
        path.lineTo(f5.x + f3, (f5.y + f4) - f);
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        RectF rectF = this.b;
        if (i > 0) {
            float f6 = f5.x + f3;
            float f7 = f * 2.0f;
            float f8 = f5.y + f4;
            rectF.set(f6 - f7, f8 - f7, f6, f8);
            path.arcTo(rectF, 0.0f, 90.0f, false);
        }
        path.lineTo((f5.x - f3) + f, f5.y + f4);
        if (i > 0) {
            float f9 = f5.x - f3;
            float f10 = f5.y + f4;
            float f11 = f * 2.0f;
            rectF.set(f9, f10 - f11, f11 + f9, f10);
            path.arcTo(rectF, 90.0f, 90.0f, false);
        }
        path.lineTo(f5.x - f3, (f5.y - f4) + f);
        if (i > 0) {
            float f12 = f5.x - f3;
            float f13 = f5.y - f4;
            float f14 = f * 2.0f;
            rectF.set(f12, f13, f12 + f14, f14 + f13);
            path.arcTo(rectF, 180.0f, 90.0f, false);
        }
        path.lineTo((f5.x + f3) - f, f5.y - f4);
        if (i > 0) {
            float f15 = f5.x + f3;
            float f16 = f * 2.0f;
            float f17 = f5.y - f4;
            rectF.set(f15 - f16, f17, f15, f16 + f17);
            path.arcTo(rectF, 270.0f, 90.0f, false);
        }
        path.close();
        this.i.a(path);
        this.j = true;
        return path;
    }
}
