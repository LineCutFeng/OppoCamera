package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* compiled from: LnSSelectedSubsProcessManager.kt */
@DebugMetadata(c = "com.oplus.gallery.photo_page.viewmodel.liftandshift.LnSSelectedSubsProcessManager", f = "LnSSelectedSubsProcessManager.kt", i = {2, 3, 4, 4, 4, 4, 4, 5, 6}, l = {TsExtractor.TS_STREAM_TYPE_AC3, 137, 143, 150, 155, 162, 164, 167}, m = "saveComposedBitmap", n = {"onSaveListener", "onSaveListener", "composedBitmap", "onSaveListener", "$this$saveComposedBitmap_u24lambda_u243", "targetFile", "savedResultUri", "onSaveListener", "onSaveListener"}, s = {"L$0", "L$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$0"})
/* loaded from: classes8.dex */
public final class trb extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ srb this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public trb(srb srb, Continuation<? super trb> continuation) {
        super(continuation);
        this.this$0 = srb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.b(null, null, null, false, null, null, this);
    }
}
