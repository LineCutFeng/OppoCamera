package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yjj;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;

/* compiled from: MultiModalRetrieval.java */
/* loaded from: classes7.dex */
public final class hcd implements jka<ybd, acd> {

    /* renamed from: a  reason: collision with root package name */
    public final wbd f5019a;
    public zcd<ybd> b;

    public hcd(wbd wbd) {
        this.f5019a = wbd;
    }

    @Override // com.oplus.aiunit.vision.jka
    public final zcd<ybd> a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.jka
    public final add<acd> b() {
        boolean z;
        float[] fArr;
        long currentTimeMillis = System.currentTimeMillis();
        add<acd> add = new add<>();
        ArrayList arrayList = this.b.f12935a;
        wbd wbd = this.f5019a;
        wbd.getClass();
        ArrayList arrayList2 = new ArrayList();
        vda vda = wbd.f11633a;
        if (vda == null || !pq4.f8611a.d) {
            z = false;
        } else {
            z = true;
        }
        q8l q8l = q8l.c;
        z8l z8l = z8l.c;
        q4j q4j = q4j.c;
        if (!z) {
            yzb.h("MultiModalEngineProxy", "[search] MultiModalEngine disabled.");
            Lazy<yjj> lazy = yjj.b;
            yjj.b.a().b(q4j, z8l, q8l, -1, "[search] MultiModalEngine disabled.");
        } else if (vda == null) {
            yzb.h("MultiModalEngineProxy", "[search] mMultiModalAbility == null.");
            Lazy<yjj> lazy2 = yjj.b;
            yjj.b.a().b(q4j, z8l, q8l, -1, "[search] mMultiModalAbility == null.");
            arrayList2 = new ArrayList();
        } else if (!vda.f()) {
            yzb.h("MultiModalEngineProxy", "[search] checkEngineValid() == false.");
            Lazy<yjj> lazy3 = yjj.b;
            yjj.b.a().b(q4j, z8l, q8l, -1, "[search] checkEngineValid() == false.");
            arrayList2 = new ArrayList();
        } else {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                dv1 dv1 = (dv1) it.next();
                long currentTimeMillis2 = System.currentTimeMillis();
                acd acd = new acd();
                String str = dv1.c;
                acd.b = str;
                acd.f3857a = 786432;
                acd.c = (ybd) dv1;
                acd.e = wbd.b;
                skj k = wbd.f11633a.k(str);
                if (k != null) {
                    String str2 = pq4.f8611a.h;
                    long[] jArr = k.b;
                    if (!(jArr == null || (fArr = k.c) == null || jArr.length != fArr.length)) {
                        int i = 0;
                        while (i < jArr.length) {
                            xt0 xt0 = new xt0();
                            xt0.f12256a = (int) jArr[i];
                            xt0.c = 1;
                            float f = fArr[i];
                            xt0.h = f;
                            xt0.i = st0.c(f, 32768);
                            acd.d.add(xt0);
                            i++;
                            acd = acd;
                        }
                    }
                }
                arrayList2.add(acd);
                yzb.a("MultiModalEngineProxy", "[search][searchImage] rawQuery: " + dv1.f3427a + ", query: " + dv1.c + ", response.size: " + acd.d.size() + ", " + yzb.f(currentTimeMillis2));
                ng1.a(dv1.getClass().getSimpleName(), dv1.c, acd.d);
            }
        }
        yzb.a("MultiModalRetrieval", "[retrieve] " + yzb.f(currentTimeMillis));
        Lazy<yjj> lazy4 = yjj.b;
        yjj a2 = yjj.b.a();
        d9l d9l = d9l.c;
        long currentTimeMillis3 = System.currentTimeMillis() - currentTimeMillis;
        a2.b(q4j, d9l, q8l, currentTimeMillis3, "[retrieve] finished. responses size: " + arrayList2.size());
        add.f1877a.addAll(arrayList2);
        return add;
    }
}
