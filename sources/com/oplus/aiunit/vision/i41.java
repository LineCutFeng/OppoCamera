package com.oplus.aiunit.vision;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AppModule.kt */
@DebugMetadata(c = "com.coloros.gallery3d.app.manager.AppModule$doCacheCleanUp$1", f = "AppModule.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nAppModule.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppModule.kt\ncom/coloros/gallery3d/app/manager/AppModule$doCacheCleanUp$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,604:1\n1855#2,2:605\n*S KotlinDebug\n*F\n+ 1 AppModule.kt\ncom/coloros/gallery3d/app/manager/AppModule$doCacheCleanUp$1\n*L\n515#1:605,2\n*E\n"})
/* loaded from: classes5.dex */
public final class i41 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ List<e5a> $cleanUpTaskLists;
    int label;

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.util.List<? extends com.oplus.aiunit.vision.e5a> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public i41(List<? extends e5a> list, Continuation<? super i41> continuation) {
        super(2, continuation);
        this.$cleanUpTaskLists = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new i41(this.$cleanUpTaskLists, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            for (e5a e5a : this.$cleanUpTaskLists) {
                e5a.run();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((i41) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
