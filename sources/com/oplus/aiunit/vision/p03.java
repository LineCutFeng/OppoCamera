package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CaptionEmbeddingResponse.kt */
@SourceDebugExtension({"SMAP\nCaptionEmbeddingResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionEmbeddingResponse.kt\ncom/oplus/andes/photos/kit/search/response/CaptionEmbeddingResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,35:1\n1549#2:36\n1620#2,3:37\n1549#2:40\n1620#2,3:41\n1549#2:44\n1620#2,3:45\n*S KotlinDebug\n*F\n+ 1 CaptionEmbeddingResponse.kt\ncom/oplus/andes/photos/kit/search/response/CaptionEmbeddingResponse\n*L\n31#1:36\n31#1:37,3\n32#1:40\n32#1:41,3\n33#1:44\n33#1:45,3\n*E\n"})
/* loaded from: classes7.dex */
public final class p03 extends r13<o03> {
    @Override // com.oplus.aiunit.vision.r13, com.oplus.aiunit.vision.ev1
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
        StringBuilder b = s13.b("CaptionEmbeddingResponse{entityType=", i, "(", a2, "), name='");
        q2o.a(b, str, "', dataList.size=", size, ", dataList.galleryIds=");
        b.append(arrayList);
        b.append(", dataList.searchScore=");
        b.append(arrayList2);
        b.append(", dataList.relevanceScoreList=");
        b.append(arrayList3);
        b.append("}");
        return b.toString();
    }
}
