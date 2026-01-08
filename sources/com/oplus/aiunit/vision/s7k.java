package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.appcompat.content.res.AppCompatResources;
import com.oplus.gallery.sharepage.R$drawable;
import com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ShareInnerViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.sharepage.viewmodel.ShareInnerViewModel$initGalleryAdaptorDrawable$1", f = "ShareInnerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class s7k extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int label;
    final /* synthetic */ ShareInnerViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public s7k(Context context, ShareInnerViewModel shareInnerViewModel, Continuation<? super s7k> continuation) {
        super(2, continuation);
        this.$context = context;
        this.this$0 = shareInnerViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new s7k(this.$context, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            i7k i7k = new i7k(0);
            i7k.b = AppCompatResources.getDrawable(this.$context, R$drawable.share_olive_icon);
            i7k.c = AppCompatResources.getDrawable(this.$context, R$drawable.share_ic_live_off_photo);
            i7k.f5378a = AppCompatResources.getDrawable(this.$context, com.oplus.gallery.basebiz.R$drawable.base_video_duration_bg);
            i7k.e = AppCompatResources.getDrawable(this.$context, R$drawable.main_default_resolver_pic);
            i7k.d = AppCompatResources.getDrawable(this.$context, com.oplus.gallery.basebiz.R$drawable.base_shape_btn_check);
            this.this$0.f0.postValue(i7k);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((s7k) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
