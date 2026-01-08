package com.platform.usercenter.account.ams.bean;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes4.dex */
public class AcTicketLoginResponse {
    String responseMsg;

    public AcTicketLoginResponse(String str) {
        this.responseMsg = str;
    }

    public String getResponseMsg() {
        return this.responseMsg;
    }
}
