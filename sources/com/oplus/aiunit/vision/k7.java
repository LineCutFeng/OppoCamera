package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AIBestTakeVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeVM", f = "AIBestTakeVM.kt", i = {0, 0, 0}, l = {1149}, m = "executeVerifying", n = {"this", "refFacesMap", "result"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class k7 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ u6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public k7(u6 u6Var, Continuation<? super k7> continuation) {
        super(continuation);
        this.this$0 = u6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return u6.o(this.this$0, null, this);
    }
}
