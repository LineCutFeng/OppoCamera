package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.oq1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EllipseContent.java */
/* loaded from: classes.dex */
public final class x57 implements jue, oq1.a, bfb {
    public final String b;
    public final g1c c;
    public final fhh d;
    public final oq1<?, PointF> e;
    public final sb3 f;
    public boolean h;

    /* renamed from: a  reason: collision with root package name */
    public final Path f11978a = new Path();
    public final qo4 g = new qo4();

    public x57(g1c g1c, a aVar, sb3 sb3) {
        this.b = sb3.f9832a;
        this.c = g1c;
        oq1<?, ?> a2 = sb3.c.a();
        this.d = (fhh) a2;
        oq1<PointF, PointF> a3 = sb3.b.a();
        this.e = a3;
        this.f = sb3;
        aVar.b(a2);
        aVar.b(a3);
        a2.a(this);
        a3.a(this);
    }

    @Override // com.oplus.aiunit.vision.oq1.a
    public final void d() {
        this.h = false;
        this.c.invalidateSelf();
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
                        this.g.f9082a.add(p1n);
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
        if (obj == m1c.i) {
            this.d.k(r1c);
        } else if (obj == m1c.l) {
            this.e.k(r1c);
        }
    }

    @Override // com.oplus.aiunit.vision.es4
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.jue
    public final Path getPath() {
        boolean z = this.h;
        Path path = this.f11978a;
        if (z) {
            return path;
        }
        path.reset();
        sb3 sb3 = this.f;
        if (sb3.e) {
            this.h = true;
            return path;
        }
        PointF f = this.d.f();
        float f2 = f.x / 2.0f;
        float f3 = f.y / 2.0f;
        float f4 = f2 * 0.55228f;
        float f5 = f3 * 0.55228f;
        path.reset();
        if (sb3.d) {
            float f6 = -f3;
            path.moveTo(0.0f, f6);
            float f7 = 0.0f - f4;
            float f8 = -f2;
            float f9 = 0.0f - f5;
            path.cubicTo(f7, f6, f8, f9, f8, 0.0f);
            float f10 = f5 + 0.0f;
            path.cubicTo(f8, f10, f7, f3, 0.0f, f3);
            float f11 = f4 + 0.0f;
            path.cubicTo(f11, f3, f2, f10, f2, 0.0f);
            path.cubicTo(f2, f9, f11, f6, 0.0f, f6);
        } else {
            float f12 = -f3;
            path.moveTo(0.0f, f12);
            float f13 = f4 + 0.0f;
            float f14 = 0.0f - f5;
            path.cubicTo(f13, f12, f2, f14, f2, 0.0f);
            float f15 = f5 + 0.0f;
            path.cubicTo(f2, f15, f13, f3, 0.0f, f3);
            float f16 = 0.0f - f4;
            float f17 = -f2;
            path.cubicTo(f16, f3, f17, f15, f17, 0.0f);
            path.cubicTo(f17, f14, f16, f12, 0.0f, f12);
        }
        PointF f18 = this.e.f();
        path.offset(f18.x, f18.y);
        path.close();
        this.g.a(path);
        this.h = true;
        return path;
    }
}
