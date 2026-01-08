package com.platform.usercenter.common.util;

import android.os.Handler;
import android.os.Looper;
import androidx.exifinterface.media.ExifInterface;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* compiled from: AcThreadPoolUtils.kt */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u001a2\u00020\u0001:\u0001\u001aB\u0005¢\u0006\u0002\u0010\u0002R#\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\f\u0010\rR#\u0010\u000f\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u0010\u0010\u0007R#\u0010\u0012\u001a\n \u0005*\u0004\u0018\u00010\u00040\u00048BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\t\u001a\u0004\b\u0013\u0010\u0007R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\t\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/platform/usercenter/common/util/AcThreadPoolUtils;", "", "()V", "ioThread", "Ljava/util/concurrent/ExecutorService;", "kotlin.jvm.PlatformType", "getIoThread", "()Ljava/util/concurrent/ExecutorService;", "ioThread$delegate", "Lkotlin/Lazy;", "mainThread", "Landroid/os/Handler;", "getMainThread", "()Landroid/os/Handler;", "mainThread$delegate", "schedulerCallBackThread", "getSchedulerCallBackThread", "schedulerCallBackThread$delegate", "schedulerThread", "getSchedulerThread", "schedulerThread$delegate", "workerThread", "Ljava/util/concurrent/ThreadPoolExecutor;", "getWorkerThread", "()Ljava/util/concurrent/ThreadPoolExecutor;", "workerThread$delegate", "Companion", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AcThreadPoolUtils {
    private static final int CORE_POOL_SIZE;
    private static final int CPU_COUNT;
    public static final Companion Companion = new Companion(null);
    private static final AcThreadPoolUtils INSTANCE = new AcThreadPoolUtils();
    private static final long KEEP_ALIVE_TIME = 1;
    private static final int MAX_POOL_SIZE;
    private final Lazy workerThread$delegate = LazyKt.lazy(AcThreadPoolUtils$workerThread$2.INSTANCE);
    private final Lazy schedulerThread$delegate = LazyKt.lazy(AcThreadPoolUtils$schedulerThread$2.INSTANCE);
    private final Lazy schedulerCallBackThread$delegate = LazyKt.lazy(AcThreadPoolUtils$schedulerCallBackThread$2.INSTANCE);
    private final Lazy ioThread$delegate = LazyKt.lazy(AcThreadPoolUtils$ioThread$2.INSTANCE);
    private final Lazy mainThread$delegate = LazyKt.lazy(AcThreadPoolUtils$mainThread$2.INSTANCE);

    /* compiled from: AcThreadPoolUtils.kt */
    @Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u000b\u001a\u00020\fH\u0007J)\u0010\r\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0012H\u0007¢\u0006\u0002\u0010\u0013J7\u0010\u0014\u001a\u0004\u0018\u0001H\u0015\"\u0004\b\u0000\u0010\u00152\u0006\u0010\u0016\u001a\u00020\t2\u0018\u0010\u0017\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00150\u0019\u0012\u0004\u0012\u00020\u001a0\u0018H\u0007¢\u0006\u0002\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010 \u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010!\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J)\u0010#\u001a\u0002H\u000e\"\u0004\b\u0000\u0010\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u0002H\u000e0\u0012H\u0007¢\u0006\u0002\u0010\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/platform/usercenter/common/util/AcThreadPoolUtils$Companion;", "", "()V", "CORE_POOL_SIZE", "", "CPU_COUNT", "INSTANCE", "Lcom/platform/usercenter/common/util/AcThreadPoolUtils;", "KEEP_ALIVE_TIME", "", "MAX_POOL_SIZE", "isMainThread", "", "readLock", ExifInterface.GPS_DIRECTION_TRUE, "lock", "Ljava/util/concurrent/locks/ReentrantReadWriteLock;", TrackHelper.KEY_ACTION_NAME, "Lkotlin/Function0;", "(Ljava/util/concurrent/locks/ReentrantReadWriteLock;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "runInBlock", "R", RequestParamConstant.PARAM_KEY_TIME_OUT, "async", "Lkotlin/Function1;", "Lcom/platform/usercenter/common/util/Submitter;", "", "(JLkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "runOnIoThread", "runnable", "Ljava/lang/Runnable;", "runOnMainThread", "runOnSchedulerCallBackThread", "runOnSchedulerThread", "runOnWorkerThread", "writeLock", "account-sdk-service-base_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final boolean isMainThread() {
            return Intrinsics.areEqual(Looper.myLooper(), Looper.getMainLooper());
        }

        @JvmStatic
        public final <T> T readLock(ReentrantReadWriteLock reentrantReadWriteLock, Function0<? extends T> function0) {
            Intrinsics.checkNotNullParameter(reentrantReadWriteLock, "lock");
            Intrinsics.checkNotNullParameter(function0, TrackHelper.KEY_ACTION_NAME);
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            readLock.lock();
            try {
                return (T) function0.invoke();
            } finally {
                readLock.unlock();
            }
        }

        @JvmStatic
        public final <R> R runInBlock(long j, Function1<? super Submitter<R>, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "async");
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            try {
                function1.invoke(new AcThreadPoolUtils$Companion$runInBlock$1(objectRef, countDownLatch));
                if (j == 0) {
                    countDownLatch.await();
                } else {
                    countDownLatch.await(j, TimeUnit.MILLISECONDS);
                }
            } catch (Exception e) {
                AcLogUtil.e("AcThreadPoolUtils", "runInBlock error: " + e.getMessage());
            }
            return (R) objectRef.element;
        }

        @JvmStatic
        public final void runOnIoThread(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            AcThreadPoolUtils.INSTANCE.getIoThread().execute(runnable);
        }

        @JvmStatic
        public final void runOnMainThread(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            if (isMainThread()) {
                runnable.run();
            } else {
                AcThreadPoolUtils.INSTANCE.getMainThread().post(runnable);
            }
        }

        @JvmStatic
        public final void runOnSchedulerCallBackThread(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            AcThreadPoolUtils.INSTANCE.getSchedulerCallBackThread().execute(runnable);
        }

        @JvmStatic
        public final void runOnSchedulerThread(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            AcThreadPoolUtils.INSTANCE.getSchedulerThread().execute(runnable);
        }

        @JvmStatic
        public final void runOnWorkerThread(Runnable runnable) {
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            AcThreadPoolUtils.INSTANCE.getWorkerThread().execute(runnable);
        }

        @JvmStatic
        public final <T> T writeLock(ReentrantReadWriteLock reentrantReadWriteLock, Function0<? extends T> function0) {
            int i;
            Intrinsics.checkNotNullParameter(reentrantReadWriteLock, "lock");
            Intrinsics.checkNotNullParameter(function0, TrackHelper.KEY_ACTION_NAME);
            ReentrantReadWriteLock.ReadLock readLock = reentrantReadWriteLock.readLock();
            int i2 = 0;
            if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
                i = reentrantReadWriteLock.getReadHoldCount();
            } else {
                i = 0;
            }
            for (int i3 = 0; i3 < i; i3++) {
                readLock.unlock();
            }
            ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
            writeLock.lock();
            try {
                return (T) function0.invoke();
            } finally {
                while (i2 < i) {
                    readLock.lock();
                    i2++;
                }
                writeLock.unlock();
            }
        }

        private Companion() {
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        CPU_COUNT = availableProcessors;
        CORE_POOL_SIZE = availableProcessors + 1;
        MAX_POOL_SIZE = (availableProcessors * 2) + 1;
    }

    /* access modifiers changed from: private */
    public final ExecutorService getIoThread() {
        return (ExecutorService) this.ioThread$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final Handler getMainThread() {
        return (Handler) this.mainThread$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final ExecutorService getSchedulerCallBackThread() {
        return (ExecutorService) this.schedulerCallBackThread$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final ExecutorService getSchedulerThread() {
        return (ExecutorService) this.schedulerThread$delegate.getValue();
    }

    /* access modifiers changed from: private */
    public final ThreadPoolExecutor getWorkerThread() {
        return (ThreadPoolExecutor) this.workerThread$delegate.getValue();
    }

    @JvmStatic
    public static final boolean isMainThread() {
        return Companion.isMainThread();
    }

    @JvmStatic
    public static final <T> T readLock(ReentrantReadWriteLock reentrantReadWriteLock, Function0<? extends T> function0) {
        return (T) Companion.readLock(reentrantReadWriteLock, function0);
    }

    @JvmStatic
    public static final <R> R runInBlock(long j, Function1<? super Submitter<R>, Unit> function1) {
        return (R) Companion.runInBlock(j, function1);
    }

    @JvmStatic
    public static final void runOnIoThread(Runnable runnable) {
        Companion.runOnIoThread(runnable);
    }

    @JvmStatic
    public static final void runOnMainThread(Runnable runnable) {
        Companion.runOnMainThread(runnable);
    }

    @JvmStatic
    public static final void runOnSchedulerCallBackThread(Runnable runnable) {
        Companion.runOnSchedulerCallBackThread(runnable);
    }

    @JvmStatic
    public static final void runOnSchedulerThread(Runnable runnable) {
        Companion.runOnSchedulerThread(runnable);
    }

    @JvmStatic
    public static final void runOnWorkerThread(Runnable runnable) {
        Companion.runOnWorkerThread(runnable);
    }

    @JvmStatic
    public static final <T> T writeLock(ReentrantReadWriteLock reentrantReadWriteLock, Function0<? extends T> function0) {
        return (T) Companion.writeLock(reentrantReadWriteLock, function0);
    }
}
