package com.heytap.cloudkit.libsync.metadata.bean;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;

/* loaded from: classes6.dex */
public class CloudMetaDataStopParam {
    private CloudKitError cloudKitError;

    public CloudKitError getCloudKitError() {
        return this.cloudKitError;
    }

    public void setCloudKitError(CloudKitError cloudKitError) {
        this.cloudKitError = cloudKitError;
    }

    public String toString() {
        return "CloudMetaDataStopParam{cloudKitError=" + this.cloudKitError + '}';
    }
}
