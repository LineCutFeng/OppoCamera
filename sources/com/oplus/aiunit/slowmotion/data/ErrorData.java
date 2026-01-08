package com.oplus.aiunit.slowmotion.data;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes7.dex */
public final class ErrorData {
    private final int errorCode;
    private final String errorMsg;

    public ErrorData(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        this.errorCode = i;
        this.errorMsg = str;
    }

    public static /* synthetic */ ErrorData copy$default(ErrorData errorData, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = errorData.errorCode;
        }
        if ((i2 & 2) != 0) {
            str = errorData.errorMsg;
        }
        return errorData.copy(i, str);
    }

    public final int component1() {
        return this.errorCode;
    }

    public final String component2() {
        return this.errorMsg;
    }

    public final ErrorData copy(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        return new ErrorData(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorData)) {
            return false;
        }
        ErrorData errorData = (ErrorData) obj;
        if (this.errorCode == errorData.errorCode && Intrinsics.areEqual(this.errorMsg, errorData.errorMsg)) {
            return true;
        }
        return false;
    }

    public final int getErrorCode() {
        return this.errorCode;
    }

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public int hashCode() {
        return this.errorMsg.hashCode() + (Integer.hashCode(this.errorCode) * 31);
    }

    public String toString() {
        int i = this.errorCode;
        String str = this.errorMsg;
        return "ErrorData(errorCode=" + i + ", errorMsg=" + str + ")";
    }
}
