package com.oplus.aiunit.vision;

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
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.doodle.DoodleSection$onPaintViewZooming$1", f = "DoodleSection.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class hr5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ float $bgScale;
    final /* synthetic */ float $x;
    final /* synthetic */ float $y;
    int label;
    final /* synthetic */ DoodleSection this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hr5(DoodleSection doodleSection, float f, float f2, float f3, Continuation<? super hr5> continuation) {
        super(2, continuation);
        this.this$0 = doodleSection;
        this.$x = f;
        this.$y = f2;
        this.$bgScale = f3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new hr5(this.this$0, this.$x, this.$y, this.$bgScale, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        boolean z;
        float f;
        dre dre;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            DoodleSection doodleSection = this.this$0;
            doj doj = DoodleSection.D;
            tr5 tr5 = (tr5) han.b(doodleSection.j, "DoodleVM/UiState");
            if (tr5 == null || (dre = tr5.h) == null) {
                z = false;
            } else {
                z = dre.e;
            }
            if (!z) {
                return Unit.INSTANCE;
            }
            float f2 = this.$x;
            DoodleSection doodleSection2 = this.this$0;
            float f3 = f2 - doodleSection2.w;
            float f4 = this.$y - doodleSection2.x;
            float f5 = doodleSection2.v;
            if (f5 <= 0.0f) {
                f = this.$bgScale;
            } else {
                f = this.$bgScale / f5;
            }
            han.e(doodleSection2.j, "Preview/AnimationCommand", new c.C0956c(-f3, -f4));
            han.e(this.this$0.j, "Preview/AnimationCommand", new c.b(f, this.$x, this.$y));
            han.e(this.this$0.j, "Preview/AnimationCommand", c.e.f14988a);
            DoodleSection doodleSection3 = this.this$0;
            doodleSection3.v = this.$bgScale;
            doodleSection3.w = this.$x;
            doodleSection3.x = this.$y;
            PaintView paintView = doodleSection3.q;
            if (paintView != null) {
                paintView.zooming();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((hr5) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
