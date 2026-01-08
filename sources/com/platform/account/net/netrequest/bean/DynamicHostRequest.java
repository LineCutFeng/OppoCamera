package com.platform.account.net.netrequest.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.kn1;

@Keep
/* loaded from: classes4.dex */
public class DynamicHostRequest extends kn1<DynamicHostRequest> {
    public DynamicHostRequest() {
        super.sign(this);
    }

    public String toString() {
        return "DynamicHostRequest{bizk='" + getBizk() + "', timestamp=" + getTimestamp() + ", sign='" + getSign() + "'}";
    }
}
