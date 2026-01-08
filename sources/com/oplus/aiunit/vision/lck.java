package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.xck;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumDynamicViewModel;
import com.oplus.sharealbum.bean.ReportActivityReadLastRequest;
import com.oplus.sharealbum.bean.ReportActivityReadLastResponse;
import java.util.Set;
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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumDynamicViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumDynamicViewModel$reportActivityReadLast$2", f = "SharedAlbumDynamicViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class lck extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Ref.ObjectRef<Set<String>> $albumIds;
    final /* synthetic */ Ref.LongRef $last;
    int label;
    final /* synthetic */ SharedAlbumDynamicViewModel this$0;

    /* compiled from: SharedAlbumDynamicViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function1<ReportActivityReadLastResponse, Unit> {
        final /* synthetic */ SharedAlbumDynamicViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel) {
            super(1);
            this.this$0 = sharedAlbumDynamicViewModel;
        }

        /* Return type fixed from 'java.lang.Object' to match base method */
        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ReportActivityReadLastResponse reportActivityReadLastResponse) {
            invoke(reportActivityReadLastResponse);
            return Unit.INSTANCE;
        }

        public final void invoke(ReportActivityReadLastResponse reportActivityReadLastResponse) {
            this.this$0.j.postValue(Boolean.TRUE);
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public lck(SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel, Ref.ObjectRef<Set<String>> objectRef, Ref.LongRef longRef, Continuation<? super lck> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumDynamicViewModel;
        this.$albumIds = objectRef;
        this.$last = longRef;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new lck(this.this$0, this.$albumIds, this.$last, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel = this.this$0;
            ick ick = sharedAlbumDynamicViewModel.i;
            Set<String> set = this.$albumIds.element;
            long j = this.$last.element;
            a aVar = new a(sharedAlbumDynamicViewModel);
            b bVar = new b(this.this$0);
            ick.getClass();
            Intrinsics.checkNotNullParameter(set, "albumIds");
            Intrinsics.checkNotNullParameter(aVar, "successCallback");
            Intrinsics.checkNotNullParameter(bVar, "errorCallback");
            ReportActivityReadLastRequest reportActivityReadLastRequest = new ReportActivityReadLastRequest(set, j);
            String str = xck.b;
            k2c.b(((cma) xck.b.a().a()).n(reportActivityReadLastRequest), aVar, bVar);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((lck) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* compiled from: SharedAlbumDynamicViewModel.kt */
    /* loaded from: classes10.dex */
    public static final class b extends Lambda implements Function2<Integer, String, Unit> {
        final /* synthetic */ SharedAlbumDynamicViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(SharedAlbumDynamicViewModel sharedAlbumDynamicViewModel) {
            super(2);
            this.this$0 = sharedAlbumDynamicViewModel;
        }

        public final void invoke(int i, String str) {
            kg8.o("SharedAlbumDynamicViewModel", dl2.a("reportActivityReadLast fail: code = ", i, ", msg = ", str), null);
            this.this$0.j.postValue(Boolean.TRUE);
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
