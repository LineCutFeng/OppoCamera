package com.oplus.aiunit.vision;

import com.oplus.aiunit.eraser.data.RequestParamConstant;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: CollagePopoutViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.viewmodel.popout.CollagePopoutViewModel", f = "CollagePopoutViewModel.kt", i = {0, 0, 0}, l = {883}, m = "extractLivePhoto", n = {RequestParamConstant.PARAM_KEY_IMAGE_URI, RequestParamConstant.PARAM_KEY_VIDEO_URI, "contentError"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes8.dex */
public final class me4 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ae4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public me4(ae4 ae4, Continuation<? super me4> continuation) {
        super(continuation);
        this.this$0 = ae4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return ae4.c(this.this$0, 0, null, this);
    }
}
