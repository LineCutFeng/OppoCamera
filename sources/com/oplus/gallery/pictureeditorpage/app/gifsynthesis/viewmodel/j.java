package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GifSynthesisViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel", f = "GifSynthesisViewModel.kt", i = {0, 0, 0, 1, 1}, l = {1102, 1103}, m = "loadOliveThumbnailDataList", n = {"oliveThumbnailDataList", "$this$loadOliveThumbnailDataList_u24lambda_u2433", "deferred", "oliveThumbnailDataList", "$this$loadOliveThumbnailDataList_u24lambda_u2433"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class j extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public j(GifSynthesisViewModel gifSynthesisViewModel, Continuation<? super j> continuation) {
        super(continuation);
        this.this$0 = gifSynthesisViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return GifSynthesisViewModel.E(this.this$0, null, this);
    }
}
