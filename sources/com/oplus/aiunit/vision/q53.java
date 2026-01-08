package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.cardcase.viewmodel.CardCaseAlbumViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CardCaseAlbumViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.cardcase.viewmodel.CardCaseAlbumViewModel$updateMovableCardCaseInfo$2", f = "CardCaseAlbumViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class q53 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ g8d $movableCardCaseInfo;
    int label;
    final /* synthetic */ CardCaseAlbumViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q53(CardCaseAlbumViewModel cardCaseAlbumViewModel, g8d g8d, Continuation<? super q53> continuation) {
        super(2, continuation);
        this.this$0 = cardCaseAlbumViewModel;
        this.$movableCardCaseInfo = g8d;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new q53(this.this$0, this.$movableCardCaseInfo, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.v.setValue(this.$movableCardCaseInfo);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((q53) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
