package com.heytap.cloudkit.libsync.metadata.check;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.oplus.aiunit.vision.el3;

/* loaded from: classes6.dex */
public class CloudMetaDataChecker implements ICloudChecker {
    private static final String TAG = "CloudMetaDataChecker";

    @Override // com.heytap.cloudkit.libsync.metadata.check.ICloudChecker
    public CloudKitError check() {
        el3.d(TAG, "check result: all condition satisfied");
        return CloudKitError.NO_ERROR;
    }
}
