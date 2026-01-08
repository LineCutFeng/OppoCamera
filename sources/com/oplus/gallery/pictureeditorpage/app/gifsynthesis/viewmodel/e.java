package com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel;

import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GifSynthesisAddPhotoViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.pictureeditorpage.app.gifsynthesis.viewmodel.GifSynthesisAddPhotoViewModel", f = "GifSynthesisAddPhotoViewModel.kt", i = {0, 0, 0, 0}, l = {Constant.CODE_EXECUTE_TIMEOUT}, m = "initOliveThumbnailParser", n = {"this", "mediaItem", "deferred", "oLivePhoto"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes10.dex */
public final class e extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ GifSynthesisAddPhotoViewModel this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public e(GifSynthesisAddPhotoViewModel gifSynthesisAddPhotoViewModel, Continuation<? super e> continuation) {
        super(continuation);
        this.this$0 = gifSynthesisAddPhotoViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return GifSynthesisAddPhotoViewModel.D(this.this$0, null, null, this);
    }
}
