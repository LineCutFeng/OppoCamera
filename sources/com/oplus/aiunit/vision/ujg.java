package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.aiunit.vision.aca;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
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
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel$notifyPhotoRotationToIntegrationUITransitionIfNeeded$2", f = "PhotoPageManagementViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class ujg extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhotoItemViewData $newItem;
    int label;
    final /* synthetic */ PhotoPageManagementViewModel this$0;

    /* compiled from: PhotoPageManagementViewModel.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Unit> {
        final /* synthetic */ PhotoItemViewData $newItem;
        final /* synthetic */ PhotoPageManagementViewModel this$0;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(PhotoPageManagementViewModel photoPageManagementViewModel, PhotoItemViewData photoItemViewData) {
            super(0);
            this.this$0 = photoPageManagementViewModel;
            this.$newItem = photoItemViewData;
        }

        @Override // kotlin.jvm.functions.Function0
        public final void invoke() {
            aca.a J0;
            aca t = this.this$0.t();
            if (t != null && (J0 = t.J0()) != null) {
                Context context = this.this$0.c.getContext();
                PhotoItemViewData photoItemViewData = this.$newItem;
                J0.q7(context, photoItemViewData.d, photoItemViewData.e());
            }
        }
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ujg(PhotoPageManagementViewModel photoPageManagementViewModel, PhotoItemViewData photoItemViewData, Continuation<? super ujg> continuation) {
        super(2, continuation);
        this.this$0 = photoPageManagementViewModel;
        this.$newItem = photoItemViewData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ujg(this.this$0, this.$newItem, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            qi8.b("PhotoPageManagementViewModel.notifyPhotoRotated", new a(this.this$0, this.$newItem));
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ujg) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
