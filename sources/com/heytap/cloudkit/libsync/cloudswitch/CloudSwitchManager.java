package com.heytap.cloudkit.libsync.cloudswitch;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.util.ArrayMap;
import androidx.annotation.NonNull;
import androidx.annotation.WorkerThread;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudBizError;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSwitchState;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSyncState;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSyncSwitchObserver;
import com.heytap.cloudkit.libsync.cloudswitch.bean.GetLastSyncTimeResult;
import com.heytap.cloudkit.libsync.cloudswitch.bean.GetSyncStateResult;
import com.heytap.cloudkit.libsync.cloudswitch.bean.GetSyncSwitchResult;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchState;
import com.heytap.cloudkit.libsync.cloudswitch.compat.CloudKitSwitchCompatUtil;
import com.heytap.cloudkit.libsync.cloudswitch.compat.ICloudOldSwitchCompat;
import com.heytap.cloudkit.libsync.cloudswitch.config.CloudKitSwitchConfig;
import com.heytap.cloudkit.libsync.cloudswitch.datasource.CloudSwitchCacheDataSource;
import com.heytap.cloudkit.libsync.cloudswitch.datasource.GetLastSyncTimeCacheResult;
import com.heytap.cloudkit.libsync.cloudswitch.datasource.GetSwitchCacheResult;
import com.heytap.cloudkit.libsync.cloudswitch.datasource.GetSyncStateCacheResult;
import com.heytap.cloudkit.libsync.cloudswitch.log.CloudSwitchLogger;
import com.heytap.cloudkit.libsync.cloudswitch.report.CloudSwitchReportManager;
import com.oplus.aiunit.vision.af3;
import com.oplus.aiunit.vision.c31;
import com.oplus.aiunit.vision.de3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.fv3;
import com.oplus.aiunit.vision.id3;
import com.oplus.aiunit.vision.pkl;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.w6a;
import com.oplus.aiunit.vision.wr3;
import com.oplus.aiunit.vision.zm7;

/* loaded from: classes6.dex */
public class CloudSwitchManager {
    private static final String TAG;
    private volatile GetAppSettingResult cacheSwitchResult;

    /* loaded from: classes6.dex */
    public class GetAppSettingResult {
        public boolean isSuccess;
        public Integer switchState;

        public GetAppSettingResult(boolean z, Integer num) {
            CloudSwitchManager.this = r1;
            this.isSuccess = z;
            this.switchState = num;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("GetAppSettingResult{isSuccess=");
            sb.append(this.isSuccess);
            sb.append(", switchState=");
            return wr3.b(sb, this.switchState, '}');
        }
    }

    /* loaded from: classes6.dex */
    public static class Holder {
        private static final CloudSwitchManager sInstance = new CloudSwitchManager();

        private Holder() {
        }
    }

    public void createOrUpdateCacheSwitchResult(SwitchState switchState, String str) {
        if (this.cacheSwitchResult == null) {
            lambda$initSwitchState$0();
        } else if (switchState != null) {
            this.cacheSwitchResult.switchState = Integer.valueOf(switchState.state);
        }
        if (this.cacheSwitchResult != null) {
            StringBuilder b = zm7.b(str, ", cacheSwitchResult.switchState = ");
            b.append(this.cacheSwitchResult.switchState);
            CloudSwitchLogger.w(TAG, b.toString());
        }
    }

    @WorkerThread
    /* renamed from: getAppSettingSyncSwitch */
    public void lambda$initSwitchState$0() {
        Context context = tsb.b;
        if (CloudKitSwitchCompatUtil.isSupportSwitch(context).isSuccess()) {
            GetSwitchCacheResult getSwitchCacheResult = CloudSwitchCacheDataSource.getSwitch(context, CloudKitSwitchConfig.getSyncSwitchName());
            if (getSwitchCacheResult.isSuccess) {
                CloudSwitchState cloudSwitchState = getSwitchCacheResult.cloudSwitchState;
                if (cloudSwitchState == null) {
                    this.cacheSwitchResult = new GetAppSettingResult(true, null);
                } else {
                    this.cacheSwitchResult = new GetAppSettingResult(true, Integer.valueOf(cloudSwitchState.getSwitchState()));
                }
            } else {
                el3.h(TAG, "getAppSettingSyncSwitch error" + getSwitchCacheResult.errorMsg);
                this.cacheSwitchResult = new GetAppSettingResult(false, null);
            }
        } else {
            el3.h(TAG, "getAppSettingSyncSwitch is not isSupportSwitch");
            this.cacheSwitchResult = new GetAppSettingResult(false, null);
        }
        el3.h(TAG, "cacheSwitchResult:" + this.cacheSwitchResult);
    }

    public static CloudSwitchManager getInstance() {
        return Holder.sInstance;
    }

    private int queryCloudOldSwitchCompat(Context context, @NonNull ICloudOldSwitchCompat iCloudOldSwitchCompat) {
        if (!CloudDeviceInfoUtil.isCloudAppInstall(context)) {
            CloudSwitchLogger.w(TAG, "queryCloudOldSwitchCompat CloudAppInstall not install ");
            return SwitchState.CLOSE.state;
        }
        int oldSyncSwitchState = iCloudOldSwitchCompat.getOldSyncSwitchState(context);
        int i = SwitchState.CLOSE.state;
        if (oldSyncSwitchState >= i) {
            return oldSyncSwitchState;
        }
        CloudSwitchLogger.w(TAG, "queryCloudOldSwitchCompat switchState illegal switchState:" + i);
        return i;
    }

    @WorkerThread
    public synchronized GetLastSyncTimeResult getLastSyncTime() {
        if (!id3.a.f5451a.e()) {
            CloudSwitchLogger.e(TAG, "getLastSyncTime not login");
            return new GetLastSyncTimeResult(CloudKitError.NO_ERROR, 0);
        }
        Context context = tsb.b;
        CloudKitError isSupportSwitch = CloudKitSwitchCompatUtil.isSupportSwitch(context);
        if (!isSupportSwitch.isSuccess()) {
            return new GetLastSyncTimeResult(isSupportSwitch);
        }
        GetLastSyncTimeCacheResult lastSyncTime = CloudSwitchCacheDataSource.getLastSyncTime(context, CloudKitSwitchConfig.getLastSyncTimeKey());
        if (!lastSyncTime.isSuccess) {
            return new GetLastSyncTimeResult(CloudKitError.createByFormat(CloudKitError.GET_LAST_SYNC_TIME_FAIL, lastSyncTime.errorMsg));
        }
        return new GetLastSyncTimeResult(CloudKitError.NO_ERROR, lastSyncTime.lastSyncTime);
    }

    @WorkerThread
    public synchronized GetSyncStateResult getSyncState() {
        if (!id3.a.f5451a.e()) {
            CloudSwitchLogger.e(TAG, "getSyncState not login");
            return new GetSyncStateResult(CloudKitError.NO_ERROR, CloudSyncState.DEFAULT.state);
        }
        Context context = tsb.b;
        CloudKitError isSupportSwitch = CloudKitSwitchCompatUtil.isSupportSwitch(context);
        if (!isSupportSwitch.isSuccess()) {
            return new GetSyncStateResult(isSupportSwitch);
        }
        GetSyncStateCacheResult syncState = CloudSwitchCacheDataSource.getSyncState(context, CloudKitSwitchConfig.getSyncStateKey());
        if (!syncState.isSuccess) {
            return new GetSyncStateResult(CloudKitError.createByFormat(CloudKitError.GET_SYNC_STATE_FAIL, syncState.errorMsg));
        }
        return new GetSyncStateResult(CloudKitError.NO_ERROR, syncState.cloudSyncState.state);
    }

    @WorkerThread
    public synchronized GetSyncSwitchResult getSyncSwitchCompat() {
        int i;
        Context context = tsb.b;
        CloudKitError isSupportSwitch = CloudKitSwitchCompatUtil.isSupportSwitch(context);
        if (!isSupportSwitch.isSuccess()) {
            if (isSupportSwitch.getBizErrorCode() != CloudBizError.SWITCH_NOT_SUPPORT.getCode() || CloudKitSwitchCompatUtil.getCloudOldSwitchCompat() == null) {
                CloudSwitchLogger.e(TAG, "getSyncSwitchCompat error " + isSupportSwitch);
            } else {
                CloudSwitchLogger.w(TAG, "getSyncSwitchCompat fail " + isSupportSwitch);
                int oldSyncSwitchState = CloudKitSwitchCompatUtil.getCloudOldSwitchCompat().getOldSyncSwitchState(context);
                CloudSwitchLogger.i(TAG, "getSyncSwitchCompat try getOldSyncSwitchState:" + oldSyncSwitchState);
                if (oldSyncSwitchState >= SwitchState.CLOSE.state) {
                    return new GetSyncSwitchResult(CloudKitError.NO_ERROR, oldSyncSwitchState);
                }
            }
            return new GetSyncSwitchResult(isSupportSwitch);
        }
        GetSwitchCacheResult getSwitchCacheResult = CloudSwitchCacheDataSource.getSwitch(context, CloudKitSwitchConfig.getSyncSwitchName());
        if (!getSwitchCacheResult.isSuccess) {
            return new GetSyncSwitchResult(CloudKitError.createByFormat(CloudKitError.SWITCH_GET_SWITCH_FAIL, getSwitchCacheResult.errorMsg));
        }
        CloudSwitchState cloudSwitchState = getSwitchCacheResult.cloudSwitchState;
        GetSyncSwitchResult getSyncSwitchResult = new GetSyncSwitchResult(CloudKitError.NO_ERROR);
        if (cloudSwitchState != null || CloudKitSwitchCompatUtil.getCloudOldSwitchCompat() == null || Build.VERSION.SDK_INT > 34) {
            CloudSwitchLogger.i(TAG, "getSyncSwitchCompat success " + cloudSwitchState);
            if (cloudSwitchState == null) {
                i = SwitchState.CLOSE.state;
            } else {
                i = cloudSwitchState.getSwitchState();
            }
            getSyncSwitchResult.switchState = i;
        } else {
            int queryCloudOldSwitchCompat = queryCloudOldSwitchCompat(context, CloudKitSwitchCompatUtil.getCloudOldSwitchCompat());
            getSyncSwitchResult.switchState = queryCloudOldSwitchCompat;
            CloudSwitchLogger.i(TAG, "getSyncSwitchCompat null try getCloudOldSwitchCompat switchState:" + queryCloudOldSwitchCompat);
        }
        return getSyncSwitchResult;
    }

    public void initSwitchState() {
        Handler handler = new Handler(de3.a("CloudSwitch").getLooper());
        handler.post(new c31(this, 2));
        getInstance().registerSyncSwitchObserver(tsb.b, new CloudSyncSwitchObserver(handler) { // from class: com.heytap.cloudkit.libsync.cloudswitch.CloudSwitchManager.1
            @Override // com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSyncSwitchObserver
            public void onSyncSwitchChange(SwitchState switchState, boolean z) {
                el3.h(CloudSwitchManager.TAG, "switchState:" + switchState + " isChangeBySdk:" + z);
                CloudSwitchManager.this.createOrUpdateCacheSwitchResult(switchState, "onSyncSwitchChange()");
            }
        });
        pkl.a.f8545a.f8544a = new w6a() { // from class: com.heytap.cloudkit.libsync.cloudswitch.CloudSwitchManager.2
            @Override // com.oplus.aiunit.vision.w6a
            public ArrayMap<String, Integer> getSwitchMap() {
                CloudSwitchManager.this.createOrUpdateCacheSwitchResult(null, "getSwitchMap()");
                if (CloudSwitchManager.this.cacheSwitchResult.switchState == null) {
                    return null;
                }
                ArrayMap<String, Integer> arrayMap = new ArrayMap<>();
                arrayMap.put(CloudKitSwitchConfig.getSyncSwitchName(), CloudSwitchManager.this.cacheSwitchResult.switchState);
                return arrayMap;
            }

            @Override // com.oplus.aiunit.vision.w6a
            public boolean isSwitchClose() {
                ArrayMap<String, Integer> switchMap = getSwitchMap();
                if (switchMap == null || switchMap.isEmpty() || switchMap.get(CloudKitSwitchConfig.getSyncSwitchName()).intValue() != SwitchState.CLOSE.state) {
                    return false;
                }
                return true;
            }
        };
    }

    @WorkerThread
    public boolean registerSyncSwitchObserver(Context context, CloudSyncSwitchObserver cloudSyncSwitchObserver) {
        CloudKitError isSupportSwitch = CloudKitSwitchCompatUtil.isSupportSwitch(context);
        if (isSupportSwitch.isSuccess()) {
            return CloudSwitchCacheDataSource.registerSwitchObserver(context, CloudKitSwitchConfig.getSyncSwitchName(), cloudSyncSwitchObserver);
        }
        CloudSwitchLogger.e(TAG, "registerSyncSwitchObserver fail , because not support " + isSupportSwitch);
        return false;
    }

    @WorkerThread
    public synchronized CloudKitError setSyncState(CloudSyncState cloudSyncState) {
        Context context = tsb.b;
        CloudKitError isSupportSwitch = CloudKitSwitchCompatUtil.isSupportSwitch(context);
        if (!isSupportSwitch.isSuccess()) {
            CloudSwitchLogger.e(TAG, "setSyncState error cloudSyncState:" + cloudSyncState.state + ", getCloudVersionResult:" + isSupportSwitch);
            return isSupportSwitch;
        } else if (!CloudSwitchCacheDataSource.setSyncState(context, CloudKitSwitchConfig.getSyncStateKey(), cloudSyncState)) {
            CloudSwitchLogger.i(TAG, "setSyncState fail  " + cloudSyncState);
            return CloudKitError.SET_SYNC_STATE_FAIL;
        } else {
            if (cloudSyncState != CloudSyncState.DEFAULT) {
                long currentTimeMillis = System.currentTimeMillis();
                if (!CloudSwitchCacheDataSource.setLastSyncTime(context, CloudKitSwitchConfig.getLastSyncTimeKey(), currentTimeMillis)) {
                    CloudSwitchLogger.i(TAG, "setLastSyncTime fail  " + currentTimeMillis);
                    return CloudKitError.SET_LAST_SYNC_TIME_FAIL;
                }
            } else {
                CloudSwitchCacheDataSource.setLastSyncTime(context, CloudKitSwitchConfig.getLastSyncTimeKey(), 0);
            }
            return CloudKitError.NO_ERROR;
        }
    }

    @WorkerThread
    public CloudKitError setSyncSwitch(SwitchState switchState, boolean z) {
        if (z) {
            af3.a(true);
        }
        return setSyncSwitch(CloudKitSwitchConfig.getSyncSwitchName(), switchState, z);
    }

    @WorkerThread
    public boolean unRegisterSwitchObserver(Context context, CloudSyncSwitchObserver cloudSyncSwitchObserver) {
        CloudKitError isSupportSwitch = CloudKitSwitchCompatUtil.isSupportSwitch(context);
        if (isSupportSwitch.isSuccess()) {
            return CloudSwitchCacheDataSource.unRegisterSwitchObserver(context, cloudSyncSwitchObserver);
        }
        CloudSwitchLogger.e(TAG, "unRegisterSwitchObserver fail , because not support " + isSupportSwitch);
        return false;
    }

    private CloudSwitchManager() {
    }

    @WorkerThread
    private synchronized CloudKitError setSyncSwitch(String str, SwitchState switchState, boolean z) {
        int i = switchState.state;
        Context context = tsb.b;
        CloudKitError isSupportSwitch = CloudKitSwitchCompatUtil.isSupportSwitch(context);
        if (!isSupportSwitch.isSuccess()) {
            CloudSwitchLogger.e(TAG, "setSyncSwitch error name: " + str + ", " + switchState.state + ", getCloudVersionResult:" + isSupportSwitch);
            return isSupportSwitch;
        }
        GetSwitchCacheResult getSwitchCacheResult = CloudSwitchCacheDataSource.getSwitch(context, str);
        CloudSwitchState cloudSwitchState = getSwitchCacheResult.cloudSwitchState;
        if (cloudSwitchState == null || cloudSwitchState.getSwitchState() != i) {
            CloudSwitchState cloudSwitchState2 = new CloudSwitchState();
            cloudSwitchState2.setSwitchName(str);
            cloudSwitchState2.setSwitchState(i);
            cloudSwitchState2.setSwitchUpdateTime(fv3.a());
            if (!CloudSwitchCacheDataSource.setSwitch(context, cloudSwitchState2)) {
                CloudSwitchLogger.i(TAG, "setSyncSwitch fail name: " + str + ", " + cloudSwitchState2);
                return CloudKitError.SET_SWITCH_FAIL;
            }
            CloudSwitchLogger.i(TAG, "setSyncSwitch success name: " + str + ", isReport:" + z + ", " + cloudSwitchState2);
            createOrUpdateCacheSwitchResult(switchState, "setSyncSwitch()");
            if (z) {
                CloudSwitchReportManager.getInstance().report(cloudSwitchState2);
            }
            return CloudKitError.NO_ERROR;
        }
        CloudSwitchLogger.w(TAG, "setSyncSwitch duplication preSwitchCache:" + getSwitchCacheResult.cloudSwitchState + ", ignore switchState:" + switchState);
        return CloudKitError.createSuccess("no need set, duplication state");
    }
}
