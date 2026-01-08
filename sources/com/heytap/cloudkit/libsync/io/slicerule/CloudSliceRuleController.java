package com.heytap.cloudkit.libsync.io.slicerule;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libcommon.bean.io.LargeFileRules;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.db.CloudDataBaseType;
import com.heytap.cloudkit.libcommon.db.CloudPublicBase;
import com.heytap.cloudkit.libcommon.db.io.CloudSliceRule;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.lj3;
import com.oplus.aiunit.vision.t65;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public class CloudSliceRuleController {
    private static final long DEFAULT_SMALLFILE_THRESHOLD = 4194304;
    private static final String TAG = "CloudSliceRuleController";

    private CloudSliceRuleController() {
        throw new IllegalStateException("forbid new CloudSliceRuleController ");
    }

    public static long getChunkSize(boolean z, long j, int i, long j2) {
        return !z ? j : j2 - (((long) (i - 1)) * j);
    }

    private static CloudPublicBase getCloudDataBase() {
        return (CloudPublicBase) CloudDataBase.j(CloudDataBaseType.PUBLIC);
    }

    public static String getLastSliceRuleId(String str, CloudDataType cloudDataType) {
        String str2;
        CloudSliceRule b = getCloudDataBase().m().b();
        if (b == null || TextUtils.isEmpty(b.getRuleId()) || TextUtils.isEmpty(b.getLargeFileRulesJson())) {
            lj3.c(cloudDataType, str);
            CloudSliceRule b2 = getCloudDataBase().m().b();
            if (b2 != null) {
                str2 = b2.getRuleId();
                CloudIOLogger.w(TAG, "getLastSliceRuleId refresh lastRuleID:" + str2);
            } else {
                CloudIOLogger.e(TAG, "");
                str2 = null;
            }
        } else {
            str2 = b.getRuleId();
            CloudIOLogger.i(TAG, "getLastSliceRuleId lastRuleID:" + str2);
        }
        if (str2 != null) {
            return str2;
        }
        return "";
    }

    public static int getSliceCount(long j, long j2) {
        int i;
        long j3 = j / j2;
        if (j % j2 > 0) {
            i = 1;
        } else {
            i = 0;
        }
        return (int) (j3 + ((long) i));
    }

    public static long getSliceSize(String str, long j) {
        Object obj;
        List<LargeFileRules> list;
        CloudSliceRule c = getCloudDataBase().m().c(str);
        try {
            CloudIOLogger.i(TAG, "getSliceSize querySliceRule:" + c);
            try {
                obj = new Gson().fromJson(c.getLargeFileRulesJson(), new TypeToken<List<LargeFileRules>>() { // from class: com.heytap.cloudkit.libsync.io.slicerule.CloudSliceRuleController.1
                }.getType());
            } catch (Exception e) {
                el3.b("CloudGsonUtil", "parseJson1 e:" + e.getMessage());
                obj = null;
            }
            list = (List) obj;
        } catch (Exception e2) {
            CloudIOLogger.e(TAG, "getSliceSize e:" + e2.getMessage());
        }
        if (list == null) {
            CloudIOLogger.e(TAG, "getSliceSize parseJson largeFileRulesList is null, sliceRuleId:" + str);
            return 0;
        }
        Collections.sort(list);
        for (LargeFileRules largeFileRules : list) {
            if (j < largeFileRules.getMaxThreshold()) {
                return (long) largeFileRules.getSliceSize();
            }
        }
        return 0;
    }

    public static boolean isSmallFile(String str, long j) {
        CloudSliceRule c = getCloudDataBase().m().c(str);
        if (c == null) {
            CloudIOLogger.e(TAG, "isSmallFile querySliceRule is null");
            if (j <= 4194304) {
                return true;
            }
            return false;
        }
        StringBuilder a2 = gq.a("isSmallFile fileSize:", j, ", smallFileThreshold:");
        a2.append(c.getSmallFileThreshold());
        a2.append(", DEFAULT_SMALLFILE_THRESHOLD:4194304");
        CloudIOLogger.i(TAG, a2.toString());
        if (c.getSmallFileThreshold() <= 0) {
            if (j <= 4194304) {
                return true;
            }
            return false;
        } else if (j <= c.getSmallFileThreshold()) {
            return true;
        } else {
            return false;
        }
    }

    public static void saveSliceRule(CloudSliceRule cloudSliceRule) {
        if (cloudSliceRule.getLargeFileRules().isEmpty() || TextUtils.isEmpty(cloudSliceRule.getRuleId()) || cloudSliceRule.getSmallFileThreshold() <= 0) {
            CloudIOLogger.e(TAG, "saveSliceRule fail error cloudSliceRule:" + cloudSliceRule);
            return;
        }
        cloudSliceRule.setTime(System.currentTimeMillis());
        cloudSliceRule.setLargeFileRulesJson(t65.d(cloudSliceRule.getLargeFileRules()));
        long a2 = getCloudDataBase().m().a(cloudSliceRule);
        CloudIOLogger.i(TAG, "saveSliceRule result:" + a2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + cloudSliceRule);
    }

    public static long getChunkSize(boolean z, long j, long j2) {
        return !z ? j : j2 - (((long) (getSliceCount(j2, j) - 1)) * j);
    }
}
