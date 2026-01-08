package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.xck;
import com.oplus.sharealbum.bean.SharedAlbumConfigResponse;
import com.oplus.sharealbum.bean.SharedAlbumRequest;
import com.oplus.sharealbum.net.ApiResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumMainViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel$initConfig$1", f = "SharedAlbumMainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class udk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;

    public udk(Continuation<? super udk> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new udk(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = xck.b;
            ApiResponse a2 = k2c.a(((cma) xck.b.a().a()).d(new SharedAlbumRequest()));
            if (a2.isSuccess()) {
                SharedAlbumConfigResponse sharedAlbumConfigResponse = (SharedAlbumConfigResponse) a2.getData();
                if (sharedAlbumConfigResponse == null) {
                    sharedAlbumConfigResponse = new SharedAlbumConfigResponse(0, 0, 0, 0, 0, 0, 0, 127, null);
                }
                ack.f1866a = sharedAlbumConfigResponse;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((udk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
