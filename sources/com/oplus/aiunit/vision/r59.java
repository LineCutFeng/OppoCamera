package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifSynthesisViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$gifSynthesisForOliveExecute$3", f = "GifSynthesisViewModel.kt", i = {}, l = {1576}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class r59 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public r59(GifSynthesisViewModel gifSynthesisViewModel, Continuation<? super r59> continuation) {
        super(2, continuation);
        this.this$0 = gifSynthesisViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new r59(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            d19 d19 = this.this$0.p;
            if (d19 == null) {
                return null;
            }
            this.label = 1;
            if (d19.a(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((r59) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
