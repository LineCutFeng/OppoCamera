package com.heytap.cloudkit.libsync.io.transfer.upload.bean;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.vq3;

/* loaded from: classes6.dex */
public class CloudSliceFileResult {
    public final vq3 cloudSliceFile;
    public final CloudKitError cloudSyncError;
    public final CloudIOFile file;

    public CloudSliceFileResult(CloudIOFile cloudIOFile, vq3 vq3, CloudKitError cloudKitError) {
        this.file = cloudIOFile;
        this.cloudSliceFile = vq3;
        this.cloudSyncError = cloudKitError;
    }

    public CloudKitError getCloudSyncError() {
        return this.cloudSyncError;
    }

    public CloudSliceFileResult(CloudKitError cloudKitError) {
        this.file = null;
        this.cloudSliceFile = null;
        this.cloudSyncError = cloudKitError;
    }
}
