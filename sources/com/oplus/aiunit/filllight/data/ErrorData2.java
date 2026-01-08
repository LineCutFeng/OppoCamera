package com.oplus.aiunit.filllight.data;

import androidx.annotation.Keep;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes7.dex */
public final class ErrorData2 {
    private final int errorCode;
    private final String errorMsg;

    public ErrorData2(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        this.errorCode = i;
        this.errorMsg = str;
    }

    public static /* synthetic */ ErrorData2 copy$default(ErrorData2 errorData2, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = errorData2.errorCode;
        }
        if ((i2 & 2) != 0) {
            str = errorData2.errorMsg;
        }
        return errorData2.copy(i, str);
    }

    public final int component1() {
        return this.errorCode;
    }

    public final String component2() {
        return this.errorMsg;
    }

    public final ErrorData2 copy(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        return new ErrorData2(i, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorData2)) {
            return false;
        }
        ErrorData2 errorData2 = (ErrorData2) obj;
        if (this.errorCode == errorData2.errorCode && Intrinsics.areEqual(this.errorMsg, errorData2.errorMsg)) {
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
        return "ErrorData2(errorCode=" + i + ", errorMsg=" + str + ")";
    }
}
