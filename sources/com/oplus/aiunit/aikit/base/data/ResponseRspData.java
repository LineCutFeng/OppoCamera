package com.oplus.aiunit.aikit.base.data;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.s13;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes6.dex */
public final class ResponseRspData {
    private final int code;
    private final Object data;
    private final String message;
    private final String reqId;

    public ResponseRspData(int i, String str, Object obj, String str2) {
        Intrinsics.checkNotNullParameter(str, "message");
        this.code = i;
        this.message = str;
        this.data = obj;
        this.reqId = str2;
    }

    public static /* synthetic */ ResponseRspData copy$default(ResponseRspData responseRspData, int i, String str, Object obj, String str2, int i2, Object obj2) {
        if ((i2 & 1) != 0) {
            i = responseRspData.code;
        }
        if ((i2 & 2) != 0) {
            str = responseRspData.message;
        }
        if ((i2 & 4) != 0) {
            obj = responseRspData.data;
        }
        if ((i2 & 8) != 0) {
            str2 = responseRspData.reqId;
        }
        return responseRspData.copy(i, str, obj, str2);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final Object component3() {
        return this.data;
    }

    public final String component4() {
        return this.reqId;
    }

    public final ResponseRspData copy(int i, String str, Object obj, String str2) {
        Intrinsics.checkNotNullParameter(str, "message");
        return new ResponseRspData(i, str, obj, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ResponseRspData)) {
            return false;
        }
        ResponseRspData responseRspData = (ResponseRspData) obj;
        if (this.code == responseRspData.code && Intrinsics.areEqual(this.message, responseRspData.message) && Intrinsics.areEqual(this.data, responseRspData.data) && Intrinsics.areEqual(this.reqId, responseRspData.reqId)) {
            return true;
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    public final Object getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getReqId() {
        return this.reqId;
    }

    public int hashCode() {
        int i;
        int b = nl.b(this.message, Integer.hashCode(this.code) * 31, 31);
        Object obj = this.data;
        int i2 = 0;
        if (obj == null) {
            i = 0;
        } else {
            i = obj.hashCode();
        }
        int i3 = (b + i) * 31;
        String str = this.reqId;
        if (str != null) {
            i2 = str.hashCode();
        }
        return i3 + i2;
    }

    public String toString() {
        int i = this.code;
        String str = this.message;
        Object obj = this.data;
        String str2 = this.reqId;
        StringBuilder b = s13.b("ResponseRspData(code=", i, ", message=", str, ", data=");
        b.append(obj);
        b.append(", reqId=");
        b.append(str2);
        b.append(")");
        return b.toString();
    }
}
