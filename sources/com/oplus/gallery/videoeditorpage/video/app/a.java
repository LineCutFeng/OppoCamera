package com.oplus.gallery.videoeditorpage.video.app;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: EditorIntroActivity.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.app.EditorIntroActivity", f = "EditorIntroActivity.kt", i = {}, l = {244}, m = "handleTimelineCreation", n = {}, s = {})
/* loaded from: classes11.dex */
public final class a extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ EditorIntroActivity this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public a(EditorIntroActivity editorIntroActivity, Continuation<? super a> continuation) {
        super(continuation);
        this.this$0 = editorIntroActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return EditorIntroActivity.i0(this.this$0, this);
    }
}
