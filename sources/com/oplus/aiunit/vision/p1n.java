package com.oplus.aiunit.vision;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import com.airbnb.lottie.model.layer.a;
import com.oplus.aiunit.vision.oq1;
import java.util.ArrayList;
import java.util.List;

/* compiled from: TrimPathContent.java */
/* loaded from: classes.dex */
public final class p1n implements es4, oq1.a {

    /* renamed from: a  reason: collision with root package name */
    public final boolean f8316a;
    public final ArrayList b = new ArrayList();
    public final ShapeTrimPath.Type c;
    public final e38 d;
    public final e38 e;
    public final e38 f;

    public p1n(a aVar, ShapeTrimPath shapeTrimPath) {
        shapeTrimPath.getClass();
        this.f8316a = shapeTrimPath.e;
        this.c = shapeTrimPath.f465a;
        oq1<Float, Float> a2 = shapeTrimPath.b.a();
        this.d = (e38) a2;
        oq1<Float, Float> a3 = shapeTrimPath.c.a();
        this.e = (e38) a3;
        oq1<Float, Float> a4 = shapeTrimPath.d.a();
        this.f = (e38) a4;
        aVar.b(a2);
        aVar.b(a3);
        aVar.b(a4);
        a2.a(this);
        a3.a(this);
        a4.a(this);
    }

    public final void b(oq1.a aVar) {
        this.b.add(aVar);
    }

    @Override // com.oplus.aiunit.vision.oq1.a
    public final void d() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i < arrayList.size()) {
                ((oq1.a) arrayList.get(i)).d();
                i++;
            } else {
                return;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.es4
    public final void e(List<es4> list, List<es4> list2) {
    }
}
