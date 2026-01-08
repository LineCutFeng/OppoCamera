package com.oplus.interconnect.share.sdk.data;

import com.oplus.aiunit.vision.kj1;
import com.oplus.dmp.sdk.aiask.AIAskManager;
import kotlin.Metadata;

/* compiled from: TaskResult.kt */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\u0006\u0010\r\u001a\u00020\nJ\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/oplus/interconnect/share/sdk/data/TaskResult;", "", AIAskManager.TRACE_EVENT_KEY_RESULT_CODE, "", "(I)V", "getResultCode", "()I", "component1", "copy", "equals", "", "other", "hashCode", "isSuccess", "toString", "", "share-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class TaskResult {
    private final int resultCode;

    public TaskResult(int i) {
        this.resultCode = i;
    }

    public static /* synthetic */ TaskResult copy$default(TaskResult taskResult, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = taskResult.resultCode;
        }
        return taskResult.copy(i);
    }

    public final int component1() {
        return this.resultCode;
    }

    public final TaskResult copy(int i) {
        return new TaskResult(i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof TaskResult) && this.resultCode == ((TaskResult) obj).resultCode) {
            return true;
        }
        return false;
    }

    public final int getResultCode() {
        return this.resultCode;
    }

    public int hashCode() {
        return Integer.hashCode(this.resultCode);
    }

    public final boolean isSuccess() {
        if (this.resultCode == ResultCode.SUCCESS.getValue()) {
            return true;
        }
        return false;
    }

    public String toString() {
        return kj1.a(new StringBuilder("TaskResult(resultCode="), this.resultCode, ')');
    }
}
