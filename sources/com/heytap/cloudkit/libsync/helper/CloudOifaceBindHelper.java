package com.heytap.cloudkit.libsync.helper;

import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.service.CloudIOFile;

/* loaded from: classes6.dex */
public class CloudOifaceBindHelper {
    private static final String TAG = "CloudOifaceBindHelper";

    public static boolean isOifaceBind(CloudIOFile cloudIOFile) {
        boolean z = true;
        if (cloudIOFile == null) {
            return true;
        }
        if (cloudIOFile.getLimitType() != 0) {
            z = false;
        }
        CloudIOLogger.d(TAG, "isOifaceBind : " + z);
        return z;
    }
}
