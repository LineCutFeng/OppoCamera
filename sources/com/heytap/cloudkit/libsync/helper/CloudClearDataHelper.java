package com.heytap.cloudkit.libsync.helper;

import androidx.annotation.WorkerThread;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.CloudCode301Interceptor;
import com.heytap.cloudkit.libsync.ext.CloudSyncManager;
import com.heytap.cloudkit.libsync.io.CloudIOManager;
import com.heytap.cloudkit.libsync.io.scheduler.CloudRepeatTransferInterceptor;
import com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncMgr;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.ie3;
import com.oplus.aiunit.vision.jd3;
import com.oplus.aiunit.vision.lj3;
import com.oplus.aiunit.vision.vf3;

/* loaded from: classes6.dex */
public class CloudClearDataHelper {
    private CloudClearDataHelper() {
    }

    @WorkerThread
    public static void clearUserDataByBizApp() {
        CloudSyncManager.getInstance().clearUserStatus();
        clearUserDataInApp();
    }

    private static void clearUserDataInApp() {
        clearUserDataInMemory();
        CloudMetaDataSyncMgr.clearSysVersionByDataType(CloudDataType.PRIVATE);
        jd3.h(null);
    }

    private static void clearUserDataInMemory() {
        vf3.b = "";
        lj3.f6795a.clear();
        lj3.b.clear();
        CloudCode301Interceptor.b = null;
        ie3.c.clear();
    }

    public static void clearUserDataInService() {
        clearUserDataInMemory();
        CloudDataType cloudDataType = CloudDataType.PRIVATE;
        CloudIOManager.deleteByDataType(cloudDataType);
        CloudRepeatTransferInterceptor.removeRecords(cloudDataType);
    }
}
