package com.oplus.aiunit.vision;

import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OperatingRecord.kt */
@SourceDebugExtension({"SMAP\nOperatingRecord.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OperatingRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/DoubleArrayListToFloatArrayConverter\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,534:1\n1549#2:535\n1620#2,3:536\n*S KotlinDebug\n*F\n+ 1 OperatingRecord.kt\ncom/oplus/gallery/photoeditor/editingvvm/operating/DoubleArrayListToFloatArrayConverter\n*L\n522#1:535\n522#1:536,3\n*E\n"})
/* loaded from: classes10.dex */
public final class ks5 implements gpa<float[]> {
    /* Return type fixed from 'java.lang.Object' to match base method */
    @Override // com.oplus.aiunit.vision.gpa
    public final float[] convert(Object obj) {
        ArrayList arrayList;
        if (obj instanceof ArrayList) {
            arrayList = (ArrayList) obj;
        } else {
            arrayList = null;
        }
        if (arrayList == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        for (Object obj2 : arrayList) {
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Double");
            arrayList2.add(Float.valueOf((float) ((Double) obj2).doubleValue()));
        }
        return CollectionsKt.toFloatArray(arrayList2);
    }
}
