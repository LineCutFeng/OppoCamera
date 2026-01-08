package com.heytap.cloudkit.libsync.io.scheduler;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.CloudIOFileListener;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class CloudIOFileListenerMgr {
    private static final String TAG = "CloudIOFileListenerMgr";
    private final Map<String, CopyOnWriteArrayList<CloudIOFileListener>> cloudIOFileListenerMap = new ConcurrentHashMap();

    /* access modifiers changed from: private */
    public static /* synthetic */ CopyOnWriteArrayList lambda$addCloudIOFileListener$0(String str) {
        return new CopyOnWriteArrayList();
    }

    public void addCloudIOFileListener(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOFileListener cloudIOFileListener) {
        if (cloudIOFileListener == null) {
            CloudIOLogger.e(TAG, "addCloudIOFileListener cloudIOFileListener is null " + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
            return;
        }
        String key = cloudIOFile.getKey(cloudDataType);
        CopyOnWriteArrayList<CloudIOFileListener> computeIfAbsent = this.cloudIOFileListenerMap.computeIfAbsent(key, new a());
        computeIfAbsent.add(cloudIOFileListener);
        CloudIOLogger.i(TAG, "addCloudIOFileListener task size:" + computeIfAbsent.size() + " key:" + key);
    }

    public void finish(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
        String key = cloudIOFile.getKey(cloudDataType);
        CopyOnWriteArrayList<CloudIOFileListener> copyOnWriteArrayList = this.cloudIOFileListenerMap.get(key);
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            CloudIOLogger.e(TAG, "finish fail not find cloudIOFileListenerList, " + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
            return;
        }
        for (CloudIOFileListener cloudIOFileListener : copyOnWriteArrayList) {
            if (cloudIOFile.getErrorCode() == 0) {
                CloudIOLogger.i(TAG, "finish success ocloudId:" + cloudIOFile.getCloudId() + ", checkPayload:" + cloudIOFile.getCheckPayload() + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
            } else {
                CloudIOLogger.e(TAG, "finish fail bizCode:" + cloudKitError.getBizErrorCode() + " innerErrorCode:" + cloudIOFile.getErrorCode() + ", subErrorCode:" + cloudIOFile.getSubErrorCode() + " errorMsg:" + cloudIOFile.getErrorMsg() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
            }
            cloudIOFileListener.onFinish(cloudIOFile, cloudDataType, cloudKitError);
        }
        this.cloudIOFileListenerMap.remove(key);
    }

    public void onProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
        CopyOnWriteArrayList<CloudIOFileListener> copyOnWriteArrayList = this.cloudIOFileListenerMap.get(cloudIOFile.getKey(cloudDataType));
        if (copyOnWriteArrayList != null) {
            for (CloudIOFileListener cloudIOFileListener : copyOnWriteArrayList) {
                cloudIOFileListener.onProgress(cloudIOFile, cloudDataType, d);
            }
        }
    }
}
