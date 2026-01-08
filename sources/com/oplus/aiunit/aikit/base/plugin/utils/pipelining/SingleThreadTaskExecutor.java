package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;

/* loaded from: classes6.dex */
public final class SingleThreadTaskExecutor implements TaskExecutor {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "SingleThreadTaskExecutor";
    private final CoroutineScope executorScope;
    private final Job worker;
    private final AtomicBoolean closed = new AtomicBoolean(false);
    private final PriorityBlockingQueue<RunningTask> taskQueue = new PriorityBlockingQueue<>();
    private final Channel<Unit> taskPendingChannel = ChannelKt.Channel$default(Integer.MAX_VALUE, null, null, 6, null);

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SingleThreadTaskExecutor(String str) {
        Intrinsics.checkNotNullParameter(str, "name");
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getIO()));
        this.executorScope = CoroutineScope;
        this.worker = BuildersKt__Builders_commonKt.launch$default(CoroutineScope, null, null, new SingleThreadTaskExecutor$worker$1(this, null), 3, null);
    }

    /* access modifiers changed from: private */
    public final Object offerTask(RunningTask runningTask, Continuation<? super Unit> continuation) {
        this.taskQueue.offer(runningTask);
        Channel<Unit> channel = this.taskPendingChannel;
        Unit unit = Unit.INSTANCE;
        Object send = channel.send(unit, continuation);
        if (send == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return send;
        }
        return unit;
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0035  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object pollTask(kotlin.coroutines.Continuation<? super com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask> r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor$pollTask$1
            if (r0 == 0) goto L_0x0013
            r0 = r5
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor$pollTask$1 r0 = (com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor$pollTask$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor$pollTask$1 r0 = new com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor$pollTask$1
            r0.<init>(r4, r5)
        L_0x0018:
            java.lang.Object r5 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r4 = r0.L$0
            com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor r4 = (com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor) r4
            kotlin.ResultKt.throwOnFailure(r5)
            goto L_0x0045
        L_0x002d:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L_0x0035:
            kotlin.ResultKt.throwOnFailure(r5)
            kotlinx.coroutines.channels.Channel<kotlin.Unit> r5 = r4.taskPendingChannel
            r0.L$0 = r4
            r0.label = r3
            java.lang.Object r5 = r5.receive(r0)
            if (r5 != r1) goto L_0x0045
            return r1
        L_0x0045:
            java.util.concurrent.PriorityBlockingQueue<com.oplus.aiunit.aikit.base.plugin.utils.pipelining.RunningTask> r4 = r4.taskQueue
            java.lang.Object r4 = r4.poll()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.aikit.base.plugin.utils.pipelining.SingleThreadTaskExecutor.pollTask(kotlin.coroutines.Continuation):java.lang.Object");
    }

    private final void putTask(RunningTask runningTask) {
        this.taskQueue.offer(runningTask);
        Job unused = BuildersKt__Builders_commonKt.launch$default(this.executorScope, null, null, new SingleThreadTaskExecutor$putTask$1(this, null), 3, null);
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            JobKt__JobKt.cancel$default(this.worker, "SingleThreadTaskExecutor close", null, 2, null);
            CoroutineScopeKt.cancel$default(this.executorScope, "SingleThreadTaskExecutor close", null, 2, null);
        }
    }

    @Override // com.oplus.aiunit.aikit.base.plugin.utils.pipelining.TaskExecutor
    public void submit(Task task) {
        RunningTask runningTask;
        Intrinsics.checkNotNullParameter(task, "task");
        if (!this.closed.getAcquire() && !task.getNodes().isEmpty() && (runningTask = RunningTask.Companion.toRunningTask(task)) != null) {
            putTask(runningTask);
        }
    }
}
