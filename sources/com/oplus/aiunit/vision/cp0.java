package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.ui.g;
import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AllAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel$loadFootVirtualRecycler$1$1", f = "AllAlbumSetViewModel.kt", i = {}, l = {461}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class cp0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ g $virtualBuilder;
    int label;
    final /* synthetic */ AllAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public cp0(g gVar, AllAlbumSetViewModel allAlbumSetViewModel, Continuation<? super cp0> continuation) {
        super(2, continuation);
        this.$virtualBuilder = gVar;
        this.this$0 = allAlbumSetViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new cp0(this.$virtualBuilder, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            AllAlbumSetViewModel allAlbumSetViewModel = this.this$0;
            g gVar = this.$virtualBuilder;
            this.label = 1;
            if (AllAlbumSetViewModel.C(allAlbumSetViewModel, gVar, ((Number) ((Pair) this.$virtualBuilder.b.getValue()).getFirst()).intValue(), (a) ((Pair) this.$virtualBuilder.b.getValue()).getSecond(), "loadFootVirtualRecycler") == coroutine_suspended) {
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
        return ((cp0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
