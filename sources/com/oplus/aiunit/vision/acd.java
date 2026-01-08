package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: MultiModalResponse.kt */
@SourceDebugExtension({"SMAP\nMultiModalResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MultiModalResponse.kt\ncom/oplus/andes/photos/kit/search/response/MultiModalResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,143:1\n1549#2:144\n1620#2,3:145\n1549#2:148\n1620#2,3:149\n1549#2:152\n1620#2,3:153\n1549#2:157\n1620#2,3:158\n1549#2:161\n1620#2,3:162\n1549#2:165\n1620#2,3:166\n1549#2:169\n1620#2,3:170\n1549#2:173\n1620#2,3:174\n1#3:156\n*S KotlinDebug\n*F\n+ 1 MultiModalResponse.kt\ncom/oplus/andes/photos/kit/search/response/MultiModalResponse\n*L\n52#1:144\n52#1:145,3\n67#1:148\n67#1:149,3\n72#1:152\n72#1:153,3\n81#1:157\n81#1:158,3\n94#1:161\n94#1:162,3\n133#1:165\n133#1:166,3\n134#1:169\n134#1:170,3\n135#1:173\n135#1:174,3\n*E\n"})
/* loaded from: classes7.dex */
public final class acd extends ev1<xt0, ybd> implements gvj {
    @Override // com.oplus.aiunit.vision.ev1
    public final int c() {
        return 1;
    }

    @Override // com.oplus.aiunit.vision.ev1
    public final String toString() {
        int i = this.f3857a;
        String a2 = a();
        String str = this.b;
        int size = this.d.size();
        Iterable<xt0> iterable = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (xt0 xt0 : iterable) {
            arrayList.add(Integer.valueOf(xt0.f12256a));
        }
        Iterable<xt0> iterable2 = this.d;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable2, 10));
        for (xt0 xt02 : iterable2) {
            arrayList2.add(Float.valueOf(xt02.h));
        }
        Iterable<xt0> iterable3 = this.d;
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable3, 10));
        for (xt0 xt03 : iterable3) {
            arrayList3.add(Float.valueOf(xt03.i));
        }
        StringBuilder b = s13.b("MultiModalResponse{entityType=", i, "(", a2, "), name='");
        q2o.a(b, str, "', dataList.size=", size, ", dataList.galleryId=");
        b.append(arrayList);
        b.append(", dataList.SearchScoreList=");
        b.append(arrayList2);
        b.append(", dataList.RelevanceScoreList=");
        b.append(arrayList3);
        b.append("}");
        return b.toString();
    }
}
