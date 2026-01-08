package com.heytap.cloudkit.libsync.cloudswitch.datasource;

import androidx.annotation.Nullable;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSwitchState;

/* loaded from: classes6.dex */
public class GetSwitchCacheResult {
    @Nullable
    public final CloudSwitchState cloudSwitchState;
    public final String errorMsg;
    public final boolean isSuccess;

    public GetSwitchCacheResult(boolean z, @Nullable CloudSwitchState cloudSwitchState) {
        this(z, "", cloudSwitchState);
    }

    public GetSwitchCacheResult(boolean z, String str, @Nullable CloudSwitchState cloudSwitchState) {
        this.isSuccess = z;
        this.cloudSwitchState = cloudSwitchState;
        this.errorMsg = str;
    }
}
