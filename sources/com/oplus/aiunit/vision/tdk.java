package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.xck;
import com.oplus.sharealbum.bean.SharedAlbumOnlineResponse;
import com.oplus.sharealbum.bean.SharedAlbumRequest;
import com.oplus.sharealbum.net.ApiResponse;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumMainViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel$checkIsOnline$1", f = "SharedAlbumMainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class tdk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ MutableLiveData<Boolean> $liveData;
    private /* synthetic */ Object L$0;
    int label;

    /* compiled from: SharedAlbumMainViewModel.kt */
    @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel$checkIsOnline$1$1", f = "SharedAlbumMainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* loaded from: classes10.dex */
    public static final class a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $checkIsOnline;
        final /* synthetic */ MutableLiveData<Boolean> $liveData;
        int label;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MutableLiveData<Boolean> mutableLiveData, boolean z, Continuation<? super a> continuation) {
            super(2, continuation);
            this.$liveData = mutableLiveData;
            this.$checkIsOnline = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.$liveData, this.$checkIsOnline, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                this.$liveData.setValue(Boxing.boxBoolean(this.$checkIsOnline));
                return Unit.INSTANCE;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public tdk(MutableLiveData<Boolean> mutableLiveData, Continuation<? super tdk> continuation) {
        super(2, continuation);
        this.$liveData = mutableLiveData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        tdk tdk = new tdk(this.$liveData, continuation);
        tdk.L$0 = obj;
        return tdk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        SharedAlbumOnlineResponse sharedAlbumOnlineResponse;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            String str = xck.b;
            ApiResponse a2 = k2c.a(((cma) xck.b.a().a()).g(new SharedAlbumRequest()));
            if (!a2.isSuccess() || (sharedAlbumOnlineResponse = (SharedAlbumOnlineResponse) a2.getData()) == null) {
                z = true;
            } else {
                z = sharedAlbumOnlineResponse.getFlag();
            }
            Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain(), null, new a(this.$liveData, z, null), 2, null);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((tdk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
