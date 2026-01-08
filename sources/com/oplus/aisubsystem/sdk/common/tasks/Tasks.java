package com.oplus.aisubsystem.sdk.common.tasks;

import com.oplus.aisubsystem.sdk.common.tasks.impl.CompletableFutureTasks;
import java.util.concurrent.Executor;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\"\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007H\u0007J*\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\t\u001a\u00020\n2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007H\u0007J\"\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007H\u0007J\"\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007H\u0007J*\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\f\u001a\u00020\r2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007H\u0007J\"\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0007H\u0007¨\u0006\u000f"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/Tasks;", "", "()V", "executeImmediately", "Lcom/oplus/aisubsystem/sdk/common/tasks/Task;", "TResult", "supplier", "Ljava/util/function/Supplier;", "executeInBackground", "executor", "Ljava/util/concurrent/Executor;", "executeInCoroutine", "coroutine", "Lkotlinx/coroutines/CoroutineScope;", "executeInMainThread", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class Tasks {
    public static final Tasks INSTANCE = new Tasks();

    @JvmStatic
    public static final <TResult> Task<TResult> executeImmediately(Supplier<TResult> supplier) {
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        return CompletableFutureTasks.INSTANCE.execute(TaskExecutors.Companion.getInstance().getImmediateExecutor(), supplier);
    }

    @JvmStatic
    public static final <TResult> Task<TResult> executeInBackground(Executor executor, Supplier<TResult> supplier) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        return CompletableFutureTasks.INSTANCE.execute(executor, supplier);
    }

    @JvmStatic
    public static final <TResult> Task<TResult> executeInCoroutine(Supplier<TResult> supplier) {
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        return CompletableFutureTasks.INSTANCE.execute(TaskExecutors.Companion.getInstance().getCoroutineScope(), supplier);
    }

    @JvmStatic
    public static final <TResult> Task<TResult> executeInMainThread(Supplier<TResult> supplier) {
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        return CompletableFutureTasks.INSTANCE.execute(TaskExecutors.Companion.getInstance().getMainThreadExecutor(), supplier);
    }

    @JvmStatic
    public static final <TResult> Task<TResult> executeInBackground(Supplier<TResult> supplier) {
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        return CompletableFutureTasks.INSTANCE.execute(TaskExecutors.Companion.getInstance().getExecutor(), supplier);
    }

    @JvmStatic
    public static final <TResult> Task<TResult> executeInCoroutine(CoroutineScope coroutineScope, Supplier<TResult> supplier) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutine");
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        return CompletableFutureTasks.INSTANCE.execute(coroutineScope, supplier);
    }
}
