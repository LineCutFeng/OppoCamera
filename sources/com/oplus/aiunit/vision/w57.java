package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.pq1;
import com.oplus.anim.model.content.ShapeTrimPath;
import com.oplus.anim.model.layer.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: EllipseContent.java */
/* loaded from: classes7.dex */
public final class w57 implements iue, pq1.a, afb {
    public final String b;
    public final az6 c;
    public final ehh d;
    public final pq1<?, PointF> e;
    public final rb3 f;
    public boolean h;

    /* renamed from: a  reason: collision with root package name */
    public final Path f11564a = new Path();
    public final po4 g = new po4();

    public w57(az6 az6, a aVar, rb3 rb3) {
        this.b = rb3.f9354a;
        this.c = az6;
        pq1<?, ?> a2 = rb3.c.a();
        this.d = (ehh) a2;
        pq1<PointF, PointF> a3 = rb3.b.a();
        this.e = a3;
        this.f = rb3;
        aVar.b(a2);
        aVar.b(a3);
        a2.a(this);
        a3.a(this);
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        this.h = false;
        this.c.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final void e(List<ds4> list, List<ds4> list2) {
        int i = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i < arrayList.size()) {
                ds4 ds4 = (ds4) arrayList.get(i);
                if (ds4 instanceof o1n) {
                    o1n o1n = (o1n) ds4;
                    if (o1n.c == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                        this.g.f8588a.add(o1n);
                        o1n.b(this);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        if (obj == cz6.k) {
            this.d.k(a07);
        } else if (obj == cz6.n) {
            this.e.k(a07);
        }
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final String getName() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.iue
    public final Path getPath() {
        boolean z = this.h;
        Path path = this.f11564a;
        if (z) {
            return path;
        }
        path.reset();
        rb3 rb3 = this.f;
        if (rb3.e) {
            this.h = true;
            return path;
        }
        PointF f = this.d.f();
        float f2 = f.x / 2.0f;
        float f3 = f.y / 2.0f;
        float f4 = f2 * 0.55228f;
        float f5 = f3 * 0.55228f;
        path.reset();
        if (rb3.d) {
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

    @Override // com.oplus.aiunit.vision.yeb
    public final void h(web web, int i, ArrayList arrayList, web web2) {
        w0d.d(web, i, arrayList, web2, this);
    }
}
