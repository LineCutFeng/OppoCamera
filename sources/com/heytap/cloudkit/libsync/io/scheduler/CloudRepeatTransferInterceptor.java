package com.heytap.cloudkit.libsync.io.scheduler;

import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudBizError;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.rv3;
import com.oplus.aiunit.vision.tsb;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* loaded from: classes6.dex */
public class CloudRepeatTransferInterceptor {
    private static final String TAG = "CloudTransferInterceptor";

    private CloudRepeatTransferInterceptor() {
    }

    private static int getMaxFailCount() {
        return tsb.c.getCloudRepeatFileConfig().getMaxFailCount();
    }

    private static int getMaxSuccessCount() {
        return tsb.c.getCloudRepeatFileConfig().getMaxSuccessCount();
    }

    public static long getTodayStartTime() {
        long currentTimeMillis = System.currentTimeMillis();
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(currentTimeMillis);
        instance.set(11, 0);
        instance.set(12, 0);
        instance.set(13, 0);
        return instance.getTimeInMillis();
    }

    private static void insert(CloudDataType cloudDataType, CloudIOFile cloudIOFile, CloudKitError cloudKitError) {
        long currentTimeMillis = System.currentTimeMillis();
        boolean isSuccess = cloudKitError.isSuccess();
        int i = !isSuccess ? 1 : 0;
        rv3 rv3 = new rv3(cloudIOFile.getKey(cloudDataType), cloudIOFile.getFileSize(), currentTimeMillis, cloudIOFile.getType(), isSuccess ? 1 : 0, i);
        CloudIOLogger.d(TAG, "insert " + rv3);
        try {
            CloudDataBase.k(cloudDataType).l().c(rv3);
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "insert exception " + e.getMessage());
        }
    }

    public static boolean intercept(CloudDataType cloudDataType, CloudIOFile cloudIOFile) {
        long currentTimeMillis = System.currentTimeMillis();
        List<rv3> query = query(cloudDataType, cloudIOFile);
        if (query.isEmpty()) {
            return false;
        }
        rv3 rv3 = query.get(0);
        if (!isSameDay(currentTimeMillis, rv3.d)) {
            CloudIOLogger.e(TAG, "not intercept currentData:" + currentTimeMillis + ", dbRecord" + rv3);
            try {
                CloudDataBase.k(cloudDataType).l().b(0, 0, 0, rv3.f9643a);
            } catch (Exception e) {
                CloudIOLogger.e(TAG, "updateRecord exception " + e.getMessage());
            }
            return false;
        } else if (!isExceedMaxCount(rv3)) {
            return false;
        } else {
            CloudIOLogger.e(TAG, "intercept true " + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
            return true;
        }
    }

    private static boolean isExceedMaxCount(rv3 rv3) {
        int maxSuccessCount = getMaxSuccessCount();
        int maxFailCount = getMaxFailCount();
        CloudIOLogger.d(TAG, "isExceedMaxCount " + rv3 + ", maxSuccessCount:" + maxSuccessCount + ", maxFailCount:" + maxFailCount);
        boolean z = true;
        if (rv3.e >= maxSuccessCount) {
            CloudIOLogger.e(TAG, "isExceedMaxCount true successCount:" + rv3.e + ">=" + maxSuccessCount);
            return true;
        }
        if (rv3.f < maxFailCount) {
            z = false;
        }
        if (z) {
            CloudIOLogger.e(TAG, "isExceedMaxCount true failCount:" + rv3.f + ">=" + maxFailCount);
        }
        return z;
    }

    private static boolean isSameDay(long j, long j2) {
        Calendar instance = Calendar.getInstance();
        instance.setTimeInMillis(j);
        Calendar instance2 = Calendar.getInstance();
        instance2.setTimeInMillis(j2);
        if (instance.get(1) == instance2.get(1) && instance.get(2) == instance2.get(2) && instance.get(5) == instance2.get(5)) {
            return true;
        }
        return false;
    }

    private static List<rv3> query(CloudDataType cloudDataType, CloudIOFile cloudIOFile) {
        try {
            return CloudDataBase.k(cloudDataType).l().d(cloudIOFile.getKey(cloudDataType));
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "query exception:" + e.getMessage());
            return new ArrayList();
        }
    }

    public static void recordTransferResult(CloudDataType cloudDataType, CloudIOFile cloudIOFile, CloudKitError cloudKitError) {
        if (cloudKitError.getBizErrorCode() != CloudBizError.LIMIT_STOP.getCode() && cloudKitError.getBizErrorCode() != CloudBizError.MANUAL_STOP.getCode()) {
            if (cloudIOFile.getType() != CloudIOType.UPLOAD.getType() || cloudKitError.isSuccess()) {
                List<rv3> query = query(cloudDataType, cloudIOFile);
                if (query.isEmpty()) {
                    insert(cloudDataType, cloudIOFile, cloudKitError);
                } else {
                    updateRecord(query.get(0), cloudDataType, cloudKitError);
                }
            }
        }
    }

    public static void removeExpiredRecord(CloudDataType cloudDataType) {
        long todayStartTime = getTodayStartTime();
        try {
            int e = CloudDataBase.k(cloudDataType).l().e(todayStartTime);
            CloudIOLogger.i(TAG, "removeExpiredRecord todayStartTime:" + todayStartTime + ", count:" + e);
        } catch (Exception e2) {
            CloudIOLogger.i(TAG, "removeExpiredRecord cloudDataType:" + cloudDataType + ", msg:" + e2.getMessage());
        }
    }

    public static void removeRecords(CloudDataType cloudDataType) {
        try {
            int a2 = CloudDataBase.k(cloudDataType).l().a();
            CloudIOLogger.i(TAG, "removeRecords count:" + a2);
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "removeRecords exception cloudDataType:" + cloudDataType + ", " + e.getMessage());
        }
    }

    private static void updateRecord(rv3 rv3, CloudDataType cloudDataType, CloudKitError cloudKitError) {
        long currentTimeMillis = System.currentTimeMillis();
        if (isSameDay(currentTimeMillis, rv3.d)) {
            if (cloudKitError.isSuccess()) {
                rv3.e++;
            } else {
                rv3.f++;
            }
            rv3.d = currentTimeMillis;
            CloudIOLogger.d(TAG, "updateRecord same day " + rv3);
        } else {
            rv3.e = 1;
            rv3.f = 1;
            rv3.d = currentTimeMillis;
            CloudIOLogger.d(TAG, "updateRecord not same day dbRecord" + rv3);
        }
        try {
            CloudIOLogger.d(TAG, "result:" + CloudDataBase.k(cloudDataType).l().b(rv3.e, rv3.f, rv3.d, rv3.f9643a) + ", update:" + rv3);
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "updateRecord exception:" + e.getMessage());
        }
    }
}
