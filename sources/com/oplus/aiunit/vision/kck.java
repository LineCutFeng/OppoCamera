package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.xck;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumDynamicViewModel;
import com.oplus.sharealbum.bean.RefuseInviteRequest;
import com.oplus.sharealbum.bean.RefuseInviteResponse;
import kotlin.Pair;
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

/* compiled from: SharedAlbumDynamicViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumDynamicViewModel$refuseInvite$1", f = "SharedAlbumDynamicViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class kck extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $albumId;
    final /* synthetic */ String $inviter;
    int label;
    final /* synthetic */ SharedAlbumDynamicViewModel this$0;

    /* compiled from: SharedAlbumDynamicViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<RefuseInviteResponse, Unit> {
        final /* synthetic */ String $inviter;
        final /* synthetic */ SharedAlbumDynamicViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel, String str) {
            super(1);
            this.this$0 = sharedAlbumDynamicViewModel;
            this.$inviter = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(RefuseInviteResponse refuseInviteResponse) {
            invoke(refuseInviteResponse);
            return Unit.INSTANCE;
        }

        public final void invoke(RefuseInviteResponse refuseInviteResponse) {
            this.this$0.l.postValue(new Pair<>(this.$inviter, 100000));
        }
    }

    /* compiled from: SharedAlbumDynamicViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ String $inviter;
        final /* synthetic */ SharedAlbumDynamicViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel, String str) {
            super(2);
            this.this$0 = sharedAlbumDynamicViewModel;
            this.$inviter = str;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, String str) {
            if (i == 360304 || i == 360306) {
                this.this$0.l.postValue(new Pair<>(this.$inviter, 100000));
            } else {
                this.this$0.l.postValue(new Pair<>(this.$inviter, Integer.valueOf(i)));
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public kck(SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel, String str, String str2, Continuation<? super kck> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumDynamicViewModel;
        this.$albumId = str;
        this.$inviter = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new kck(this.this$0, this.$albumId, this.$inviter, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$albumId;
            String str2 = this.$inviter;
            a aVar = new a(this.this$0, str2);
            b bVar = new b(this.this$0, this.$inviter);
            ((hdk) this.this$0.h.getValue()).getClass();
            Intrinsics.checkNotNullParameter(str, "albumId");
            Intrinsics.checkNotNullParameter(str2, "inviter");
            Intrinsics.checkNotNullParameter(aVar, "successCallback");
            Intrinsics.checkNotNullParameter(bVar, "errorCallback");
            kg8.e("SharedAlbumInviteMsgRepository", "refuseInvite", null);
            RefuseInviteRequest refuseInviteRequest = new RefuseInviteRequest(str, str2);
            String str3 = xck.b;
            k2c.b(((cma) xck.b.a().a()).c(refuseInviteRequest), aVar, bVar);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((kck) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
