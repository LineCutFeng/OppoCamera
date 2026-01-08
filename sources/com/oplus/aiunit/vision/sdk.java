package com.oplus.aiunit.vision;

import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.xck;
import com.oplus.sharealbum.bean.ShareToWxResponse;
import com.oplus.sharealbum.bean.SharedToWxRequest;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumMainViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMainViewModel$addInviteeByWechat$1", f = "SharedAlbumMainViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class sdk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $albumId;
    final /* synthetic */ MutableLiveData<ShareToWxResponse> $liveData;
    int label;

    /* compiled from: SharedAlbumMainViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<ShareToWxResponse, Unit> {
        final /* synthetic */ MutableLiveData<ShareToWxResponse> $liveData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(MutableLiveData<ShareToWxResponse> mutableLiveData) {
            super(1);
            this.$liveData = mutableLiveData;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ShareToWxResponse shareToWxResponse) {
            invoke(shareToWxResponse);
            return Unit.INSTANCE;
        }

        public final void invoke(ShareToWxResponse shareToWxResponse) {
            this.$liveData.postValue(shareToWxResponse);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public sdk(String str, MutableLiveData<ShareToWxResponse> mutableLiveData, Continuation<? super sdk> continuation) {
        super(2, continuation);
        this.$albumId = str;
        this.$liveData = mutableLiveData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new sdk(this.$albumId, this.$liveData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            hdk hdk = new hdk();
            String str = this.$albumId;
            a aVar = new a(this.$liveData);
            b bVar = new b(this.$liveData);
            Intrinsics.checkNotNullParameter(str, "albumId");
            Intrinsics.checkNotNullParameter(aVar, "successCallback");
            Intrinsics.checkNotNullParameter(bVar, "errorCallback");
            SharedToWxRequest sharedToWxRequest = new SharedToWxRequest(str);
            String str2 = xck.b;
            k2c.b(((cma) xck.b.a().a()).b(sharedToWxRequest), new fdk(hdk, aVar), bVar);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((sdk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: SharedAlbumMainViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ MutableLiveData<ShareToWxResponse> $liveData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MutableLiveData<ShareToWxResponse> mutableLiveData) {
            super(2);
            this.$liveData = mutableLiveData;
        }

        public final void invoke(int i, String str) {
            kg8.o("SharedAlbumMainViewModel", dl2.a("addInviteeByWechat fail: code = ", i, ", msg = ", str), null);
            this.$liveData.postValue(null);
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }
    }
}
