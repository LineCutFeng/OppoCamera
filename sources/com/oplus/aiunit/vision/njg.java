package com.oplus.aiunit.vision;

import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import com.oplus.gallery.photopager.d;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoPageManagementViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$notifyCameraPhotoLoadingCompletedIfNeed$3", f = "PhotoPageManagementViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class njg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ d.c $newStatus;
    final /* synthetic */ long $timeStamp;
    final /* synthetic */ int $triggerMediaId;
    int label;
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ d.c $newStatus;
        final /* synthetic */ long $timeStamp;
        final /* synthetic */ int $triggerMediaId;
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoPageManagementViewModel photoPageManagementViewModel, int i, d.c cVar, long j) {
            super(0);
            this.this$0 = photoPageManagementViewModel;
            this.$triggerMediaId = i;
            this.$newStatus = cVar;
            this.$timeStamp = j;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            aca t = this.this$0.t();
            if (t != null) {
                PhotoPageManagementViewModel photoPageManagementViewModel = this.this$0;
                int i = this.$triggerMediaId;
                d.c cVar = this.$newStatus;
                long j = this.$timeStamp;
                int f = bq4.f("gallery_media_count", -1);
                t.J0().G2(cVar.toString(), i, photoPageManagementViewModel.c.getContext(), f, j);
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public njg(PhotoPageManagementViewModel photoPageManagementViewModel, int i, d.c cVar, long j, Continuation<? super njg> continuation) {
        super(2, continuation);
        this.this$0 = photoPageManagementViewModel;
        this.$triggerMediaId = i;
        this.$newStatus = cVar;
        this.$timeStamp = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new njg(this.this$0, this.$triggerMediaId, this.$newStatus, this.$timeStamp, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("PhotoPageManagementViewModel.notifyPhotoLoadingCompleted", new a(this.this$0, this.$triggerMediaId, this.$newStatus, this.$timeStamp));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((njg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
