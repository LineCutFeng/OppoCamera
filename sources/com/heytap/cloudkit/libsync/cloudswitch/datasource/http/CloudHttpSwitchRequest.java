package com.heytap.cloudkit.libsync.cloudswitch.datasource.http;

import androidx.annotation.Keep;
import java.util.List;

@Keep
/* loaded from: classes6.dex */
public class CloudHttpSwitchRequest {
    private long postTime;
    private List<CloudHttpSwitchState> switchList;

    public CloudHttpSwitchRequest() {
    }

    public long getPostTime() {
        return this.postTime;
    }

    public List<CloudHttpSwitchState> getSwitchList() {
        return this.switchList;
    }

    public void setPostTime(long j) {
        this.postTime = j;
    }

    public void setSwitchList(List<CloudHttpSwitchState> list) {
        this.switchList = list;
    }

    public CloudHttpSwitchRequest(List<CloudHttpSwitchState> list) {
        this.switchList = list;
    }

    public CloudHttpSwitchRequest(long j, List<CloudHttpSwitchState> list) {
        this.postTime = j;
        this.switchList = list;
    }
}
