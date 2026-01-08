package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.ocloudsync.metadatasync.a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: LocalSyncDataVisitor.kt */
@SourceDebugExtension({"SMAP\nLocalSyncDataVisitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LocalSyncDataVisitor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/db/LocalSyncDataVisitor$batchDeleteByImageFiles$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,893:1\n1549#2:894\n1620#2,3:895\n37#3,2:898\n*S KotlinDebug\n*F\n+ 1 LocalSyncDataVisitor.kt\ncom/oplus/gallery/framework/abilities/ocloudsync/db/LocalSyncDataVisitor$batchDeleteByImageFiles$1\n*L\n223#1:894\n223#1:895,3\n223#1:898,2\n*E\n"})
/* loaded from: classes9.dex */
public final class ywb extends Lambda implements Function1<List<? extends a>, Unit> {
    public static final ywb INSTANCE = new ywb();

    public ywb() {
        super(1);
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends a> list) {
        invoke((List<a>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<a> list) {
        Intrinsics.checkNotNullParameter(list, "pageItem");
        String sb = ut1.c(list.size(), "_id").toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        List<a> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (a aVar : list2) {
            arrayList.add(String.valueOf(aVar.D));
        }
        ixb.f5668a.b(sb, (String[]) arrayList.toArray(new String[0]));
    }
}
