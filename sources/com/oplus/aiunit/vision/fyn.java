package com.oplus.aiunit.vision;

import com.oplus.gallery.framework.abilities.watermark.FrameBackgroundColor;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatermarkPersonalizedEditVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkpersonalized.WatermarkPersonalizedEditVM$publicData$1", f = "WatermarkPersonalizedEditVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class fyn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ rxn $data;
    int label;
    final /* synthetic */ vxn this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public fyn(vxn vxn, rxn rxn, Continuation<? super fyn> continuation) {
        super(2, continuation);
        this.this$0 = vxn;
        this.$data = rxn;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new fyn(this.this$0, this.$data, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        rxn rxn;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            xpa xpa = this.this$0.c;
            if (xpa == null || (rxn = (rxn) han.b(xpa, "WatermarkPersonalizedEditVM/UiBean")) == null) {
                rxn = new rxn(null, 67108863);
            }
            rxn.a(this.$data.f9687a);
            rxn rxn2 = this.$data;
            rxn.b = rxn2.b;
            List<FrameBackgroundColor> list = rxn2.d;
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            rxn.d = list;
            rxn rxn3 = this.$data;
            rxn.n = rxn3.n;
            rxn.j = rxn3.j;
            rxn.k = rxn3.k;
            rxn.l = rxn3.l;
            rxn.h = rxn3.h;
            FrameBackgroundColor frameBackgroundColor = rxn3.c;
            Intrinsics.checkNotNullParameter(frameBackgroundColor, "<set-?>");
            rxn.c = frameBackgroundColor;
            rxn rxn4 = this.$data;
            rxn.r = rxn4.r;
            rxn.q = rxn4.q;
            rxn.p = rxn4.p;
            rxn.m = rxn4.m;
            rxn.x = rxn4.x;
            k8i<rxn> k8i = this.this$0.f;
            if (k8i != null) {
                k8i.a(rxn);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((fyn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
