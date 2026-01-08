package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: BaseLocalSyncDataVisitor.kt */
@SourceDebugExtension({"SMAP\nBaseLocalSyncDataVisitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseLocalSyncDataVisitor.kt\ncom/oplus/gallery/framework/abilities/basecloudability/sync/BaseLocalSyncDataVisitor$batchDeleteByData$1\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,290:1\n37#2,2:291\n*S KotlinDebug\n*F\n+ 1 BaseLocalSyncDataVisitor.kt\ncom/oplus/gallery/framework/abilities/basecloudability/sync/BaseLocalSyncDataVisitor$batchDeleteByData$1\n*L\n53#1:291,2\n*E\n"})
/* loaded from: classes9.dex */
public final class sr1 extends Lambda implements Function1<List<? extends String>, Unit> {
    final /* synthetic */ pr1 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sr1(pr1 pr1) {
        super(1);
        this.this$0 = pr1;
    }

    /* Return type fixed from 'java.lang.Object' to match base method */
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(List<? extends String> list) {
        invoke((List<String>) list);
        return Unit.INSTANCE;
    }

    public final void invoke(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "pageItem");
        String sb = m65.D("_data", list).toString();
        Intrinsics.checkNotNullExpressionValue(sb, "toString(...)");
        this.this$0.b(sb, (String[]) list.toArray(new String[0]));
    }
}
