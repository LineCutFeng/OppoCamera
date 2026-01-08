package com.heytap.cloudkit.libsync.service;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.os.Process;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libcommon.netrequest.interceptor.a;
import com.heytap.cloudkit.libsync.bean.CloudApplySpaceRequest;
import com.heytap.cloudkit.libsync.bean.CloudApplySpaceResult;
import com.heytap.cloudkit.libsync.helper.CloudClearDataHelper;
import com.heytap.cloudkit.libsync.init.CloudInitManager;
import com.heytap.cloudkit.libsync.io.CloudIOConfig;
import com.heytap.cloudkit.libsync.io.CloudIOFileListener;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.CloudIOManager;
import com.heytap.cloudkit.libsync.io.limit.CloudSpeedLimitController;
import com.heytap.cloudkit.libsync.io.scheduler.CloudIOScheduler;
import com.heytap.cloudkit.libsync.io.scheduler.CloudRepeatTransferInterceptor;
import com.heytap.cloudkit.libsync.io.transfer.upload.CloudSpaceController;
import com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncMgr;
import com.heytap.cloudkit.libsync.metadata.track.CloudMetaDataTrack;
import com.heytap.cloudkit.libsync.service.ICloudSyncInterface;
import com.heytap.cloudkit.libsync.space.CloudInfoQueryUtil;
import com.oplus.aiunit.vision.af3;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.vf3;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.yxh;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.List;

/* loaded from: classes6.dex */
public class CloudSyncService extends Service {
    public static final String BUNDLE_KEY_CLEAR_USERDATA = "key_clear_userdata";
    public static final String BUNDLE_KEY_ENABLE_NET_REQUEST = "key_enable_request";
    private static final String LOG_LIMIT_ERROR_CODE = " limitErrorCode:";
    private static final String LOG_TAG_CLOUD_DATA_TYPE = ", cloudDataType:";
    private static final String LOG_TAG_METADATA_TOTAL_COUNT = ", metaDataTotalCount:";
    private static final String LOG_TAG_STOP_TYPE = "stopType = %s, bizSubErrorCode = %s";
    private static final String LOG_TAG_ZONE = ", zone:";
    private static final String TAG = "SyncServ";
    private boolean isNeedClear = false;
    private ICloudSyncInterface.Stub mStub = new ICloudSyncInterface.Stub() { // from class: com.heytap.cloudkit.libsync.service.CloudSyncService.1
        /* access modifiers changed from: private */
        public static /* synthetic */ void lambda$applySpace$0(ICloudApplySpaceInterface iCloudApplySpaceInterface, String str, CloudApplySpaceResult cloudApplySpaceResult) {
            try {
                iCloudApplySpaceInterface.onResult(str, cloudApplySpaceResult);
            } catch (RemoteException e) {
                CloudIOLogger.e(CloudSyncService.TAG, "applySpace failed " + e.getMessage());
            }
        }

        /* access modifiers changed from: private */
        public static /* synthetic */ void lambda$queryTransferFilesLimited$1(ICloudQueryIOInterface iCloudQueryIOInterface, String str, CloudKitError cloudKitError, List list) {
            try {
                iCloudQueryIOInterface.onResult(str, cloudKitError, list);
            } catch (RemoteException e) {
                el3.b(CloudSyncService.TAG, "queryTransferFilesLimited onResult error " + e.getMessage());
            }
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void applySpace(String str, String str2, CloudDataType cloudDataType, CloudApplySpaceRequest cloudApplySpaceRequest, ICloudApplySpaceInterface iCloudApplySpaceInterface) {
            StringBuilder a2 = xdo.a("requestId:", str, ", module:", str2, ", SpaceRequestID:");
            a2.append(cloudApplySpaceRequest.requestId);
            CloudIOLogger.i(CloudSyncService.TAG, a2.toString());
            CloudSpaceController.applySpace(str2, cloudDataType, cloudApplySpaceRequest, new a(iCloudApplySpaceInterface, str));
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void cancelIOSpeedLimiter() {
            CloudIOLogger.i(CloudSyncService.TAG, "setIOSpeedLimiter cancelIOSpeedLimiter");
            CloudIOConfig.setSelfMinUpSpeed(0.0d);
            CloudIOConfig.setSelfMinDownSpeed(0.0d);
            CloudSpeedLimitController.getInstance().cancelAppSpeedLimiter();
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void clearSysVersion(String str, String str2, CloudDataType cloudDataType) {
            StringBuilder a2 = xdo.a("clearSysVersion module:", str, CloudSyncService.LOG_TAG_ZONE, str2, CloudSyncService.LOG_TAG_CLOUD_DATA_TYPE);
            a2.append(cloudDataType);
            el3.d(CloudSyncService.TAG, a2.toString());
            CloudMetaDataSyncMgr.clearSysVersion(str, str2, cloudDataType);
            CloudMetaDataTrack.clearSysVersionStubService("CloudSyncService.clearSysVersion", cloudDataType.getType());
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void clearSysVersionByDataType(CloudDataType cloudDataType) {
            el3.d(CloudSyncService.TAG, "clearSysVersionByDataType cloudDataType:" + cloudDataType);
            CloudMetaDataSyncMgr.clearSysVersionByDataType(cloudDataType);
            CloudMetaDataTrack.clearSysVersionStubService("CloudSyncService.clearSysVersionByDataType", cloudDataType.getType());
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void clearSysVersionByModule(String str, CloudDataType cloudDataType) {
            el3.d(CloudSyncService.TAG, "clearSysVersionByModule module:" + str + CloudSyncService.LOG_TAG_CLOUD_DATA_TYPE + cloudDataType);
            CloudMetaDataSyncMgr.clearSysVersionByModule(str, cloudDataType);
            CloudMetaDataTrack.clearSysVersionStubService("CloudSyncService.clearSysVersionByModule", cloudDataType.getType());
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void clearUserStatus() {
            CloudClearDataHelper.clearUserDataInService();
            CloudInitManager.requestLogout();
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void completeRecoveryMetaData(String str, String str2, boolean z, CloudDataType cloudDataType, long j) {
            StringBuilder a2 = xdo.a("completeRecoveryMetaData module:", str, CloudSyncService.LOG_TAG_ZONE, str2, ", isSuccess:");
            a2.append(z);
            a2.append(CloudSyncService.LOG_TAG_CLOUD_DATA_TYPE);
            a2.append(cloudDataType);
            a2.append(CloudSyncService.LOG_TAG_METADATA_TOTAL_COUNT);
            a2.append(j);
            el3.d(CloudSyncService.TAG, a2.toString());
            CloudMetaDataSyncMgr.completeRecovery(str, str2, z, cloudDataType, j);
            CloudMetaDataTrack.completeRecoveryMetaDataStubService("CloudSyncService.completeRecoveryMetaData", z, cloudDataType.getType());
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteAllTransferFiles() {
            CloudIOLogger.i(CloudSyncService.TAG, "deleteAllTransferFiles");
            CloudIOManager.deleteAllTransferFiles();
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteMetaDataBackupResponseFile(CloudDataType cloudDataType, String str, String str2) {
            el3.d(CloudSyncService.TAG, "deleteMetaDataBackupResponseFile");
            CloudMetaDataSyncMgr.deleteBackupResponseFile(cloudDataType, str, str2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteMetaDataRecoveryResponseFile(CloudDataType cloudDataType, String str, String str2) {
            el3.d(CloudSyncService.TAG, "deleteMetaDataRecoveryResponseFile");
            CloudMetaDataSyncMgr.deleteRecoveryResponseFile(cloudDataType, str, str2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteRepeatRecords(CloudDataType cloudDataType) {
            CloudIOLogger.i(CloudSyncService.TAG, "deleteRepeatRecords cloudDataType:" + cloudDataType);
            CloudRepeatTransferInterceptor.removeRecords(cloudDataType);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteTransferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
            CloudIOLogger.i(CloudSyncService.TAG, "deleteTransferFile " + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
            CloudIOManager.deleteTransferFile(cloudIOFile, cloudDataType);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteTransferFilesByDataType(CloudDataType cloudDataType) {
            CloudIOLogger.i(CloudSyncService.TAG, "deleteTransferFilesByDataType " + cloudDataType);
            CloudIOManager.deleteByDataType(cloudDataType);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteTransferFilesByModule(String str) {
            CloudIOLogger.i(CloudSyncService.TAG, "deleteTransferFilesByModule module:" + str);
            CloudIOManager.deleteTransferFileByModuleZone(str);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void deleteTransferFilesByModuleZone(String str, String str2) {
            CloudIOLogger.i(CloudSyncService.TAG, "deleteTransferFilesByModule module:" + str + CloudSyncService.LOG_TAG_ZONE + str2);
            CloudIOManager.deleteTransferFileByModuleZone(str, str2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void getCloudSpaceInfo(ICloudSpaceInfoInterface iCloudSpaceInfoInterface) {
            CloudInfoQueryUtil.requestCloudSpaceInfo(iCloudSpaceInfoInterface);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public CloudMetaDataServerCount getMetaDataServerCount(String str, String str2, String str3, CloudDataType cloudDataType, int i) {
            el3.d(CloudSyncService.TAG, String.format("getMetaDataServerCount, module = %s, zone = %s, requestSource = %s, cloudDataType = %s, recordTypeVersion = %s", str, str2, str3, cloudDataType, Integer.valueOf(i)));
            return CloudMetaDataSyncMgr.getServerCount(str, str2, str3, cloudDataType, i);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public int getProcessId() {
            return Process.myPid();
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void initCloud(String str, String str2) {
            el3.d(CloudSyncService.TAG, "initCloud  + pid:" + Process.myPid() + ", isClearUserData: " + CloudSyncService.this.isNeedClear);
            CloudIOManager.deleteExpireData();
            if (CloudSyncService.this.isNeedClear) {
                CloudClearDataHelper.clearUserDataInService();
                CloudSyncService.this.isNeedClear = false;
            }
            tsb.d = str2;
            a.g = str;
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void queryTransferFilesLimited(String str, String str2, CloudDataType cloudDataType, ICloudQueryIOInterface iCloudQueryIOInterface) {
            CloudIOScheduler.getInstance().query(str2, cloudDataType, 50, new b(iCloudQueryIOInterface, str));
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void registerPush(String str) {
            el3.d(CloudSyncService.TAG, "registerPush: " + str);
            tsb.d = str;
            CloudInitManager.requestInitOnPush();
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setAppLifeCycleState(int i) {
            vf3.e = i;
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setEnableRequest(boolean z) {
            af3.a(z);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setForceSyncMark(boolean z) {
            vf3.f = z;
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setIOSpeedLimiter(double d, double d2, double d3) {
            CloudIOLogger.i(CloudSyncService.TAG, "setIOSpeedLimiter limitPercent:" + d + ", minDownSpeed:" + d2 + ", minUpSpeed:" + d3);
            CloudIOConfig.setSelfMinDownSpeed(d2);
            CloudIOConfig.setSelfMinUpSpeed(d3);
            CloudSpeedLimitController.getInstance().setAppSpeedLimiter(d);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setParallelFileCount(int i) {
            CloudIOLogger.i(CloudSyncService.TAG, "setParallelFileCount parallelFileCount:" + i);
            tsb.c.setParallelFileCount(i);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setParallelSliceCount(int i) {
            CloudIOLogger.i(CloudSyncService.TAG, "setParallelSliceCount parallelSliceCount:" + i);
            tsb.c.setParallelSliceCount(i);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void setTraceId(String str) {
            vf3.c = str;
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void startBackupMetaData(String str, String str2, String str3, CloudDataType cloudDataType, int i, String str4, ICloudBackupMetaDataInterface iCloudBackupMetaDataInterface) {
            el3.g(tsb.b);
            el3.d(CloudSyncService.TAG, "startBackupMetaData");
            CloudMetaDataSyncMgr.startBackup(str, str2, str3, cloudDataType, i, str4, iCloudBackupMetaDataInterface);
            CloudMetaDataTrack.startBackupMetaDataStubService(str, "CloudSyncService.startBackupMetaData", str3, cloudDataType.getType(), str4);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void startRecoveryMetaData(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudRecoveryMetaDataInterface iCloudRecoveryMetaDataInterface) {
            el3.g(tsb.b);
            el3.d(CloudSyncService.TAG, "startRecoveryMetaData");
            CloudMetaDataSyncMgr.startRecovery(str, str2, str3, cloudDataType, i, iCloudRecoveryMetaDataInterface);
            CloudMetaDataTrack.startRecoveryMetaDataStubService(str, "CloudSyncService.startRecoveryMetaData", str3, cloudDataType.getType());
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopAllBackupAndRecoveryMetaData(int i, int i2) {
            el3.d(CloudSyncService.TAG, String.format("stopAllBackupAndRecoveryMetaData, stopType = %s, bizSubErrorCode = %s", Integer.valueOf(i), Integer.valueOf(i2)));
            CloudMetaDataSyncMgr.stopAllBackupAndRecovery(i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopAllBackupMetaData(int i, int i2) {
            el3.d(CloudSyncService.TAG, String.format("stopAllBackupMetaData, stopType = %s, bizSubErrorCode = %s", Integer.valueOf(i), Integer.valueOf(i2)));
            CloudMetaDataSyncMgr.stopAllBackup(i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopAllRecoveryMetaData(int i, int i2) {
            el3.d(CloudSyncService.TAG, String.format("stopAllRecoveryMetaData, stopType = %s, bizSubErrorCode = %s", Integer.valueOf(i), Integer.valueOf(i2)));
            CloudMetaDataSyncMgr.stopAllRecovery(i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopAllTransferFiles(int i, int i2) {
            CloudIOLogger.i(CloudSyncService.TAG, "stopAll stopType:" + i + ", limitErrorCode:" + i2);
            CloudIOManager.stopAllTransferFiles(i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopBackupMetaData(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
            el3.d(CloudSyncService.TAG, String.format("stopBackupMetaData, cloudDataType = %s, module = %s, zone = %s, stopType = %s, bizSubErrorCode = %s", cloudDataType, str, str2, Integer.valueOf(i), Integer.valueOf(i2)));
            CloudMetaDataSyncMgr.stopBackup(cloudDataType, str, str2, i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopBackupMetaDataByDataType(CloudDataType cloudDataType, int i, int i2) {
            el3.d(CloudSyncService.TAG, String.format("stopBackupMetaDataByDataType, cloudDataType = %s, stopType = %s, bizSubErrorCode = %s", cloudDataType, Integer.valueOf(i), Integer.valueOf(i2)));
            CloudMetaDataSyncMgr.stopBackupByDataType(cloudDataType, i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopBackupMetaDataByModule(CloudDataType cloudDataType, String str, int i, int i2) {
            el3.d(CloudSyncService.TAG, String.format("stopBackupMetaDataByModule, cloudDataType = %s, module = %s, stopType = %s, bizSubErrorCode = %s", cloudDataType, str, Integer.valueOf(i), Integer.valueOf(i2)));
            CloudMetaDataSyncMgr.stopBackupByModule(cloudDataType, str, i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopRecoveryMetaData(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
            el3.d(CloudSyncService.TAG, String.format("stopRecoveryMetaData, cloudDataType = %s, module = %s, zone = %s, stopType = %s, bizSubErrorCode = %s", cloudDataType, str, str2, Integer.valueOf(i), Integer.valueOf(i2)));
            CloudMetaDataSyncMgr.stopRecovery(cloudDataType, str, str2, i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopRecoveryMetaDataByDataType(CloudDataType cloudDataType, int i, int i2) {
            el3.d(CloudSyncService.TAG, String.format("stopRecoveryMetaDataByDataType, cloudDataType = %s, stopType = %s, bizSubErrorCode = %s", cloudDataType, Integer.valueOf(i), Integer.valueOf(i2)));
            CloudMetaDataSyncMgr.stopRecoveryByDataType(cloudDataType, i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopRecoveryMetaDataByModule(CloudDataType cloudDataType, String str, int i, int i2) {
            el3.d(CloudSyncService.TAG, String.format("stopRecoveryMetaDataByModule, cloudDataType = %s, module = %s, stopType = %s, bizSubErrorCode = %s", cloudDataType, str, Integer.valueOf(i), Integer.valueOf(i2)));
            CloudMetaDataSyncMgr.stopRecoveryByModule(cloudDataType, str, i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopTransferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType, int i, int i2) {
            CloudIOLogger.i(CloudSyncService.TAG, "stop stopType:" + i + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + cloudDataType + CloudSyncService.LOG_LIMIT_ERROR_CODE + i2 + ", " + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
            CloudIOManager.stopTransferFile(cloudIOFile, cloudDataType, i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopTransferFilesByDataType(CloudDataType cloudDataType, int i, int i2) {
            StringBuilder a2 = bl2.a("stopTransferFilesByDataType stopType:", i, ", limitErrorCode:", i2, CloudSyncService.LOG_TAG_CLOUD_DATA_TYPE);
            a2.append(cloudDataType);
            CloudIOLogger.i(CloudSyncService.TAG, a2.toString());
            CloudIOManager.stopTransferFilesByDataType(cloudDataType, i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopTransferFilesByModule(String str, int i, int i2) {
            StringBuilder a2 = bl2.a("stopByModule stopType:", i, CloudSyncService.LOG_LIMIT_ERROR_CODE, i2, ", module:");
            a2.append(str);
            CloudIOLogger.i(CloudSyncService.TAG, a2.toString());
            CloudIOManager.stopTransferFilesByModule(str, i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void stopTransferFilesByModuleZone(String str, String str2, int i, int i2) {
            k90.b(bl2.a("stopTransferFilesByModuleZone stopType:", i, CloudSyncService.LOG_LIMIT_ERROR_CODE, i2, ", module:"), str, CloudSyncService.TAG);
            CloudIOManager.stopTransferFilesByModuleZone(str, str2, i, i2);
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudSyncInterface
        public void transferFile(final String str, CloudIOFile cloudIOFile, final CloudDataType cloudDataType, final ICloudIOFileInterface iCloudIOFileInterface) {
            el3.g(tsb.b);
            el3.d(CloudSyncService.TAG, "transferFile requestId:" + str + " cloudIOFileInterface:" + iCloudIOFileInterface + ", remoteBinder:" + iCloudIOFileInterface.asBinder() + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
            CloudIOManager.transferFile(cloudIOFile, cloudDataType, new CloudIOFileListener() { // from class: com.heytap.cloudkit.libsync.service.CloudSyncService.1.1
                @Override // com.heytap.cloudkit.libsync.io.CloudIOFileListener
                public void onFinish(CloudIOFile cloudIOFile2, CloudDataType cloudDataType2, CloudKitError cloudKitError) {
                    el3.d(CloudSyncService.TAG, "onFinish requestId:" + str + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile2));
                    try {
                        iCloudIOFileInterface.onFinish(str, cloudIOFile2, cloudDataType2, cloudKitError);
                    } catch (RemoteException e) {
                        el3.b(CloudSyncService.TAG, "onFinish exception " + e.getMessage() + ", " + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile2));
                    }
                }

                @Override // com.heytap.cloudkit.libsync.io.CloudIOFileListener
                public void onProgress(CloudIOFile cloudIOFile2, CloudDataType cloudDataType2, double d) {
                    el3.a(CloudSyncService.TAG, "onProgress requestId:" + str + " progress:" + d + ", " + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile2));
                    try {
                        iCloudIOFileInterface.onProgress(str, cloudIOFile2, cloudDataType2, d);
                    } catch (RemoteException e) {
                        el3.b(CloudSyncService.TAG, "onProgress exception " + e.getMessage() + ", " + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile2));
                    }
                }
            });
        }
    };

    private boolean getBooleanFromIntent(Intent intent, String str) {
        try {
            return intent.getExtras().getBoolean(str);
        } catch (Exception e) {
            StringBuilder a2 = yxh.a("getDataFromIntent exception:", str, ", ");
            a2.append(e.getMessage());
            el3.d(TAG, a2.toString());
            return false;
        }
    }

    private void updateData(Intent intent) {
        this.isNeedClear = getBooleanFromIntent(intent, BUNDLE_KEY_CLEAR_USERDATA);
        af3.a(getBooleanFromIntent(intent, BUNDLE_KEY_ENABLE_NET_REQUEST));
    }

    @Override // android.app.Service
    @Nullable
    public IBinder onBind(Intent intent) {
        el3.d(TAG, "onBind");
        updateData(intent);
        return this.mStub;
    }

    @Override // android.app.Service
    public void onCreate() {
        el3.d(TAG, "onCreate");
        super.onCreate();
    }

    @Override // android.app.Service
    public void onDestroy() {
        el3.d(TAG, "onDestroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        el3.d(TAG, "onRebind");
        updateData(intent);
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public void onStart(Intent intent, int i) {
        el3.d(TAG, "onStart");
        super.onStart(intent, i);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        el3.d(TAG, "onStartCommand");
        return super.onStartCommand(intent, i, i2);
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        el3.d(TAG, "onUnbind");
        return super.onUnbind(intent);
    }
}
