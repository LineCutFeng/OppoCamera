package com.google.common.util.concurrent;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.concurrent.GuardedBy;
import com.google.errorprone.annotations.concurrent.LazyInit;
import com.google.j2objc.annotations.RetainedWith;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* access modifiers changed from: package-private */
@J2ktIncompatible
@ElementTypesAreNonnullByDefault
@GwtIncompatible
/* loaded from: classes5.dex */
public final class SequentialExecutor implements Executor {
    private static final LazyLogger log = new LazyLogger(SequentialExecutor.class);
    private final Executor executor;
    @GuardedBy("queue")
    private final Deque<Runnable> queue = new ArrayDeque();
    @GuardedBy("queue")
    @LazyInit
    private WorkerRunningState workerRunningState = WorkerRunningState.IDLE;
    @GuardedBy("queue")
    private long workerRunCount = 0;
    @RetainedWith
    private final QueueWorker worker = new QueueWorker();

    /* loaded from: classes5.dex */
    public final class QueueWorker implements Runnable {
        Runnable task;

        private QueueWorker() {
        }

        /* JADX WARNING: Code restructure failed: missing block: B:17:0x0043, code lost:
            if (r1 == false) goto L_?;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:18:0x0045, code lost:
            java.lang.Thread.currentThread().interrupt();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:19:0x004c, code lost:
            return;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:22:0x0052, code lost:
            r1 = r1 | java.lang.Thread.interrupted();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:23:0x0054, code lost:
            r8.task.run();
         */
        /* JADX WARNING: Code restructure failed: missing block: B:25:0x005e, code lost:
            r3 = move-exception;
         */
        /* JADX WARNING: Code restructure failed: missing block: B:26:0x005f, code lost:
            com.google.common.util.concurrent.SequentialExecutor.log.get().log(java.util.logging.Level.SEVERE, "Exception while executing runnable " + r8.task, (java.lang.Throwable) r3);
         */
        /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
            return;
         */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        private void workOnQueue() {
            /*
                r8 = this;
                r0 = 0
                r1 = r0
            L_0x0002:
                com.google.common.util.concurrent.SequentialExecutor r2 = com.google.common.util.concurrent.SequentialExecutor.this     // Catch: all -> 0x0086
                java.util.Deque r2 = com.google.common.util.concurrent.SequentialExecutor.access$100(r2)     // Catch: all -> 0x0086
                monitor-enter(r2)     // Catch: all -> 0x0086
                if (r0 != 0) goto L_0x002b
                com.google.common.util.concurrent.SequentialExecutor r0 = com.google.common.util.concurrent.SequentialExecutor.this     // Catch: all -> 0x0083
                com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r0 = com.google.common.util.concurrent.SequentialExecutor.access$200(r0)     // Catch: all -> 0x0083
                com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r3 = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.RUNNING     // Catch: all -> 0x0083
                if (r0 != r3) goto L_0x0020
                monitor-exit(r2)     // Catch: all -> 0x0083
                if (r1 == 0) goto L_0x001f
                java.lang.Thread r8 = java.lang.Thread.currentThread()
                r8.interrupt()
            L_0x001f:
                return
            L_0x0020:
                com.google.common.util.concurrent.SequentialExecutor r0 = com.google.common.util.concurrent.SequentialExecutor.this     // Catch: all -> 0x0083
                com.google.common.util.concurrent.SequentialExecutor.access$308(r0)     // Catch: all -> 0x0083
                com.google.common.util.concurrent.SequentialExecutor r0 = com.google.common.util.concurrent.SequentialExecutor.this     // Catch: all -> 0x0083
                com.google.common.util.concurrent.SequentialExecutor.access$202(r0, r3)     // Catch: all -> 0x0083
                r0 = 1
            L_0x002b:
                com.google.common.util.concurrent.SequentialExecutor r3 = com.google.common.util.concurrent.SequentialExecutor.this     // Catch: all -> 0x0083
                java.util.Deque r3 = com.google.common.util.concurrent.SequentialExecutor.access$100(r3)     // Catch: all -> 0x0083
                java.lang.Object r3 = r3.poll()     // Catch: all -> 0x0083
                java.lang.Runnable r3 = (java.lang.Runnable) r3     // Catch: all -> 0x0083
                r8.task = r3     // Catch: all -> 0x0083
                if (r3 != 0) goto L_0x004d
                com.google.common.util.concurrent.SequentialExecutor r8 = com.google.common.util.concurrent.SequentialExecutor.this     // Catch: all -> 0x0083
                com.google.common.util.concurrent.SequentialExecutor$WorkerRunningState r0 = com.google.common.util.concurrent.SequentialExecutor.WorkerRunningState.IDLE     // Catch: all -> 0x0083
                com.google.common.util.concurrent.SequentialExecutor.access$202(r8, r0)     // Catch: all -> 0x0083
                monitor-exit(r2)     // Catch: all -> 0x0083
                if (r1 == 0) goto L_0x004c
                java.lang.Thread r8 = java.lang.Thread.currentThread()
                r8.interrupt()
            L_0x004c:
                return
            L_0x004d:
                monitor-exit(r2)     // Catch: all -> 0x0083
                boolean r2 = java.lang.Thread.interrupted()     // Catch: all -> 0x0086
                r1 = r1 | r2
                r2 = 0
                java.lang.Runnable r3 = r8.task     // Catch: Exception -> 0x005e, all -> 0x005c
                r3.run()     // Catch: Exception -> 0x005e, all -> 0x005c
            L_0x0059:
                r8.task = r2     // Catch: all -> 0x0086
                goto L_0x0002
            L_0x005c:
                r0 = move-exception
                goto L_0x0080
            L_0x005e:
                r3 = move-exception
                com.google.common.util.concurrent.LazyLogger r4 = com.google.common.util.concurrent.SequentialExecutor.access$400()     // Catch: all -> 0x005c
                java.util.logging.Logger r4 = r4.get()     // Catch: all -> 0x005c
                java.util.logging.Level r5 = java.util.logging.Level.SEVERE     // Catch: all -> 0x005c
                java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: all -> 0x005c
                r6.<init>()     // Catch: all -> 0x005c
                java.lang.String r7 = "Exception while executing runnable "
                r6.append(r7)     // Catch: all -> 0x005c
                java.lang.Runnable r7 = r8.task     // Catch: all -> 0x005c
                r6.append(r7)     // Catch: all -> 0x005c
                java.lang.String r6 = r6.toString()     // Catch: all -> 0x005c
                r4.log(r5, r6, r3)     // Catch: all -> 0x005c
                goto L_0x0059
            L_0x0080:
                r8.task = r2     // Catch: all -> 0x0086
                throw r0     // Catch: all -> 0x0086
            L_0x0083:
                r8 = move-exception
                monitor-exit(r2)     // Catch: all -> 0x0083
                throw r8     // Catch: all -> 0x0086
            L_0x0086:
                r8 = move-exception
                if (r1 == 0) goto L_0x0090
                java.lang.Thread r0 = java.lang.Thread.currentThread()
                r0.interrupt()
            L_0x0090:
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: com.google.common.util.concurrent.SequentialExecutor.QueueWorker.workOnQueue():void");
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                workOnQueue();
            } catch (Error e) {
                synchronized (SequentialExecutor.this.queue) {
                    SequentialExecutor.this.workerRunningState = WorkerRunningState.IDLE;
                    throw e;
                }
            }
        }

        @Override // java.lang.Object
        public String toString() {
            Runnable runnable = this.task;
            if (runnable != null) {
                return "SequentialExecutorWorker{running=" + runnable + "}";
            }
            return "SequentialExecutorWorker{state=" + SequentialExecutor.this.workerRunningState + "}";
        }
    }

    /* loaded from: classes5.dex */
    public enum WorkerRunningState {
        IDLE,
        QUEUING,
        QUEUED,
        RUNNING
    }

    public SequentialExecutor(Executor executor) {
        this.executor = (Executor) Preconditions.checkNotNull(executor);
    }

    public static /* synthetic */ long access$308(SequentialExecutor sequentialExecutor) {
        long j = sequentialExecutor.workerRunCount;
        sequentialExecutor.workerRunCount = 1 + j;
        return j;
    }

    @Override // java.util.concurrent.Executor
    public void execute(final Runnable runnable) {
        WorkerRunningState workerRunningState;
        Preconditions.checkNotNull(runnable);
        synchronized (this.queue) {
            try {
                WorkerRunningState workerRunningState2 = this.workerRunningState;
                if (!(workerRunningState2 == WorkerRunningState.RUNNING || workerRunningState2 == (workerRunningState = WorkerRunningState.QUEUED))) {
                    long j = this.workerRunCount;
                    AnonymousClass1 r1 = new Runnable(this) { // from class: com.google.common.util.concurrent.SequentialExecutor.1
                        final /* synthetic */ SequentialExecutor this$0;

                        /* JADX WARN: Incorrect args count in method signature: ()V */
                        {
                            this.this$0 = r1;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            runnable.run();
                        }

                        @Override // java.lang.Object
                        public String toString() {
                            return runnable.toString();
                        }
                    };
                    this.queue.add(r1);
                    WorkerRunningState workerRunningState3 = WorkerRunningState.QUEUING;
                    this.workerRunningState = workerRunningState3;
                    boolean z = true;
                    try {
                        this.executor.execute(this.worker);
                        if (this.workerRunningState == workerRunningState3) {
                            z = false;
                        }
                        if (!z) {
                            synchronized (this.queue) {
                                try {
                                    if (this.workerRunCount == j && this.workerRunningState == workerRunningState3) {
                                        this.workerRunningState = workerRunningState;
                                    }
                                } catch (Throwable th) {
                                    throw th;
                                }
                            }
                            return;
                        }
                        return;
                    } catch (Throwable th2) {
                        synchronized (this.queue) {
                            try {
                                WorkerRunningState workerRunningState4 = this.workerRunningState;
                                if ((workerRunningState4 != WorkerRunningState.IDLE && workerRunningState4 != WorkerRunningState.QUEUING) || !this.queue.removeLastOccurrence(r1)) {
                                    z = false;
                                }
                                if (!(th2 instanceof RejectedExecutionException) || z) {
                                    throw th2;
                                }
                                return;
                            } catch (Throwable th3) {
                                throw th3;
                            }
                        }
                    }
                }
                this.queue.add(runnable);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    @Override // java.lang.Object
    public String toString() {
        return "SequentialExecutor@" + System.identityHashCode(this) + "{" + this.executor + "}";
    }
}
