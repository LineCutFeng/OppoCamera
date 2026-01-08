package com.oplus.aiunit.vision;

import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: HardwareScreenImpl.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.hardware.HardwareScreenImplKt$setTempBrightnessAdjustment$1", f = "HardwareScreenImpl.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class go9 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $brightnessAdjustment;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public go9(float f, Continuation<? super go9> continuation) {
        super(2, continuation);
        this.$brightnessAdjustment = f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        go9 go9 = new go9(this.$brightnessAdjustment, continuation);
        go9.L$0 = obj;
        return go9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            float f = this.$brightnessAdjustment;
            try {
                Result.Companion companion = Result.Companion;
                fm5.b(f);
                obj2 = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj2 = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r1 = Result.m102exceptionOrNullimpl(obj2);
            if (r1 != null) {
                kk.c("[setTemporaryAutoBrightnessAdjustment] ", r1, "HardwareScreenImpl", r1);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((go9) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
