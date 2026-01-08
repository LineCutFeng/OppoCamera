package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: OperatingVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.OperatingVM", f = "OperatingVM.kt", i = {0, 1}, l = {1566, 1571}, m = "dispatchConfirmEvent", n = {"this", "intercept"}, s = {"L$0", "Z$0"})
/* loaded from: classes10.dex */
public final class h extends ContinuationImpl {
    Object L$0;
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ f this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public h(f fVar, Continuation<? super h> continuation) {
        super(continuation);
        this.this$0 = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return f.o(this.this$0, this);
    }
}
