package com.platform.account.net.netrequest.uc;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.platform.account.net.trace.LogScope;
import java.util.Map;

@Keep
/* loaded from: classes4.dex */
public class CoreResponseAndError<Result, ErrorData> {
    public int code;
    public Result data;
    public ErrorResp<ErrorData> error;
    private ErrorData errorData;
    @SerializedName(alternate = {NotificationCompat.CATEGORY_MESSAGE}, value = "message")
    public String message;
    public boolean success;

    @Keep
    /* loaded from: classes4.dex */
    public static class ErrorResp<ErrorData> {
        public int code;
        public ErrorData errorData;
        @SerializedName(alternate = {NotificationCompat.CATEGORY_MESSAGE}, value = "message")
        public String message;
    }

    private CoreResponseAndError(int i, String str, ErrorData errordata) {
        this.code = i;
        this.message = str;
        this.errorData = errordata;
    }

    public static <Result, ErrorData> CoreResponseAndError<Result, ErrorData> error(int i, String str, ErrorData errordata) {
        return new CoreResponseAndError<>(i, str, errordata);
    }

    public int getCode() {
        return this.code;
    }

    public Result getData() {
        return this.data;
    }

    public ErrorResp<ErrorData> getError() {
        return this.error;
    }

    public ErrorData getErrorData() {
        return this.errorData;
    }

    public String getMessage() {
        return this.message;
    }

    public boolean isSuccess() {
        return this.success;
    }

    @NonNull
    public LogScope logControl() {
        if (this.success) {
            return LogScope.LOG_CLEARTEXT_PART;
        }
        return LogScope.LOG_ALL;
    }

    public void setCode(int i) {
        this.code = i;
    }

    public void setData(Result result) {
        this.data = result;
    }

    public void setError(ErrorResp<ErrorData> errorResp) {
        this.error = errorResp;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setSuccess(boolean z) {
        this.success = z;
    }

    public boolean traceControl(@NonNull Map<String, String> map) {
        return !this.success;
    }
}
