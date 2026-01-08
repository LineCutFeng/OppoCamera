package com.oplus.aisubsystem.sdk.common.tasks.impl;

import com.oplus.aisubsystem.sdk.common.tasks.OnSuccessListener;
import com.oplus.aisubsystem.sdk.common.tasks.PendingResult;
import com.oplus.aisubsystem.sdk.common.tasks.Task;
import com.oplus.aiunit.vision.nbe;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006X\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/impl/OnSuccessPendingResult;", "TResult", "Lcom/oplus/aisubsystem/sdk/common/tasks/PendingResult;", "executor", "Ljava/util/concurrent/Executor;", "listener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnSuccessListener;", "(Ljava/util/concurrent/Executor;Lcom/oplus/aisubsystem/sdk/common/tasks/OnSuccessListener;)V", "onComplete", "", "task", "Lcom/oplus/aisubsystem/sdk/common/tasks/Task;", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class OnSuccessPendingResult<TResult> implements PendingResult<TResult> {

    /* renamed from: a  reason: collision with root package name */
    public final Executor f1616a;
    public final OnSuccessListener<TResult> b;

    public OnSuccessPendingResult(Executor executor, OnSuccessListener<TResult> onSuccessListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onSuccessListener, "listener");
        this.f1616a = executor;
        this.b = onSuccessListener;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: com.oplus.aisubsystem.sdk.common.tasks.OnSuccessListener<TResult> */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void a(Task task, OnSuccessPendingResult onSuccessPendingResult) {
        Intrinsics.checkNotNullParameter(task, "$task");
        Intrinsics.checkNotNullParameter(onSuccessPendingResult, "this$0");
        Object result = task.getResult();
        if (result != null) {
            onSuccessPendingResult.b.onSuccess(result);
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.PendingResult
    public void onComplete(Task<TResult> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.isSuccessful()) {
            this.f1616a.execute(new nbe(0, task, this));
        }
    }
}
