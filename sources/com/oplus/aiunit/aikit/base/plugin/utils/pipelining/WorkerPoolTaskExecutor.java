package com.oplus.aiunit.aikit.base.plugin.utils.pipelining;

import com.oplus.aiunit.vision.bic;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;

@SourceDebugExtension({"SMAP\nWorkerPoolTaskExecutor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WorkerPoolTaskExecutor.kt\ncom/oplus/aiunit/aikit/base/plugin/utils/pipelining/WorkerPoolTaskExecutor\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,231:1\n1#2:232\n1253#3,4:233\n*S KotlinDebug\n*F\n+ 1 WorkerPoolTaskExecutor.kt\ncom/oplus/aiunit/aikit/base/plugin/utils/pipelining/WorkerPoolTaskExecutor\n*L\n34#1:233,4\n*E\n"})
/* loaded from: classes6.dex */
public final class WorkerPoolTaskExecutor implements TaskExecutor {
    public static final Companion Companion = new Companion(null);
    private static final int FAIRNESS_COUNT = 16;
    private static final int QUEUE_INIT_CAPACITY = 11;
    private static final String TAG = "WorkerPoolTaskExecutor";
    private static final long THREAD_KEEP_ALIVE_TIME_MS = 60000;
    private final AtomicBoolean closed = new AtomicBoolean(false);
    private final Map<String, PoolContext> poolContexts;
    private final ExecutorService threadPool;

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* access modifiers changed from: private */
        public final ThreadPoolExecutor newThreadPool(int i, int i2, String str) {
            Executors.newCachedThreadPool();
            return new ThreadPoolExecutor(i, i2, 60000, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new WorkerPoolTaskExecutor$Companion$newThreadPool$1(str));
        }

        public static /* synthetic */ ThreadPoolExecutor newThreadPool$default(Companion companion, int i, int i2, String str, int i3, Object obj) {
            if ((i3 & 2) != 0) {
                i2 = i;
            }
            if ((i3 & 4) != 0) {
                str = WorkerPoolTaskExecutor.TAG;
            }
            return companion.newThreadPool(i, i2, str);
        }
    }

    /* loaded from: classes6.dex */
    public static final class PoolConfig {
        public static final Companion Companion = new Companion(null);
        private static final String TAG = "PoolConfig";
        private final int parallelism;
        private final String poolId;

        /* loaded from: classes6.dex */
        public static final class Companion {
            private Companion() {
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        public PoolConfig(String str, int i) {
            boolean z;
            Intrinsics.checkNotNullParameter(str, "poolId");
            this.poolId = str;
            this.parallelism = i;
            if (i > 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                throw new IllegalArgumentException(bic.a("PoolConfig got parallelism ", i).toString());
            }
        }

        public static /* synthetic */ PoolConfig copy$default(PoolConfig poolConfig, String str, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = poolConfig.poolId;
            }
            if ((i2 & 2) != 0) {
                i = poolConfig.parallelism;
            }
            return poolConfig.copy(str, i);
        }

        public final String component1() {
            return this.poolId;
        }

        public final int component2() {
            return this.parallelism;
        }

        public final PoolConfig copy(String str, int i) {
            Intrinsics.checkNotNullParameter(str, "poolId");
            return new PoolConfig(str, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PoolConfig)) {
                return false;
            }
            PoolConfig poolConfig = (PoolConfig) obj;
            if (Intrinsics.areEqual(this.poolId, poolConfig.poolId) && this.parallelism == poolConfig.parallelism) {
                return true;
            }
            return false;
        }

        public final int getParallelism() {
            return this.parallelism;
        }

        public final String getPoolId() {
            return this.poolId;
        }

        public int hashCode() {
            return Integer.hashCode(this.parallelism) + (this.poolId.hashCode() * 31);
        }

        public String toString() {
            String str = this.poolId;
            int i = this.parallelism;
            return "PoolConfig(poolId=" + str + ", parallelism=" + i + ")";
        }
    }

    /* loaded from: classes6.dex */
    public static final class PoolContext {
        private final PoolConfig config;
        private final Object workerLock = new Object();
        private final AtomicInteger workers = new AtomicInteger(0);
        private final PriorityBlockingQueue<RunningTask> queue = new PriorityBlockingQueue<>(11);

        public PoolContext(PoolConfig poolConfig) {
            Intrinsics.checkNotNullParameter(poolConfig, "config");
            this.config = poolConfig;
        }

        public final void deallocateWorker() {
            synchronized (this.workerLock) {
                this.workers.decrementAndGet();
            }
        }

        public final PoolConfig getConfig() {
            return this.config;
        }

        public final boolean isAtMaxWorkers() {
            if (this.workers.getAcquire() >= this.config.getParallelism()) {
                return true;
            }
            return false;
        }

        public final void offerTask(RunningTask runningTask) {
            Intrinsics.checkNotNullParameter(runningTask, "runningTask");
            this.queue.offer(runningTask);
        }

        public final RunningTask pollTaskOrDeallocateWorker() {
            RunningTask poll = this.queue.poll();
            if (poll == null) {
                deallocateWorker();
            }
            return poll;
        }

        public final boolean tryAllocateWorker() {
            boolean z;
            synchronized (this.workerLock) {
                if (isAtMaxWorkers()) {
                    z = false;
                } else {
                    this.workers.incrementAndGet();
                    z = true;
                }
            }
            return z;
        }
    }

    /* loaded from: classes6.dex */
    public static final class Worker implements Runnable {
        private final PoolContext poolContext;
        private RunningTask runningTask;
        private final WeakReference<WorkerPoolTaskExecutor> taskExecutor;

        public Worker(RunningTask runningTask, PoolContext poolContext, WeakReference<WorkerPoolTaskExecutor> weakReference) {
            Intrinsics.checkNotNullParameter(runningTask, "runningTask");
            Intrinsics.checkNotNullParameter(poolContext, "poolContext");
            Intrinsics.checkNotNullParameter(weakReference, "taskExecutor");
            this.runningTask = runningTask;
            this.poolContext = poolContext;
            this.taskExecutor = weakReference;
        }

        /* access modifiers changed from: private */
        public final boolean isActive() {
            AtomicBoolean atomicBoolean;
            WorkerPoolTaskExecutor workerPoolTaskExecutor = this.taskExecutor.get();
            if (workerPoolTaskExecutor == null || (atomicBoolean = workerPoolTaskExecutor.closed) == null || atomicBoolean.getAcquire()) {
                return false;
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object unused = BuildersKt__BuildersKt.runBlocking$default(null, new WorkerPoolTaskExecutor$Worker$run$1(this, null), 1, null);
        }
    }

    public WorkerPoolTaskExecutor(String str, List<PoolConfig> list) {
        Intrinsics.checkNotNullParameter(str, "name");
        Intrinsics.checkNotNullParameter(list, "poolConfigs");
        int i = 0;
        Companion companion = Companion;
        int size = list.size();
        for (PoolConfig poolConfig : list) {
            i += poolConfig.getParallelism();
        }
        this.threadPool = companion.newThreadPool(size, i, str);
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        for (PoolConfig poolConfig2 : list) {
            Pair pair = TuplesKt.to(poolConfig2.getPoolId(), new PoolContext(poolConfig2));
            concurrentHashMap.put(pair.getFirst(), pair.getSecond());
        }
        this.poolContexts = concurrentHashMap;
    }

    /* access modifiers changed from: private */
    public final void submitTask(RunningTask runningTask) {
        PoolContext poolContext;
        RunningTask pollTaskOrDeallocateWorker;
        if (!this.closed.getAcquire() && (poolContext = this.poolContexts.get(runningTask.getNode().getTargetPoolId())) != null) {
            poolContext.offerTask(runningTask);
            if (!poolContext.isAtMaxWorkers() && poolContext.tryAllocateWorker() && (pollTaskOrDeallocateWorker = poolContext.pollTaskOrDeallocateWorker()) != null) {
                this.threadPool.execute(new Worker(pollTaskOrDeallocateWorker, poolContext, new WeakReference(this)));
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        if (this.closed.compareAndSet(false, true)) {
            this.threadPool.shutdown();
        }
    }

    @Override // com.oplus.aiunit.aikit.base.plugin.utils.pipelining.TaskExecutor
    public void submit(Task task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.closed.getAcquire() || task.getNodes().isEmpty()) {
            return;
        }
        if (this.poolContexts.keySet().containsAll(task.getRequiredPoolIds())) {
            RunningTask runningTask = RunningTask.Companion.toRunningTask(task);
            if (runningTask != null) {
                submitTask(runningTask);
                return;
            }
            return;
        }
        String nameId = task.getNameId();
        Set<String> requiredPoolIds = task.getRequiredPoolIds();
        Set<String> keySet = this.poolContexts.keySet();
        throw new IllegalArgumentException(("WorkerPoolTaskExecutor Task " + nameId + " requires pools not in executor: " + requiredPoolIds + " !in " + keySet).toString());
    }
}
