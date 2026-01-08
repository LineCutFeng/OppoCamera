package com.oplus.aisubsystem.sdk.common.tasks.impl;

import com.oplus.aisubsystem.sdk.common.tasks.OnCanceledListener;
import com.oplus.aisubsystem.sdk.common.tasks.PendingResult;
import com.oplus.aisubsystem.sdk.common.tasks.Task;
import com.oplus.aiunit.vision.krk;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/impl/OnCanceledPendingResult;", "TResult", "Lcom/oplus/aisubsystem/sdk/common/tasks/PendingResult;", "executor", "Ljava/util/concurrent/Executor;", "listener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnCanceledListener;", "(Ljava/util/concurrent/Executor;Lcom/oplus/aisubsystem/sdk/common/tasks/OnCanceledListener;)V", "onComplete", "", "task", "Lcom/oplus/aisubsystem/sdk/common/tasks/Task;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OnCanceledPendingResult<TResult> implements PendingResult<TResult> {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f1612a;
    public final OnCanceledListener b;

    public OnCanceledPendingResult(Executor executor, OnCanceledListener onCanceledListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onCanceledListener, "listener");
        this.f1612a = executor;
        this.b = onCanceledListener;
    }

    public static final void a(OnCanceledPendingResult onCanceledPendingResult) {
        Intrinsics.checkNotNullParameter(onCanceledPendingResult, "this$0");
        onCanceledPendingResult.b.onCanceled();
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.PendingResult
    public void onComplete(Task<TResult> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isCanceled()) {
            this.f1612a.execute(new krk(this, 1));
        }
    }
}
