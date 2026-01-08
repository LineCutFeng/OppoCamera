package com.platform.usercenter.tools.sim;

import com.oplus.aiunit.vision.vdo;
import com.platform.usercenter.basic.annotation.Keep;

@Keep
/* loaded from: classes4.dex */
public class TelEntity {
    public String iccid;
    public String imsi;
    public String phoneNum;
    public int slotIndex;
    public Object subId;
    public Class subIdType;

    public TelEntity(int i) {
        this.slotIndex = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TelEntity{slotIndex=");
        sb.append(this.slotIndex);
        sb.append(", subId=");
        sb.append(this.subId);
        sb.append(", subIdType=");
        sb.append(this.subIdType);
        sb.append(", iccid='");
        sb.append(this.iccid);
        sb.append("', imsi='");
        sb.append(this.imsi);
        sb.append("', phoneNum='");
        return vdo.a(sb, this.phoneNum, "'}");
    }
}
