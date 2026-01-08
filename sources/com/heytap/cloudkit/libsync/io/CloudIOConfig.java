package com.heytap.cloudkit.libsync.io;

import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.zm3;

/* loaded from: classes6.dex */
public class CloudIOConfig {
    private static final int DEFAULT_EXPIRED_FILEDB_COUNT = 10000;
    private static final int DEFAULT_EXPIRED_SLICEFILEDB_COUNT = 50000;
    private static final String TAG = "CloudIOConfig";
    private static volatile double selfMinDownSpeed;
    private static volatile double selfMinUpSpeed;

    private CloudIOConfig() {
    }

    public static zm3 getCloudModuleParallelConfig(CloudIOFile cloudIOFile) {
        return tsb.c.getCloudModuleParallelConfig(cloudIOFile.getModule(), cloudIOFile.getType());
    }

    public static int getExpiredDay() {
        return tsb.c.getExpiredDay();
    }

    public static int getExpiredFileDbCount() {
        return 10000;
    }

    public static int getExpiredSliceFileDbCount() {
        return 50000;
    }

    public static int getMaxParallelFileCount() {
        int parallelFileCount = tsb.c.getParallelFileCount();
        CloudIOLogger.i(TAG, "getMaxParallelFileCount parallelFileCount:" + parallelFileCount);
        return parallelFileCount;
    }

    public static int getMaxParallelSliceCount(CloudIOFile cloudIOFile) {
        int i;
        int i2 = 0;
        if (tsb.a() != null) {
            i = tsb.a().parallelSliceCount;
        } else {
            CloudIOLogger.e(TAG, "getMaxParallelSliceCount cloudServerConfig is null");
            i = 0;
        }
        if (i <= 0) {
            CloudIOLogger.w(TAG, "getMaxParallelSliceCount CloudServerConfig illegal serverParallelSliceCount:" + i);
            i = 4;
        }
        if (getCloudModuleParallelConfig(cloudIOFile) == null) {
            i2 = tsb.c.getParallelSliceCount();
        }
        int min = Math.min(i2, i);
        StringBuilder a2 = bl2.a("getMaxParallelSliceCount finalParallelSliceCount:", min, ", serverParallelSliceCount:", i, ", setParallelSliceCount:");
        a2.append(i2);
        CloudIOLogger.i(TAG, a2.toString());
        return min;
    }

    public static int getMaxWaitQueueFileCount(CloudIOFile cloudIOFile) {
        int i;
        if (getCloudModuleParallelConfig(cloudIOFile) != null) {
            i = 0;
        } else {
            i = tsb.c.getMaxWaitFileCount();
        }
        CloudIOLogger.i(TAG, "getMaxWaitQueueFileCount maxWaitQueueFileCount:" + i);
        return i;
    }

    public static double getMinDownSpeed() {
        if (selfMinDownSpeed <= 0.0d) {
            return 250.0d;
        }
        CloudIOLogger.i(TAG, "getMinDownSpeed selfMinDownSpeed:" + selfMinDownSpeed);
        return selfMinDownSpeed;
    }

    public static double getMinUpSpeed() {
        if (selfMinUpSpeed <= 0.0d) {
            return 100.0d;
        }
        CloudIOLogger.i(TAG, "getMinDownSpeed selfMinUpSpeed:" + selfMinUpSpeed);
        return selfMinUpSpeed;
    }

    public static void setSelfMinDownSpeed(double d) {
        selfMinDownSpeed = d;
    }

    public static void setSelfMinUpSpeed(double d) {
        selfMinUpSpeed = d;
    }
}
