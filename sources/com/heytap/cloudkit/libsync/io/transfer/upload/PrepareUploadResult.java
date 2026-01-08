package com.heytap.cloudkit.libsync.io.transfer.upload;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class PrepareUploadResult {
    private final CloudKitError cloudSyncError;
    private final boolean isExist;
    private final boolean isSuccess;

    public PrepareUploadResult(boolean z, boolean z2, CloudKitError cloudKitError) {
        this.isSuccess = z;
        this.isExist = z2;
        this.cloudSyncError = cloudKitError;
    }

    public CloudKitError getCloudSyncError() {
        return this.cloudSyncError;
    }

    public boolean isExist() {
        return this.isExist;
    }

    public boolean isSuccess() {
        return this.isSuccess;
    }
}
