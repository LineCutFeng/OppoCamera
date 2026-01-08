package com.heytap.cloudkit.libsync.cloudswitch.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.irl;
import java.util.List;

@Keep
/* loaded from: classes6.dex */
public class SwitchNameRequest {
    private List<String> switchNameList;

    public List<String> getSwitchNameList() {
        return this.switchNameList;
    }

    public void setSwitchNameList(List<String> list) {
        this.switchNameList = list;
    }

    public String toString() {
        return irl.a(new StringBuilder("SwitchNameRequest{switchNameList="), this.switchNameList, '}');
    }
}
