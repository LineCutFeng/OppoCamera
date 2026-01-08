package com.heytap.usercenter.accountsdk.model;

import com.oplus.aiunit.vision.vdo;
import com.platform.usercenter.basic.annotation.Keep;

@Keep
/* loaded from: classes6.dex */
public class AccountEntity {
    public String accountName;
    public String authToken;
    public String avatar;
    public String deviceId;
    public String ssoid;

    public String toString() {
        StringBuilder sb = new StringBuilder("AccountEntity{accountName='");
        sb.append(this.accountName);
        sb.append("', authToken='");
        sb.append(this.authToken);
        sb.append("', ssoid='");
        sb.append(this.ssoid);
        sb.append("', deviceId='");
        sb.append(this.deviceId);
        sb.append("', avatar='");
        return vdo.a(sb, this.avatar, "'}");
    }
}
