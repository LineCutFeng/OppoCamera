package com.oplus.aisubsystem.sdk.common.tasks;

import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\t\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u0005¢\u0006\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001e\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J$\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\nH\u0016J\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\fH\u0016J\u001e\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\fH\u0016J\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u000eH\u0016J\u001e\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016J\u001c\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016J$\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\b2\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0016J\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0005\u001a\u00020\u0012H\u0016J\u001e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\n\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\u000f\u0010\u001b\u001a\u0004\u0018\u00018\u0000H\u0016¢\u0006\u0002\u0010\u001cJ\b\u0010\u001d\u001a\u00020\u0014H\u0016J\b\u0010\u001e\u001a\u00020\u0014H\u0016J\b\u0010\u001f\u001a\u00020\u0014H\u0016J\b\u0010 \u001a\u00020\u0014H\u0016J\b\u0010!\u001a\u00020\u0014H\u0016J\b\u0010\"\u001a\u00020\u0014H\u0016J\u001a\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u00162\b\u0010&\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010'\u001a\u00020$2\u0006\u0010(\u001a\u00020\u001aH\u0016J\u0015\u0010)\u001a\u00020$2\u0006\u0010*\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010+J\b\u0010,\u001a\u00020\u0014H\u0016¨\u0006-"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/Task;", "TResult", "Lcom/oplus/aisubsystem/sdk/common/tasks/ITask;", "()V", "addOnCanceledListener", "listener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnCanceledListener;", "executor", "Ljava/util/concurrent/Executor;", "addOnCompleteListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnCompleteListener;", "addOnExceptionListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnExceptionListener;", "addOnFailureListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnFailureListener;", "addOnSuccessListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnSuccessListener;", "addOnTimeoutListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnTimeoutListener;", "cancelTask", "", "getErrorCode", "", "getErrorMessage", "", "getException", "Ljava/lang/Exception;", "getResult", "()Ljava/lang/Object;", "isCanceled", "isComplete", "isException", "isFailure", "isSuccessful", "isTimeout", "setErrorInfo", "", "errorCode", "errorMessage", "setException", "exception", "setResult", "result", "(Ljava/lang/Object;)V", "triggerTimeout", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public abstract class Task<TResult> implements ITask<TResult> {
    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnCanceledListener(OnCanceledListener onCanceledListener) {
        Intrinsics.checkNotNullParameter(onCanceledListener, "listener");
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnCompleteListener(OnCompleteListener<TResult> onCompleteListener) {
        Intrinsics.checkNotNullParameter(onCompleteListener, "listener");
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnExceptionListener(OnExceptionListener onExceptionListener) {
        Intrinsics.checkNotNullParameter(onExceptionListener, "listener");
        throw new UnsupportedOperationException("addOnExceptionListener is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnFailureListener(OnFailureListener onFailureListener) {
        Intrinsics.checkNotNullParameter(onFailureListener, "listener");
        throw new UnsupportedOperationException("addOnFailureListener is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnSuccessListener(OnSuccessListener<TResult> onSuccessListener) {
        Intrinsics.checkNotNullParameter(onSuccessListener, "listener");
        throw new UnsupportedOperationException("addOnSuccessListener is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnTimeoutListener(OnTimeoutListener onTimeoutListener) {
        Intrinsics.checkNotNullParameter(onTimeoutListener, "listener");
        throw new UnsupportedOperationException("addOnTimeoutListener is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean cancelTask() {
        throw new UnsupportedOperationException("cancelTask is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public int getErrorCode() {
        throw new UnsupportedOperationException("getErrorCode is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public String getErrorMessage() {
        throw new UnsupportedOperationException("getErrorMessage is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public Exception getException() {
        throw new UnsupportedOperationException("getException is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public TResult getResult() {
        throw new UnsupportedOperationException("getResult is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean isCanceled() {
        return false;
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean isComplete() {
        return false;
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean isException() {
        return false;
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean isFailure() {
        return false;
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean isSuccessful() {
        return false;
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean isTimeout() {
        return false;
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public void setErrorInfo(int i, String str) {
        throw new UnsupportedOperationException("setErrorInfo is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public void setException(Exception exc) {
        Intrinsics.checkNotNullParameter(exc, "exception");
        throw new UnsupportedOperationException("setException is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public void setResult(TResult tresult) {
        throw new UnsupportedOperationException("setResult is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public boolean triggerTimeout() {
        throw new UnsupportedOperationException("triggerTimeout is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnCanceledListener(Executor executor, OnCanceledListener onCanceledListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onCanceledListener, "listener");
        throw new UnsupportedOperationException("addOnCanceledListener is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnCompleteListener(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onCompleteListener, "listener");
        throw new UnsupportedOperationException("addOnCompleteListener is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnExceptionListener(Executor executor, OnExceptionListener onExceptionListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onExceptionListener, "listener");
        throw new UnsupportedOperationException("addOnExceptionListener is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnFailureListener(Executor executor, OnFailureListener onFailureListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onFailureListener, "listener");
        throw new UnsupportedOperationException("addOnFailureListener is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnSuccessListener(Executor executor, OnSuccessListener<TResult> onSuccessListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onSuccessListener, "listener");
        throw new UnsupportedOperationException("addOnSuccessListener is not implemented");
    }

    @Override // com.oplus.aisubsystem.sdk.common.tasks.ITask
    public ITask<TResult> addOnTimeoutListener(Executor executor, OnTimeoutListener onTimeoutListener) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        Intrinsics.checkNotNullParameter(onTimeoutListener, "listener");
        throw new UnsupportedOperationException("addOnTimeoutListener is not implemented");
    }
}
