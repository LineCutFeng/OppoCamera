package com.platform.account.net.netrequest.uc;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.core.app.NotificationCompat;
import com.google.gson.annotations.SerializedName;
import com.platform.account.net.trace.LogScope;
import java.util.Map;

@Keep
/* loaded from: classes4.dex */
public class CoreResponse<T> {
    @SerializedName(alternate = {"result"}, value = "code")
    public int code;
    public T data;
    public ErrorResp error;
    @SerializedName(alternate = {NotificationCompat.CATEGORY_MESSAGE, "resultMsg", "errMsg"}, value = "message")
    public String message;
    public boolean success;

    @Keep
    /* loaded from: classes4.dex */
    public static class ErrorResp {
        public int code;
        @SerializedName(alternate = {NotificationCompat.CATEGORY_MESSAGE}, value = "message")
        public String message;
    }

    private CoreResponse(int i, String str, T t) {
        this.code = i;
        this.message = str;
        this.data = t;
    }

    public static <T> CoreResponse<T> createError(int i, String str) {
        return new CoreResponse<>(i, str, null);
    }

    public static <T> CoreResponse<T> createSuccess(T t) {
        return new CoreResponse<>(t);
    }

    public int getCode() {
        return this.code;
    }

    public T getData() {
        return this.data;
    }

    public ErrorResp getError() {
        return this.error;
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

    public void setData(T t) {
        this.data = t;
    }

    public void setError(ErrorResp errorResp) {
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

    public static <T> CoreResponse<T> createError(int i, String str, T t) {
        return new CoreResponse<>(i, str, t);
    }

    private CoreResponse(T t) {
        this.data = t;
    }
}
