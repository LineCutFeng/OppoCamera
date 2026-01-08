package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.pq1;
import com.oplus.anim.model.content.ShapeTrimPath;
import com.oplus.anim.model.layer.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TrimPathContent.java */
/* loaded from: classes7.dex */
public final class o1n implements ds4, pq1.a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f7872a;
    public final ArrayList b = new ArrayList();
    public final ShapeTrimPath.Type c;
    public final d38 d;
    public final d38 e;
    public final d38 f;

    public o1n(a aVar, ShapeTrimPath shapeTrimPath) {
        shapeTrimPath.getClass();
        this.f7872a = shapeTrimPath.e;
        this.c = shapeTrimPath.f13219a;
        pq1<Float, Float> a2 = shapeTrimPath.b.a();
        this.d = (d38) a2;
        pq1<Float, Float> a3 = shapeTrimPath.c.a();
        this.e = (d38) a3;
        pq1<Float, Float> a4 = shapeTrimPath.d.a();
        this.f = (d38) a4;
        aVar.b(a2);
        aVar.b(a3);
        aVar.b(a4);
        a2.a(this);
        a3.a(this);
        a4.a(this);
    }

    public final void b(pq1.a aVar) {
        this.b.add(aVar);
    }

    @Override // com.oplus.aiunit.vision.pq1.a
    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                ((pq1.a) arrayList.get(i)).d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.ds4
    public final void e(List<ds4> list, List<ds4> list2) {
    }
}
