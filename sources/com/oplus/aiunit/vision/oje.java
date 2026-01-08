package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.api.ICloudSyncProxyDM;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: OrigDownloadTask.kt */
@SourceDebugExtension({"SMAP\nOrigDownloadTask.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OrigDownloadTask.kt\ncom/oplus/gallery/business_lib/fileprocessor/origdownload/OrigDownloadTask$Companion$findSlimByPath$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,515:1\n1549#2:516\n1620#2,3:517\n*S KotlinDebug\n*F\n+ 1 OrigDownloadTask.kt\ncom/oplus/gallery/business_lib/fileprocessor/origdownload/OrigDownloadTask$Companion$findSlimByPath$1\n*L\n505#1:516\n505#1:517,3\n*E\n"})
/* loaded from: classes8.dex */
public final class oje extends Lambda implements Function1<List<? extends fue>, Unit> {
    final /* synthetic */ HashMap<Integer, wt5> $fileStates;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public oje(HashMap<Integer, wt5> hashMap) {
        super(1);
        this.$fileStates = hashMap;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends fue> list) {
        invoke((List<fue>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<fue> list) {
        Intrinsics.checkNotNullParameter(list, "batchPath");
        List filterNotNull = CollectionsKt.filterNotNull(fwb.j(list, false));
        ICloudSyncProxyDM c = e01.c();
        List<qlc> list2 = filterNotNull;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (qlc qlc : list2) {
            arrayList.add(Integer.valueOf(qlc.z()));
        }
        HashMap<Integer, wt5> i = c.i(arrayList);
        if (i != null) {
            this.$fileStates.putAll(i);
        }
    }
}
