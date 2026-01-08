package com.oplus.aiunit.slowmotion.data;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.nl;
import com.oplus.aiunit.vision.s13;
import kotlin.jvm.internal.Intrinsics;

@Keep
/* loaded from: classes7.dex */
public final class RspData {
    private final int code;
    private final BackEndData data;
    private final String message;
    private final String reqId;

    public RspData(int i, String str, String str2, BackEndData backEndData) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(str2, "reqId");
        Intrinsics.checkNotNullParameter(backEndData, "data");
        this.code = i;
        this.message = str;
        this.reqId = str2;
        this.data = backEndData;
    }

    public static /* synthetic */ RspData copy$default(RspData rspData, int i, String str, String str2, BackEndData backEndData, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = rspData.code;
        }
        if ((i2 & 2) != 0) {
            str = rspData.message;
        }
        if ((i2 & 4) != 0) {
            str2 = rspData.reqId;
        }
        if ((i2 & 8) != 0) {
            backEndData = rspData.data;
        }
        return rspData.copy(i, str, str2, backEndData);
    }

    public final int component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final String component3() {
        return this.reqId;
    }

    public final BackEndData component4() {
        return this.data;
    }

    public final RspData copy(int i, String str, String str2, BackEndData backEndData) {
        Intrinsics.checkNotNullParameter(str, "message");
        Intrinsics.checkNotNullParameter(str2, "reqId");
        Intrinsics.checkNotNullParameter(backEndData, "data");
        return new RspData(i, str, str2, backEndData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RspData)) {
            return false;
        }
        RspData rspData = (RspData) obj;
        if (this.code == rspData.code && Intrinsics.areEqual(this.message, rspData.message) && Intrinsics.areEqual(this.reqId, rspData.reqId) && Intrinsics.areEqual(this.data, rspData.data)) {
            return true;
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    public final BackEndData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getReqId() {
        return this.reqId;
    }

    public int hashCode() {
        return this.data.hashCode() + nl.b(this.reqId, nl.b(this.message, Integer.hashCode(this.code) * 31, 31), 31);
    }

    public String toString() {
        int i = this.code;
        String str = this.message;
        String str2 = this.reqId;
        BackEndData backEndData = this.data;
        StringBuilder b = s13.b("RspData(code=", i, ", message=", str, ", reqId=");
        b.append(str2);
        b.append(", data=");
        b.append(backEndData);
        b.append(")");
        return b.toString();
    }
}
