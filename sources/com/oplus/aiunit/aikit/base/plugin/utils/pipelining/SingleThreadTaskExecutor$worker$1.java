package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor$worker$1", f = "SingleThreadTaskExecutor.kt", i = {1}, l = {33, 35, 51}, m = "invokeSuspend", n = {"currTask"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class SingleThreadTaskExecutor$worker$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public Object L$0;
    public int label;
    public final /* synthetic */ SingleThreadTaskExecutor this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public SingleThreadTaskExecutor$worker$1(SingleThreadTaskExecutor singleThreadTaskExecutor, Continuation<? super SingleThreadTaskExecutor$worker$1> continuation) {
        super(2, continuation);
        this.this$0 = singleThreadTaskExecutor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SingleThreadTaskExecutor$worker$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0049  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0070  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r9.label
            r2 = 3
            r3 = 2
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L_0x0027
            if (r1 == r5) goto L_0x0023
            if (r1 == r3) goto L_0x001b
            if (r1 != r2) goto L_0x0013
            goto L_0x0027
        L_0x0013:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L_0x001b:
            java.lang.Object r1 = r9.L$0
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask r1 = (com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask) r1
            kotlin.ResultKt.throwOnFailure(r10)
            goto L_0x0061
        L_0x0023:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L_0x0043
        L_0x0027:
            kotlin.ResultKt.throwOnFailure(r10)
        L_0x002a:
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor r10 = r9.this$0
            java.util.concurrent.atomic.AtomicBoolean r10 = com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor.access$getClosed$p(r10)
            boolean r10 = r10.getAcquire()
            if (r10 != 0) goto L_0x008f
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor r10 = r9.this$0
            r9.L$0 = r4
            r9.label = r5
            java.lang.Object r10 = com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor.access$pollTask(r10, r9)
            if (r10 != r0) goto L_0x0043
            return r0
        L_0x0043:
            r1 = r10
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask r1 = (com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask) r1
            if (r1 != 0) goto L_0x0049
            goto L_0x002a
        L_0x0049:
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.Node r10 = r1.getNode()
            long r6 = r10.getTimeout()
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor$worker$1$result$1$1 r8 = new com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor$worker$1$result$1$1
            r8.<init>(r10, r4)
            r9.L$0 = r1
            r9.label = r3
            java.lang.Object r10 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r6, r8, r9)
            if (r10 != r0) goto L_0x0061
            return r0
        L_0x0061:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor r6 = r9.this$0
            java.util.concurrent.atomic.AtomicBoolean r6 = com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor.access$getClosed$p(r6)
            boolean r6 = r6.getAcquire()
            if (r6 != 0) goto L_0x0070
            goto L_0x008f
        L_0x0070:
            java.lang.Boolean r6 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r5)
            boolean r10 = kotlin.jvm.internal.Intrinsics.areEqual(r10, r6)
            if (r10 != 0) goto L_0x007b
            goto L_0x002a
        L_0x007b:
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask r10 = r1.next()
            if (r10 != 0) goto L_0x0082
            goto L_0x002a
        L_0x0082:
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor r1 = r9.this$0
            r9.L$0 = r4
            r9.label = r2
            java.lang.Object r10 = com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor.access$offerTask(r1, r10, r9)
            if (r10 != r0) goto L_0x002a
            return r0
        L_0x008f:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor$worker$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SingleThreadTaskExecutor$worker$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
