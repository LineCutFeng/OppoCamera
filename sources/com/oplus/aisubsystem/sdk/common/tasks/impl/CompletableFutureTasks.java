package com.oplus.aisubsystem.sdk.common.tasks.impl;

import android.annotation.SuppressLint;
import com.oplus.aisubsystem.sdk.common.tasks.Task;
import com.oplus.aisubsystem.sdk.common.tasks.TaskCompletionSource;
import com.oplus.aisubsystem.sdk.common.tasks.impl.CompletableFutureTasks;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.function.BiConsumer;
import java.util.function.Supplier;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.TimeoutCancellationException;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J(\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tJ:\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0007J(\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\tJ0\u0010\u0003\u001a\b\u0012\u0004\u0012\u0002H\u00050\u0004\"\u0004\b\u0000\u0010\u00052\u0006\u0010\u000e\u001a\u00020\u000f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u0002H\u00050\t2\u0006\u0010\u0010\u001a\u00020\u000b¨\u0006\u0011"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/impl/CompletableFutureTasks;", "", "()V", "execute", "Lcom/oplus/aisubsystem/sdk/common/tasks/Task;", "TResult", "executor", "Ljava/util/concurrent/Executor;", "supplier", "Ljava/util/function/Supplier;", RequestParamConstant.PARAM_KEY_TIME_OUT, "", "unit", "Ljava/util/concurrent/TimeUnit;", "coroutine", "Lkotlinx/coroutines/CoroutineScope;", "timeMillis", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nCompletableFutureTasks.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CompletableFutureTasks.kt\ncom/oplus/aisubsystem/sdk/common/tasks/impl/CompletableFutureTasks\n+ 2 CoroutineExceptionHandler.kt\nkotlinx/coroutines/CoroutineExceptionHandlerKt\n*L\n1#1,126:1\n48#2,4:127\n48#2,4:131\n*S KotlinDebug\n*F\n+ 1 CompletableFutureTasks.kt\ncom/oplus/aisubsystem/sdk/common/tasks/impl/CompletableFutureTasks\n*L\n33#1:127,4\n55#1:131,4\n*E\n"})
/* loaded from: classes6.dex */
public final class CompletableFutureTasks {
    public static final CompletableFutureTasks INSTANCE = new CompletableFutureTasks();

    public static final void a(Function2 function2, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        function2.invoke(obj, obj2);
    }

    public static final void b(Function2 function2, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter(function2, "$tmp0");
        function2.invoke(obj, obj2);
    }

    public final <TResult> Task<TResult> execute(Executor executor, Supplier<TResult> supplier) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        CompletableFuture.supplyAsync(supplier, executor).whenComplete((BiConsumer) new BiConsumer() { // from class: com.oplus.aiunit.vision.gn4
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CompletableFutureTasks.a(Function2.this, obj, obj2);
            }
        });
        return taskCompletionSource.getTask();
    }

    @SuppressLint({"NewApi"})
    public final <TResult> Task<TResult> execute(Executor executor, Supplier<TResult> supplier, long j, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        Intrinsics.checkNotNullParameter(timeUnit, "unit");
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        CompletableFuture.supplyAsync(supplier, executor).orTimeout(j, timeUnit).whenComplete((BiConsumer) new BiConsumer() { // from class: com.oplus.aiunit.vision.fn4
            @Override // java.util.function.BiConsumer
            public final void accept(Object obj, Object obj2) {
                CompletableFutureTasks.b(Function2.this, obj, obj2);
            }
        });
        return taskCompletionSource.getTask();
    }

    public final <TResult> Task<TResult> execute(CoroutineScope coroutineScope, Supplier<TResult> supplier) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutine");
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, new CoroutineExceptionHandler(CoroutineExceptionHandler.Key, taskCompletionSource) { // from class: com.oplus.aisubsystem.sdk.common.tasks.impl.CompletableFutureTasks$execute$$inlined$CoroutineExceptionHandler$1

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TaskCompletionSource f1605a;

            {
                this.f1605a = r2;
            }

            @Override // kotlinx.coroutines.CoroutineExceptionHandler
            public void handleException(CoroutineContext coroutineContext, Throwable th) {
                if (th instanceof Exception) {
                    this.f1605a.setException((Exception) th);
                }
            }
        }, null, new CompletableFutureTasks$execute$2(supplier, taskCompletionSource, null), 2, null);
        return taskCompletionSource.getTask();
    }

    public final <TResult> Task<TResult> execute(CoroutineScope coroutineScope, Supplier<TResult> supplier, long j) {
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutine");
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        Job unused = BuildersKt__Builders_commonKt.launch$default(coroutineScope, new CoroutineExceptionHandler(CoroutineExceptionHandler.Key, taskCompletionSource) { // from class: com.oplus.aisubsystem.sdk.common.tasks.impl.CompletableFutureTasks$execute$$inlined$CoroutineExceptionHandler$2

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ TaskCompletionSource f1606a;

            {
                this.f1606a = r2;
            }

            @Override // kotlinx.coroutines.CoroutineExceptionHandler
            public void handleException(CoroutineContext coroutineContext, Throwable th) {
                if (th instanceof Exception) {
                    this.f1606a.setException((Exception) th);
                }
                if (th instanceof TimeoutCancellationException) {
                    this.f1606a.triggerTimeout();
                }
            }
        }, null, new CompletableFutureTasks$execute$4(j, supplier, taskCompletionSource, null), 2, null);
        return taskCompletionSource.getTask();
    }
}
