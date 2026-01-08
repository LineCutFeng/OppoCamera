package com.oplus.gallery.photo_page.viewmodel.funcRecommend;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: PhotoFuncViewModel.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.funcRecommend.PhotoFuncViewModel", f = "PhotoFuncViewModel.kt", i = {0, 0}, l = {486}, m = "checkShowOliveSlowMotionRecommend", n = {"this", "mediaItem"}, s = {"L$0", "L$1"})
/* loaded from: classes8.dex */
public final class d extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ c this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d(c cVar, Continuation<? super d> continuation) {
        super(continuation);
        this.this$0 = cVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return c.h(this.this$0, null, this);
    }
}
