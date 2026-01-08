package com.heytap.cloudkit.libsync.cloudswitch.bean;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.oplus.aiunit.vision.kj1;

@Keep
/* loaded from: classes6.dex */
public class CloudKitSwitch {
    protected transient String switchName;
    @SerializedName("state")
    protected int switchState;

    public CloudKitSwitch() {
    }

    public String getSwitchName() {
        return this.switchName;
    }

    public int getSwitchState() {
        return this.switchState;
    }

    public void setSwitchName(String str) {
        this.switchName = str;
    }

    public void setSwitchState(int i) {
        this.switchState = i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudKitSwitch{switchName='");
        sb.append(this.switchName);
        sb.append("', switchState=");
        return kj1.a(sb, this.switchState, '}');
    }

    public CloudKitSwitch(String str, int i) {
        this.switchName = str;
        this.switchState = i;
    }
}
