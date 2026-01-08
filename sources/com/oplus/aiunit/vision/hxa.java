package com.oplus.aiunit.vision;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: ImageQualityEnhanceVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.imagequalityenhance.ImageQualityEnhanceVM$updateTitleBarEnableState$1", f = "ImageQualityEnhanceVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class hxa extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ boolean $titleBarOperable;
    int label;
    final /* synthetic */ fwa this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public hxa(fwa fwa, boolean z, Continuation<? super hxa> continuation) {
        super(2, continuation);
        this.this$0 = fwa;
        this.$titleBarOperable = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new hxa(this.this$0, this.$titleBarOperable, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        bge bge;
        boolean z;
        boolean z2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            fwa fwa = this.this$0;
            boolean z3 = this.$titleBarOperable;
            xpa xpa = fwa.c;
            if (xpa == null || (bge = (bge) han.b(xpa, "OperatingVM/OperatingViewState")) == null) {
                kg8.o("EditingSubVM", "[updateTitleBarEnableState] can't update because can't find OperatingViewState", null);
            } else {
                int i = bge.d;
                int g = l22.g(i, z3, true);
                boolean z4 = false;
                if (z3 || l22.e(i)) {
                    z = true;
                } else {
                    z = false;
                }
                int h = l22.h(g, z, true);
                int i2 = bge.c;
                int g2 = l22.g(i2, z3, true);
                if (z3 || l22.e(i2)) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int h2 = l22.h(g2, z2, true);
                int i3 = bge.k;
                int g3 = l22.g(i3, z3, true);
                if (z3 || l22.e(i3)) {
                    z4 = true;
                }
                han.e(xpa, "OperatingVM/OperatingViewState", bge.a(bge, 0, 0, h2, h, l22.g(bge.e, z3, true), 0, l22.g(bge.g, z3, true), 0, 0, 0, l22.h(g3, z4, true), 0, 0, 0, 0, 0, 64419));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((hxa) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
