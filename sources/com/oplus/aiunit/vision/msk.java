package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SingleThreadBlockingPipeline.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.olive.engine.processor.pipeline.SingleThreadBlockingPipeline$runWithSingleUnBusyDispatcher$1", f = "SingleThreadBlockingPipeline.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class msk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $block;
    final /* synthetic */ Function0<Unit> $finish;
    final /* synthetic */ Function0<Unit> $start;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public msk(Function0<Unit> function0, Function0<Unit> function02, Function0<Unit> function03, Continuation<? super msk> continuation) {
        super(2, continuation);
        this.$start = function0;
        this.$block = function02;
        this.$finish = function03;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new msk(this.$start, this.$block, this.$finish, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Function0<Unit> function0 = this.$start;
            if (function0 != null) {
                function0.invoke();
            }
            this.$block.invoke();
            Function0<Unit> function02 = this.$finish;
            if (function02 != null) {
                function02.invoke();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((msk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
