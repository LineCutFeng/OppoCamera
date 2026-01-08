package com.platform.usercenter.account.ams.bean;

import androidx.annotation.Keep;

@Keep
/* loaded from: classes4.dex */
public class AcSaveTicketResponse {
    String responseMsg;

    public AcSaveTicketResponse(String str) {
        this.responseMsg = str;
    }

    public String getResponseMsg() {
        return this.responseMsg;
    }
}
