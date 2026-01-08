package com.oplus.aiunit.vision;

import android.app.Application;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$plurals;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel;
import com.oplus.sharealbum.bean.AddInviteeResponse;
import java.util.List;
import java.util.Set;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;

/* compiled from: SharedAlbumAccountInviteViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel$addInvitee$1", f = "SharedAlbumAccountInviteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ubk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ int $accountCount;
    final /* synthetic */ String $albumId;
    final /* synthetic */ Set<String> $phones;
    int label;
    final /* synthetic */ SharedAlbumAccountInviteViewModel this$0;

    /* compiled from: SharedAlbumAccountInviteViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<AddInviteeResponse, Unit> {
        final /* synthetic */ int $accountCount;
        final /* synthetic */ Set<String> $phones;
        final /* synthetic */ SharedAlbumAccountInviteViewModel this$0;

        /* compiled from: SharedAlbumAccountInviteViewModel.kt */
        @DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumAccountInviteViewModel$addInvitee$1$1$1$1", f = "SharedAlbumAccountInviteViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.oplus.aiunit.vision.ubk$a$a  reason: collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final class C0479a extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ int $accountCount;
            final /* synthetic */ AddInviteeResponse $it;
            int label;
            final /* synthetic */ SharedAlbumAccountInviteViewModel this$0;

            /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
            public C0479a(SharedAlbumAccountInviteViewModel sharedAlbumAccountInviteViewModel, AddInviteeResponse addInviteeResponse, int i, Continuation<? super C0479a> continuation) {
                super(2, continuation);
                this.this$0 = sharedAlbumAccountInviteViewModel;
                this.$it = addInviteeResponse;
                this.$accountCount = i;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C0479a(this.this$0, this.$it, this.$accountCount, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                boolean z;
                boolean z2;
                boolean z3;
                boolean z4;
                boolean z5;
                boolean z6;
                boolean z7;
                String str;
                Set<String> invalids;
                List list;
                String str2;
                Integer num;
                Integer num2;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    SharedAlbumAccountInviteViewModel sharedAlbumAccountInviteViewModel = this.this$0;
                    AddInviteeResponse addInviteeResponse = this.$it;
                    sharedAlbumAccountInviteViewModel.getClass();
                    Set<String> fails = addInviteeResponse.getFails();
                    boolean z8 = false;
                    if (fails == null || fails.isEmpty()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (!z) {
                        StringBuilder sb = new StringBuilder("handlerAddInviteeResult, addInvitee fails:");
                        Set<String> fails2 = addInviteeResponse.getFails();
                        if (fails2 != null) {
                            num2 = Integer.valueOf(fails2.size());
                        } else {
                            num2 = null;
                        }
                        sb.append(num2);
                        kg8.K("SharedAlbumAccountInviteViewModel", sb.toString(), null);
                    }
                    Set<String> invalids2 = addInviteeResponse.getInvalids();
                    if (invalids2 == null || invalids2.isEmpty()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        StringBuilder sb2 = new StringBuilder("handlerAddInviteeResult, addInvitee invalids:");
                        Set<String> invalids3 = addInviteeResponse.getInvalids();
                        if (invalids3 != null) {
                            num = Integer.valueOf(invalids3.size());
                        } else {
                            num = null;
                        }
                        sb2.append(num);
                        kg8.K("SharedAlbumAccountInviteViewModel", sb2.toString(), null);
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    Set<String> members = addInviteeResponse.getMembers();
                    if (members == null || members.isEmpty()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (!z4) {
                        kg8.K("SharedAlbumAccountInviteViewModel", "handlerAddInviteeResult, addInvitee members:" + addInviteeResponse.getMembers(), null);
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    String self = addInviteeResponse.getSelf();
                    if (self == null || self.length() == 0) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (!z6) {
                        kg8.K("SharedAlbumAccountInviteViewModel", "handlerAddInviteeResult, addInvitee self:" + addInviteeResponse.getSelf(), null);
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7 && !z3 && !z5) {
                        kim.g(R$string.shared_album_invited_self_toast);
                    } else if (!(!z3 || (invalids = addInviteeResponse.getInvalids()) == null || (list = CollectionsKt.toList(invalids)) == null)) {
                        int size = list.size();
                        Application application = sharedAlbumAccountInviteViewModel.f15453a;
                        if (size == 1) {
                            str2 = application.getString(R$string.shared_album_unregistered_via_WeChat, list.get(0));
                        } else if (size != 2) {
                            str2 = application.getString(R$string.shared_album_multiple_unregistered_via_WeChat, list.get(0), list.get(1));
                        } else {
                            str2 = application.getString(R$string.shared_album_two_unregistered_via_WeChat, list.get(0), list.get(1));
                        }
                        Intrinsics.checkNotNull(str2);
                        kim.h(str2);
                    }
                    Set<String> invalids4 = this.$it.getInvalids();
                    if (invalids4 == null || invalids4.isEmpty()) {
                        z8 = true;
                    }
                    if (!z8) {
                        str = "fail_04";
                    } else {
                        str = "success";
                    }
                    Integer boxInt = Boxing.boxInt(this.$accountCount);
                    Intrinsics.checkNotNullParameter("confirm", "button");
                    ynm.c(kom.b, "2006021007", "2006021", null, false, new jhk("confirm", boxInt, str), 12);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((C0479a) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumAccountInviteViewModel sharedAlbumAccountInviteViewModel, Set<String> set, int i) {
            super(1);
            this.this$0 = sharedAlbumAccountInviteViewModel;
            this.$phones = set;
            this.$accountCount = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AddInviteeResponse addInviteeResponse) {
            invoke(addInviteeResponse);
            return Unit.INSTANCE;
        }

        public final void invoke(AddInviteeResponse addInviteeResponse) {
            int i = 1;
            if (addInviteeResponse != null) {
                Set<String> set = this.$phones;
                Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new C0479a(this.this$0, addInviteeResponse, this.$accountCount, null), 2, null);
                Set<String> members = addInviteeResponse.getMembers();
                int i2 = 0;
                if (members != null && members.size() == set.size()) {
                    i2 = 1;
                }
                i = 1 ^ i2;
            }
            this.this$0.e.postValue(Integer.valueOf(i));
        }
    }

    /* compiled from: SharedAlbumAccountInviteViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ int $accountCount;
        final /* synthetic */ SharedAlbumAccountInviteViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumAccountInviteViewModel sharedAlbumAccountInviteViewModel, int i) {
            super(2);
            this.this$0 = sharedAlbumAccountInviteViewModel;
            this.$accountCount = i;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
            invoke(num.intValue(), str);
            return Unit.INSTANCE;
        }

        public final void invoke(int i, String str) {
            String str2;
            String str3;
            SharedAlbumAccountInviteViewModel sharedAlbumAccountInviteViewModel = this.this$0;
            int i2 = this.$accountCount;
            Application application = sharedAlbumAccountInviteViewModel.f15453a;
            switch (i) {
                case 360301:
                    str3 = application.getResources().getQuantityString(R$plurals.shared_album_single_most_invita, SharedAlbumAccountInviteViewModel.C(), Integer.valueOf(SharedAlbumAccountInviteViewModel.C()));
                    str2 = "fail_02";
                    break;
                case 360302:
                    str3 = application.getString(R$string.shared_album_upper_limit);
                    str2 = "fail_03";
                    break;
                case 360303:
                    str3 = application.getString(R$string.shared_album_full_no_invite);
                    str2 = "fail_05";
                    break;
                default:
                    str3 = application.getString(R$string.shared_album_error_retry);
                    str2 = "fail_01";
                    break;
            }
            Intrinsics.checkNotNull(str3);
            Integer valueOf = Integer.valueOf(i2);
            Intrinsics.checkNotNullParameter("confirm", "button");
            ynm.c(kom.b, "2006021007", "2006021", null, false, new jhk("confirm", valueOf, str2), 12);
            Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getMain(), null, new vbk(str3, null), 2, null);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ubk(SharedAlbumAccountInviteViewModel sharedAlbumAccountInviteViewModel, String str, Set<String> set, int i, Continuation<? super ubk> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumAccountInviteViewModel;
        this.$albumId = str;
        this.$phones = set;
        this.$accountCount = i;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ubk(this.this$0, this.$albumId, this.$phones, this.$accountCount, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            String str = this.$albumId;
            Set<String> set = this.$phones;
            a aVar = new a(this.this$0, set, this.$accountCount);
            b bVar = new b(this.this$0, this.$accountCount);
            ((hdk) this.this$0.b.getValue()).getClass();
            hdk.a(str, set, aVar, bVar);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ubk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
