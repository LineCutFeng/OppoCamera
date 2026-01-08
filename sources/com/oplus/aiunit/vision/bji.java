package com.oplus.aiunit.vision;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import com.oplus.aiunit.vision.pq1;
import com.oplus.anim.model.content.ShapeTrimPath;
import com.oplus.anim.model.layer.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: RectangleContent.java */
/* loaded from: classes7.dex */
public final class bji implements pq1.a, afb, iue {
    public final String c;
    public final boolean d;
    public final az6 e;
    public final pq1<?, PointF> f;
    public final pq1<?, PointF> g;
    public final d38 h;
    public boolean k;

    /* renamed from: a  reason: collision with root package name */
    public final Path f2397a = new Path();
    public final RectF b = new RectF();
    public final po4 i = new po4();
    @Nullable
    public pq1<Float, Float> j = null;

    public bji(az6 az6, a aVar, dji dji) {
        this.c = dji.f3306a;
        this.d = dji.e;
        this.e = az6;
        pq1<PointF, PointF> a2 = dji.b.a();
        this.f = a2;
        pq1<PointF, PointF> a3 = dji.c.a();
        this.g = a3;
        pq1<?, ?> a4 = dji.d.a();
        this.h = (d38) a4;
        aVar.b(a2);
        aVar.b(a3);
        aVar.b(a4);
        a2.a(this);
        a3.a(this);
        a4.a(this);
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        this.k = false;
        this.e.invalidateSelf();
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
                        this.i.f8588a.add(o1n);
                        o1n.b(this);
                        i++;
                    }
                }
                if (ds4 instanceof m6j) {
                    this.j = ((m6j) ds4).b;
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void f(@Nullable a07 a07, Object obj) {
        if (obj == cz6.l) {
            this.g.k(a07);
        } else if (obj == cz6.n) {
            this.f.k(a07);
        } else if (obj == cz6.m) {
            this.h.k(a07);
        }
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final String getName() {
        return this.c;
    }

    @Override // com.oplus.aiunit.vision.iue
    public final Path getPath() {
        float f;
        pq1<Float, Float> pq1;
        boolean z = this.k;
        Path path = this.f2397a;
        if (z) {
            return path;
        }
        path.reset();
        if (this.d) {
            this.k = true;
            return path;
        }
        PointF f2 = this.g.f();
        float f3 = f2.x / 2.0f;
        float f4 = f2.y / 2.0f;
        d38 d38 = this.h;
        if (d38 == null) {
            f = 0.0f;
        } else {
            f = d38.l();
        }
        if (f == 0.0f && (pq1 = this.j) != null) {
            f = Math.min(pq1.f().floatValue(), Math.min(f3, f4));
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
        this.k = true;
        return path;
    }

    @Override // com.oplus.aiunit.vision.yeb
    public final void h(web web, int i, ArrayList arrayList, web web2) {
        w0d.d(web, i, arrayList, web2, this);
    }
}
