package com.oplus.aiunit.vision;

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
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.aigraffiti.AIGraffitiSection$onPaintViewZooming$1", f = "AIGraffitiSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class pd extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $bgScale;
    final /* synthetic */ boolean $isUpdateView;
    final /* synthetic */ float $x;
    final /* synthetic */ float $y;
    int label;
    final /* synthetic */ AIGraffitiSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public pd(AIGraffitiSection aIGraffitiSection, boolean z, float f, float f2, float f3, Continuation<? super pd> continuation) {
        super(2, continuation);
        this.this$0 = aIGraffitiSection;
        this.$isUpdateView = z;
        this.$x = f;
        this.$y = f2;
        this.$bgScale = f3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new pd(this.this$0, this.$isUpdateView, this.$x, this.$y, this.$bgScale, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        float f;
        ere ere;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AIGraffitiSection aIGraffitiSection = this.this$0;
            doj doj = AIGraffitiSection.e0;
            be beVar = (be) han.b(aIGraffitiSection.j, "AIGraffitiVM/UiState");
            if (beVar == null || (ere = beVar.h) == null) {
                z = false;
            } else {
                z = ere.e;
            }
            if (!z && this.$isUpdateView) {
                return Unit.INSTANCE;
            }
            float f2 = this.$x;
            AIGraffitiSection aIGraffitiSection2 = this.this$0;
            float f3 = f2 - aIGraffitiSection2.y;
            float f4 = this.$y - aIGraffitiSection2.z;
            float f5 = aIGraffitiSection2.x;
            if (f5 <= 0.0f) {
                f = this.$bgScale;
            } else {
                f = this.$bgScale / f5;
            }
            han.e(aIGraffitiSection2.j, "Preview/AnimationCommand", new c.C0956c(-f3, -f4));
            han.e(this.this$0.j, "Preview/AnimationCommand", new c.b(f, this.$x, this.$y));
            han.e(this.this$0.j, "Preview/AnimationCommand", c.e.f14988a);
            AIGraffitiSection aIGraffitiSection3 = this.this$0;
            aIGraffitiSection3.x = this.$bgScale;
            aIGraffitiSection3.y = this.$x;
            aIGraffitiSection3.z = this.$y;
            PaintView paintView = aIGraffitiSection3.r;
            if (paintView != null) {
                paintView.zooming();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((pd) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
