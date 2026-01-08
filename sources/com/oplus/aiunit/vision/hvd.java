package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.yjj;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: OcrSemanticRetrieval.kt */
/* loaded from: classes7.dex */
public final class hvd implements jka<bvd, dvd> {

    /* renamed from: a  reason: collision with root package name */
    public final avd f5240a;
    public zcd<bvd> b;

    public hvd(avd avd) {
        Intrinsics.checkNotNullParameter(avd, "engineProxy");
        this.f5240a = avd;
    }

    @Override // com.oplus.aiunit.vision.jka
    public final zcd<bvd> a() {
        return this.b;
    }

    @Override // com.oplus.aiunit.vision.jka
    public final add<dvd> b() {
        List list;
        boolean z;
        boolean z2;
        Iterator it;
        long j;
        avd avd;
        skj k;
        Integer num;
        Integer num2;
        long currentTimeMillis = System.currentTimeMillis();
        add<dvd> add = new add<>();
        zcd<bvd> zcd = this.b;
        if (zcd == null || (list = zcd.f12935a) == null) {
            list = CollectionsKt.emptyList();
        }
        avd avd2 = this.f5240a;
        avd2.getClass();
        Intrinsics.checkNotNullParameter(list, "requests");
        ArrayList arrayList = new ArrayList();
        aga aga = avd2.f2109a;
        if (aga == null || !pq4.f8611a.e) {
            z = false;
        } else {
            z = true;
        }
        q8l q8l = q8l.c;
        z8l z8l = z8l.c;
        r4j r4j = r4j.c;
        if (!z) {
            yzb.h("OcrSemanticEngineProxy", "[search] OcrEmbeddingEngine disabled.");
            Lazy<yjj> lazy = yjj.b;
            yjj.b.a().b(r4j, z8l, q8l, -1, "[search] OcrEmbeddingEngine disabled.");
        } else {
            if (aga != null) {
                z2 = aga.f();
            } else {
                z2 = false;
            }
            if (!z2) {
                yzb.h("OcrSemanticEngineProxy", "[search] checkEngineValid() == false.");
                Lazy<yjj> lazy2 = yjj.b;
                yjj.b.a().b(r4j, z8l, q8l, -1, "[search] checkEngineValid() == false.");
            } else {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    dv1 dv1 = (dv1) it2.next();
                    long currentTimeMillis2 = System.currentTimeMillis();
                    dvd dvd = new dvd();
                    dvd.b = dv1.d;
                    dvd.f3857a = 983040;
                    Intrinsics.checkNotNull(dv1, "null cannot be cast to non-null type com.oplus.andes.photos.kit.search.request.OcrSemanticRequest");
                    bvd bvd = (bvd) dv1;
                    Intrinsics.checkNotNullParameter(bvd, "<set-?>");
                    dvd.c = bvd;
                    dvd.e = avd2.b;
                    aga aga2 = avd2.f2109a;
                    if (aga2 == null || (k = aga2.k(dv1.c)) == null) {
                        avd = avd2;
                        j = currentTimeMillis;
                        it = it2;
                    } else {
                        long[] jArr = k.b;
                        float[] fArr = k.c;
                        if (jArr == null || fArr == null || jArr.length != fArr.length) {
                            avd = avd2;
                            j = currentTimeMillis;
                            it = it2;
                            if (jArr != null) {
                                num = Integer.valueOf(jArr.length);
                            } else {
                                num = null;
                            }
                            if (fArr != null) {
                                num2 = Integer.valueOf(fArr.length);
                            } else {
                                num2 = null;
                            }
                            yzb.h("OcrSemanticEngineProxy", "[convert] imgIdsSize: " + num + ", imgScoreSize: " + num2);
                        } else {
                            int length = jArr.length;
                            int i = 0;
                            avd = avd2;
                            xt0 xt0 = null;
                            while (i < length) {
                                xt0 xt02 = new xt0(0, 0, 0.0f, 0.0f, GalleryOpenProvider.TYPE_RECOMMEND_ALL);
                                xt02.f12256a = (int) jArr[i];
                                xt02.c = 1;
                                float f = fArr[i];
                                xt02.h = f;
                                xt02.i = f;
                                dvd.d.add(xt02);
                                if (xt0 == null || xt0.f12256a > xt02.f12256a) {
                                    xt0 = xt02;
                                }
                                i++;
                                it2 = it2;
                                currentTimeMillis = currentTimeMillis;
                            }
                            j = currentTimeMillis;
                            it = it2;
                            dvd.f = xt0;
                        }
                    }
                    arrayList.add(dvd);
                    String str = dv1.f3427a;
                    String str2 = dv1.c;
                    int size = dvd.d.size();
                    String f2 = yzb.f(currentTimeMillis2);
                    StringBuilder a2 = xdo.a("[search][searchByImageText] rawQuery: ", str, ", query: ", str2, ", response.size: ");
                    a2.append(size);
                    a2.append(", ");
                    a2.append(f2);
                    yzb.a("OcrSemanticEngineProxy", a2.toString());
                    String simpleName = dv1.getClass().getSimpleName();
                    Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                    ng1.a(simpleName, lda.b("query = ", dv1.c), dvd.d);
                    it2 = it;
                    avd2 = avd;
                    currentTimeMillis = j;
                }
            }
        }
        yzb.a("OcrSemanticRetrieval", "[retrieve] " + yzb.f(currentTimeMillis) + ", responses size: " + arrayList.size());
        Lazy<yjj> lazy3 = yjj.b;
        yjj.b.a().b(r4j, d9l.c, q8l, System.currentTimeMillis() - currentTimeMillis, bic.a("[retrieve] finished. responses size: ", arrayList.size()));
        if (!arrayList.isEmpty()) {
            add.f1877a.addAll(arrayList);
        }
        return add;
    }
}
