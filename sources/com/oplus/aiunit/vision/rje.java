package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.mz1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OrigDownloadTask.kt */
@SourceDebugExtension({"SMAP\nOrigDownloadTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrigDownloadTask.kt\ncom/oplus/gallery/business_lib/fileprocessor/origdownload/OrigDownloadTask$downloadItems$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,515:1\n1549#2:516\n1620#2,3:517\n*S KotlinDebug\n*F\n+ 1 OrigDownloadTask.kt\ncom/oplus/gallery/business_lib/fileprocessor/origdownload/OrigDownloadTask$downloadItems$2\n*L\n73#1:516\n73#1:517,3\n*E\n"})
/* loaded from: classes8.dex */
public final class rje extends Lambda implements Function0<List<? extends wt5>> {
    final /* synthetic */ qje this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public rje(qje qje) {
        super(0);
        this.this$0 = qje;
    }

    /* Return type fixed from 'java.util.List<com.oplus.aiunit.vision.wt5>' to match base method */
    @Override // kotlin.jvm.functions.Function0
    public final List<? extends wt5> invoke() {
        List<fue> list = this.this$0.k;
        Intrinsics.checkNotNullParameter(list, "paths");
        HashMap hashMap = new HashMap(list.size());
        mz1.a.a(list, 999, new oje(hashMap));
        Collection values = hashMap.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : values) {
            wt5 wt5 = (wt5) obj;
            if (wt5.c != 2 || !wt5.e) {
                arrayList.add(obj);
            }
        }
        qje qje = this.this$0;
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((wt5) it.next()).f11847a));
        }
        qje.getClass();
        Intrinsics.checkNotNullParameter(arrayList2, "<set-?>");
        qje.b = arrayList2;
        return arrayList;
    }
}
