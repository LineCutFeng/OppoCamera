package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: EliminateSheet.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.eliminate.EliminateSheet$onEliminateSuccess$1", f = "EliminateSheet.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class l37 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bitmap $finalCompleteResult;
    int label;
    final /* synthetic */ y27 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public l37(y27 y27, Bitmap bitmap, Continuation<? super l37> continuation) {
        super(2, continuation);
        this.this$0 = y27;
        this.$finalCompleteResult = bitmap;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new l37(this.this$0, this.$finalCompleteResult, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.c0().h(this.$finalCompleteResult, null, null);
            this.this$0.X();
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((l37) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
