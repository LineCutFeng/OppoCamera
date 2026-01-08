package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiBeanId;
import com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection;
import com.oplus.gallery.photoeditor.editingvvm.preview.c;
import com.oplusos.vfxsdk.doodleengine.PaintView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: AIGraffitiSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection$onPaintViewZoomEnd$1", f = "AIGraffitiSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class nd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ AIGraffitiSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public nd(AIGraffitiSection aIGraffitiSection, Continuation<? super nd> continuation) {
        super(2, continuation);
        this.this$0 = aIGraffitiSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new nd(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            gmd<Unit> gmd = this.this$0.D;
            if (gmd != null) {
                gmd.a(new be(AIGraffitiBeanId.REFRESH_PAINT_VIEW_SCALE_DATA, false, null, new ere(false, true, null, 79), false, null, false, null, 0, 65406));
            }
            PaintView paintView = this.this$0.r;
            if (paintView != null) {
                paintView.zoomEnd();
            }
            han.e(this.this$0.j, "Preview/AnimationCommand", c.h.f14991a);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((nd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
