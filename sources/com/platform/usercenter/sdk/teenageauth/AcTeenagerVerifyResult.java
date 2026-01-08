package com.platform.usercenter.sdk.teenageauth;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes4.dex */
public class AcTeenagerVerifyResult {
    private String ticket;

    public AcTeenagerVerifyResult() {
    }

    public String getTicket() {
        return this.ticket;
    }

    public void setTicket(String str) {
        this.ticket = str;
    }

    public String toString() {
        return vdo.a(new StringBuilder("AcVerifyResultData{ticket='"), this.ticket, "'}");
    }

    public AcTeenagerVerifyResult(String str) {
        this.ticket = str;
    }
}
