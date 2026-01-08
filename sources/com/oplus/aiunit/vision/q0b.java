package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: IndexResponse.kt */
@SourceDebugExtension({"SMAP\nIndexResponse.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IndexResponse.kt\ncom/oplus/andes/photos/kit/search/response/IndexResponse\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,36:1\n1549#2:37\n1620#2,3:38\n*S KotlinDebug\n*F\n+ 1 IndexResponse.kt\ncom/oplus/andes/photos/kit/search/response/IndexResponse\n*L\n32#1:37\n32#1:38,3\n*E\n"})
/* loaded from: classes7.dex */
public final class q0b extends ev1<xt0, o0b> {
    @JvmField
    public int f;
    @JvmField
    public xt0 g;

    @Override // com.oplus.aiunit.vision.ev1
    public final int c() {
        return 2;
    }

    @Override // com.oplus.aiunit.vision.ev1
    public final String toString() {
        int i = this.f3857a;
        String a2 = a();
        String str = this.b;
        int i2 = this.f;
        int size = this.d.size();
        xt0 xt0 = this.g;
        Iterable<xt0> iterable = this.d;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
        for (xt0 xt02 : iterable) {
            arrayList.add(Integer.valueOf(xt02.f12256a));
        }
        StringBuilder b = s13.b("IndexResponse{entityType=", i, "(", a2, "), name='");
        q2o.a(b, str, "', groupId=", i2, ", dataList.size=");
        b.append(size);
        b.append(", coverEntry=");
        b.append(xt0);
        b.append(", compositePositionType=0, galleryIdList=");
        b.append(arrayList);
        b.append("}");
        return b.toString();
    }
}
