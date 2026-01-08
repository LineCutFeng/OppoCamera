package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OliveWatermarkOperator.kt */
@DebugMetadata(c = "com.oplus.gallery.openabilitypage.watermark.operator.OliveWatermarkOperator$runWithAsyncSafely$3", f = "OliveWatermarkOperator.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class b9e extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function1<Throwable, Unit> $catchBlock;
    final /* synthetic */ Function0<Unit> $finallyBlock;
    final /* synthetic */ Function0<Unit> $runBlock;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Throwable, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public b9e(Function0<Unit> function0, Function1<? super Throwable, Unit> function1, Function0<Unit> function02, Continuation<? super b9e> continuation) {
        super(2, continuation);
        this.$runBlock = function0;
        this.$catchBlock = function1;
        this.$finallyBlock = function02;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        b9e b9e = new b9e(this.$runBlock, this.$catchBlock, this.$finallyBlock, continuation);
        b9e.L$0 = obj;
        return b9e;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Function0<Unit> function0 = this.$runBlock;
            try {
                Result.Companion companion = Result.Companion;
                function0.invoke();
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Function1<Throwable, Unit> function1 = this.$catchBlock;
            Throwable r2 = Result.m102exceptionOrNullimpl(obj2);
            if (r2 != null) {
                function1.invoke(r2);
            }
            this.$finallyBlock.invoke();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((b9e) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
