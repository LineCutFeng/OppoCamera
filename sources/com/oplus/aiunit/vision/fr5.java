package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleBeanId;
import com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection;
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

/* compiled from: DoodleSection.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection$onPaintViewZoomEnd$1", f = "DoodleSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class fr5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ DoodleSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fr5(DoodleSection doodleSection, Continuation<? super fr5> continuation) {
        super(2, continuation);
        this.this$0 = doodleSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fr5(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            gmd<Unit> gmd = this.this$0.z;
            if (gmd != null) {
                gmd.a(new tr5(DoodleBeanId.REFRESH_PAINT_VIEW_SCALE_DATA, false, new dre(false, true, null, 79), false, null, false, 3966));
            }
            PaintView paintView = this.this$0.q;
            if (paintView != null) {
                paintView.zoomEnd();
            }
            han.e(this.this$0.j, "Preview/AnimationCommand", c.h.f14991a);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fr5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
