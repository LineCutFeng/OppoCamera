package com.oplus.aiunit.vision;

import android.graphics.Path;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.oq1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShapeContent.java */
/* loaded from: classes.dex */
public final class b5k implements jue, oq1.a {
    public final boolean b;
    public final g1c c;
    public final p5k d;
    public boolean e;

    /* renamed from: a  reason: collision with root package name */
    public final Path f2222a = new Path();
    public final qo4 f = new qo4();

    public b5k(g1c g1c, a aVar, u5k u5k) {
        u5k.getClass();
        this.b = u5k.d;
        this.c = g1c;
        oq1<d5k, Path> a2 = u5k.c.a();
        this.d = (p5k) a2;
        aVar.b(a2);
        a2.a(this);
    }

    @Override // com.oplus.aiunit.vision.oq1.a
    public final void d() {
        this.e = false;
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
                        this.f.f9082a.add(p1n);
                        p1n.b(this);
                    }
                }
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.jue
    public final Path getPath() {
        boolean z = this.e;
        Path path = this.f2222a;
        if (z) {
            return path;
        }
        path.reset();
        if (this.b) {
            this.e = true;
            return path;
        }
        path.set(this.d.f());
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f.a(path);
        this.e = true;
        return path;
    }
}
