package com.heytap.cloudkit.libsync.cloudswitch.datasource;

import android.content.Context;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSwitchObserver;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSwitchState;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSyncState;
import com.heytap.cloudkit.libsync.cloudswitch.log.CloudSwitchLogger;
import com.oplus.aiunit.vision.t65;
import com.oplus.aiunit.vision.yxh;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.lang.reflect.Type;

/* loaded from: classes6.dex */
public class CloudSwitchCacheDataSource {
    private static final String LOG = ", lastSyncTime:";
    private static final String TAG = "CloudSwitchCacheDataSource";

    private CloudSwitchCacheDataSource() {
    }

    private static String getCacheValue(CloudSwitchState cloudSwitchState) {
        return t65.d(cloudSwitchState);
    }

    public static GetLastSyncTimeCacheResult getLastSyncTime(Context context, String str) {
        try {
            long j = CloudKitSettingCache.getLong(context, str, 0);
            CloudSwitchLogger.i(TAG, "getLastSyncTime success key:" + str + LOG + j);
            return new GetLastSyncTimeCacheResult(true, j);
        } catch (Exception e) {
            StringBuilder a2 = yxh.a("getLastSyncTime fail key", str, ", throwable:");
            a2.append(e.getMessage());
            String sb = a2.toString();
            CloudSwitchLogger.e(TAG, sb);
            return new GetLastSyncTimeCacheResult(false, sb, 0);
        }
    }

    public static synchronized GetSwitchCacheResult getSwitch(Context context, String str) {
        synchronized (CloudSwitchCacheDataSource.class) {
            try {
                String string = CloudKitSettingCache.getString(context, str);
                CloudSwitchLogger.i(TAG, "getSwitch name:" + str + ", switchJsonValue:" + string);
                if (string == null) {
                    return new GetSwitchCacheResult(true, null);
                }
                CloudSwitchState cloudSwitchState = (CloudSwitchState) new Gson().fromJson(string, (Type) CloudSwitchState.class);
                cloudSwitchState.setSwitchName(str);
                return new GetSwitchCacheResult(true, cloudSwitchState);
            } catch (Exception e) {
                String str2 = "getSwitch fail name" + str + ", exception:" + e.getMessage();
                CloudSwitchLogger.e(TAG, str2);
                return new GetSwitchCacheResult(false, str2, null);
            }
        }
    }

    public static GetSyncStateCacheResult getSyncState(Context context, String str) {
        try {
            int i = CloudKitSettingCache.getInt(context, str, CloudSyncState.DEFAULT.state);
            CloudSwitchLogger.i(TAG, "getSyncState success key:" + str + ", syncState:" + i);
            return new GetSyncStateCacheResult(true, CloudSyncState.getCloudSyncState(i));
        } catch (Exception e) {
            StringBuilder a2 = yxh.a("getSyncState fail key", str, ", throwable:");
            a2.append(e.getMessage());
            String sb = a2.toString();
            CloudSwitchLogger.e(TAG, sb);
            return new GetSyncStateCacheResult(false, sb, CloudSyncState.DEFAULT);
        }
    }

    public static boolean registerSwitchObserver(Context context, String str, CloudSwitchObserver cloudSwitchObserver) {
        CloudSwitchLogger.i(TAG, "registerSwitchObserver switchName:" + str + " cloudSwitchObserver:" + cloudSwitchObserver);
        try {
            CloudKitSettingCache.registerSwitchObserver(context, str, cloudSwitchObserver);
            return true;
        } catch (Exception e) {
            StringBuilder a2 = yxh.a("registerSwitchObserver switchName:", str, " fail ");
            a2.append(e.getMessage());
            CloudSwitchLogger.e(TAG, a2.toString());
            return false;
        }
    }

    public static boolean setLastSyncTime(Context context, String str, long j) {
        try {
            boolean putLong = CloudKitSettingCache.putLong(context, str, j);
            CloudSwitchLogger.i(TAG, "setLastSyncTime result:" + putLong + ", key:" + str + LOG + j);
            return putLong;
        } catch (Exception e) {
            CloudSwitchLogger.e(TAG, "setLastSyncTime fail key:" + str + LOG + j + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + e.getMessage());
            return false;
        }
    }

    public static synchronized boolean setSwitch(Context context, CloudSwitchState cloudSwitchState) {
        synchronized (CloudSwitchCacheDataSource.class) {
            if (cloudSwitchState != null) {
                if (!TextUtils.isEmpty(cloudSwitchState.getSwitchName())) {
                    try {
                        boolean putString = CloudKitSettingCache.putString(context, cloudSwitchState.getSwitchName(), getCacheValue(cloudSwitchState));
                        CloudSwitchLogger.i(TAG, "setSwitch result:" + putString + ", setCloudSwitchState:" + cloudSwitchState);
                        return putString;
                    } catch (Exception e) {
                        CloudSwitchLogger.e(TAG, "setSwitch setCloudSwitchState:" + cloudSwitchState + " fail " + e.getMessage());
                        return false;
                    }
                }
            }
            CloudSwitchLogger.i(TAG, "setSwitch setCloudSwitchState illegality " + cloudSwitchState);
            return false;
        }
    }

    public static boolean setSyncState(Context context, String str, CloudSyncState cloudSyncState) {
        try {
            boolean putInt = CloudKitSettingCache.putInt(context, str, cloudSyncState.state);
            CloudSwitchLogger.i(TAG, "setSyncState result:" + putInt + ", key:" + str + ", cloudSyncState:" + cloudSyncState.state);
            return putInt;
        } catch (Exception e) {
            StringBuilder a2 = yxh.a("setSyncState fail key:", str, ", state:");
            a2.append(cloudSyncState.state);
            a2.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            a2.append(e.getMessage());
            CloudSwitchLogger.e(TAG, a2.toString());
            return false;
        }
    }

    public static boolean unRegisterSwitchObserver(Context context, CloudSwitchObserver cloudSwitchObserver) {
        CloudSwitchLogger.i(TAG, "unRegisterSwitchObserver cloudSwitchObserver:" + cloudSwitchObserver);
        try {
            CloudKitSettingCache.unRegisterSwitchObserver(context, cloudSwitchObserver);
            return true;
        } catch (Exception e) {
            CloudSwitchLogger.e(TAG, "unRegisterSwitchObserver fail " + e.getMessage());
            return false;
        }
    }
}
