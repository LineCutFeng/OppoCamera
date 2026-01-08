package com.oplus.aiunit.vision;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: OriginExportVideoEngine.kt */
@DebugMetadata(c = "com.oplus.gallery.abilities.transform.channel.video.OriginExportVideoEngine$startProgressSimulation$1", f = "OriginExportVideoEngine.kt", i = {0, 0}, l = {184}, m = "invokeSuspend", n = {"progress", "maxSimulatedProgress"}, s = {"I$0", "I$1"})
/* loaded from: classes6.dex */
public final class ike extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int label;
    final /* synthetic */ hke this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public ike(hke hke, Continuation<? super ike> continuation) {
        super(2, continuation);
        this.this$0 = hke;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ike(this.this$0, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0041, code lost:
        if (r3 < r1) goto L_0x0022;
     */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0037  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x003e  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r6.label
            r2 = 1
            if (r1 == 0) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            int r1 = r6.I$1
            int r3 = r6.I$0
            kotlin.ResultKt.throwOnFailure(r7)
            goto L_0x0033
        L_0x0013:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L_0x001b:
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = 0
            r1 = 90
            r3 = r7
        L_0x0022:
            if (r3 >= r1) goto L_0x0043
            r6.I$0 = r3
            r6.I$1 = r1
            r6.label = r2
            r4 = 50
            java.lang.Object r7 = kotlinx.coroutines.DelayKt.delay(r4, r6)
            if (r7 != r0) goto L_0x0033
            return r0
        L_0x0033:
            int r3 = r3 + 5
            if (r3 <= r1) goto L_0x0038
            r3 = r1
        L_0x0038:
            com.oplus.aiunit.vision.hke r7 = r6.this$0
            com.oplus.aiunit.vision.y9a r7 = r7.f5121a
            if (r7 == 0) goto L_0x0041
            r7.onProgress(r3)
        L_0x0041:
            if (r3 < r1) goto L_0x0022
        L_0x0043:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.ike.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ike) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
