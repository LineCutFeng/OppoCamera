package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zhk;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$plurals;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumTimelineViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$showUploadNoNetworkState$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ghk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SharedAlbumTimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ghk(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super ghk> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumTimelineViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ghk(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.this$0;
            zdk zdk = sharedAlbumTimelineViewModel.b;
            String str = sharedAlbumTimelineViewModel.f15457a;
            zdk.getClass();
            int e = zdk.e(str);
            if (e > 0) {
                String quantityString = this.this$0.getContext().getResources().getQuantityString(R$plurals.shared_album_no_network_file_no_upload, e, Boxing.boxInt(e));
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                zhk.l lVar = new zhk.l();
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel2 = this.this$0;
                lVar.d(quantityString);
                String string = sharedAlbumTimelineViewModel2.getContext().getString(R$string.shared_album_connect_wlan);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                lVar.c(string);
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel3 = this.this$0;
                sharedAlbumTimelineViewModel3.T(sharedAlbumTimelineViewModel3.h, lVar);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ghk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
