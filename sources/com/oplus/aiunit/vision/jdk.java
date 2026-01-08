package com.oplus.aiunit.vision;

import androidx.collection.ArraySetKt;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.xck;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumInviteMsgViewModel;
import com.oplus.sharealbum.bean.CancelInviteeRequest;
import com.oplus.sharealbum.bean.InviteMsg;
import java.util.List;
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

/* compiled from: SharedAlbumInviteMsgViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumInviteMsgViewModel$cancelInvitee$1", f = "SharedAlbumInviteMsgViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class jdk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $albumId;
    final /* synthetic */ InviteMsg $inviteMsg;
    final /* synthetic */ MutableLiveData<Boolean> $liveData;
    final /* synthetic */ String $phone;
    int label;
    final /* synthetic */ SharedAlbumInviteMsgViewModel this$0;

    /* compiled from: SharedAlbumInviteMsgViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ InviteMsg $inviteMsg;
        final /* synthetic */ MutableLiveData<Boolean> $liveData;
        final /* synthetic */ SharedAlbumInviteMsgViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumInviteMsgViewModel sharedAlbumInviteMsgViewModel, InviteMsg inviteMsg, MutableLiveData<Boolean> mutableLiveData) {
            super(1);
            this.this$0 = sharedAlbumInviteMsgViewModel;
            this.$inviteMsg = inviteMsg;
            this.$liveData = mutableLiveData;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            invoke(bool.booleanValue());
            return Unit.INSTANCE;
        }

        public final void invoke(boolean z) {
            if (z) {
                SharedAlbumInviteMsgViewModel sharedAlbumInviteMsgViewModel = this.this$0;
                this.this$0.d.postValue(sharedAlbumInviteMsgViewModel.J(this.$inviteMsg, (List) sharedAlbumInviteMsgViewModel.d.getValue()));
                this.$liveData.postValue(Boolean.TRUE);
                return;
            }
            this.$liveData.postValue(Boolean.FALSE);
            kg8.o("SharedAlbumInviteMsgViewModel", "cancelInvitee fail", null);
        }
    }

    /* compiled from: SharedAlbumInviteMsgViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ MutableLiveData<Boolean> $liveData;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(MutableLiveData<Boolean> mutableLiveData) {
            super(2);
            this.$liveData = mutableLiveData;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, String str) {
            this.$liveData.postValue(Boolean.FALSE);
            kg8.o("SharedAlbumInviteMsgViewModel", "cancelInvitee fail: code = " + i + ", msg = " + str, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jdk(SharedAlbumInviteMsgViewModel sharedAlbumInviteMsgViewModel, String str, String str2, InviteMsg inviteMsg, MutableLiveData<Boolean> mutableLiveData, Continuation<? super jdk> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumInviteMsgViewModel;
        this.$albumId = str;
        this.$phone = str2;
        this.$inviteMsg = inviteMsg;
        this.$liveData = mutableLiveData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jdk(this.this$0, this.$albumId, this.$phone, this.$inviteMsg, this.$liveData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SharedAlbumInviteMsgViewModel sharedAlbumInviteMsgViewModel = this.this$0;
            hdk hdk = sharedAlbumInviteMsgViewModel.h;
            String str = this.$albumId;
            String str2 = this.$phone;
            a aVar = new a(sharedAlbumInviteMsgViewModel, this.$inviteMsg, this.$liveData);
            b bVar = new b(this.$liveData);
            hdk.getClass();
            Intrinsics.checkNotNullParameter(str, "albumId");
            Intrinsics.checkNotNullParameter(str2, "phone");
            Intrinsics.checkNotNullParameter(aVar, "successCallback");
            Intrinsics.checkNotNullParameter(bVar, "errorCallback");
            kg8.e("SharedAlbumInviteMsgRepository", "cancelInvitee", null);
            CancelInviteeRequest cancelInviteeRequest = new CancelInviteeRequest(str, ArraySetKt.arraySetOf(str2));
            String str3 = xck.b;
            k2c.b(((cma) xck.b.a().a()).f(cancelInviteeRequest), new gdk(aVar), bVar);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jdk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
