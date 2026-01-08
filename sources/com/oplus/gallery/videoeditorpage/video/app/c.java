package com.oplus.gallery.videoeditorpage.video.app;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: EditorIntroActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity", f = "EditorIntroActivity.kt", i = {0, 1, 1, 1}, l = {279, 371}, m = "seekAndWaitFirstFrame", n = {"$this$seekAndWaitFirstFrame_u24lambda_u243", "$this$seekAndWaitFirstFrame_u24lambda_u243", "seekingListener", "$completion$iv"}, s = {"L$0", "L$0", "L$1", "L$2"})
/* loaded from: classes11.dex */
public final class c extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EditorIntroActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public c(EditorIntroActivity editorIntroActivity, Continuation<? super c> continuation) {
        super(continuation);
        this.this$0 = editorIntroActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return EditorIntroActivity.k0(this.this$0, this);
    }
}
