package com.oplus.aiunit.vision;

import com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: WatermarkMasterVM.kt */
@DebugMetadata(c = "com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.WatermarkMasterVM$publishSupportHasselXPANStyleData$1", f = "WatermarkMasterVM.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class qvn extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ g this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qvn(g gVar, Continuation<? super qvn> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new qvn(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0034  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r3) {
        /*
            r2 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r2.label
            if (r0 != 0) goto L_0x0053
            kotlin.ResultKt.throwOnFailure(r3)
            com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g r3 = r2.this$0
            int r0 = com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g.v0
            boolean r3 = r3.e0()
            if (r3 != 0) goto L_0x002d
            com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle$Companion r3 = com.oplus.gallery.framework.abilities.watermark.masterstyle.WatermarkMasterStyle.Companion
            com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g r0 = r2.this$0
            com.oplus.aiunit.vision.jsn r0 = r0.f
            if (r0 == 0) goto L_0x0023
            com.oplus.aiunit.vision.v90 r0 = r0.k
            if (r0 == 0) goto L_0x0023
            java.lang.String r0 = r0.b
            goto L_0x0024
        L_0x0023:
            r0 = 0
        L_0x0024:
            boolean r3 = r3.isHasselXPANFrame(r0)
            if (r3 == 0) goto L_0x002b
            goto L_0x002d
        L_0x002b:
            r3 = 0
            goto L_0x002e
        L_0x002d:
            r3 = 1
        L_0x002e:
            com.oplus.gallery.photoeditor.editingvvm.watermarkmaster.g r2 = r2.this$0
            com.oplus.aiunit.vision.k8i<kotlin.Pair<java.lang.Boolean, java.lang.Boolean>> r0 = r2.c0
            if (r0 == 0) goto L_0x0050
            kotlin.Pair r1 = new kotlin.Pair
            kotlin.Lazy r2 = r2.a0
            java.lang.Object r2 = r2.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            java.lang.Boolean r2 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            java.lang.Boolean r3 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r3)
            r1.<init>(r2, r3)
            r0.a(r1)
        L_0x0050:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE
            return r2
        L_0x0053:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qvn.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((qvn) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
