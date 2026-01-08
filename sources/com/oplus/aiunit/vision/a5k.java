package com.oplus.aiunit.vision;

import android.graphics.Path;
import com.oplus.aiunit.vision.pq1;
import com.oplus.anim.model.content.ShapeTrimPath;
import com.oplus.anim.model.layer.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: ShapeContent.java */
/* loaded from: classes7.dex */
public final class a5k implements iue, pq1.a {
    public final boolean b;
    public final az6 c;
    public final o5k d;
    public boolean e;

    /* renamed from: a  reason: collision with root package name */
    public final Path f1796a = new Path();
    public final po4 f = new po4();

    public a5k(az6 az6, a aVar, t5k t5k) {
        t5k.getClass();
        this.b = t5k.d;
        this.c = az6;
        o5k o5k = new o5k((List) t5k.c.b);
        this.d = o5k;
        aVar.b(o5k);
        o5k.a(this);
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        this.e = false;
        this.c.invalidateSelf();
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final void e(List<ds4> list, List<ds4> list2) {
        ArrayList arrayList = null;
        int i = 0;
        while (true) {
            ArrayList arrayList2 = (ArrayList) list;
            if (i < arrayList2.size()) {
                ds4 ds4 = (ds4) arrayList2.get(i);
                if (ds4 instanceof o1n) {
                    o1n o1n = (o1n) ds4;
                    if (o1n.c == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                        this.f.f8588a.add(o1n);
                        o1n.b(this);
                        i++;
                    }
                }
                if (ds4 instanceof s5k) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add((s5k) ds4);
                }
                i++;
            } else {
                this.d.k = arrayList;
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.iue
    public final Path getPath() {
        boolean z = this.e;
        Path path = this.f1796a;
        if (z) {
            return path;
        }
        path.reset();
        if (this.b) {
            this.e = true;
            return path;
        }
        Path f = this.d.f();
        if (f == null) {
            return path;
        }
        path.set(f);
        path.setFillType(Path.FillType.EVEN_ODD);
        this.f.a(path);
        this.e = true;
        return path;
    }
}
