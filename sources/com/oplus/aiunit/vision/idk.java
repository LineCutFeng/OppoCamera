package com.oplus.aiunit.vision;

import androidx.collection.ArraySet;
import androidx.collection.ArraySetKt;
import androidx.lifecycle.MutableLiveData;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumInviteMsgViewModel;
import com.oplus.sharealbum.bean.AddInviteeResponse;
import com.oplus.sharealbum.bean.InviteMsg;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumInviteMsgViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumInviteMsgViewModel$againAddInvitee$1", f = "SharedAlbumInviteMsgViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class idk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $albumId;
    final /* synthetic */ InviteMsg $inviteMsg;
    final /* synthetic */ MutableLiveData<Boolean> $liveData;
    final /* synthetic */ String $phone;
    int label;
    final /* synthetic */ SharedAlbumInviteMsgViewModel this$0;

    /* compiled from: SharedAlbumInviteMsgViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<AddInviteeResponse, Unit> {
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
        public /* bridge */ /* synthetic */ Unit invoke(AddInviteeResponse addInviteeResponse) {
            invoke(addInviteeResponse);
            return Unit.INSTANCE;
        }

        public final void invoke(AddInviteeResponse addInviteeResponse) {
            Set<String> fails = addInviteeResponse != null ? addInviteeResponse.getFails() : null;
            if (fails == null || fails.isEmpty()) {
                SharedAlbumInviteMsgViewModel sharedAlbumInviteMsgViewModel = this.this$0;
                ArrayList J = sharedAlbumInviteMsgViewModel.J(this.$inviteMsg, (List) sharedAlbumInviteMsgViewModel.d.getValue());
                this.$inviteMsg.setStatus(1);
                this.this$0.d.postValue(this.this$0.C(J, this.$inviteMsg));
                this.$liveData.postValue(Boolean.TRUE);
                return;
            }
            this.$liveData.postValue(Boolean.FALSE);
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
            kg8.o("SharedAlbumInviteMsgViewModel", "againAddInvitee fail: code = " + i + ", msg = " + str, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public idk(SharedAlbumInviteMsgViewModel sharedAlbumInviteMsgViewModel, String str, String str2, InviteMsg inviteMsg, MutableLiveData<Boolean> mutableLiveData, Continuation<? super idk> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumInviteMsgViewModel;
        this.$albumId = str;
        this.$phone = str2;
        this.$inviteMsg = inviteMsg;
        this.$liveData = mutableLiveData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new idk(this.this$0, this.$albumId, this.$phone, this.$inviteMsg, this.$liveData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            hdk hdk = this.this$0.h;
            String str = this.$albumId;
            ArraySet arraySetOf = ArraySetKt.arraySetOf(this.$phone);
            a aVar = new a(this.this$0, this.$inviteMsg, this.$liveData);
            b bVar = new b(this.$liveData);
            hdk.getClass();
            hdk.a(str, arraySetOf, aVar, bVar);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((idk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
