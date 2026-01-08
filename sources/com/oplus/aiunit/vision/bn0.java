package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.viewmodel.AlbumViewModel;
import com.oplus.gallery.framework.abilities.data.model.a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AlbumViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.business_lib.viewmodel.AlbumViewModel$refreshPersonalFilter$1", f = "AlbumViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class bn0 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AlbumViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public bn0(AlbumViewModel albumViewModel, Continuation<? super bn0> continuation) {
        super(2, continuation);
        this.this$0 = albumViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new bn0(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            a<qlc> model = this.this$0.getModel();
            if (model != null) {
                a.notifyContentChanged$default(model, null, 1, null);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((bn0) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
