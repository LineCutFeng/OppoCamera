package com.oplus.aisubsystem.sdk.common.tasks;

import com.oplus.aisubsystem.sdk.common.tasks.impl.TaskImpl;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0006\u0010\n\u001a\u00020\u000bJ\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\fJ\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011J\u000e\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0014J\u0013\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00028\u0000¢\u0006\u0002\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\u000bR!\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0019"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/TaskCompletionSource;", "TResult", "", "()V", "task", "Lcom/oplus/aisubsystem/sdk/common/tasks/impl/TaskImpl;", "getTask", "()Lcom/oplus/aisubsystem/sdk/common/tasks/impl/TaskImpl;", "task$delegate", "Lkotlin/Lazy;", "cancelTask", "", "Lcom/oplus/aisubsystem/sdk/common/tasks/Task;", "setErrorInfo", "errorCode", "", "errorMessage", "", "setException", "exception", "Ljava/lang/Exception;", "setResult", "result", "(Ljava/lang/Object;)V", "triggerTimeout", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final class TaskCompletionSource<TResult> {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f1601a = LazyKt.lazy(TaskCompletionSource$task$2.INSTANCE);

    public final TaskImpl<TResult> a() {
        return (TaskImpl) this.f1601a.getValue();
    }

    public final void cancelTask() {
        a().cancelTask();
    }

    public final Task<TResult> getTask() {
        return a();
    }

    public final void setErrorInfo(int i, String str) {
        a().setErrorInfo(i, str);
    }

    public final void setException(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "exception");
        a().setException(exc);
    }

    public final void setResult(TResult tresult) {
        a().setResult(tresult);
    }

    public final void triggerTimeout() {
        a().triggerTimeout();
    }
}
