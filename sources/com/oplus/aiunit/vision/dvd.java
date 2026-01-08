package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OcrSemanticResponse.kt */
@SourceDebugExtension({"SMAP\nOcrSemanticResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OcrSemanticResponse.kt\ncom/oplus/andes/photos/kit/search/response/OcrSemanticResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1549#2:37\n1620#2,3:38\n1549#2:41\n1620#2,3:42\n1549#2:45\n1620#2,3:46\n*S KotlinDebug\n*F\n+ 1 OcrSemanticResponse.kt\ncom/oplus/andes/photos/kit/search/response/OcrSemanticResponse\n*L\n32#1:37\n32#1:38,3\n33#1:41\n33#1:42,3\n34#1:45\n34#1:46,3\n*E\n"})
/* loaded from: classes7.dex */
public final class dvd extends ev1<xt0, bvd> implements gvj {
    @JvmField
    public xt0 f;
    @JvmField
    public final int g = 3;
    public final int h = 4;

    @Override // com.oplus.aiunit.vision.ev1
    public final int c() {
        return this.h;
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
        StringBuilder b = s13.b("OcrSemanticResponse{entityType=", i, "(", a2, "), name='");
        q2o.a(b, str, "', dataList.size=", size, ", dataList.galleryIds=");
        b.append(arrayList);
        b.append(", dataList.searchScoreList=");
        b.append(arrayList2);
        b.append(", dataList.relevanceScoreList=");
        b.append(arrayList3);
        b.append("}");
        return b.toString();
    }
}
