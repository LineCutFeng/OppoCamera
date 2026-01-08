package com.heytap.cloudkit.libsync.cloudswitch.datasource;

import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSyncState;

/* loaded from: classes6.dex */
public class GetSyncStateCacheResult {
    public final CloudSyncState cloudSyncState;
    public final String errorMsg;
    public final boolean isSuccess;

    public GetSyncStateCacheResult(boolean z, CloudSyncState cloudSyncState) {
        this(z, "", cloudSyncState);
    }

    public GetSyncStateCacheResult(boolean z, String str, CloudSyncState cloudSyncState) {
        this.isSuccess = z;
        this.cloudSyncState = cloudSyncState;
        this.errorMsg = str;
    }
}
