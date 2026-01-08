package com.oplus.aiunit.vision;

import com.oplus.gallery.business_lib.sharedalbum.SharedAlbumResponse;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedSyncDMHelper.kt */
@DebugMetadata(c = "com.oplus.sharealbum.helper.SharedSyncDMHelper$getSharedAlbums$2", f = "SharedSyncDMHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class zik extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ mdk $repository;
    final /* synthetic */ List<SharedAlbumResponse> $responseList;
    int label;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public zik(mdk mdk, List<SharedAlbumResponse> list, Continuation<? super zik> continuation) {
        super(2, continuation);
        this.$repository = mdk;
        this.$responseList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new zik(this.$repository, this.$responseList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            this.$repository.a(this.$responseList);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((zik) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
