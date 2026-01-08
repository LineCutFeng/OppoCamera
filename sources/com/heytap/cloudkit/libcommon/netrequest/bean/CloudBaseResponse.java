package com.heytap.cloudkit.libcommon.netrequest.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes6.dex */
public class CloudBaseResponse<T> {
    public int code;
    public T data;
    public long delayRetryTime;
    public String errmsg;
    public String mgc;

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudBaseResponse{code=");
        sb.append(this.code);
        sb.append(", errmsg='");
        sb.append(this.errmsg);
        sb.append("', data='");
        Object obj = this.data;
        if (obj != null) {
            obj = obj.toString();
        }
        sb.append(obj);
        sb.append("', delayRetryTime=");
        sb.append(this.delayRetryTime);
        sb.append(", mgc='");
        return vdo.a(sb, this.mgc, "'}");
    }
}
