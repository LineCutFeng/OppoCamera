package com.oplus.aisubsystem.sdk.common.tasks;

import com.oplus.aisubsystem.sdk.common.tasks.AsyncTasks;
import com.oplus.aisubsystem.sdk.common.tasks.TaskExecutors;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0002J.\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0003J\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0002J&\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000bH\u0002J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\tH\u0007J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\tH\u0007J\u001e\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH\u0007J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\tH\u0007J\u001e\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\b\u001a\u00020\tH\u0007J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\tH\u0007¨\u0006\u0015"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/AsyncTasks;", "", "()V", "execute", "Lcom/oplus/aisubsystem/sdk/common/tasks/Task;", "", "executor", "Ljava/util/concurrent/Executor;", "runnable", "Ljava/lang/Runnable;", RequestParamConstant.PARAM_KEY_TIME_OUT, "", "unit", "Ljava/util/concurrent/TimeUnit;", "coroutine", "Lkotlinx/coroutines/CoroutineScope;", "timeMillis", "executeImmediately", "executeInBackground", "executeInCoroutine", "executeInMainThread", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAsyncTasks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AsyncTasks.kt\ncom/oplus/aisubsystem/sdk/common/tasks/AsyncTasks\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,135:1\n48#2,4:136\n48#2,4:140\n*S KotlinDebug\n*F\n+ 1 AsyncTasks.kt\ncom/oplus/aisubsystem/sdk/common/tasks/AsyncTasks\n*L\n64#1:136,4\n82#1:140,4\n*E\n"})
/* loaded from: classes6.dex */
public final class AsyncTasks {
    public static final AsyncTasks INSTANCE = new AsyncTasks();

    public static Task a(Executor executor, Runnable runnable) {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        CompletableFuture.runAsync(runnable, executor).whenComplete((BiConsumer<? super Void, ? super Throwable>) new BiConsumer() { // from class: com.oplus.aiunit.vision.pa1
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                AsyncTasks.a(Function2.this, obj, obj2);
            }
        });
        return taskCompletionSource.getTask();
    }

    @JvmStatic
    public static final Task<Unit> executeImmediately(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TaskExecutors.ImmediateExecutor immediateExecutor = TaskExecutors.Companion.getInstance().getImmediateExecutor();
        INSTANCE.getClass();
        return a(immediateExecutor, runnable);
    }

    @JvmStatic
    public static final Task<Unit> executeInBackground(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Executor executor = TaskExecutors.Companion.getInstance().getExecutor();
        INSTANCE.getClass();
        return a(executor, runnable);
    }

    @JvmStatic
    public static final Task<Unit> executeInCoroutine(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        CoroutineScope coroutineScope = TaskExecutors.Companion.getInstance().getCoroutineScope();
        INSTANCE.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, new AsyncTasks$execute$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, taskCompletionSource), null, new AsyncTasks$execute$2(runnable, null), 2, null);
        return taskCompletionSource.getTask();
    }

    @JvmStatic
    public static final Task<Unit> executeInMainThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        TaskExecutors.MainThreadExecutor mainThreadExecutor = TaskExecutors.Companion.getInstance().getMainThreadExecutor();
        INSTANCE.getClass();
        return a(mainThreadExecutor, runnable);
    }

    public static final void a(Function2 function2, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        function2.invoke(obj, obj2);
    }

    @JvmStatic
    public static final Task<Unit> executeInBackground(Executor executor, Runnable runnable) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        INSTANCE.getClass();
        return a(executor, runnable);
    }

    @JvmStatic
    public static final Task<Unit> executeInCoroutine(CoroutineScope coroutineScope, Runnable runnable) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutine");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        INSTANCE.getClass();
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, new AsyncTasks$execute$$inlined$CoroutineExceptionHandler$1(CoroutineExceptionHandler.Key, taskCompletionSource), null, new AsyncTasks$execute$2(runnable, null), 2, null);
        return taskCompletionSource.getTask();
    }
}
