package com.oplus.aisubsystem.sdk.common.tasks;

import java.util.concurrent.Executor;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\t\bf\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001e\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0005H&J\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\tH&J$\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\tH&J\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u000bH&J\u001e\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u000bH&J\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\rH&J\u001e\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\rH&J\u001c\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH&J$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u00072\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH&J\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0004\u001a\u00020\u0011H&J\u001e\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u0011H&J\b\u0010\u0012\u001a\u00020\u0013H&J\b\u0010\u0014\u001a\u00020\u0015H&J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H&J\n\u0010\u0018\u001a\u0004\u0018\u00010\u0019H&J\u000f\u0010\u001a\u001a\u0004\u0018\u00018\u0000H&¢\u0006\u0002\u0010\u001bJ\b\u0010\u001c\u001a\u00020\u0013H&J\b\u0010\u001d\u001a\u00020\u0013H&J\b\u0010\u001e\u001a\u00020\u0013H&J\b\u0010\u001f\u001a\u00020\u0013H&J\b\u0010 \u001a\u00020\u0013H&J\b\u0010!\u001a\u00020\u0013H&J\u001a\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010\u0017H&J\u0010\u0010&\u001a\u00020#2\u0006\u0010'\u001a\u00020\u0019H&J\u0015\u0010(\u001a\u00020#2\u0006\u0010)\u001a\u00028\u0000H&¢\u0006\u0002\u0010*J\b\u0010+\u001a\u00020\u0013H&¨\u0006,"}, d2 = {"Lcom/oplus/aisubsystem/sdk/common/tasks/ITask;", "TResult", "", "addOnCanceledListener", "listener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnCanceledListener;", "executor", "Ljava/util/concurrent/Executor;", "addOnCompleteListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnCompleteListener;", "addOnExceptionListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnExceptionListener;", "addOnFailureListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnFailureListener;", "addOnSuccessListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnSuccessListener;", "addOnTimeoutListener", "Lcom/oplus/aisubsystem/sdk/common/tasks/OnTimeoutListener;", "cancelTask", "", "getErrorCode", "", "getErrorMessage", "", "getException", "Ljava/lang/Exception;", "getResult", "()Ljava/lang/Object;", "isCanceled", "isComplete", "isException", "isFailure", "isSuccessful", "isTimeout", "setErrorInfo", "", "errorCode", "errorMessage", "setException", "exception", "setResult", "result", "(Ljava/lang/Object;)V", "triggerTimeout", "aiunit.sdk.aisubsystem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public interface ITask<TResult> {
    ITask<TResult> addOnCanceledListener(OnCanceledListener onCanceledListener);

    ITask<TResult> addOnCanceledListener(Executor executor, OnCanceledListener onCanceledListener);

    ITask<TResult> addOnCompleteListener(OnCompleteListener<TResult> onCompleteListener);

    ITask<TResult> addOnCompleteListener(Executor executor, OnCompleteListener<TResult> onCompleteListener);

    ITask<TResult> addOnExceptionListener(OnExceptionListener onExceptionListener);

    ITask<TResult> addOnExceptionListener(Executor executor, OnExceptionListener onExceptionListener);

    ITask<TResult> addOnFailureListener(OnFailureListener onFailureListener);

    ITask<TResult> addOnFailureListener(Executor executor, OnFailureListener onFailureListener);

    ITask<TResult> addOnSuccessListener(OnSuccessListener<TResult> onSuccessListener);

    ITask<TResult> addOnSuccessListener(Executor executor, OnSuccessListener<TResult> onSuccessListener);

    ITask<TResult> addOnTimeoutListener(OnTimeoutListener onTimeoutListener);

    ITask<TResult> addOnTimeoutListener(Executor executor, OnTimeoutListener onTimeoutListener);

    boolean cancelTask();

    int getErrorCode();

    String getErrorMessage();

    Exception getException();

    TResult getResult();

    boolean isCanceled();

    boolean isComplete();

    boolean isException();

    boolean isFailure();

    boolean isSuccessful();

    boolean isTimeout();

    void setErrorInfo(int i, String str);

    void setException(Exception exc);

    void setResult(TResult tresult);

    boolean triggerTimeout();
}
