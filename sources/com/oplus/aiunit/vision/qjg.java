package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoPageManagementViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$notifyFastCaptureBrowsingIfNeeded$4$1", f = "PhotoPageManagementViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class qjg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ qlc $mediaItem;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qjg(qlc qlc, Continuation<? super qjg> continuation) {
        super(2, continuation);
        this.$mediaItem = qlc;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new qjg(this.$mediaItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int F = this.$mediaItem.F();
            yp7 yp7 = new yp7((long) this.$mediaItem.F(), this.$mediaItem.w(), null, null);
            uci uci = uci.f10755a;
            qi8.b("correctQuickImageToFinal", new tci(yp7, F));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((qjg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
