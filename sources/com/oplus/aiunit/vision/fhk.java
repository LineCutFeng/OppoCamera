package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.zhk;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$plurals;
import com.oplus.gallery.cloudsyncpage.sharedalbum.R$string;
import com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: SharedAlbumTimelineViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharedalbumpage.viewmodel.SharedAlbumTimelineViewModel$showUploadMobileNetworkState$1", f = "SharedAlbumTimelineViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSharedAlbumTimelineViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedAlbumTimelineViewModel.kt\ncom/oplus/gallery/sharedalbumpage/viewmodel/SharedAlbumTimelineViewModel$showUploadMobileNetworkState$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1218:1\n1#2:1219\n*E\n"})
/* loaded from: classes10.dex */
public final class fhk extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ SharedAlbumTimelineViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fhk(SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel, Continuation<? super fhk> continuation) {
        super(2, continuation);
        this.this$0 = sharedAlbumTimelineViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fhk(this.this$0, continuation);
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
            List<qlc> f = zdk.f(str);
            int size = f.size();
            sum.a("showUploadMobileNetworkState size = ", size, "SharedAlbumTimelineViewModel", null);
            if (size > 0) {
                long j = 0;
                for (qlc qlc : f) {
                    j += qlc.x();
                }
                String quantityString = this.this$0.getContext().getResources().getQuantityString(R$plurals.shared_album_file_no_upload_carry_on, size, Boxing.boxInt(size), Boxing.boxLong(j / 1048576));
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                String string = this.this$0.getContext().getString(R$string.shared_album_cancel_wlan_auto_upload);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                zhk.m mVar = new zhk.m();
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel2 = this.this$0;
                mVar.d(quantityString);
                mVar.a(string);
                String string2 = sharedAlbumTimelineViewModel2.getContext().getString(R$string.shared_album_continue_upload);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                mVar.c(string2);
                String string3 = sharedAlbumTimelineViewModel2.getContext().getString(com.oplus.gallery.basebiz.R$string.common_cancel);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                mVar.b(string3);
                SharedAlbumTimelineViewModel sharedAlbumTimelineViewModel3 = this.this$0;
                sharedAlbumTimelineViewModel3.T(sharedAlbumTimelineViewModel3.h, mVar);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fhk) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
