package com.heytap.cloudkit.libsync.cloudswitch.bean;

import android.net.Uri;
import android.os.Handler;
import com.heytap.cloudkit.libsync.cloudswitch.config.CloudKitSwitchConfig;
import com.heytap.cloudkit.libsync.cloudswitch.datasource.CloudSwitchCacheDataSource;
import com.heytap.cloudkit.libsync.cloudswitch.datasource.GetSwitchCacheResult;
import com.heytap.cloudkit.libsync.cloudswitch.log.CloudSwitchLogger;
import com.oplus.aiunit.vision.tsb;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* loaded from: classes6.dex */
public abstract class CloudSyncSwitchObserver extends CloudSwitchObserver {
    private static final String TAG = "CloudSyncSwitchObserver";

    public CloudSyncSwitchObserver(Handler handler) {
        super(handler);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z, Uri uri) {
        onSyncSwitchChange(z, uri);
    }

    public abstract void onSyncSwitchChange(SwitchState switchState, boolean z);

    public void onSyncSwitchChange(boolean z, Uri uri) {
        GetSwitchCacheResult getSwitchCacheResult = CloudSwitchCacheDataSource.getSwitch(tsb.b, CloudKitSwitchConfig.getSyncSwitchName());
        if (!getSwitchCacheResult.isSuccess) {
            CloudSwitchLogger.e(TAG, "onSyncSwitchChange getSwitch fail uri:" + uri + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getSwitchCacheResult.errorMsg);
            return;
        }
        CloudSwitchState cloudSwitchState = getSwitchCacheResult.cloudSwitchState;
        if (cloudSwitchState != null) {
            CloudSwitchLogger.i(TAG, "onSyncSwitchChange notify success selfChange:" + z + ", uri:" + uri + ", " + cloudSwitchState);
            SwitchState switchState = SwitchState.getSwitchState(cloudSwitchState.switchState);
            if (switchState != null) {
                onSyncSwitchChange(switchState, CloudKitSwitchConfig.CLOUDKIT_SDK_SOURCE.equals(cloudSwitchState.getSource()));
                return;
            }
            return;
        }
        CloudSwitchLogger.i(TAG, "onSyncSwitchChange ignore cloudkit selfChange:" + z + ", uri:" + uri + ", cloudSwitchState is null");
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        onSyncSwitchChange(z, (Uri) null);
    }
}
