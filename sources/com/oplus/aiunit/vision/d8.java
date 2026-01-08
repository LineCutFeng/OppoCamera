package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: AIBestTakeVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aibesttake.AIBestTakeVM", f = "AIBestTakeVM.kt", i = {0, 0, 0, 0, 0, 1, 1}, l = {AnalyticsListener.EVENT_RENDERED_FIRST_FRAME, 1055}, m = "recognizeFaces", n = {"this", "bitmap", "mediaItem", "isProcessorInitialized", "start$iv", "refFacesMap", "start$iv"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0", "L$0", "J$0"})
/* loaded from: classes10.dex */
public final class d8 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ u6 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public d8(u6 u6Var, Continuation<? super d8> continuation) {
        super(continuation);
        this.this$0 = u6Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return u6.p(this.this$0, null, null, this);
    }
}
