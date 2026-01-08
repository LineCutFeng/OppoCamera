package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GifSynthesisAddPhotoViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel", f = "GifSynthesisAddPhotoViewModel.kt", i = {0}, l = {526}, m = "loadOliveThumbnailBitmap", n = {"this"}, s = {"L$0"})
/* loaded from: classes10.dex */
public final class f extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public f(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel, Continuation<? super f> continuation) {
        super(continuation);
        this.this$0 = gifSynthesisAddPhotoViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return GifSynthesisAddPhotoViewModel.E(this.this$0, null, null, 0, this);
    }
}
