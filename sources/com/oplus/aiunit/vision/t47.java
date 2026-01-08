package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.f47;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: EliminateVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.eliminate.EliminateVM$AiEliminateVMImpl", f = "EliminateVM.kt", i = {0, 0, 0, 0, 1, 1}, l = {1009, 1063}, m = "performSegment", n = {"this", "isSuccess", "errorState", "segmentCacheKey", "this", "delayTime"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "J$0"})
/* loaded from: classes10.dex */
public final class t47 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f47.b this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public t47(f47.b bVar, Continuation<? super t47> continuation) {
        super(continuation);
        this.this$0 = bVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return f47.b.r(this.this$0, this);
    }
}
