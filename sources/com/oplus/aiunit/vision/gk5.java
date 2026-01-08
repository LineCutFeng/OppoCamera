package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.ld5;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: DirectoryTrashedAbnormalProcessor.kt */
@SourceDebugExtension({"SMAP\nDirectoryTrashedAbnormalProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DirectoryTrashedAbnormalProcessor.kt\ncom/oplus/gallery/recyclebinpage/abnormaldataprocess/DirectoryTrashedAbnormalProcessor$deleteRedundantDBRecord$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,490:1\n37#2,2:491\n*S KotlinDebug\n*F\n+ 1 DirectoryTrashedAbnormalProcessor.kt\ncom/oplus/gallery/recyclebinpage/abnormaldataprocess/DirectoryTrashedAbnormalProcessor$deleteRedundantDBRecord$1\n*L\n184#1:491,2\n*E\n"})
/* loaded from: classes10.dex */
public final class gk5 extends Lambda implements Function1<List<? extends String>, List<? extends String>> {
    final /* synthetic */ Ref.IntRef $deleteCount;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public gk5(Ref.IntRef intRef) {
        super(1);
        this.$deleteCount = intRef;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ List<? extends String> invoke(List<? extends String> list) {
        return invoke((List<String>) list);
    }

    public final List<String> invoke(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "batchList");
        StringBuilder D = m65.D("_data", list);
        Ref.IntRef intRef = this.$deleteCount;
        int i = intRef.element;
        ld5.a aVar = new ld5.a();
        aVar.f6623a = 0;
        aVar.b = 0;
        aVar.e.put("no-notify", "1");
        aVar.f = D.toString();
        aVar.g = (String[]) list.toArray(new String[0]);
        Integer a2 = aVar.a().a();
        Intrinsics.checkNotNullExpressionValue(a2, "exec(...)");
        intRef.element = a2.intValue() + i;
        return CollectionsKt.emptyList();
    }
}
