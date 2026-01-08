package com.oplus.aiunit.vision;

import com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AllAlbumSetViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.albumsetpage.allalbum.viewmodel.AllAlbumSetViewModel$resetCardCaseBanner$1", f = "AllAlbumSetViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ip0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $position;
    int label;
    final /* synthetic */ AllAlbumSetViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ip0(AllAlbumSetViewModel allAlbumSetViewModel, int i, Continuation<? super ip0> continuation) {
        super(2, continuation);
        this.this$0 = allAlbumSetViewModel;
        this.$position = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ip0(this.this$0, this.$position, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        y53 y53;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AllAlbumSetViewModel allAlbumSetViewModel = this.this$0;
            int i = this.$position;
            t53 value = allAlbumSetViewModel.C.getValue();
            if (value == null || (y53 = value.b) == null) {
                b63.f2224a.getClass();
                y53 = b63.b;
            }
            allAlbumSetViewModel.I(new t53(i, false, y53, true));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ip0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
