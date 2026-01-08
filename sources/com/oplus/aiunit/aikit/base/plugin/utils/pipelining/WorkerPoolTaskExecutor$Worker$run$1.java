package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker$run$1", f = "WorkerPoolTaskExecutor.kt", i = {0, 0}, l = {158}, m = "invokeSuspend", n = {"currTask", "fairness"}, s = {"L$0", "I$0"})
/* loaded from: classes6.dex */
public final class WorkerPoolTaskExecutor$Worker$run$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int I$0;
    public Object L$0;
    public int label;
    public final /* synthetic */ WorkerPoolTaskExecutor.Worker this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public WorkerPoolTaskExecutor$Worker$run$1(WorkerPoolTaskExecutor.Worker worker, Continuation<? super WorkerPoolTaskExecutor$Worker$run$1> continuation) {
        super(2, continuation);
        this.this$0 = worker;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WorkerPoolTaskExecutor$Worker$run$1(this.this$0, continuation);
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0026  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x005f  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0096  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 1
            if (r1 == 0) goto L_0x001d
            if (r1 != r2) goto L_0x0015
            int r1 = r8.I$0
            java.lang.Object r3 = r8.L$0
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask r3 = (com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask) r3
            kotlin.ResultKt.throwOnFailure(r9)
            goto L_0x0052
        L_0x0015:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L_0x001d:
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = 0
            r1 = r9
        L_0x0022:
            r9 = 16
            if (r1 >= r9) goto L_0x0096
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker r9 = r8.this$0
            boolean r9 = com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor.Worker.access$isActive(r9)
            if (r9 != 0) goto L_0x0031
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x0031:
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker r9 = r8.this$0
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask r3 = com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor.Worker.access$getRunningTask$p(r9)
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.Node r9 = r3.getNode()
            long r4 = r9.getTimeout()
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker$run$1$result$1$1 r6 = new com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker$run$1$result$1$1
            r7 = 0
            r6.<init>(r9, r7)
            r8.L$0 = r3
            r8.I$0 = r1
            r8.label = r2
            java.lang.Object r9 = kotlinx.coroutines.TimeoutKt.withTimeoutOrNull(r4, r6, r8)
            if (r9 != r0) goto L_0x0052
            return r0
        L_0x0052:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker r4 = r8.this$0
            boolean r4 = com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor.Worker.access$isActive(r4)
            if (r4 != 0) goto L_0x005f
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x005f:
            java.lang.Boolean r4 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r2)
            boolean r9 = kotlin.jvm.internal.Intrinsics.areEqual(r9, r4)
            if (r9 == 0) goto L_0x0080
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask r9 = r3.next()
            if (r9 == 0) goto L_0x0080
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker r3 = r8.this$0
            java.lang.ref.WeakReference r3 = com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor.Worker.access$getTaskExecutor$p(r3)
            java.lang.Object r3 = r3.get()
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor r3 = (com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor) r3
            if (r3 == 0) goto L_0x0080
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor.access$submitTask(r3, r9)
        L_0x0080:
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker r9 = r8.this$0
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$PoolContext r9 = com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor.Worker.access$getPoolContext$p(r9)
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask r9 = r9.pollTaskOrDeallocateWorker()
            if (r9 != 0) goto L_0x008f
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x008f:
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker r3 = r8.this$0
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor.Worker.access$setRunningTask$p(r3, r9)
            int r1 = r1 + r2
            goto L_0x0022
        L_0x0096:
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker r9 = r8.this$0
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$PoolContext r9 = com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor.Worker.access$getPoolContext$p(r9)
            r9.deallocateWorker()
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker r9 = r8.this$0
            java.lang.ref.WeakReference r9 = com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor.Worker.access$getTaskExecutor$p(r9)
            java.lang.Object r9 = r9.get()
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor r9 = (com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor) r9
            if (r9 == 0) goto L_0x00b6
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker r8 = r8.this$0
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask r8 = com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor.Worker.access$getRunningTask$p(r8)
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor.access$submitTask(r9, r8)
        L_0x00b6:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.aikit.base.plugin.utils.pipelining.WorkerPoolTaskExecutor$Worker$run$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WorkerPoolTaskExecutor$Worker$run$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
