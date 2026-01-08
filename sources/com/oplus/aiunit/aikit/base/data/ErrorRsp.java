package com.oplus.aiunit.aikit.base.data;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.aikit.base.constants.RequestParamConstant;
import com.oplus.aiunit.vision.s13;
import com.oplus.aiunit.vision.vdo;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes6.dex */
public final class ErrorRsp {
    @SerializedName("errorCode")
    private final int errorCode;
    @SerializedName("errorMsg")
    private final String errorMsg;
    @SerializedName(RequestParamConstant.KEY_JSON_EXPENDS)
    private final String expends;

    public ErrorRsp(int i, String str, String str2) {
        this.errorCode = i;
        this.errorMsg = str;
        this.expends = str2;
    }

    public static /* synthetic */ ErrorRsp copy$default(ErrorRsp errorRsp, int i, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = errorRsp.errorCode;
        }
        if ((i2 & 2) != 0) {
            str = errorRsp.errorMsg;
        }
        if ((i2 & 4) != 0) {
            str2 = errorRsp.expends;
        }
        return errorRsp.copy(i, str, str2);
    }

    public final int component1() {
        return this.errorCode;
    }

    public final String component2() {
        return this.errorMsg;
    }

    public final String component3() {
        return this.expends;
    }

    public final ErrorRsp copy(int i, String str, String str2) {
        return new ErrorRsp(i, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorRsp)) {
            return false;
        }
        ErrorRsp errorRsp = (ErrorRsp) obj;
        if (this.errorCode == errorRsp.errorCode && Intrinsics.areEqual(this.errorMsg, errorRsp.errorMsg) && Intrinsics.areEqual(this.expends, errorRsp.expends)) {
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

    public final String getExpends() {
        return this.expends;
    }

    public int hashCode() {
        int i;
        int hashCode = Integer.hashCode(this.errorCode) * 31;
        String str = this.errorMsg;
        int i2 = 0;
        if (str == null) {
            i = 0;
        } else {
            i = str.hashCode();
        }
        int i3 = (hashCode + i) * 31;
        String str2 = this.expends;
        if (str2 != null) {
            i2 = str2.hashCode();
        }
        return i3 + i2;
    }

    public String toString() {
        int i = this.errorCode;
        String str = this.errorMsg;
        return vdo.a(s13.b("ErrorRsp{, errorCode='", i, "', errorMsg='", str, "', expends='"), this.expends, "'}");
    }
}
