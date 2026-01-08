package com.oplus.aiunit.vision;

import androidx.collection.ArraySetKt;
import androidx.lifecycle.MutableLiveData;
import com.oplus.aiunit.vision.xck;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMemberViewModel;
import com.oplus.sharealbum.bean.DeleteInviteeRequest;
import com.oplus.sharealbum.bean.Member;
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

/* compiled from: SharedAlbumMemberViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumMemberViewModel$deleteMember$1", f = "SharedAlbumMemberViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class nek extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $albumId;
    final /* synthetic */ MutableLiveData<Boolean> $liveData;
    final /* synthetic */ Member $member;
    final /* synthetic */ String $userId;
    int label;
    final /* synthetic */ SharedAlbumMemberViewModel this$0;

    /* compiled from: SharedAlbumMemberViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<Boolean, Unit> {
        final /* synthetic */ MutableLiveData<Boolean> $liveData;
        final /* synthetic */ Member $member;
        final /* synthetic */ SharedAlbumMemberViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumMemberViewModel sharedAlbumMemberViewModel, Member member, MutableLiveData<Boolean> mutableLiveData) {
            super(1);
            this.this$0 = sharedAlbumMemberViewModel;
            this.$member = member;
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
                SharedAlbumMemberViewModel sharedAlbumMemberViewModel = this.this$0;
                this.this$0.d.postValue(sharedAlbumMemberViewModel.J(this.$member, (List) sharedAlbumMemberViewModel.d.getValue()));
            } else {
                kg8.o("SharedAlbumMemberViewModel", "deleteMember fail", null);
            }
            this.$liveData.postValue(Boolean.valueOf(z));
        }
    }

    /* compiled from: SharedAlbumMemberViewModel.kt */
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
            kg8.o("SharedAlbumMemberViewModel", "deleteMember fail: code = " + i + ", msg = " + str, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nek(SharedAlbumMemberViewModel sharedAlbumMemberViewModel, String str, String str2, Member member, MutableLiveData<Boolean> mutableLiveData, Continuation<? super nek> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumMemberViewModel;
        this.$albumId = str;
        this.$userId = str2;
        this.$member = member;
        this.$liveData = mutableLiveData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new nek(this.this$0, this.$albumId, this.$userId, this.$member, this.$liveData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SharedAlbumMemberViewModel sharedAlbumMemberViewModel = this.this$0;
            kek kek = sharedAlbumMemberViewModel.h;
            String str = this.$albumId;
            String str2 = this.$userId;
            a aVar = new a(sharedAlbumMemberViewModel, this.$member, this.$liveData);
            b bVar = new b(this.$liveData);
            kek.getClass();
            Intrinsics.checkNotNullParameter(str, "albumId");
            Intrinsics.checkNotNullParameter(str2, "userId");
            Intrinsics.checkNotNullParameter(aVar, "successCallback");
            Intrinsics.checkNotNullParameter(bVar, "errorCallback");
            kg8.e("SharedAlbumMemberRepository", "deleteMember call", null);
            DeleteInviteeRequest deleteInviteeRequest = new DeleteInviteeRequest(str, ArraySetKt.arraySetOf(str2));
            String str3 = xck.b;
            k2c.b(((cma) xck.b.a().a()).u(deleteInviteeRequest), new jek(aVar), bVar);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((nek) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
