package com.heytap.nearx.cloudconfig.observable;

import android.os.Handler;
import android.os.Looper;
import com.oplus.dmp.sdk.BusinessConstants;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: Scheduler.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \r2\u00020\u0001:\u0004\r\u000e\u000f\u0010B\u0011\b\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\fR\u001b\u0010\u0005\u001a\u00020\u00068BX\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Scheduler;", "", "onMain", "", "(Z)V", "mainWorker", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler$MainWorker;", "getMainWorker", "()Lcom/heytap/nearx/cloudconfig/observable/Scheduler$MainWorker;", "mainWorker$delegate", "Lkotlin/Lazy;", "createWorker", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler$Worker;", "Companion", "IOWorker", "MainWorker", "Worker", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes6.dex */
public final class Scheduler {
    public static final Companion Companion = new Companion(null);
    private static ExecutorService ioExecutor = Executors.newFixedThreadPool(5);
    private static final Scheduler ioScheduler = new Scheduler(false, 1, null);
    private static final Scheduler mainScheduler = new Scheduler(true);
    private final Lazy mainWorker$delegate;
    private final boolean onMain;

    /* compiled from: Scheduler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u00020\u0007H\u0007J\u0015\u0010\u0003\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\u0004H\u0000¢\u0006\u0002\b\u000fJ\b\u0010\u0010\u001a\u00020\u0007H\u0007R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Scheduler$Companion;", "", "()V", "ioExecutor", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "ioScheduler", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler;", "mainScheduler", "executeIO", "", "task", "Ljava/lang/Runnable;", "io", "executor", "ioExecutor$com_heytap_nearx_cloudconfig", BusinessConstants.SERVICE_MAIN, "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public final void executeIO(Runnable runnable) {
            Intrinsics.checkParameterIsNotNull(runnable, "task");
            Scheduler.ioExecutor.execute(runnable);
        }

        @JvmStatic
        public final Scheduler io() {
            return Scheduler.ioScheduler;
        }

        public final void ioExecutor$com_heytap_nearx_cloudconfig(ExecutorService executorService) {
            Intrinsics.checkParameterIsNotNull(executorService, "executor");
            Scheduler.ioExecutor = executorService;
        }

        @JvmStatic
        public final Scheduler main() {
            return Scheduler.mainScheduler;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* compiled from: Scheduler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Scheduler$IOWorker;", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler$Worker;", "executor", "Ljava/util/concurrent/Executor;", "(Ljava/util/concurrent/Executor;)V", "schedule", "", TrackHelper.KEY_ACTION_NAME, "Ljava/lang/Runnable;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class IOWorker implements Worker {
        private final Executor executor;

        public IOWorker(Executor executor) {
            Intrinsics.checkParameterIsNotNull(executor, "executor");
            this.executor = executor;
        }

        @Override // com.heytap.nearx.cloudconfig.observable.Scheduler.Worker
        public void schedule(Runnable runnable) {
            Intrinsics.checkParameterIsNotNull(runnable, TrackHelper.KEY_ACTION_NAME);
            this.executor.execute(runnable);
        }
    }

    /* compiled from: Scheduler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0000¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Scheduler$MainWorker;", "Lcom/heytap/nearx/cloudconfig/observable/Scheduler$Worker;", "()V", "mainHandler", "Landroid/os/Handler;", "schedule", "", TrackHelper.KEY_ACTION_NAME, "Ljava/lang/Runnable;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public static final class MainWorker implements Worker {
        private final Handler mainHandler = new Handler(Looper.getMainLooper());

        @Override // com.heytap.nearx.cloudconfig.observable.Scheduler.Worker
        public void schedule(Runnable runnable) {
            Intrinsics.checkParameterIsNotNull(runnable, TrackHelper.KEY_ACTION_NAME);
            if (Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper())) {
                runnable.run();
            } else {
                this.mainHandler.post(new Scheduler$MainWorker$schedule$1(runnable));
            }
        }
    }

    /* compiled from: Scheduler.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/heytap/nearx/cloudconfig/observable/Scheduler$Worker;", "", "schedule", "", TrackHelper.KEY_ACTION_NAME, "Ljava/lang/Runnable;", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes6.dex */
    public interface Worker {
        void schedule(Runnable runnable);
    }

    private Scheduler(boolean z) {
        this.onMain = z;
        this.mainWorker$delegate = LazyKt.lazy(Scheduler$mainWorker$2.INSTANCE);
    }

    private final MainWorker getMainWorker() {
        return (MainWorker) this.mainWorker$delegate.getValue();
    }

    @JvmStatic
    public static final Scheduler io() {
        return Companion.io();
    }

    @JvmStatic
    public static final Scheduler main() {
        return Companion.main();
    }

    public final Worker createWorker() {
        if (this.onMain) {
            return getMainWorker();
        }
        ExecutorService executorService = ioExecutor;
        Intrinsics.checkExpressionValueIsNotNull(executorService, "ioExecutor");
        return new IOWorker(executorService);
    }

    public /* synthetic */ Scheduler(boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? false : z);
    }
}
