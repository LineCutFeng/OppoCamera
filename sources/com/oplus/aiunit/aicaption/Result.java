package com.oplus.aiunit.aicaption;

import androidx.core.app.NotificationCompat;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class Result<T> {
    private final int code;
    private final T data;
    private final String msg;

    public Result(int i, String str, T t) {
        Intrinsics.checkNotNullParameter(str, NotificationCompat.CATEGORY_MESSAGE);
        this.code = i;
        this.msg = str;
        this.data = t;
    }

    public final int getCode() {
        return this.code;
    }

    public final T getData() {
        return this.data;
    }

    public final String getMsg() {
        return this.msg;
    }

    /* JADX INFO: 'this' call moved to the top of the method (can break code semantics) */
    public Result(ErrorCode errorCode, T t) {
        this(errorCode.value(), errorCode.name(), t);
        Intrinsics.checkNotNullParameter(errorCode, "code");
    }

    public Result(T t) {
        this(0, "success", t);
    }
}
