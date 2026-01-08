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

/* compiled from: MosaicSensitiveDetector.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.mosaic.detection.MosaicSensitiveDetector$updateConfigAsync$1", f = "MosaicSensitiveDetector.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class g6d extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Function0<Unit> $onConfigUpdatedCallback;
    int label;
    final /* synthetic */ w5d this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g6d(w5d w5d, Function0<Unit> function0, Continuation<? super g6d> continuation) {
        super(2, continuation);
        this.this$0 = w5d;
        this.$onConfigUpdatedCallback = function0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new g6d(this.this$0, this.$onConfigUpdatedCallback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            yf1.a(this.this$0.f11565a);
            Function0<Unit> function0 = this.$onConfigUpdatedCallback;
            if (function0 != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((g6d) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
