package com.oplus.aiunit.vision;

import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: ConcurrentBitmapUtil.kt */
@DebugMetadata(c = "com.oplus.gallery.foundation.util.graphic.ConcurrentBitmapUtil", f = "ConcurrentBitmapUtil.kt", i = {0, 0, 0, 0}, l = {EventType.SCENE_MODE_VIDEO_CALL}, m = "createBitmapWithTileDrawing", n = {"source", "bitmap", "canvas", "startTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes9.dex */
public final class qp4 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;

    public qp4(Continuation<? super qp4> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return op4.a(null, 0, 0, 0, 0, null, false, this);
    }
}
