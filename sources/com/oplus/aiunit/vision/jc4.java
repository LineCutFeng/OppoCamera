package com.oplus.aiunit.vision;

import android.app.Activity;
import com.oplus.aiunit.vision.qc4;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: CollageNotificationViewBinder.kt */
@DebugMetadata(c = "com.oplus.gallery.collagepage.ui.notification.CollageNotificationViewBinder$bind$1$1$4$1$1", f = "CollageNotificationViewBinder.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes8.dex */
public final class jc4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ qc4.c $it;
    int label;
    final /* synthetic */ pc4 this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public jc4(qc4.c cVar, pc4 pc4, Activity activity, Continuation<? super jc4> continuation) {
        super(2, continuation);
        this.$it = cVar;
        this.this$0 = pc4;
        this.$activity = activity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new jc4(this.$it, this.this$0, this.$activity, continuation);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0022, code lost:
        if (r0.f() == true) goto L_0x0026;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r4) {
        /*
            r3 = this;
            kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r3.label
            if (r0 != 0) goto L_0x0041
            kotlin.ResultKt.throwOnFailure(r4)
            com.oplus.aiunit.vision.qc4$c r4 = r3.$it
            com.oplus.aiunit.vision.qc4$c$b r0 = com.oplus.aiunit.vision.qc4.c.b.f8919a
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto L_0x0039
            com.oplus.aiunit.vision.pc4 r4 = r3.this$0
            android.app.Activity r3 = r3.$activity
            com.oplus.aiunit.vision.joj r0 = r4.b
            r1 = 0
            if (r0 == 0) goto L_0x0025
            boolean r0 = r0.f()
            r2 = 1
            if (r0 != r2) goto L_0x0025
            goto L_0x0026
        L_0x0025:
            r2 = r1
        L_0x0026:
            if (r2 != 0) goto L_0x003e
            boolean r0 = com.oplus.aiunit.vision.yt4.a(r3)
            if (r0 == 0) goto L_0x002f
            goto L_0x003e
        L_0x002f:
            com.oplus.aiunit.vision.joj r0 = r4.b
            r2 = 0
            com.oplus.aiunit.vision.joj r3 = com.oplus.aiunit.vision.v7j.b(r3, r1, r0, r2)
            r4.b = r3
            goto L_0x003e
        L_0x0039:
            com.oplus.aiunit.vision.qc4$c$a r3 = com.oplus.aiunit.vision.qc4.c.a.f8918a
            kotlin.jvm.internal.Intrinsics.areEqual(r4, r3)
        L_0x003e:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE
            return r3
        L_0x0041:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.jc4.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((jc4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
