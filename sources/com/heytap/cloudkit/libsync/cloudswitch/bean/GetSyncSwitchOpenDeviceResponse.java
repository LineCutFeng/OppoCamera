package com.heytap.cloudkit.libsync.cloudswitch.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.q15;
import java.util.List;
import java.util.Map;

@Keep
/* loaded from: classes6.dex */
public class GetSyncSwitchOpenDeviceResponse {
    private Map<String, List<SyncSwitchOpenDeviceInfo>> switchOpenDeviceMap;

    public Map<String, List<SyncSwitchOpenDeviceInfo>> getSwitchOpenDeviceMap() {
        return this.switchOpenDeviceMap;
    }

    public void setSwitchOpenDeviceMap(Map<String, List<SyncSwitchOpenDeviceInfo>> map) {
        this.switchOpenDeviceMap = map;
    }

    public String toString() {
        return q15.b(new StringBuilder("GetSyncSwitchOpenDeviceResponse{switchOpenDeviceMap="), this.switchOpenDeviceMap, '}');
    }
}
