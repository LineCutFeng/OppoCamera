package com.oplus.aiunit.vision;

import com.oplus.andes.photos.kit.monitor.DumpStage;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrSemanticResponseFilter.kt */
@SourceDebugExtension({"SMAP\nOcrSemanticResponseFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrSemanticResponseFilter.kt\ncom/oplus/andes/photos/kit/search/filter/OcrSemanticResponseFilter\n+ 2 Timing.kt\nkotlin/system/TimingKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,123:1\n17#2,5:124\n22#2:133\n17#2,6:134\n1549#3:129\n1620#3,3:130\n*S KotlinDebug\n*F\n+ 1 OcrSemanticResponseFilter.kt\ncom/oplus/andes/photos/kit/search/filter/OcrSemanticResponseFilter\n*L\n35#1:124,5\n35#1:133\n46#1:134,6\n36#1:129\n36#1:130,3\n*E\n"})
/* loaded from: classes7.dex */
public final class gvd implements gka<dvd> {
    public static final float c(gvd gvd, float f) {
        gvd.getClass();
        if (f > 1.0f) {
            f = 1.0f;
        }
        if (f <= 0.05f) {
            return 1.0f;
        }
        return 1.0f + ((float) Math.pow((double) Math.min(f * ((float) 2), 1.0f), (double) 1.585f));
    }

    @Override // com.oplus.aiunit.vision.gka
    public final int a() {
        return 4;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [com.oplus.aiunit.vision.ev1, com.oplus.aiunit.vision.bbi] */
    @Override // com.oplus.aiunit.vision.gka
    public final void b(dvd dvd, bbi bbi) {
        dvd dvd2 = dvd;
        Intrinsics.checkNotNullParameter(dvd2, "response");
        int size = dvd2.d.size();
        long currentTimeMillis = System.currentTimeMillis();
        Iterable<xt0> iterable = dvd2.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (xt0 xt0 : iterable) {
            arrayList.add(Integer.valueOf(xt0.f12256a));
        }
        uyi.a(dvd2, z4l.b(arrayList));
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        int size2 = dvd2.d.size();
        String d = yzb.d(currentTimeMillis2);
        StringBuilder a2 = bl2.a("[filter][filterBySql] dataList.size: ", size, " -> ", size2, ", ");
        a2.append(d);
        yzb.a("OcrSemanticResponseFilter", a2.toString());
        int size3 = dvd2.d.size();
        long currentTimeMillis3 = System.currentTimeMillis();
        int i = ng1.f7584a;
        DumpStage dumpStage = DumpStage.FILTER;
        String a3 = v83.a(dvd.class.getSimpleName(), "(", dvd2.b, ")");
        List<String> list = st0.f10066a;
        Lazy<avd> lazy = avd.f;
        float a4 = lazy.getValue().a();
        ng1.b(dumpStage, a3, "filterByRecallThreshold threshold = " + a4, new evd(this, dvd2, bbi));
        int size4 = dvd2.d.size();
        float a5 = lazy.getValue().a();
        String d2 = yzb.d(System.currentTimeMillis() - currentTimeMillis3);
        StringBuilder a6 = bl2.a("[filter][filterByRecallThreshold] dataList.size: ", size3, " -> ", size4, ", ocrSemanticThreshold: ");
        a6.append(a5);
        a6.append(", ");
        a6.append(d2);
        yzb.a("OcrSemanticResponseFilter", a6.toString());
    }
}
