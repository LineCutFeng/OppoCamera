package com.heytap.cloudkit.libsync.metadata.repository;

import android.util.SparseArray;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;

/* loaded from: classes6.dex */
public class ResponseCodeConvertor {
    private static final SparseArray<CloudKitError> sResponseCodeConvertor;

    static {
        SparseArray<CloudKitError> sparseArray = new SparseArray<>();
        sResponseCodeConvertor = sparseArray;
        CloudKitError cloudKitError = CloudKitError.NO_ERROR;
        sparseArray.put(200, cloudKitError);
        sparseArray.put(1999, cloudKitError);
    }

    private ResponseCodeConvertor() {
    }

    public static CloudKitError convert(boolean z, CloudBaseResponse<?> cloudBaseResponse) {
        CloudKitError cloudKitError;
        if (z) {
            cloudKitError = CloudKitError.ERROR_BACKUP_RESPONSE_SERVER_CODE;
        } else {
            cloudKitError = CloudKitError.ERROR_RECOVERY_RESPONSE_SERVER_CODE;
        }
        CloudKitError cloudKitError2 = sResponseCodeConvertor.get(cloudBaseResponse.code, cloudKitError);
        if (cloudKitError2 == CloudKitError.NO_ERROR) {
            return cloudKitError2;
        }
        CloudKitError createByFormat = CloudKitError.createByFormat(cloudKitError2, String.valueOf(cloudBaseResponse.code), cloudBaseResponse.errmsg);
        CloudKitError.setServerRspInfo(createByFormat, cloudBaseResponse);
        return createByFormat;
    }
}
