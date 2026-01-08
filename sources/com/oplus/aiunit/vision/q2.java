package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AIBestTakeOptimizer.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeOptimizer", f = "AIBestTakeOptimizer.kt", i = {}, l = {698}, m = "optimize", n = {}, s = {})
/* loaded from: classes10.dex */
public final class q2 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ m2 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public q2(m2 m2Var, Continuation<? super q2> continuation) {
        super(continuation);
        this.this$0 = m2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return m2.a(this.this$0, null, this);
    }
}
