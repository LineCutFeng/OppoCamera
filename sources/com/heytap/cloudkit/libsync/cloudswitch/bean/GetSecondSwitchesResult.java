package com.heytap.cloudkit.libsync.cloudswitch.bean;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;

/* loaded from: classes6.dex */
public class GetSecondSwitchesResult {
    public final CloudKitError cloudKitError;
    public final int switchState;

    public GetSecondSwitchesResult(CloudKitError cloudKitError, int i) {
        this.cloudKitError = cloudKitError;
        this.switchState = i;
    }
}
