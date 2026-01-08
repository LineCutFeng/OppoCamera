package com.heytap.cloudkit.libsync.cloudswitch.bean;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.oplus.aiunit.vision.kj1;

/* loaded from: classes6.dex */
public class GetSyncSwitchResult {
    public final CloudKitError cloudKitError;
    public int switchState;

    public GetSyncSwitchResult(CloudKitError cloudKitError) {
        this.cloudKitError = cloudKitError;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("GetSyncSwitchResult{cloudKitError=");
        sb.append(this.cloudKitError);
        sb.append(", switchState=");
        return kj1.a(sb, this.switchState, '}');
    }

    public GetSyncSwitchResult(CloudKitError cloudKitError, int i) {
        this.cloudKitError = cloudKitError;
        this.switchState = i;
    }
}
