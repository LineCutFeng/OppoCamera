package com.oplus.gallery.photoeditor.editingvvm.operating;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: RecoverPreviewManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.operating.RecoverPreviewManager", f = "RecoverPreviewManager.kt", i = {0, 1, 1}, l = {444, 448}, m = "recoverPreviewEffect", n = {"this", "this", "start"}, s = {"L$0", "L$0", "J$0"})
/* loaded from: classes10.dex */
public final class y extends ContinuationImpl {
    long J$0;
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RecoverPreviewManager this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public y(RecoverPreviewManager recoverPreviewManager, Continuation<? super y> continuation) {
        super(continuation);
        this.this$0 = recoverPreviewManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return RecoverPreviewManager.a(this.this$0, null, this);
    }
}
