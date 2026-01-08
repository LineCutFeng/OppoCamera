package com.oplus.aiunit.filllight.data;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ErrorData0 implements Serializable {
    private final int errorCode;
    private final String errorMsg;

    public ErrorData0(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        this.errorCode = i;
        this.errorMsg = str;
    }

    public static /* synthetic */ ErrorData0 copy$default(ErrorData0 errorData0, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = errorData0.errorCode;
        }
        if ((i2 & 2) != 0) {
            str = errorData0.errorMsg;
        }
        return errorData0.copy(i, str);
    }

    public final int component1() {
        return this.errorCode;
    }

    public final String component2() {
        return this.errorMsg;
    }

    public final ErrorData0 copy(int i, String str) {
        Intrinsics.checkNotNullParameter(str, "errorMsg");
        return new ErrorData0(i, str);
    }

    @Override // java.lang.Object
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorData0)) {
            return false;
        }
        ErrorData0 errorData0 = (ErrorData0) obj;
        if (this.errorCode == errorData0.errorCode && Intrinsics.areEqual(this.errorMsg, errorData0.errorMsg)) {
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

    @Override // java.lang.Object
    public int hashCode() {
        return this.errorMsg.hashCode() + (Integer.hashCode(this.errorCode) * 31);
    }

    @Override // java.lang.Object
    public String toString() {
        int i = this.errorCode;
        String str = this.errorMsg;
        return "ErrorData0(errorCode=" + i + ", errorMsg=" + str + ")";
    }
}
