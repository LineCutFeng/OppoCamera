package com.heytap.cloudkit.libsync.cloudswitch.report;

import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSwitchState;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSwitchSyncType;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SetSwitchStateResult;
import com.heytap.cloudkit.libsync.cloudswitch.config.CloudKitSwitchConfig;
import com.heytap.cloudkit.libsync.cloudswitch.datasource.CloudSwitchCacheDataSource;
import com.heytap.cloudkit.libsync.cloudswitch.datasource.GetSwitchCacheResult;
import com.heytap.cloudkit.libsync.cloudswitch.datasource.http.CloudHttpSwitchRepository;
import com.heytap.cloudkit.libsync.cloudswitch.log.CloudSwitchLogger;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.e31;
import com.oplus.aiunit.vision.id3;
import com.oplus.aiunit.vision.jd3;
import com.oplus.aiunit.vision.kn3;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.xr3;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* loaded from: classes6.dex */
public class CloudSwitchReportManager implements kn3.a {
    private static final String TAG;
    private boolean isOnNetConnectedReport;

    /* loaded from: classes6.dex */
    public static class Holder {
        private static final CloudSwitchReportManager cloudSwitchReportManager = new CloudSwitchReportManager();

        private Holder() {
        }
    }

    public static CloudSwitchReportManager getInstance() {
        return Holder.cloudSwitchReportManager;
    }

    private void init() {
        kn3.a().f6388a.add(this);
    }

    public /* synthetic */ void lambda$reportUnSyncSwitch$1() {
        try {
            reportUnSyncSwitchImpl(false);
        } catch (Exception e) {
            CloudSwitchLogger.e(TAG, "reportUnSyncSwitch exception " + e.getMessage());
        }
    }

    private boolean needSyncSwitchReport() {
        if (!id3.a.f5451a.e()) {
            CloudSwitchLogger.w(TAG, "needSyncSwitchReport not login");
            return false;
        }
        int d = jd3.d(-1, CloudDataType.PRIVATE, CloudKitSwitchConfig.getSyncSwitchName());
        CloudSwitchLogger.i(TAG, "needSyncSwitchReport syncType:" + d);
        if (d == CloudSwitchSyncType.NO_SYNC.getSyncType()) {
            return true;
        }
        return false;
    }

    private void setSyncSwitchNeedReport(CloudSwitchState cloudSwitchState, CloudSwitchSyncType cloudSwitchSyncType) {
        try {
            if (CloudKitSwitchConfig.getSyncSwitchName().equals(cloudSwitchState.getSwitchName())) {
                jd3.i(cloudSwitchSyncType.getSyncType(), CloudDataType.PRIVATE, CloudKitSwitchConfig.getSyncSwitchName());
                CloudSwitchLogger.i(TAG, "setSyncSwitchNeedReport cloudSwitchSyncType:" + cloudSwitchSyncType.getSyncType() + " cloudSwitchState:" + cloudSwitchState);
            }
        } catch (Exception e) {
            CloudSwitchLogger.e(TAG, "setSyncSwitchNeedReport exception :" + e.getMessage());
        }
    }

    @Override // com.oplus.aiunit.vision.kn3.a
    public void onNetConnected() {
        if (this.isOnNetConnectedReport) {
            CloudSwitchLogger.i(TAG, "onNetConnected reportUnSyncSwitchImpl");
            reportUnSyncSwitchImpl(true);
            this.isOnNetConnectedReport = false;
        }
    }

    public void report(CloudSwitchState cloudSwitchState) {
        dv3.e(new xr3(0, this, cloudSwitchState));
    }

    /* renamed from: reportImpl */
    public synchronized void lambda$report$0(CloudSwitchState cloudSwitchState) {
        CloudSwitchLogger.i(TAG, "reportImpl start " + cloudSwitchState);
        setSyncSwitchNeedReport(cloudSwitchState, CloudSwitchSyncType.NO_SYNC);
        SetSwitchStateResult uploadSwitchState = CloudHttpSwitchRepository.uploadSwitchState(cloudSwitchState);
        if (uploadSwitchState.getCloudKitError().isSuccess()) {
            CloudSwitchLogger.i(TAG, "reportImpl success " + cloudSwitchState);
            setSyncSwitchNeedReport(cloudSwitchState, CloudSwitchSyncType.SYNCED);
        } else {
            CloudSwitchLogger.e(TAG, "reportImpl error " + uploadSwitchState.getCloudKitError() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + cloudSwitchState);
        }
    }

    public void reportUnSyncSwitch() {
        dv3.e(new e31(this, 1));
    }

    public synchronized void reportUnSyncSwitchImpl(boolean z) {
        if (!z) {
            if (!needSyncSwitchReport()) {
                CloudSwitchLogger.i(TAG, "reportUnSyncSwitch no need report ");
                return;
            }
        }
        GetSwitchCacheResult getSwitchCacheResult = CloudSwitchCacheDataSource.getSwitch(tsb.b, CloudKitSwitchConfig.getSyncSwitchName());
        if (!getSwitchCacheResult.isSuccess) {
            CloudSwitchLogger.e(TAG, "reportUnSyncSwitches getSwitchCacheResult fail " + getSwitchCacheResult.errorMsg);
            return;
        }
        CloudSwitchState cloudSwitchState = getSwitchCacheResult.cloudSwitchState;
        if (cloudSwitchState == null) {
            CloudSwitchLogger.e(TAG, "reportUnSyncSwitches cloudSwitchState is null ");
        } else {
            lambda$report$0(cloudSwitchState);
        }
    }

    private CloudSwitchReportManager() {
        this.isOnNetConnectedReport = true;
        init();
    }

    @Override // com.oplus.aiunit.vision.kn3.a
    public void onNetChange(int i) {
    }
}
