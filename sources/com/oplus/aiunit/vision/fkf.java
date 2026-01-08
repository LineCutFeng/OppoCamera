package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.collections.ExtraMap;
import com.oplus.gallery.photo_page.R$string;
import com.oplus.gallery.photo_page.viewmodel.PhotoViewModel;
import com.oplus.gallery.photo_page.viewmodel.dataloading.PhotoItemViewData;
import com.oplus.gallery.photo_page.viewmodel.pagemanagement.PhotoPageManagementViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: PhotoContentLoadingViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.contentloading.PhotoContentLoadingViewModel$showSpecialToastIfNeed$1", f = "PhotoContentLoadingViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class fkf extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PhotoItemViewData $focusViewData;
    int label;
    final /* synthetic */ tjf this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fkf(tjf tjf, PhotoItemViewData photoItemViewData, Continuation<? super fkf> continuation) {
        super(2, continuation);
        this.this$0 = tjf;
        this.$focusViewData = photoItemViewData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fkf(this.this$0, this.$focusViewData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Integer num;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            PhotoViewModel photoViewModel = this.this$0.m.get();
            if (photoViewModel != null) {
                tjf tjf = this.this$0;
                PhotoItemViewData photoItemViewData = this.$focusViewData;
                tjf.getClass();
                boolean z = false;
                if (!bq4.e("feature_is_support_10bit_decode", false, 6) && t0d.i(photoItemViewData.h)) {
                    String str = photoItemViewData.f;
                    if (str != null) {
                        num = Integer.valueOf(dao.b(str));
                    } else {
                        num = null;
                    }
                    if (num != null && num.intValue() == 1) {
                        PhotoItemViewData f = e7j.f(photoViewModel.H());
                        if (f != null && photoItemViewData.d == f.d) {
                            z = true;
                        }
                        if (z) {
                            PhotoPageManagementViewModel S = photoViewModel.S();
                            String string = photoViewModel.getContext().getResources().getString(R$string.photopage_media_not_support_10bit);
                            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                            S.N(string);
                        }
                    }
                }
                if (xlc.c(ExtraMap.getLong$default(photoItemViewData.k, "fileSize", 0, 2, null), photoItemViewData.h)) {
                    PhotoPageManagementViewModel S2 = photoViewModel.S();
                    String string2 = photoViewModel.getContext().getResources().getString(R$string.photopage_gif_file_size_large_and_play_error);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    S2.N(string2);
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fkf) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
