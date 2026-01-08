package com.oplus.aiunit.vision;

import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.OperateMode;
import com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: GifSynthesisViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel$loadBitmapData$2", f = "GifSynthesisViewModel.kt", i = {}, l = {628}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class t59 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ CompletableDeferred<Boolean> $completableDeferred;
    final /* synthetic */ qlc $mediaItem;
    final /* synthetic */ OperateMode $mode;
    final /* synthetic */ Function1<Boolean, Unit> $resultCallback;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t59(GifSynthesisViewModel gifSynthesisViewModel, OperateMode operateMode, qlc qlc, CompletableDeferred<Boolean> completableDeferred, Function1<? super Boolean, Unit> function1, Continuation<? super t59> continuation) {
        super(2, continuation);
        this.this$0 = gifSynthesisViewModel;
        this.$mode = operateMode;
        this.$mediaItem = qlc;
        this.$completableDeferred = completableDeferred;
        this.$resultCallback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new t59(this.this$0, this.$mode, this.$mediaItem, this.$completableDeferred, this.$resultCallback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        OperateMode operateMode;
        GifSynthesisViewModel gifSynthesisViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            GifSynthesisViewModel gifSynthesisViewModel2 = this.this$0;
            OperateMode operateMode2 = this.$mode;
            qlc qlc = this.$mediaItem;
            this.L$0 = gifSynthesisViewModel2;
            this.L$1 = operateMode2;
            this.label = 1;
            Object E = GifSynthesisViewModel.E(gifSynthesisViewModel2, qlc, this);
            if (E == coroutine_suspended) {
                return coroutine_suspended;
            }
            gifSynthesisViewModel = gifSynthesisViewModel2;
            operateMode = operateMode2;
            obj = E;
        } else if (i == 1) {
            GifSynthesisViewModel gifSynthesisViewModel3 = (GifSynthesisViewModel) this.L$0;
            ResultKt.throwOnFailure(obj);
            operateMode = (OperateMode) this.L$1;
            gifSynthesisViewModel = gifSynthesisViewModel3;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        GifSynthesisViewModel.X(gifSynthesisViewModel, operateMode, (List) obj, null, this.$completableDeferred, this.$resultCallback, 4);
        return Unit.INSTANCE;
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((t59) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
