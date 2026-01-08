package com.oplus.aisubsystem.sdk.common.tasks.impl;

import com.oplus.aisubsystem.sdk.common.tasks.ITask;
import com.oplus.aisubsystem.sdk.common.tasks.OnCanceledListener;
import com.oplus.aisubsystem.sdk.common.tasks.OnCompleteListener;
import com.oplus.aisubsystem.sdk.common.tasks.OnExceptionListener;
import com.oplus.aisubsystem.sdk.common.tasks.OnFailureListener;
import com.oplus.aisubsystem.sdk.common.tasks.OnSuccessListener;
import com.oplus.aisubsystem.sdk.common.tasks.OnTimeoutListener;
import com.oplus.aisubsystem.sdk.common.tasks.PendingResult;
import com.oplus.aisubsystem.sdk.common.tasks.Task;
import com.oplus.aisubsystem.sdk.common.tasks.TaskExecutors;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0011\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016J$\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\u001cH\u0016J\u0016\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0017\u001a\u00020\u001eH\u0016J\u001e\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020\u001eH\u0016J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0017\u001a\u00020 H\u0016J\u001e\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020 H\u0016J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0016J$\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00028\u00000\"H\u0016J\u0016\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0017\u001a\u00020$H\u0016J\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\u0006\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0017\u001a\u00020$H\u0016J\u001c\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00000\u00162\f\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00000\u0011H\u0002J\b\u0010'\u001a\u00020\u0005H\u0016J\b\u0010(\u001a\u00020)H\u0002J\b\u0010*\u001a\u00020\bH\u0016J\n\u0010+\u001a\u0004\u0018\u00010\nH\u0016J\n\u0010,\u001a\u0004\u0018\u00010\fH\u0016J\u000f\u0010-\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010.J\b\u0010/\u001a\u00020\u0005H\u0016J\b\u00100\u001a\u00020\u0005H\u0016J\b\u00101\u001a\u00020\u0005H\u0016J\b\u00102\u001a\u00020\u0005H\u0016J\b\u00103\u001a\u00020\u0005H\u0016J\b\u00104\u001a\u00020\u0005H\u0016J\u001a\u00105\u001a\u00020)2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0010\u00106\u001a\u00020)2\u0006\u0010\u000b\u001a\u00020\fH\u0016J\u0015\u00107\u001a\u00020)2\u0006\u0010\u0012\u001a\u00028\u0000H\u0016¢\u0006\u0002\u00108J\b\u00109\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00110\u0010X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u0004\u0018\u00018\u0000X\u000e¢\u0006\u0004\n\u0002\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006:"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/impl/TaskImpl;", "TResult", "Lcom/oplus/aisubsystem/sdk/common/tasks/Task;", "()V", "canceled", "", "completed", "errorCode", "", "errorMessage", "", "exception", "Ljava/lang/Exception;", "lock", "Ljava/util/concurrent/locks/ReentrantLock;", "pendingResults", "", "Lcom/oplus/aisubsystem/sdk/common/tasks/PendingResult;", "result", "Ljava/lang/Object;", RequestParamConstant.PARAM_KEY_TIME_OUT, "addOnCanceledListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/ITask;", "listener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnCanceledListener;", "executor", "Ljava/util/concurrent/Executor;", "addOnCompleteListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnCompleteListener;", "addOnExceptionListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnExceptionListener;", "addOnFailureListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnFailureListener;", "addOnSuccessListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnSuccessListener;", "addOnTimeoutListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnTimeoutListener;", "addPendingResult", "pendingResult", "cancelTask", "executePendingResult", "", "getErrorCode", "getErrorMessage", "getException", "getResult", "()Ljava/lang/Object;", "isCanceled", "isComplete", "isException", "isFailure", "isSuccessful", "isTimeout", "setErrorInfo", "setException", "setResult", "(Ljava/lang/Object;)V", "triggerTimeout", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTaskImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TaskImpl.kt\ncom/oplus/aisubsystem/sdk/common/tasks/impl/TaskImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,308:1\n1855#2,2:309\n*S KotlinDebug\n*F\n+ 1 TaskImpl.kt\ncom/oplus/aisubsystem/sdk/common/tasks/impl/TaskImpl\n*L\n301#1:309,2\n*E\n"})
/* loaded from: classes6.dex */
public final class TaskImpl<TResult> extends Task<TResult> {
    public volatile boolean b;
    public volatile boolean c;
    public volatile boolean d;
    public volatile TResult e;
    public volatile Exception f;
    public volatile String h;

    /* renamed from: a  reason: collision with root package name */
    public final ReentrantLock f1618a = new ReentrantLock();
    public volatile int g = -1;
    public final ArrayList i = new ArrayList();

    public final TaskImpl a(PendingResult pendingResult) {
        boolean z;
        this.f1618a.lock();
        try {
            if (!this.b) {
                this.i.add(pendingResult);
                z = false;
            } else {
                z = true;
            }
            if (z) {
                pendingResult.onComplete(this);
            }
            return this;
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnCanceledListener(OnCanceledListener onCanceledListener) {
        Intrinsics.checkNotNullParameter(onCanceledListener, "listener");
        return a(new OnCanceledPendingResult(TaskExecutors.Companion.getInstance().getBackgroundExecutor(), onCanceledListener));
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnCompleteListener(OnCompleteListener<TResult> onCompleteListener) {
        Intrinsics.checkNotNullParameter(onCompleteListener, "listener");
        return a(new OnCompletePendingResult(TaskExecutors.Companion.getInstance().getBackgroundExecutor(), onCompleteListener));
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnExceptionListener(OnExceptionListener onExceptionListener) {
        Intrinsics.checkNotNullParameter(onExceptionListener, "listener");
        return a(new OnExceptionPendingResult(TaskExecutors.Companion.getInstance().getBackgroundExecutor(), onExceptionListener));
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnFailureListener(OnFailureListener onFailureListener) {
        Intrinsics.checkNotNullParameter(onFailureListener, "listener");
        return a(new OnFailurePendingResult(TaskExecutors.Companion.getInstance().getBackgroundExecutor(), onFailureListener));
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnSuccessListener(OnSuccessListener<TResult> onSuccessListener) {
        Intrinsics.checkNotNullParameter(onSuccessListener, "listener");
        return a(new OnSuccessPendingResult(TaskExecutors.Companion.getInstance().getBackgroundExecutor(), onSuccessListener));
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnTimeoutListener(OnTimeoutListener onTimeoutListener) {
        Intrinsics.checkNotNullParameter(onTimeoutListener, "listener");
        return a(new OnTimeoutPendingResult(TaskExecutors.Companion.getInstance().getBackgroundExecutor(), onTimeoutListener));
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean cancelTask() {
        boolean z;
        this.f1618a.lock();
        try {
            if (this.c) {
                z = false;
            } else {
                z = true;
                this.b = true;
                this.c = true;
                a();
            }
            return z;
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public int getErrorCode() {
        this.f1618a.lock();
        try {
            return this.g;
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public String getErrorMessage() {
        this.f1618a.lock();
        try {
            return this.h;
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public Exception getException() {
        this.f1618a.lock();
        try {
            return this.f;
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public TResult getResult() {
        this.f1618a.lock();
        try {
            return this.e;
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean isCanceled() {
        this.f1618a.lock();
        try {
            return this.c;
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean isComplete() {
        this.f1618a.lock();
        try {
            return this.b;
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean isException() {
        boolean z;
        this.f1618a.lock();
        try {
            if (this.b) {
                if (this.f != null) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.f1618a.unlock();
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0010, code lost:
        if (r2.h != null) goto L_0x0012;
     */
    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean isFailure() {
        /*
            r2 = this;
            java.util.concurrent.locks.ReentrantLock r0 = r2.f1618a
            r0.lock()
            boolean r0 = r2.b     // Catch: all -> 0x001b
            if (r0 == 0) goto L_0x0014
            int r0 = r2.g     // Catch: all -> 0x001b
            r1 = -1
            if (r0 != r1) goto L_0x0012
            java.lang.String r0 = r2.h     // Catch: all -> 0x001b
            if (r0 == 0) goto L_0x0014
        L_0x0012:
            r0 = 1
            goto L_0x0015
        L_0x0014:
            r0 = 0
        L_0x0015:
            java.util.concurrent.locks.ReentrantLock r2 = r2.f1618a
            r2.unlock()
            return r0
        L_0x001b:
            r0 = move-exception
            java.util.concurrent.locks.ReentrantLock r2 = r2.f1618a
            r2.unlock()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aisubsystem.sdk.common.tasks.impl.TaskImpl.isFailure():boolean");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean isSuccessful() {
        boolean z;
        this.f1618a.lock();
        try {
            if (this.b && !isFailure() && !isException() && !this.c) {
                if (!this.d) {
                    z = true;
                    return z;
                }
            }
            z = false;
            return z;
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean isTimeout() {
        this.f1618a.lock();
        try {
            return this.d;
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public void setErrorInfo(int i, String str) {
        this.f1618a.lock();
        try {
            this.b = true;
            this.g = i;
            this.h = str;
            a();
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public void setException(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "exception");
        this.f1618a.lock();
        try {
            this.b = true;
            this.f = exc;
            a();
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public void setResult(TResult tresult) {
        this.f1618a.lock();
        try {
            this.b = true;
            this.e = tresult;
            a();
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean triggerTimeout() {
        boolean z;
        this.f1618a.lock();
        try {
            if (this.d) {
                z = false;
            } else {
                z = true;
                this.b = true;
                this.d = true;
                a();
            }
            return z;
        } finally {
            this.f1618a.unlock();
        }
    }

    public final void a() {
        this.f1618a.lock();
        try {
            Iterator it = this.i.iterator();
            while (it.hasNext()) {
                ((PendingResult) it.next()).onComplete(this);
            }
        } finally {
            this.f1618a.unlock();
        }
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnCanceledListener(Executor executor, OnCanceledListener onCanceledListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onCanceledListener, "listener");
        return a(new OnCanceledPendingResult(executor, onCanceledListener));
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnCompleteListener(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onCompleteListener, "listener");
        return a(new OnCompletePendingResult(executor, onCompleteListener));
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnExceptionListener(Executor executor, OnExceptionListener onExceptionListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onExceptionListener, "listener");
        return a(new OnExceptionPendingResult(executor, onExceptionListener));
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnFailureListener(Executor executor, OnFailureListener onFailureListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onFailureListener, "listener");
        return a(new OnFailurePendingResult(executor, onFailureListener));
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnSuccessListener(Executor executor, OnSuccessListener<TResult> onSuccessListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onSuccessListener, "listener");
        return a(new OnSuccessPendingResult(executor, onSuccessListener));
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.Task, com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnTimeoutListener(Executor executor, OnTimeoutListener onTimeoutListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onTimeoutListener, "listener");
        return a(new OnTimeoutPendingResult(executor, onTimeoutListener));
    }
}
