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
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$showDownloadNoNetworkState$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ehk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SharedAlbumTimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ehk(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super ehk> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumTimelineViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ehk(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            int size = this.this$0.q.a().size();
            sum.a("showDownloadNoNetworkState size = ", size, "SharedAlbumTimelineViewModel", null);
            if (size > 0) {
                String quantityString = this.this$0.getContext().getResources().getQuantityString(R$plurals.shared_album_no_network_project_download, size, Boxing.boxInt(size));
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                zhk.g gVar = new zhk.g();
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel = this.this$0;
                gVar.d(quantityString);
                String string = sharedAlbumTimelineViewModel.getContext().getString(R$string.shared_album_connect_wlan);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                gVar.c(string);
                String string2 = sharedAlbumTimelineViewModel.getContext().getString(com.oplus.gallery.basebiz.R$string.common_cancel);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                gVar.b(string2);
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel2 = this.this$0;
                sharedAlbumTimelineViewModel2.T(sharedAlbumTimelineViewModel2.h, gVar);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ehk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
