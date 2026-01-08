package com.oplus.aisubsystem.sdk.api.callback;

import androidx.core.app.NotificationCompat;
import com.oplus.aisubsystem.sdk.common.tasks.Task;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u001f\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0002\b\u0012J\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00028\u0000H\u0000¢\u0006\u0004\b\u0015\u0010\u0016J\u001b\u0010\u0017\u001a\u00020\r2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0000¢\u0006\u0002\b\u0018R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/oplus/aisubsystem/sdk/api/callback/ApiCallBack;", "TResult", "Lcom/oplus/aisubsystem/sdk/api/callback/ProcessCallback;", "()V", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "getLock", "()Ljava/util/concurrent/locks/ReentrantLock;", "lock$delegate", "Lkotlin/Lazy;", "task", "Lcom/oplus/aisubsystem/sdk/common/tasks/Task;", "onFailure", "", "code", "", NotificationCompat.CATEGORY_MESSAGE, "", "onFailure$aiunit_sdk_aisubsystem_release", "onSuccess", "result", "onSuccess$aiunit_sdk_aisubsystem_release", "(Ljava/lang/Object;)V", "setTask", "setTask$aiunit_sdk_aisubsystem_release", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class ApiCallBack<TResult> extends ProcessCallback {
    private final Lazy lock$delegate = LazyKt.lazy(ApiCallBack$lock$2.INSTANCE);
    private volatile Task<TResult> task;

    private final ReentrantLock getLock() {
        return (ReentrantLock) this.lock$delegate.getValue();
    }

    public final void onFailure$aiunit_sdk_aisubsystem_release(int i, String str) {
        getLock().lock();
        try {
            Task<TResult> task = this.task;
            if (task != null) {
                task.setErrorInfo(i, str);
            }
            this.task = null;
        } finally {
            getLock().unlock();
        }
    }

    public final void onSuccess$aiunit_sdk_aisubsystem_release(TResult tresult) {
        getLock().lock();
        try {
            Task<TResult> task = this.task;
            if (task != null) {
                task.setResult(tresult);
            }
            this.task = null;
        } finally {
            getLock().unlock();
        }
    }

    public final void setTask$aiunit_sdk_aisubsystem_release(Task<TResult> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        getLock().lock();
        try {
            this.task = task;
        } finally {
            getLock().unlock();
        }
    }
}
