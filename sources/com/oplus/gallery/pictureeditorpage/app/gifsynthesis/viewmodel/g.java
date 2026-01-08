package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GifSynthesisViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisViewModel", f = "GifSynthesisViewModel.kt", i = {}, l = {435, 437}, m = "getCacheBitmapForOlive", n = {}, s = {})
/* loaded from: classes10.dex */
public final class g extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GifSynthesisViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public g(GifSynthesisViewModel gifSynthesisViewModel, Continuation<? super g> continuation) {
        super(continuation);
        this.this$0 = gifSynthesisViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return GifSynthesisViewModel.D(this.this$0, null, this);
    }
}
