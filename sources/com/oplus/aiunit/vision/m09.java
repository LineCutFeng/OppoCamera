package com.oplus.aiunit.vision;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GetFrameTask.kt */
@DebugMetadata(c = "com.oplus.gallery.videoeditorpage.video.business.output.task.GetFrameTask", f = "GetFrameTask.kt", i = {0, 0, 0, 0}, l = {105}, m = "grabImageFromTimelineSyncInMainThread", n = {"this", "coroutineScope", "currentTimeline", "$completion$iv"}, s = {"L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes11.dex */
public final class m09 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ p09 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public m09(p09 p09, Continuation<? super m09> continuation) {
        super(continuation);
        this.this$0 = p09;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return p09.a(this.this$0, null, this);
    }
}
