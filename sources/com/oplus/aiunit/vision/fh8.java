package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.extractor.ts.PsExtractor;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: GPExpressionOptEngine.kt */
@DebugMetadata(c = "com.oplus.gallery.framework.abilities.groupphoto.engine.face.GPExpressionOptEngine", f = "GPExpressionOptEngine.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {183, PsExtractor.PRIVATE_STREAM_1}, m = "optimizeExpression", n = {"this", "baseBitmap", "expressionOptCallback", "canceller", "validClosedFaceList", "takeBestFaceCostTime", "collectTime", "start", "this", "baseBitmap", "expressionOptCallback", "canceller", "validClosedFaceList", "takeBestFaceCostTime", "collectTime", "start"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1"})
/* loaded from: classes9.dex */
public final class fh8 extends ContinuationImpl {
    long J$0;
    long J$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ dh8 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fh8(dh8 dh8, Continuation<? super fh8> continuation) {
        super(continuation);
        this.this$0 = dh8;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, null, null, null, null, this);
    }
}
