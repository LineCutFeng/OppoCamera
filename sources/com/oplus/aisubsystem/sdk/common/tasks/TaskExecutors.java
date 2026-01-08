package com.oplus.aisubsystem.sdk.common.tasks;

import android.os.Handler;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 /2\u00020\u0001:\u0004./01B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010+\u001a\u00020\nJ\u0006\u0010,\u001a\u00020\u0010J\u0006\u0010-\u001a\u00020\u0016R\u001b\u0010\u0003\u001a\u00020\u00048FX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001b\u0010\u001b\u001a\u00020\n8FX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\b\u001a\u0004\b\u001c\u0010\fR\u001b\u0010\u001e\u001a\u00020\u001f8FX\u0002¢\u0006\f\n\u0004\b\"\u0010\b\u001a\u0004\b \u0010!R\u001b\u0010#\u001a\u00020\u00168FX\u0002¢\u0006\f\n\u0004\b%\u0010\b\u001a\u0004\b$\u0010\u0018R\u001b\u0010&\u001a\u00020'8FX\u0002¢\u0006\f\n\u0004\b*\u0010\b\u001a\u0004\b(\u0010)¨\u00062"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors;", "", "()V", "backgroundExecutor", "Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$BackgroundExecutor;", "getBackgroundExecutor", "()Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$BackgroundExecutor;", "backgroundExecutor$delegate", "Lkotlin/Lazy;", "customCoroutineScope", "Lkotlinx/coroutines/CoroutineScope;", "getCustomCoroutineScope", "()Lkotlinx/coroutines/CoroutineScope;", "setCustomCoroutineScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "customExecutor", "Ljava/util/concurrent/Executor;", "getCustomExecutor", "()Ljava/util/concurrent/Executor;", "setCustomExecutor", "(Ljava/util/concurrent/Executor;)V", "customHandler", "Landroid/os/Handler;", "getCustomHandler", "()Landroid/os/Handler;", "setCustomHandler", "(Landroid/os/Handler;)V", "defaultCoroutineScope", "getDefaultCoroutineScope", "defaultCoroutineScope$delegate", "immediateExecutor", "Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$ImmediateExecutor;", "getImmediateExecutor", "()Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$ImmediateExecutor;", "immediateExecutor$delegate", "mainHandler", "getMainHandler", "mainHandler$delegate", "mainThreadExecutor", "Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$MainThreadExecutor;", "getMainThreadExecutor", "()Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$MainThreadExecutor;", "mainThreadExecutor$delegate", "getCoroutineScope", "getExecutor", "getHandler", "BackgroundExecutor", "Companion", "ImmediateExecutor", "MainThreadExecutor", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TaskExecutors {
    public static final Companion Companion = new Companion(null);
    public static volatile TaskExecutors i;

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f1602a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public Handler f;
    public Executor g;
    public CoroutineScope h;

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$BackgroundExecutor;", "Ljava/util/concurrent/Executor;", "()V", "executor", "Ljava/util/concurrent/ThreadPoolExecutor;", "getExecutor", "()Ljava/util/concurrent/ThreadPoolExecutor;", "executor$delegate", "Lkotlin/Lazy;", "execute", "", "command", "Ljava/lang/Runnable;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class BackgroundExecutor implements Executor {

        /* renamed from: a  reason: collision with root package name */
        public final Lazy f1603a = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) TaskExecutors$BackgroundExecutor$executor$2.INSTANCE);

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (runnable != null) {
                ((ThreadPoolExecutor) this.f1603a.getValue()).execute(runnable);
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0006\u0010\t\u001a\u00020\bR\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000¨\u0006\n"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$Companion;", "", "()V", "TAG", "", "THREAD_KEEP_ALIVE_TIME", "", "instance", "Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors;", "getInstance", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nTaskExecutors.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskExecutors.kt\ncom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,111:1\n1#2:112\n*E\n"})
    /* loaded from: classes6.dex */
    public static final class Companion {
        public Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final TaskExecutors getInstance() {
            TaskExecutors taskExecutors = TaskExecutors.i;
            if (taskExecutors == null) {
                synchronized (this) {
                    taskExecutors = TaskExecutors.i;
                    if (taskExecutors == null) {
                        taskExecutors = new TaskExecutors(null);
                        TaskExecutors.i = taskExecutors;
                    }
                }
            }
            return taskExecutors;
        }
    }

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u0007"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$ImmediateExecutor;", "Ljava/util/concurrent/Executor;", "()V", "execute", "", "command", "Ljava/lang/Runnable;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class ImmediateExecutor implements Executor {
        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u001b\u0010\u0003\u001a\u00020\u00048BX\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0005\u0010\u0006¨\u0006\r"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/TaskExecutors$MainThreadExecutor;", "Ljava/util/concurrent/Executor;", "()V", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "handler$delegate", "Lkotlin/Lazy;", "execute", "", "command", "Ljava/lang/Runnable;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    /* loaded from: classes6.dex */
    public static final class MainThreadExecutor implements Executor {

        /* renamed from: a  reason: collision with root package name */
        public final Lazy f1604a = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) TaskExecutors$MainThreadExecutor$handler$2.INSTANCE);

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (runnable != null) {
                ((Handler) this.f1604a.getValue()).post(runnable);
            }
        }
    }

    public TaskExecutors() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.f1602a = LazyKt.lazy(lazyThreadSafetyMode, (Function0) TaskExecutors$mainThreadExecutor$2.INSTANCE);
        this.b = LazyKt.lazy(lazyThreadSafetyMode, (Function0) TaskExecutors$backgroundExecutor$2.INSTANCE);
        this.c = LazyKt.lazy(lazyThreadSafetyMode, (Function0) TaskExecutors$immediateExecutor$2.INSTANCE);
        this.d = LazyKt.lazy(lazyThreadSafetyMode, (Function0) TaskExecutors$defaultCoroutineScope$2.INSTANCE);
        this.e = LazyKt.lazy(lazyThreadSafetyMode, (Function0) TaskExecutors$mainHandler$2.INSTANCE);
    }

    public final BackgroundExecutor getBackgroundExecutor() {
        return (BackgroundExecutor) this.b.getValue();
    }

    public final CoroutineScope getCoroutineScope() {
        CoroutineScope coroutineScope = this.h;
        if (coroutineScope == null) {
            return getDefaultCoroutineScope();
        }
        return coroutineScope;
    }

    public final CoroutineScope getCustomCoroutineScope() {
        return this.h;
    }

    public final Executor getCustomExecutor() {
        return this.g;
    }

    public final Handler getCustomHandler() {
        return this.f;
    }

    public final CoroutineScope getDefaultCoroutineScope() {
        return (CoroutineScope) this.d.getValue();
    }

    public final Executor getExecutor() {
        Executor executor = this.g;
        if (executor == null) {
            return getBackgroundExecutor();
        }
        return executor;
    }

    public final Handler getHandler() {
        Handler handler = this.f;
        if (handler == null) {
            return getMainHandler();
        }
        return handler;
    }

    public final ImmediateExecutor getImmediateExecutor() {
        return (ImmediateExecutor) this.c.getValue();
    }

    public final Handler getMainHandler() {
        return (Handler) this.e.getValue();
    }

    public final MainThreadExecutor getMainThreadExecutor() {
        return (MainThreadExecutor) this.f1602a.getValue();
    }

    public final void setCustomCoroutineScope(CoroutineScope coroutineScope) {
        this.h = coroutineScope;
    }

    public final void setCustomExecutor(Executor executor) {
        this.g = executor;
    }

    public final void setCustomHandler(Handler handler) {
        this.f = handler;
    }

    public /* synthetic */ TaskExecutors(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
