package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: CaptionTextResponse.kt */
@SourceDebugExtension({"SMAP\nCaptionTextResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionTextResponse.kt\ncom/oplus/andes/photos/kit/search/response/CaptionTextResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,26:1\n1549#2:27\n1620#2,3:28\n1549#2:31\n1620#2,3:32\n*S KotlinDebug\n*F\n+ 1 CaptionTextResponse.kt\ncom/oplus/andes/photos/kit/search/response/CaptionTextResponse\n*L\n23#1:27\n23#1:28,3\n24#1:31\n24#1:32,3\n*E\n"})
/* loaded from: classes7.dex */
public final class v43 extends r13<u43> {
    @JvmField
    public int h;

    @Override // com.oplus.aiunit.vision.r13, com.oplus.aiunit.vision.ev1
    public final String toString() {
        int i = this.f3857a;
        String a2 = a();
        String str = this.b;
        int i2 = this.h;
        int size = this.d.size();
        Iterable<xt0> iterable = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (xt0 xt0 : iterable) {
            arrayList.add(Integer.valueOf(xt0.f12256a));
        }
        Iterable<xt0> iterable2 = this.d;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable2, 10));
        for (xt0 xt02 : iterable2) {
            arrayList2.add(Float.valueOf(xt02.i));
        }
        StringBuilder b = s13.b("CaptionTextResponse{entityType=", i, "(", a2, "), name='");
        q2o.a(b, str, "', captionTextKeyordCount=", i2, ", dataList.size=");
        b.append(size);
        b.append(", dataList.galleryIds=");
        b.append(arrayList);
        b.append(", dataList.relevanceScoreList=");
        b.append(arrayList2);
        b.append("}");
        return b.toString();
    }
}
