package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleBeanId;
import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: DoodleSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection$onPaintViewGenerateImage$1", f = "DoodleSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class er5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DoodleSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public er5(DoodleSection doodleSection, Continuation<? super er5> continuation) {
        super(2, continuation);
        this.this$0 = doodleSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new er5(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        boolean z;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DoodleSection doodleSection = this.this$0;
            gmd<Unit> gmd = doodleSection.z;
            if (gmd != null) {
                Object[] objArr = new Object[1];
                DoodleBeanId doodleBeanId = DoodleBeanId.GENERATE_BITMAP;
                PaintView paintView = doodleSection.q;
                if (paintView != null) {
                    bitmap = paintView.getCanvasBitmap();
                } else {
                    bitmap = null;
                }
                PaintView paintView2 = this.this$0.q;
                if (paintView2 == null || !paintView2.getUndoStatus()) {
                    z = false;
                } else {
                    z = true;
                }
                objArr[0] = new tr5(doodleBeanId, false, null, false, bitmap, z, AnalyticsListener.EVENT_VIDEO_INPUT_FORMAT_CHANGED);
                gmd.a(objArr);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((er5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
