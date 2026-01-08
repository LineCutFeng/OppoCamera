package com.heytap.cloudkit.libsync.ext;

import android.app.Application;
import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.res.AssetFileDescriptor;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.WorkerThread;
import com.heytap.cloudkit.libcommon.config.CloudConfig;
import com.heytap.cloudkit.libcommon.config.CloudEnv;
import com.heytap.cloudkit.libcommon.config.CloudLogLevel;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libcommon.provider.CloudAcrossProcDataProvider;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.cloudkit.libsync.bean.CloudApplySpaceRequest;
import com.heytap.cloudkit.libsync.bean.CloudApplySpaceResult;
import com.heytap.cloudkit.libsync.bean.CloudFilesInCloudResult;
import com.heytap.cloudkit.libsync.bean.CloudQueryMetaDataRequest;
import com.heytap.cloudkit.libsync.cloudswitch.CloudSwitchManager;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSyncState;
import com.heytap.cloudkit.libsync.cloudswitch.bean.CloudSyncSwitchObserver;
import com.heytap.cloudkit.libsync.cloudswitch.bean.GetLastSyncTimeResult;
import com.heytap.cloudkit.libsync.cloudswitch.bean.GetSyncStateResult;
import com.heytap.cloudkit.libsync.cloudswitch.bean.GetSyncSwitchResult;
import com.heytap.cloudkit.libsync.cloudswitch.bean.SwitchState;
import com.heytap.cloudkit.libsync.cloudswitch.device.CloudSyncSwitchOpenDeviceManager;
import com.heytap.cloudkit.libsync.helper.CloudClearDataHelper;
import com.heytap.cloudkit.libsync.helper.CloudRequestIdHelper;
import com.heytap.cloudkit.libsync.init.CloudInitManager;
import com.heytap.cloudkit.libsync.io.CloudIOFileListener;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.CloudIOManager;
import com.heytap.cloudkit.libsync.io.net.CloudIOCommHeader;
import com.heytap.cloudkit.libsync.io.report.CloudIOTrack;
import com.heytap.cloudkit.libsync.io.transfer.upload.CloudSpaceController;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudFileExistRequest;
import com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncImpl;
import com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncMgr;
import com.heytap.cloudkit.libsync.metadata.ICompleteRecoveryCallback;
import com.heytap.cloudkit.libsync.metadata.IGetBizMetaDataDbAgent;
import com.heytap.cloudkit.libsync.metadata.helper.CloudBackupRequestSource;
import com.heytap.cloudkit.libsync.metadata.helper.CloudCommRequestSource;
import com.heytap.cloudkit.libsync.metadata.helper.CloudGetMetaDataServerCountRequestSource;
import com.heytap.cloudkit.libsync.metadata.helper.CloudRecoveryRequestSource;
import com.heytap.cloudkit.libsync.metadata.track.CloudMetaDataTrack;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.heytap.cloudkit.libsync.offline.CloudReportOfflineUtil;
import com.heytap.cloudkit.libsync.offline.ReportOperation;
import com.heytap.cloudkit.libsync.push.CloudPushMessage;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.heytap.cloudkit.libsync.service.CloudMetaDataServerCount;
import com.heytap.cloudkit.libsync.service.CloudSpaceInfo;
import com.heytap.cloudkit.libsync.service.CloudSyncService;
import com.heytap.cloudkit.libsync.service.FunctionScopeRsp;
import com.heytap.cloudkit.libsync.service.ICloudApplySpaceInterface;
import com.heytap.cloudkit.libsync.service.ICloudIOFileInterface;
import com.heytap.cloudkit.libsync.service.ICloudQueryIOInterface;
import com.heytap.cloudkit.libsync.service.ICloudSyncInterface;
import com.heytap.cloudkit.libsync.space.CloudInfoQueryUtil;
import com.oplus.aiunit.vision.af3;
import com.oplus.aiunit.vision.bk3;
import com.oplus.aiunit.vision.bl3;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.ed3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.id3;
import com.oplus.aiunit.vision.jd3;
import com.oplus.aiunit.vision.k6a;
import com.oplus.aiunit.vision.kn3;
import com.oplus.aiunit.vision.nv3;
import com.oplus.aiunit.vision.pv3;
import com.oplus.aiunit.vision.qv3;
import com.oplus.aiunit.vision.r6a;
import com.oplus.aiunit.vision.s65;
import com.oplus.aiunit.vision.t65;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.u6a;
import com.oplus.aiunit.vision.vf3;
import com.oplus.aiunit.vision.w83;
import com.oplus.aiunit.vision.xdo;
import com.oplus.aiunit.vision.xf3;
import com.oplus.aiunit.vision.xr4;
import com.oplus.aiunit.vision.xv2;
import com.oplus.aiunit.vision.yfj;
import com.oplus.aiunit.vision.yn;
import com.oplus.aiunit.vision.zd3;
import com.oplus.tbl.exoplayer2.audio.SilenceSkippingAudioProcessor;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.FileInputStream;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import okhttp3.ResponseBody;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class CloudSyncManager {
    private static final String ACTION_SERVICE = "com.heytap.cloudkit.libsync.service";
    private static final String LOG_BIZ_SUBCODE = ", bizSubErrorCode:";
    private static final String LOG_CLOUD_DATATYPE = ", cloudDataType:";
    private static final String LOG_LIMIT_ERROR_CODE = " limitErrorCode:";
    private static final String LOG_METADATA_TOTAL_COUNT = ", metaDataTotalCount:";
    private static final String LOG_RECORD_TYPE_VERSION = ", recordTypeVersion:";
    private static final String LOG_STOP_TYPE = ", stopType:";
    private static final String LOG_ZONE = ", zone:";
    private static final int REBIND_MAX_COUNT = 10;
    private static final String TAG = "CloudSyncManager";
    private static volatile CloudSyncManager sINSTANCE;
    private int mServicePid = 0;
    private int sRebindCount = 0;
    private String serviceProcessName = null;
    private boolean isServiceStarting = false;
    private ICloudSyncInterface mCloudSyncService = null;
    private Object object = new Object();
    private boolean serverShutdownSyncService = false;
    private final Map<String, CloudIOFileListener> mCloudIOFileListenerMap = new ConcurrentHashMap();
    private final Map<String, ICloudApplySpaceCallback> mCloudApplySpaceCallbackMap = new ConcurrentHashMap();
    private final Map<String, ICloudQueryIOCallback> mCloudQueryIOCallbackMap = new ConcurrentHashMap();
    private ServiceConnection mServiceConn = new ServiceConnection() { // from class: com.heytap.cloudkit.libsync.ext.CloudSyncManager.1
        /* JADX DEBUG: Failed to insert an additional move for type inference into block B:14:0x001d */
        /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: com.heytap.cloudkit.libsync.ext.CloudSyncManager$1 */
        /* JADX DEBUG: Multi-variable search result rejected for r2v1, resolved type: com.heytap.cloudkit.libsync.ext.CloudSyncManager$1 */
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r2v3, types: [com.heytap.cloudkit.libsync.ext.CloudSyncManager] */
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            CloudSyncManager.this.mCloudSyncService = ICloudSyncInterface.Stub.asInterface(iBinder);
            CloudSyncManager.this.mCloudIOFileListenerMap.clear();
            CloudInitManager.asyncInitCheckUpload();
            try {
                if (CloudSyncManager.this.mCloudSyncService != null) {
                    try {
                        CloudSyncManager cloudSyncManager = CloudSyncManager.this;
                        cloudSyncManager.mServicePid = cloudSyncManager.mCloudSyncService.getProcessId();
                        CloudSyncManager.this.mCloudSyncService.initCloud(CloudSyncManager.this.serviceProcessName, tsb.d);
                    } catch (Exception e) {
                        el3.b(CloudSyncManager.TAG, "onServiceConnected Exception:" + e.getMessage());
                    }
                }
            } finally {
                CloudSyncManager.this.notifyService();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            CloudSyncManager.this.disconnectRemoteService();
            CloudSyncManager.this.notifyService();
        }
    };
    private final ICloudIOFileInterface.Stub cloudIOFileInterface = new ICloudIOFileInterface.Stub() { // from class: com.heytap.cloudkit.libsync.ext.CloudSyncManager.2
        @Override // com.heytap.cloudkit.libsync.service.ICloudIOFileInterface
        public void onFinish(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
            CloudIOFileListener cloudIOFileListener = (CloudIOFileListener) CloudSyncManager.this.mCloudIOFileListenerMap.get(str);
            CloudIOTrack.serviceFinishTransferFile(str, cloudIOFile, cloudDataType, cloudKitError, cloudIOFileListener);
            el3.d(CloudSyncManager.TAG, "cloudIO onFinish cloudIOFileListener:" + cloudIOFileListener + ",cloudKitError:" + cloudKitError + ", requestId:" + str + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudIOFile));
            if (cloudIOFileListener != null) {
                cloudIOFileListener.onFinish(cloudIOFile, cloudDataType, cloudKitError);
                CloudSyncManager.this.mCloudIOFileListenerMap.remove(str);
            }
        }

        @Override // com.heytap.cloudkit.libsync.service.ICloudIOFileInterface
        public void onProgress(String str, CloudIOFile cloudIOFile, CloudDataType cloudDataType, double d) {
            el3.a(CloudSyncManager.TAG, "onProgress requestId:" + str + " progress:" + d + ", " + CloudIOLogger.getPrintLog(cloudIOFile));
            CloudIOFileListener cloudIOFileListener = (CloudIOFileListener) CloudSyncManager.this.mCloudIOFileListenerMap.get(str);
            if (cloudIOFileListener != null) {
                cloudIOFileListener.onProgress(cloudIOFile, cloudDataType, d);
            }
        }
    };
    private final ICloudApplySpaceInterface.Stub cloudApplySpaceInterface = new ICloudApplySpaceInterface.Stub() { // from class: com.heytap.cloudkit.libsync.ext.CloudSyncManager.3
        @Override // com.heytap.cloudkit.libsync.service.ICloudApplySpaceInterface
        public void onResult(String str, CloudApplySpaceResult cloudApplySpaceResult) {
            ICloudApplySpaceCallback iCloudApplySpaceCallback = (ICloudApplySpaceCallback) CloudSyncManager.this.mCloudApplySpaceCallbackMap.get(str);
            el3.d(CloudSyncManager.TAG, "onResult requestId:" + str + ", cloudApplySpaceCallback:" + iCloudApplySpaceCallback);
            if (iCloudApplySpaceCallback != null) {
                CloudSyncManager.this.mCloudApplySpaceCallbackMap.remove(str);
                iCloudApplySpaceCallback.onResult(cloudApplySpaceResult);
            }
        }
    };
    private final ICloudQueryIOInterface.Stub mCloudQueryIOInterface = new ICloudQueryIOInterface.Stub() { // from class: com.heytap.cloudkit.libsync.ext.CloudSyncManager.4
        @Override // com.heytap.cloudkit.libsync.service.ICloudQueryIOInterface
        public void onResult(String str, CloudKitError cloudKitError, List<CloudIOFile> list) {
            ICloudQueryIOCallback iCloudQueryIOCallback = (ICloudQueryIOCallback) CloudSyncManager.this.mCloudQueryIOCallbackMap.get(str);
            if (iCloudQueryIOCallback != null) {
                CloudSyncManager.this.mCloudQueryIOCallbackMap.remove(str);
                iCloudQueryIOCallback.onResult(cloudKitError, list);
            }
        }
    };

    private CloudSyncManager() {
    }

    private boolean bindCloudSyncServiceIfNeed(boolean z) {
        String str;
        if (Thread.currentThread().getStackTrace().length > 3) {
            str = Thread.currentThread().getStackTrace()[3].getMethodName();
        } else {
            str = "";
        }
        el3.d(TAG, "bindServiceIf methodFrom: " + str);
        if (this.mCloudSyncService == null) {
            el3.d(TAG, "mCloudSyncService null");
            synchronized (this.object) {
                if (this.mCloudSyncService != null) {
                    el3.d(TAG, "mCloudSyncService not null return service");
                    return true;
                }
                Context context = tsb.b;
                if (context == null) {
                    el3.d(TAG, "context is null return");
                    return false;
                } else if (this.sRebindCount > 10) {
                    el3.d(TAG, "Rebind exceed max, count:" + this.sRebindCount);
                    return false;
                } else {
                    if (!this.isServiceStarting) {
                        el3.d(TAG, "to startService, isServiceStarting: " + this.isServiceStarting + ", enableReq:" + zd3.c);
                        Intent intent = new Intent();
                        intent.setPackage(context.getPackageName());
                        intent.setAction(ACTION_SERVICE);
                        intent.putExtra(CloudSyncService.BUNDLE_KEY_CLEAR_USERDATA, z);
                        intent.putExtra(CloudSyncService.BUNDLE_KEY_ENABLE_NET_REQUEST, zd3.c);
                        context.bindService(intent, this.mServiceConn, 1);
                        this.sRebindCount++;
                        this.isServiceStarting = true;
                    }
                    try {
                        el3.d(TAG, "to wait, isServiceStarting: " + this.isServiceStarting);
                        if (this.mCloudSyncService == null) {
                            this.object.wait(SilenceSkippingAudioProcessor.DEFAULT_PADDING_SILENCE_US);
                        }
                    } catch (Exception e) {
                        el3.b(TAG, "bindCloudSyncServiceIfNeed wait error " + e.getMessage());
                        Thread.currentThread().interrupt();
                    }
                }
            }
        }
        el3.d(TAG, "to return result, mCloudSyncService: " + this.mCloudSyncService);
        if (this.mCloudSyncService != null) {
            return true;
        }
        return false;
    }

    private boolean checkIsUserChanged(CloudDataType cloudDataType) {
        if (cloudDataType == null) {
            el3.d(TAG, "checkIsUserChanged:  cloudDataType null return false");
            return false;
        }
        String type = cloudDataType.getType();
        ed3 d = id3.a.f5451a.d();
        el3.d(TAG, "checkIsUserChanged: , ProcessId: " + Process.myPid() + ", login:" + d.d + ",  userId: " + d.f3641a + ", cloudDataType: " + type);
        if (!d.d) {
            el3.d(TAG, "checkIsUserChanged:  not login return false");
            return false;
        }
        String e = w83.e(jd3.f(CloudAcrossProcDataProvider.CLOUD_SP_KEY_USERID));
        if (TextUtils.isEmpty(e)) {
            el3.d(TAG, "checkIsUserChanged: lastUser null return false");
            jd3.k(CloudAcrossProcDataProvider.CLOUD_SP_KEY_USERID, w83.e(d.f3641a));
            return false;
        } else if (e.equals(d.f3641a)) {
            el3.d(TAG, "checkIsUserChanged: same userid return false");
            return false;
        } else {
            jd3.k(CloudAcrossProcDataProvider.CLOUD_SP_KEY_USERID, w83.e(d.f3641a));
            clearUserDataOnLogout();
            return true;
        }
    }

    private CloudKitError checkShutDown() {
        if (this.serverShutdownSyncService) {
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        }
        return CloudKitError.NO_ERROR;
    }

    /* access modifiers changed from: private */
    public void disconnectRemoteService() {
        this.mCloudSyncService = null;
        this.mCloudIOFileListenerMap.clear();
        this.sRebindCount = 0;
    }

    public static CloudSyncManager getInstance() {
        if (sINSTANCE == null) {
            synchronized (CloudSyncManager.class) {
                if (sINSTANCE == null) {
                    sINSTANCE = new CloudSyncManager();
                }
            }
        }
        return sINSTANCE;
    }

    public static String getMD5(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return yfj.q(str.getBytes(StandardCharsets.UTF_8));
    }

    private void initInApplication(CloudConfig cloudConfig, k6a k6a, u6a u6a) {
        boolean z;
        id3 id3 = id3.a.f5451a;
        id3.f5450a = k6a;
        id3.b.countDown();
        Context context = tsb.b;
        kn3 kn3 = kn3.c;
        el3.d("CloudNetStateUtil", "registerNetworkStateReceiver");
        NetworkRequest build = new NetworkRequest.Builder().build();
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager != null) {
            try {
                connectivityManager.registerNetworkCallback(build, kn3.a());
            } catch (Exception e) {
                s65.a(e, new StringBuilder("registerNetworkStateReceiver failed "), "CloudNetStateUtil");
            }
        }
        if (cloudConfig != null) {
            pv3 pv3 = pv3.a.f8700a;
            Application application = cloudConfig.getApplication();
            if (cloudConfig.getEnv() != CloudEnv.RELEASE) {
                z = true;
            } else {
                z = false;
            }
            qv3 qv3 = pv3.b;
            if (qv3 != null && CloudDeviceInfoUtil.isCN()) {
                qv3.f9182a = application;
                qv3.b = z;
                CloudConfig cloudConfig2 = tsb.c;
                if (cloudConfig2 != null) {
                    qv3.c = cloudConfig2.isEnableRequestNet();
                    qv3.a();
                }
            }
            nv3 nv3 = pv3.f8699a;
            nv3.getClass();
            CloudConfig cloudConfig3 = tsb.c;
            if (cloudConfig3 != null) {
                nv3.f7787a = cloudConfig3.isEnableRequestNet();
            }
        }
        if (cloudConfig != null) {
            CloudSwitchManager.getInstance().initSwitchState();
        }
    }

    private void initInRemoteProcss() {
        CloudIOManager.init();
    }

    private void initLog(CloudConfig cloudConfig, String str) {
        Application application = cloudConfig.getApplication();
        CloudLogLevel consoleLogLevel = cloudConfig.getConsoleLogLevel();
        boolean isWriteLogFile = cloudConfig.isWriteLogFile();
        cloudConfig.getCloudConsoleLogProvider();
        el3.f3734a = consoleLogLevel;
        el3.g(application);
        if (!isWriteLogFile) {
            String c = el3.c("CloudKitLogUtil");
            Log.i(c, "xlog init not need, isWriteLogFile false processName:" + str + ", " + consoleLogLevel + ", isSystemLogOpen:" + el3.b + ", null");
            return;
        }
        String c2 = el3.c("CloudKitLogUtil");
        Log.i(c2, "xlog init processName:" + str + ", " + consoleLogLevel + ", isSystemLogOpen:" + el3.b + ", null");
        dv3.b(new bl3(0, application, str));
    }

    public static boolean isCloudPushMessage(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            return CloudPushMessage.VALUE_MESSAGE_CHANNEL.equals(new JSONObject(str).optString("channel"));
        } catch (JSONException e) {
            el3.b(TAG, "isCloudMessage e " + e.toString());
            return false;
        }
    }

    /* access modifiers changed from: private */
    public void notifyService() {
        el3.d(TAG, "in notifyservice, isServiceStarting: " + this.isServiceStarting);
        synchronized (this.object) {
            this.isServiceStarting = false;
            el3.d(TAG, "in notifyservice, notifyall: " + this.isServiceStarting);
            this.object.notifyAll();
        }
    }

    @Nullable
    public static CloudPushMessage parsePushMessage(String str) {
        el3.a(TAG, "parsePushMessage content =  " + str);
        CloudPushMessage cloudPushMessage = (CloudPushMessage) t65.c(CloudPushMessage.class, str);
        if (cloudPushMessage != null) {
            if (CloudPushMessage.OP_SYNC.equals(cloudPushMessage.getOp())) {
                cloudPushMessage.setHandleType(CloudPushMessage.HandleType.SYNC);
            } else if (CloudPushMessage.OP_FULL_SYNC.equals(cloudPushMessage.getOp())) {
                cloudPushMessage.setHandleType(CloudPushMessage.HandleType.FULL_SYNC);
            } else if (CloudPushMessage.OP_SYNC_ALL.equals(cloudPushMessage.getOp())) {
                cloudPushMessage.setHandleType(CloudPushMessage.HandleType.FULL_CLEAR_SYNC_ALL);
            } else if (CloudPushMessage.OP_SYNC_INC.equals(cloudPushMessage.getOp())) {
                cloudPushMessage.setHandleType(CloudPushMessage.HandleType.INC_CLEAR_SYNC);
            } else {
                el3.b(TAG, "parsePushMessage invalid content:" + str);
            }
        }
        return cloudPushMessage;
    }

    public void applySpace(String str, CloudDataType cloudDataType, CloudApplySpaceRequest cloudApplySpaceRequest, ICloudApplySpaceCallback iCloudApplySpaceCallback) {
        if (!bindCloudSyncServiceIfNeed(checkIsUserChanged(cloudDataType))) {
            iCloudApplySpaceCallback.onResult(new CloudApplySpaceResult(CloudKitError.IO_BINDER_SERVICE_ERROR));
            return;
        }
        String requestId = CloudRequestIdHelper.getRequestId();
        try {
            el3.d(TAG, String.format("applySpace mCloudSyncService requestId:%s, cloudDataType:%s, SpaceRequestID:%s", requestId, cloudDataType, cloudApplySpaceRequest.requestId));
            this.mCloudApplySpaceCallbackMap.put(requestId, iCloudApplySpaceCallback);
            this.mCloudSyncService.applySpace(requestId, str, cloudDataType, cloudApplySpaceRequest, this.cloudApplySpaceInterface);
        } catch (Exception e) {
            s65.a(e, new StringBuilder("applySpace exception "), TAG);
            this.mCloudApplySpaceCallbackMap.remove(requestId);
            iCloudApplySpaceCallback.onResult(new CloudApplySpaceResult(CloudKitError.IO_APPLY_IPC_ERROR));
        }
    }

    @WorkerThread
    public CloudKitError cancelIOSpeedLimiter() {
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "cancelIOSpeedLimiter shutdown " + checkShutDown + checkShutDown);
            return checkShutDown;
        } else if (!bindCloudSyncServiceIfNeed(checkIsUserChanged(CloudDataType.PRIVATE))) {
            el3.d(TAG, "cancelIOSpeedLimiter bindCloudSyncServiceIfNeed fail");
            return CloudKitError.IO_BINDER_SERVICE_ERROR;
        } else {
            try {
                this.mCloudSyncService.cancelIOSpeedLimiter();
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                s65.a(e, new StringBuilder("cancelIOSpeedLimiter exception "), TAG);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }

    @WorkerThread
    public CloudKitError clearSysVersion(String str, String str2) {
        return clearSysVersion(str, str2, CloudDataType.PRIVATE);
    }

    @WorkerThread
    public CloudKitError clearSysVersionByDataType(CloudDataType cloudDataType) {
        if (cloudDataType == null) {
            el3.d(TAG, "clearSysVersionByDataType, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "clearSysVersionByDataType, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            checkIsUserChanged(cloudDataType);
            try {
                el3.d(TAG, "before mCloudSyncService clearSysVersionByDataType cloudDataType:" + cloudDataType);
                CloudMetaDataSyncMgr.clearSysVersionByDataType(cloudDataType);
                CloudMetaDataTrack.clearSysVersion("CloudSyncManager.clearSysVersionByDataType", cloudDataType.getType());
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.d(TAG, "clearSysVersionByDataType, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError clearSysVersionByModule(String str) {
        return clearSysVersionByModule(str, CloudDataType.PRIVATE);
    }

    @WorkerThread
    public void clearUserDataOnLogout() {
        el3.d(TAG, "clearUserDataOnLogout---------");
        CloudClearDataHelper.clearUserDataByBizApp();
    }

    public void clearUserStatus() {
        if (this.mCloudSyncService == null) {
            el3.d(TAG, "clearUserStatus service null return!");
            return;
        }
        try {
            el3.d(TAG, "clearUserStatus");
            this.mCloudSyncService.clearUserStatus();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @WorkerThread
    public CloudKitError completeRecoveryMetaData(String str, String str2, long j, String str3, IGetBizMetaDataDbAgent iGetBizMetaDataDbAgent, ICompleteRecoveryCallback iCompleteRecoveryCallback) {
        return completeRecoveryMetaData(str, str2, true, CloudDataType.PRIVATE, j, str3, iGetBizMetaDataDbAgent, iCompleteRecoveryCallback);
    }

    @WorkerThread
    public CloudKitError deleteAllTransferFiles() {
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "deleteAllTransferFiles shutdown " + checkShutDown);
            return checkShutDown;
        } else if (!bindCloudSyncServiceIfNeed(false)) {
            return CloudKitError.IO_BINDER_SERVICE_ERROR;
        } else {
            try {
                this.mCloudSyncService.deleteAllTransferFiles();
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                s65.a(e, new StringBuilder("deleteAllTransferFiles exception "), TAG);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }

    public CloudKitError deleteRepeatRecords(CloudDataType cloudDataType) {
        if (cloudDataType == null) {
            el3.b(TAG, "removeRepeatRecords cloudDataType is null");
            return CloudKitError.IO_INPUT_PARAM;
        }
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "deleteRepeatRecords shutdown cloudDataType:" + cloudDataType + checkShutDown);
            return checkShutDown;
        } else if (this.mCloudSyncService == null) {
            el3.d(TAG, "removeRepeatRecords service null return! cloudDataType:" + cloudDataType);
            return CloudKitError.IO_BINDER_SERVICE_ERROR;
        } else {
            try {
                el3.d(TAG, "removeRepeatRecords cloudDataType:" + cloudDataType);
                this.mCloudSyncService.deleteRepeatRecords(cloudDataType);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.b(TAG, "removeRepeatRecords exception " + e.getMessage() + LOG_CLOUD_DATATYPE + cloudDataType);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }

    @WorkerThread
    public CloudKitError deleteTransferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        if (cloudDataType == null) {
            el3.b(TAG, "deleteTransferFile cloudDataType is null");
            return CloudKitError.IO_INPUT_PARAM;
        } else if (cloudIOFile == null) {
            el3.b(TAG, "deleteTransferFile cloudIOFile is null");
            return CloudKitError.IO_INPUT_PARAM;
        } else {
            CloudKitError checkShutDown = checkShutDown();
            if (!checkShutDown.isSuccess()) {
                el3.b(TAG, "deleteTransferFile shutdown " + checkShutDown + CloudIOLogger.getPrintLog(cloudIOFile));
                return checkShutDown;
            } else if (!bindCloudSyncServiceIfNeed(checkIsUserChanged(CloudDataType.PRIVATE))) {
                return CloudKitError.IO_BINDER_SERVICE_ERROR;
            } else {
                try {
                    this.mCloudSyncService.deleteTransferFile(cloudIOFile, cloudDataType);
                    return CloudKitError.NO_ERROR;
                } catch (Exception e) {
                    el3.b(TAG, "deleteTransferFile exception " + e.getMessage() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudIOFile));
                    return CloudKitError.IO_CALL_SERVICE_ERROR;
                }
            }
        }
    }

    @WorkerThread
    public CloudKitError deleteTransferFilesByDataType(CloudDataType cloudDataType) {
        if (cloudDataType == null) {
            el3.b(TAG, "deleteTransferFilesByDataType cloudDataType is null");
            return CloudKitError.IO_INPUT_PARAM;
        }
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "deleteTransferFilesByDataType shutdown cloudDataType:" + cloudDataType + checkShutDown);
            return checkShutDown;
        } else if (this.mCloudSyncService == null) {
            el3.d(TAG, "deleteTransferFilesByDataType service null return! cloudDataType:" + cloudDataType);
            return CloudKitError.IO_BINDER_SERVICE_ERROR;
        } else {
            try {
                el3.d(TAG, "deleteTransferFilesByDataType cloudDataType:" + cloudDataType);
                this.mCloudSyncService.deleteTransferFilesByDataType(cloudDataType);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.b(TAG, "deleteTransferFilesByDataType exception " + e.getMessage() + LOG_CLOUD_DATATYPE + cloudDataType);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }

    @WorkerThread
    public CloudKitError deleteTransferFilesByModule(String str) {
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "deleteTransferFilesByModule shutdown module:" + str + checkShutDown);
            return checkShutDown;
        } else if (!bindCloudSyncServiceIfNeed(checkIsUserChanged(CloudDataType.PRIVATE))) {
            return CloudKitError.IO_BINDER_SERVICE_ERROR;
        } else {
            try {
                this.mCloudSyncService.deleteTransferFilesByModule(str);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.b(TAG, "deleteTransferFileByModule exception " + e.getMessage() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }

    public void getCloudSpaceInfo(@Nullable r6a<CloudSpaceInfo> r6a) {
        if (tsb.c != null || r6a == null) {
            af3.a(true);
            CloudInfoQueryUtil.requestCloudSpaceInfo(r6a);
            return;
        }
        r6a.onError(CloudKitError.ERROR_NOT_INIT_COMPLETE);
    }

    @RequiresApi(30)
    @WorkerThread
    public GetLastSyncTimeResult getLastSyncTime() {
        return CloudSwitchManager.getInstance().getLastSyncTime();
    }

    @WorkerThread
    public void getMetaDataList(String str, String str2, CloudDataType cloudDataType, List<String> list, ICloudGetMetaDataCallback iCloudGetMetaDataCallback) {
        CloudMetaDataSyncMgr.getMetaDataList(str, str2, CloudCommRequestSource.HAS_DATA.getType(), cloudDataType, list, iCloudGetMetaDataCallback);
    }

    @WorkerThread
    public CloudMetaDataServerCount getMetaDataServerCount(String str, String str2, int i) {
        return getMetaDataServerCount(str, str2, CloudDataType.PRIVATE, i);
    }

    @RequiresApi(30)
    @WorkerThread
    public GetSyncStateResult getSyncState() {
        return CloudSwitchManager.getInstance().getSyncState();
    }

    @WorkerThread
    public GetSyncSwitchResult getSyncSwitchCompat() {
        return CloudSwitchManager.getInstance().getSyncSwitchCompat();
    }

    public void getSyncSwitchOpenDeviceList(CloudSyncSwitchOpenDeviceManager.ICloudSyncSwitchOpenDeviceListCallback iCloudSyncSwitchOpenDeviceListCallback) {
        if (tsb.c != null || iCloudSyncSwitchOpenDeviceListCallback == null) {
            af3.a(true);
            CloudSyncSwitchOpenDeviceManager.getInstance().getSyncSwitchOpenDeviceList(iCloudSyncSwitchOpenDeviceListCallback);
            return;
        }
        iCloudSyncSwitchOpenDeviceListCallback.onError(CloudKitError.ERROR_NOT_INIT_COMPLETE);
    }

    public xv2<ResponseBody> getThumbDownloadCall(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(cloudIOFile.getShareInfo())) {
            hashMap.put(CloudIOCommHeader.KEY_SHARE_ID, cloudIOFile.getShareInfo());
        }
        return ((CloudHostService) xf3.b(cloudIOFile)).downloadThumbFile(cloudIOFile.getModule(), cloudDataType.getType(), cloudIOFile.getCloudId(), hashMap, cloudIOFile.getCloudThumbInfo());
    }

    public void init(CloudConfig cloudConfig, k6a k6a) {
        init(cloudConfig, k6a, null);
    }

    public CloudFilesInCloudResult isFilesExist(String str, CloudDataType cloudDataType, CloudFileExistRequest cloudFileExistRequest) {
        return CloudSpaceController.isFilesExist(str, cloudDataType, cloudFileExistRequest);
    }

    public boolean isRegionCloudSupport() {
        return CloudDeviceInfoUtil.isRegionSupport(tsb.c);
    }

    public boolean isServiceAvailable() {
        if (this.mCloudSyncService != null) {
            return true;
        }
        return false;
    }

    public void judgeOCloudState(@Nullable r6a<FunctionScopeRsp> r6a) {
        if (tsb.c != null || r6a == null) {
            af3.a(true);
            dv3.e(new bk3(r6a, 0));
            return;
        }
        r6a.onError(CloudKitError.ERROR_NOT_INIT_COMPLETE);
    }

    @WorkerThread
    public void queryTransferFilesLimited(String str, CloudDataType cloudDataType, ICloudQueryIOCallback iCloudQueryIOCallback) {
        if (iCloudQueryIOCallback == null) {
            el3.b(TAG, "queryTransferFilesLimited cloudQueryIOCallBack is null");
        } else if (!bindCloudSyncServiceIfNeed(checkIsUserChanged(cloudDataType))) {
            iCloudQueryIOCallback.onResult(CloudKitError.IO_BINDER_SERVICE_ERROR, new ArrayList());
        } else {
            String requestId = CloudRequestIdHelper.getRequestId();
            try {
                el3.d(TAG, String.format("queryTransferFilesLimited mCloudSyncService requestId:%s, cloudDataType:%s, ", requestId, cloudDataType));
                this.mCloudQueryIOCallbackMap.put(requestId, iCloudQueryIOCallback);
                this.mCloudSyncService.queryTransferFilesLimited(requestId, str, cloudDataType, this.mCloudQueryIOInterface);
            } catch (Exception e) {
                s65.a(e, new StringBuilder("applySpace exception "), TAG);
                this.mCloudApplySpaceCallbackMap.remove(requestId);
                iCloudQueryIOCallback.onResult(CloudKitError.IO_QUERY_IPC_ERROR, new ArrayList());
            }
        }
    }

    @WorkerThread
    public void registerPush(String str) {
        tsb.d = str;
        ICloudSyncInterface iCloudSyncInterface = this.mCloudSyncService;
        if (iCloudSyncInterface != null) {
            try {
                iCloudSyncInterface.registerPush(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @RequiresApi(30)
    @WorkerThread
    public boolean registerSyncSwitchObserver(Context context, CloudSyncSwitchObserver cloudSyncSwitchObserver) {
        return CloudSwitchManager.getInstance().registerSyncSwitchObserver(context, cloudSyncSwitchObserver);
    }

    public boolean releaseSpace(String str, CloudDataType cloudDataType, List<String> list) {
        return CloudSpaceController.releaseSpace(str, cloudDataType, list);
    }

    public void reportOfflineOperation(String str, CloudDataType cloudDataType, ReportOperation reportOperation, @NonNull r6a<Boolean> r6a) {
        if (r6a == null) {
            el3.d(TAG, "reportOfflineOperation callback is null");
        } else if (tsb.c == null) {
            r6a.onError(CloudKitError.ERROR_NOT_INIT_COMPLETE);
            el3.b(TAG, "reportOfflineOperation has no init");
        } else {
            af3.a(true);
            CloudReportOfflineUtil.reportOfflineOperation(str, cloudDataType, reportOperation.getOperator(), r6a);
        }
    }

    @WorkerThread
    public void reportSyncEnd(String str, String str2, CloudDataType cloudDataType, String str3, @NonNull CloudMetaDataSyncImpl.ReportSyncEndCallBack reportSyncEndCallBack) {
        if (reportSyncEndCallBack == null) {
            el3.h(TAG, "reportSyncEnd, reportSyncEndCallBack is null");
            return;
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            el3.d(TAG, "reportSyncEnd, input params is null");
            reportSyncEndCallBack.onError(CloudKitError.ERROR_INPUT_PARAM);
        }
        try {
            el3.d(TAG, "reportSyncEnd module:" + str + LOG_ZONE + str2 + LOG_CLOUD_DATATYPE + cloudDataType + " reportInfo:" + str3);
            CloudMetaDataSyncMgr.reportSyncEnd(str, str2, cloudDataType, str3, reportSyncEndCallBack);
        } catch (Exception e) {
            el3.d(TAG, "reportSyncEnd, call service failed, Exception e = " + e.toString());
            reportSyncEndCallBack.onError(CloudKitError.ERROR_CALL_SERVICE);
        }
    }

    public void setEnableCtaRequest(boolean z) {
        el3.d(TAG, "set enable request: " + z);
        af3.a(z);
        if (z) {
            CloudInitManager.initCheckUpload();
        }
        ICloudSyncInterface iCloudSyncInterface = this.mCloudSyncService;
        if (iCloudSyncInterface != null) {
            try {
                iCloudSyncInterface.setEnableRequest(z);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @WorkerThread
    public void setForceSyncMark(boolean z) {
        vf3.f = z;
        if (bindCloudSyncServiceIfNeed(checkIsUserChanged(CloudDataType.PRIVATE))) {
            try {
                this.mCloudSyncService.setForceSyncMark(z);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @WorkerThread
    public CloudKitError setIOSpeedLimiter(double d, double d2, double d3) {
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "setIOSpeedLimiter shutdown " + checkShutDown + checkShutDown);
            return checkShutDown;
        } else if (!bindCloudSyncServiceIfNeed(checkIsUserChanged(CloudDataType.PRIVATE))) {
            el3.d(TAG, "setIOSpeedLimiter bindCloudSyncServiceIfNeed fail");
            return CloudKitError.IO_BINDER_SERVICE_ERROR;
        } else {
            try {
                this.mCloudSyncService.setIOSpeedLimiter(d, d2, d3);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                s65.a(e, new StringBuilder("setIOSpeedLimiter exception "), TAG);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }

    public CloudKitError setParallelFileCount(int i) {
        if (i <= 0) {
            el3.b(TAG, "setParallelFileCount IO_INPUT_PARAM parallelFileCount:" + i);
            return CloudKitError.IO_INPUT_PARAM;
        }
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "setParallelFileCount shutdown " + checkShutDown);
            return checkShutDown;
        } else if (!bindCloudSyncServiceIfNeed(false)) {
            return CloudKitError.IO_BINDER_SERVICE_ERROR;
        } else {
            try {
                el3.d(TAG, "setParallelFileCount parallelFileCount:" + i);
                if (i > 4) {
                    el3.b(TAG, "setParallelFileCount please set parallelFileCount < 4 for memory");
                }
                this.mCloudSyncService.setParallelFileCount(i);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                s65.a(e, new StringBuilder("setParallelFileCount exception "), TAG);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }

    public CloudKitError setParallelSliceCount(int i) {
        if (i <= 0) {
            el3.b(TAG, "setParallelSliceCount IO_INPUT_PARAM parallelSliceCount:" + i);
            return CloudKitError.IO_INPUT_PARAM;
        }
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "setParallelSliceCount shutdown " + checkShutDown);
            return checkShutDown;
        } else if (!bindCloudSyncServiceIfNeed(false)) {
            return CloudKitError.IO_BINDER_SERVICE_ERROR;
        } else {
            try {
                el3.d(TAG, "setParallelSliceCount parallelSliceCount:" + i);
                if (i > 4) {
                    el3.b(TAG, "setParallelSliceCount please set parallelSliceCount < 4 for memory");
                }
                this.mCloudSyncService.setParallelSliceCount(i);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                s65.a(e, new StringBuilder("setParallelSliceCount exception "), TAG);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }

    @RequiresApi(30)
    @WorkerThread
    public CloudKitError setSyncState(CloudSyncState cloudSyncState) {
        return CloudSwitchManager.getInstance().setSyncState(cloudSyncState);
    }

    @RequiresApi(30)
    @WorkerThread
    public CloudKitError setSyncSwitch(SwitchState switchState) {
        return setSyncSwitch(switchState, true);
    }

    public void setTraceId(String str) {
        vf3.c = str;
        ICloudSyncInterface iCloudSyncInterface = this.mCloudSyncService;
        if (iCloudSyncInterface != null) {
            try {
                iCloudSyncInterface.setTraceId(str);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    @WorkerThread
    public void startBackupMetaData(String str, String str2, CloudBackupRequestSource cloudBackupRequestSource, int i, List<CloudMetaDataRecord> list, ICloudBackupMetaData iCloudBackupMetaData) {
        startBackupMetaData(str, str2, cloudBackupRequestSource, CloudDataType.PRIVATE, i, list, iCloudBackupMetaData);
    }

    @WorkerThread
    public boolean startCloudSyncService() {
        boolean z;
        Bundle l;
        ContentResolver a2 = jd3.a();
        if (a2 != null) {
            try {
                l = jd3.l(a2, CloudAcrossProcDataProvider.METHOD_GET_BOOLEAN, yn.a(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_KEY, CloudAcrossProcDataProvider.CLOUD_SP_KEY_SHUTDOWN_SYNC), CloudAcrossProcDataProvider.METHOD_GET_BOOLEAN);
            } catch (Exception e) {
                el3.b("CloudAcrossProcSpMgr", "getBoolean error " + e.toString());
            }
            if (l == null) {
                el3.b("CloudAcrossProcSpMgr", "getBoolean methodName:getBoolean, result is null");
            } else {
                z = l.getBoolean(CloudAcrossProcDataProvider.BUNDLE_KEY_SP_VALUE);
                el3.d("CloudAcrossProcSpMgr", "getBoolean, PId: " + Process.myPid() + ", key: cloudkit_key_shutdown_sync, value: " + z);
                this.serverShutdownSyncService = z;
                af3.a(true);
                return bindCloudSyncServiceIfNeed(checkIsUserChanged(CloudDataType.PRIVATE));
            }
        }
        z = false;
        this.serverShutdownSyncService = z;
        af3.a(true);
        return bindCloudSyncServiceIfNeed(checkIsUserChanged(CloudDataType.PRIVATE));
    }

    @WorkerThread
    public void startFullRecoveryMetaData(String str, String str2, CloudRecoveryRequestSource cloudRecoveryRequestSource, CloudDataType cloudDataType, int i, ICloudRecoveryMetaData iCloudRecoveryMetaData) {
        el3.d(TAG, "startFullRecoveryMetaData");
        clearSysVersion(str, str2, cloudDataType);
        startRecoveryMetaData(str, str2, cloudRecoveryRequestSource, cloudDataType, i, iCloudRecoveryMetaData);
    }

    @WorkerThread
    public void startRecoveryMetaData(String str, String str2, CloudRecoveryRequestSource cloudRecoveryRequestSource, int i, ICloudRecoveryMetaData iCloudRecoveryMetaData) {
        startRecoveryMetaData(str, str2, cloudRecoveryRequestSource, CloudDataType.PRIVATE, i, iCloudRecoveryMetaData);
    }

    @WorkerThread
    public CloudKitError stopAllBackupAndRecoveryMetaData() {
        return stopAllBackupAndRecoveryMetaData(1, 0);
    }

    @WorkerThread
    public CloudKitError stopAllBackupMetaData() {
        return stopAllBackupMetaData(1, 0);
    }

    @WorkerThread
    public CloudKitError stopAllRecoveryMetaData() {
        return stopAllRecoveryMetaData(1, 0);
    }

    @WorkerThread
    public CloudKitError stopAllTransferFiles(int i) {
        return stopAllTransferFiles(i, 0);
    }

    @WorkerThread
    public CloudKitError stopBackupMetaData(String str, String str2) {
        return stopBackupMetaData(str, str2, CloudDataType.PRIVATE);
    }

    @WorkerThread
    public CloudKitError stopBackupMetaDataByDataType(CloudDataType cloudDataType) {
        return stopBackupMetaDataByDataType(cloudDataType, 1, 0);
    }

    @WorkerThread
    public CloudKitError stopBackupMetaDataByModule(String str) {
        return stopBackupMetaDataByModule(str, CloudDataType.PRIVATE);
    }

    @WorkerThread
    public void stopCloudSyncService() {
        stopCloudSyncService(false);
    }

    @WorkerThread
    public CloudKitError stopRecoveryMetaData(String str, String str2) {
        return stopRecoveryMetaData(str, str2, CloudDataType.PRIVATE);
    }

    @WorkerThread
    public CloudKitError stopRecoveryMetaDataByDataType(CloudDataType cloudDataType) {
        return stopRecoveryMetaDataByDataType(cloudDataType, 1, 0);
    }

    @WorkerThread
    public CloudKitError stopRecoveryMetaDataByModule(String str) {
        return stopRecoveryMetaDataByModule(str, CloudDataType.PRIVATE);
    }

    @WorkerThread
    public CloudKitError stopTransferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType, int i) {
        return stopTransferFile(cloudIOFile, cloudDataType, i, 0);
    }

    @WorkerThread
    public CloudKitError stopTransferFilesByDataType(CloudDataType cloudDataType) {
        return stopTransferFilesByDataType(cloudDataType, 1, 0);
    }

    @WorkerThread
    public CloudKitError stopTransferFilesByModule(String str, int i) {
        return stopTransferFilesByModule(str, i, 0);
    }

    @WorkerThread
    public CloudKitError stopTransferFilesByModuleZone(String str, String str2, int i) {
        return stopTransferFilesByModuleZone(str, str2, i, 0);
    }

    @WorkerThread
    public void transferFile(CloudIOFile cloudIOFile, CloudIOFileListener cloudIOFileListener) {
        transferFile(cloudIOFile, CloudDataType.PRIVATE, cloudIOFileListener);
    }

    @RequiresApi(30)
    @WorkerThread
    public boolean unRegisterSyncSwitchObserver(Context context, CloudSyncSwitchObserver cloudSyncSwitchObserver) {
        return CloudSwitchManager.getInstance().unRegisterSwitchObserver(context, cloudSyncSwitchObserver);
    }

    @WorkerThread
    public CloudKitError clearSysVersion(String str, String str2, CloudDataType cloudDataType) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || cloudDataType == null) {
            el3.d(TAG, "clearSysVersion, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "clearSysVersion, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            checkIsUserChanged(cloudDataType);
            try {
                el3.d(TAG, "before mCloudSyncService clearSysVersion module:" + str + LOG_ZONE + str2 + LOG_CLOUD_DATATYPE + cloudDataType);
                CloudKitError clearSysVersion = CloudMetaDataSyncMgr.clearSysVersion(str, str2, cloudDataType);
                CloudMetaDataTrack.clearSysVersion("CloudSyncManager.clearSysVersion", cloudDataType.getType());
                return clearSysVersion;
            } catch (Exception e) {
                el3.d(TAG, "clearSysVersion, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError clearSysVersionByModule(String str, CloudDataType cloudDataType) {
        if (TextUtils.isEmpty(str) || cloudDataType == null) {
            el3.d(TAG, "clearSysVersionByModule, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "clearSysVersionByModule, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            checkIsUserChanged(cloudDataType);
            try {
                el3.d(TAG, "before mCloudSyncService clearSysVersionByModule module:" + str + LOG_CLOUD_DATATYPE + cloudDataType);
                CloudMetaDataSyncMgr.clearSysVersionByModule(str, cloudDataType);
                CloudMetaDataTrack.clearSysVersion("CloudSyncManager.clearSysVersionByModule", cloudDataType.getType());
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.d(TAG, "clearSysVersionByModule, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError completeRecoveryMetaData(String str, String str2, long j) {
        return completeRecoveryMetaData(str, str2, j, "", null, null);
    }

    @WorkerThread
    public void getMetaDataList(String str, CloudDataType cloudDataType, CloudQueryMetaDataRequest cloudQueryMetaDataRequest, ICloudGetMetaDataCallback iCloudGetMetaDataCallback) {
        CloudMetaDataSyncMgr.getMetaDataList(str, cloudDataType, cloudQueryMetaDataRequest, iCloudGetMetaDataCallback);
    }

    @WorkerThread
    public CloudMetaDataServerCount getMetaDataServerCount(String str, String str2, CloudDataType cloudDataType, int i) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || cloudDataType == null) {
            el3.d(TAG, "getMetaDataServerCount, input params is null");
            return new CloudMetaDataServerCount(0, CloudKitError.ERROR_INPUT_PARAM);
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "getMetaDataServerCount, server shutdown");
            return new CloudMetaDataServerCount(0, CloudKitError.ERROR_SERVER_SHUTDOWN);
        } else {
            checkIsUserChanged(cloudDataType);
            try {
                el3.d(TAG, "before mCloudSyncService getMetaDataServerCount, module:" + str + LOG_ZONE + str2 + LOG_CLOUD_DATATYPE + cloudDataType + LOG_RECORD_TYPE_VERSION + i);
                return CloudMetaDataSyncMgr.getServerCount(str, str2, CloudGetMetaDataServerCountRequestSource.HAS_DATA.getType(), cloudDataType, i);
            } catch (Exception e) {
                el3.d(TAG, "getMetaDataServerCount, call service failed, Exception e = " + e.toString());
                return new CloudMetaDataServerCount(0, CloudKitError.ERROR_CALL_SERVICE);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:35:0x00ff  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void init(com.heytap.cloudkit.libcommon.config.CloudConfig r13, com.oplus.aiunit.vision.k6a r14, com.oplus.aiunit.vision.u6a r15) {
        /*
        // Method dump skipped, instructions count: 354
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.cloudkit.libsync.ext.CloudSyncManager.init(com.heytap.cloudkit.libcommon.config.CloudConfig, com.oplus.aiunit.vision.k6a, com.oplus.aiunit.vision.u6a):void");
    }

    @RequiresApi(30)
    @WorkerThread
    public CloudKitError setSyncSwitch(SwitchState switchState, boolean z) {
        return CloudSwitchManager.getInstance().setSyncSwitch(switchState, z);
    }

    @WorkerThread
    public void startBackupMetaData(String str, String str2, CloudBackupRequestSource cloudBackupRequestSource, CloudDataType cloudDataType, int i, List<CloudMetaDataRecord> list, ICloudBackupMetaData iCloudBackupMetaData) {
        if (iCloudBackupMetaData == null) {
            el3.d(TAG, "startBackupMetaData, callback is null");
        } else if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || cloudBackupRequestSource == null || cloudDataType == null || list == null || list.isEmpty()) {
            CloudKitError cloudKitError = CloudKitError.ERROR_INPUT_PARAM;
            CloudMetaDataTrack.onBackupError(str, "CloudSyncManager.startBackupMetaData", cloudKitError.getInnerErrorCode(), cloudKitError.getErrorMsg());
            iCloudBackupMetaData.onError(cloudDataType, cloudKitError);
            el3.d(TAG, "startBackupMetaData, input params is empty or null");
        } else if (this.serverShutdownSyncService) {
            iCloudBackupMetaData.onError(cloudDataType, CloudKitError.ERROR_SERVER_SHUTDOWN);
            el3.d(TAG, "startBackupMetaData, server shutdown");
        } else {
            checkIsUserChanged(cloudDataType);
            if (tsb.b == null) {
                CloudKitError cloudKitError2 = CloudKitError.ERROR_CONTEXT_NULL;
                CloudMetaDataTrack.onBackupError(str, "CloudSyncManager.startBackupMetaData", cloudKitError2.getInnerErrorCode(), cloudKitError2.getErrorMsg());
                iCloudBackupMetaData.onError(cloudDataType, cloudKitError2);
                el3.d(TAG, "startBackupMetaData, context is null");
                return;
            }
            CloudMetaDataSyncMgr.startBackup(str, str2, cloudBackupRequestSource.getType(), cloudDataType, i, list, iCloudBackupMetaData);
            CloudMetaDataTrack.startBackupMetaData(str, "CloudSyncManager.startBackupMetaData", cloudBackupRequestSource.getType(), cloudDataType.getType(), list, "");
        }
    }

    @WorkerThread
    public void startRecoveryMetaData(String str, String str2, CloudRecoveryRequestSource cloudRecoveryRequestSource, CloudDataType cloudDataType, int i, ICloudRecoveryMetaData iCloudRecoveryMetaData) {
        if (iCloudRecoveryMetaData == null) {
            el3.d(TAG, "startRecoveryMetaData, callback is null");
        } else if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || cloudRecoveryRequestSource == null || cloudDataType == null) {
            CloudKitError cloudKitError = CloudKitError.ERROR_INPUT_PARAM;
            CloudMetaDataTrack.onRecoveryError(str, "CloudSyncManager.startRecoveryMetaData", cloudKitError.getInnerErrorCode(), cloudKitError.getErrorMsg());
            iCloudRecoveryMetaData.onError(cloudDataType, cloudKitError);
            el3.d(TAG, "startRecoveryMetaData, input params is empty or null");
        } else if (this.serverShutdownSyncService) {
            iCloudRecoveryMetaData.onError(cloudDataType, CloudKitError.ERROR_SERVER_SHUTDOWN);
            el3.d(TAG, "startRecoveryMetaData, server shutdown");
        } else {
            checkIsUserChanged(cloudDataType);
            el3.d(TAG, "before mCloudSyncService startRecoveryMetaData");
            CloudMetaDataSyncMgr.startRecovery(str, str2, cloudRecoveryRequestSource.getType(), cloudDataType, i, iCloudRecoveryMetaData);
            CloudMetaDataTrack.startRecoveryMetaData(str, "CloudSyncManager.startRecoveryMetaData", cloudRecoveryRequestSource.getType(), cloudDataType.getType());
        }
    }

    @WorkerThread
    public CloudKitError stopAllBackupAndRecoveryMetaData(int i, int i2) {
        if (i != 1 && i != 2) {
            el3.d(TAG, "stopAllBackupAndRecoveryMetaData, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "stopAllBackupAndRecoveryMetaData, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            try {
                el3.d(TAG, "before mCloudSyncService stopAllBackupAndRecoveryMetaData, stopType:" + i + LOG_BIZ_SUBCODE + i2);
                CloudMetaDataSyncMgr.stopAllBackupAndRecovery(i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.d(TAG, "stopAllBackupAndRecoveryMetaData, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError stopAllBackupMetaData(int i, int i2) {
        if (i != 1 && i != 2) {
            el3.d(TAG, "stopAllBackupMetaData, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "stopAllBackupMetaData, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            try {
                el3.d(TAG, "before mCloudSyncService stopAllBackupMetaData, stopType:" + i + LOG_BIZ_SUBCODE + i2);
                CloudMetaDataSyncMgr.stopAllBackup(i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.d(TAG, "stopAllBackupMetaData, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError stopAllRecoveryMetaData(int i, int i2) {
        if (i != 1 && i != 2) {
            el3.d(TAG, "stopAllRecoveryMetaData, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "stopAllRecoveryMetaData, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            try {
                el3.d(TAG, "before mCloudSyncService stopAllRecoveryMetaData, stopType:" + i + LOG_BIZ_SUBCODE + i2);
                CloudMetaDataSyncMgr.stopAllRecovery(i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.d(TAG, "stopAllRecoveryMetaData, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError stopAllTransferFiles(int i, int i2) {
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "stopAllTransferFiles shutdown stopType:" + i + checkShutDown);
            return checkShutDown;
        } else if (this.mCloudSyncService == null) {
            el3.d(TAG, "stopTransferFilesByDataType mCloudSyncService == null stopAllTransferFiles stopType:" + i + LOG_LIMIT_ERROR_CODE + i2);
            return CloudKitError.NO_ERROR;
        } else {
            try {
                el3.d(TAG, "before stopAllTransferFiles stopType:" + i + LOG_LIMIT_ERROR_CODE + i2);
                this.mCloudSyncService.stopAllTransferFiles(i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.b(TAG, "stopAll exception " + e.getMessage() + LOG_STOP_TYPE + i);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }

    @WorkerThread
    public CloudKitError stopBackupMetaData(String str, String str2, CloudDataType cloudDataType) {
        return stopBackupMetaData(str, str2, cloudDataType, 1, 0);
    }

    @WorkerThread
    public CloudKitError stopBackupMetaDataByDataType(CloudDataType cloudDataType, int i, int i2) {
        if (cloudDataType == null || !(i == 1 || i == 2)) {
            el3.d(TAG, "stopBackupMetaDataByDataType, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "stopBackupMetaDataByDataType, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            try {
                el3.d(TAG, "before mCloudSyncService stopBackupMetaDataByDataType cloudDataType:" + cloudDataType + LOG_STOP_TYPE + i + LOG_BIZ_SUBCODE + i2);
                CloudMetaDataSyncMgr.stopBackupByDataType(cloudDataType, i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.d(TAG, "stopBackupMetaDataByDataType, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError stopBackupMetaDataByModule(String str, CloudDataType cloudDataType) {
        return stopBackupMetaDataByModule(str, cloudDataType, 1, 0);
    }

    public void stopCloudSyncService(boolean z) {
        el3.d(TAG, "stopCloudSyncService has been called! :" + z);
        Context context = tsb.b;
        if (context == null) {
            el3.d(TAG, "stopService context is null return");
            return;
        }
        try {
            synchronized (this.object) {
                if (this.mCloudSyncService != null) {
                    el3.d(TAG, "stop inner call unbindService");
                    context.unbindService(this.mServiceConn);
                }
                this.sRebindCount = 0;
                this.isServiceStarting = false;
            }
            if (z && this.mServicePid > 0) {
                el3.d(TAG, "stop end to kill service");
                Process.killProcess(this.mServicePid);
            }
        } catch (Exception e) {
            s65.a(e, new StringBuilder("stopSyncService error msg:"), TAG);
        }
        disconnectRemoteService();
    }

    @WorkerThread
    public CloudKitError stopRecoveryMetaData(String str, String str2, CloudDataType cloudDataType) {
        return stopRecoveryMetaData(str, str2, cloudDataType, 1, 0);
    }

    @WorkerThread
    public CloudKitError stopRecoveryMetaDataByDataType(CloudDataType cloudDataType, int i, int i2) {
        if (cloudDataType == null || !(i == 1 || i == 2)) {
            el3.d(TAG, "stopRecoveryMetaDataByDataType, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "stopRecoveryMetaDataByDataType, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            try {
                el3.d(TAG, "before mCloudSyncService stopRecoveryMetaDataByDataType cloudDataType:" + cloudDataType + LOG_STOP_TYPE + i + LOG_BIZ_SUBCODE + i2);
                CloudMetaDataSyncMgr.stopRecoveryByDataType(cloudDataType, i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.d(TAG, "stopRecoveryMetaDataByDataType, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError stopRecoveryMetaDataByModule(String str, CloudDataType cloudDataType) {
        return stopRecoveryMetaDataByModule(str, cloudDataType, 1, 0);
    }

    @WorkerThread
    public CloudKitError stopTransferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType, int i, int i2) {
        if (cloudDataType == null) {
            el3.b(TAG, "stopTransferFile cloudDataType is null");
            return CloudKitError.IO_INPUT_PARAM;
        } else if (cloudIOFile == null) {
            el3.b(TAG, "stopTransferFile cloudIOFile is null");
            return CloudKitError.IO_INPUT_PARAM;
        } else {
            CloudKitError checkShutDown = checkShutDown();
            if (!checkShutDown.isSuccess()) {
                el3.b(TAG, "stopTransferFile shutdown " + checkShutDown + CloudIOLogger.getPrintLog(cloudIOFile));
                return checkShutDown;
            } else if (this.mCloudSyncService == null) {
                el3.d(TAG, "stopTransferFile mCloudSyncService == null  stopTransferFile " + cloudDataType + LOG_STOP_TYPE + i + LOG_LIMIT_ERROR_CODE + i2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudIOFile));
                return CloudKitError.NO_ERROR;
            } else {
                try {
                    el3.d(TAG, "before stopTransferFile " + cloudDataType + LOG_STOP_TYPE + i + LOG_LIMIT_ERROR_CODE + i2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudIOFile));
                    this.mCloudSyncService.stopTransferFile(cloudIOFile, cloudDataType, i, i2);
                    return CloudKitError.NO_ERROR;
                } catch (Exception e) {
                    el3.b(TAG, "stop exception " + e.getMessage() + LOG_STOP_TYPE + i + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudIOFile));
                    return CloudKitError.IO_CALL_SERVICE_ERROR;
                }
            }
        }
    }

    @WorkerThread
    public CloudKitError stopTransferFilesByDataType(CloudDataType cloudDataType, int i) {
        return stopTransferFilesByDataType(cloudDataType, i, 0);
    }

    @WorkerThread
    public CloudKitError stopTransferFilesByModule(String str, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            el3.d(TAG, "stopTransferFilesByModule module params is empty or null");
            return CloudKitError.IO_INPUT_PARAM;
        }
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "stopTransferFilesByModule shutdown module:" + str + checkShutDown);
            return checkShutDown;
        } else if (this.mCloudSyncService == null) {
            StringBuilder b = xr4.b("stopTransferFilesByModule mCloudSyncService == null  module:", str, LOG_STOP_TYPE, i, LOG_LIMIT_ERROR_CODE);
            b.append(i2);
            el3.d(TAG, b.toString());
            return CloudKitError.NO_ERROR;
        } else {
            try {
                el3.d(TAG, "stopTransferFilesByModule module:" + str + LOG_STOP_TYPE + i + LOG_LIMIT_ERROR_CODE + i2);
                this.mCloudSyncService.stopTransferFilesByModule(str, i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.b(TAG, "stopByModule exception " + e.getMessage() + LOG_STOP_TYPE + i + " module:" + str);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }

    @WorkerThread
    public CloudKitError stopTransferFilesByModuleZone(String str, String str2, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            el3.d(TAG, "stopTransferFilesByModuleZone module params is empty or null");
            return CloudKitError.IO_INPUT_PARAM;
        }
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "stopTransferFilesByModuleZone shutdown module:" + str + LOG_ZONE + str2 + checkShutDown);
            return checkShutDown;
        } else if (this.mCloudSyncService == null) {
            StringBuilder a2 = xdo.a("stopTransferFilesByModuleZone mCloudSyncService == null module:", str, ",zone:", str2, LOG_STOP_TYPE);
            a2.append(i);
            a2.append(LOG_LIMIT_ERROR_CODE);
            a2.append(i2);
            el3.d(TAG, a2.toString());
            return CloudKitError.NO_ERROR;
        } else {
            try {
                el3.d(TAG, "stopTransferFilesByModuleZone module:" + str + ",zone:" + str2 + LOG_STOP_TYPE + i + LOG_LIMIT_ERROR_CODE + i2);
                this.mCloudSyncService.stopTransferFilesByModuleZone(str, str2, i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.b(TAG, "stopByModule exception " + e.getMessage() + LOG_STOP_TYPE + i + " module:" + str);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }

    @WorkerThread
    public void transferFile(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOFileListener cloudIOFileListener) {
        if (cloudIOFileListener == null) {
            el3.b(TAG, "transferFile cloudIOFileListener is null");
        } else if (cloudDataType == null) {
            el3.b(TAG, "transferFile cloudDataType is null");
            cloudIOFileListener.onFinish(cloudIOFile, null, CloudKitError.IO_INPUT_PARAM);
        } else if (cloudIOFile == null) {
            el3.b(TAG, "transferFile cloudIOFile is null");
            cloudIOFileListener.onFinish(null, cloudDataType, CloudKitError.IO_INPUT_PARAM);
        } else {
            CloudKitError checkShutDown = checkShutDown();
            if (!checkShutDown.isSuccess()) {
                el3.b(TAG, "transferFile shutdown " + checkShutDown);
                cloudIOFileListener.onFinish(cloudIOFile, cloudDataType, checkShutDown);
            } else if (!bindCloudSyncServiceIfNeed(checkIsUserChanged(cloudDataType))) {
                cloudIOFileListener.onFinish(cloudIOFile, cloudDataType, CloudKitError.IO_BINDER_SERVICE_ERROR);
            } else {
                try {
                    String requestId = CloudRequestIdHelper.getRequestId();
                    CloudIOTrack.serviceStartTransferFile(requestId, cloudIOFile, cloudDataType, cloudIOFileListener);
                    el3.d(TAG, "transferFile mCloudSyncService requestId:" + requestId + cloudDataType + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudIOLogger.getPrintLog(cloudIOFile));
                    this.mCloudIOFileListenerMap.put(requestId, cloudIOFileListener);
                    this.mCloudSyncService.transferFile(requestId, cloudIOFile, cloudDataType, this.cloudIOFileInterface);
                } catch (Exception e) {
                    s65.a(e, new StringBuilder("transferFile exception "), TAG);
                }
            }
        }
    }

    public static String getMD5(Context context, Uri uri) {
        AssetFileDescriptor openAssetFileDescriptor;
        FileInputStream fileInputStream;
        if (context == null) {
            el3.b("MD5Utils", "getMD5 context is null");
            return "";
        } else if (uri == null) {
            el3.b("MD5Utils", "getMD5 uri is null");
            return "";
        } else {
            MessageDigest messageDigest = null;
            try {
                openAssetFileDescriptor = context.getContentResolver().openAssetFileDescriptor(uri, "r");
                fileInputStream = new FileInputStream(openAssetFileDescriptor.getFileDescriptor());
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("getMD5 uri = ");
                sb.append(uri);
                sb.append(", e = ");
                sb.append(e);
                sb.append(" ms:");
                s65.a(e, sb, "MD5Utils");
            }
            try {
                messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                byte[] bArr = new byte[8192];
                for (int read = fileInputStream.read(bArr, 0, 8192); read > 0; read = fileInputStream.read(bArr, 0, 8192)) {
                    messageDigest.update(bArr, 0, read);
                }
                fileInputStream.close();
                openAssetFileDescriptor.close();
                if (messageDigest != null) {
                    return yfj.r(messageDigest.digest());
                }
                return "";
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    @WorkerThread
    public CloudKitError completeRecoveryMetaData(String str, String str2, boolean z, CloudDataType cloudDataType, long j) {
        return completeRecoveryMetaData(str, str2, z, cloudDataType, j, "", null, null);
    }

    @WorkerThread
    public CloudKitError stopBackupMetaData(String str, String str2, CloudDataType cloudDataType, int i, int i2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || cloudDataType == null || !(i == 1 || i == 2)) {
            el3.d(TAG, "stopBackupMetaData, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "stopBackupMetaData, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            try {
                el3.d(TAG, "before mCloudSyncService stopBackupMetaData module:" + str + LOG_ZONE + str2 + LOG_CLOUD_DATATYPE + cloudDataType + LOG_STOP_TYPE + i + LOG_BIZ_SUBCODE + i2);
                CloudMetaDataSyncMgr.stopBackup(cloudDataType, str, str2, i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.d(TAG, "stopBackupMetaData, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError stopBackupMetaDataByModule(String str, CloudDataType cloudDataType, int i, int i2) {
        if (TextUtils.isEmpty(str) || cloudDataType == null || !(i == 1 || i == 2)) {
            el3.d(TAG, "stopBackupMetaDataByModule, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "stopBackupMetaDataByModule, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            try {
                el3.d(TAG, "before mCloudSyncService stopBackupMetaDataByModule module:" + str + LOG_CLOUD_DATATYPE + cloudDataType + LOG_STOP_TYPE + i + LOG_BIZ_SUBCODE + i2);
                CloudMetaDataSyncMgr.stopBackupByModule(cloudDataType, str, i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.d(TAG, "stopBackupMetaDataByModule, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError stopRecoveryMetaData(String str, String str2, CloudDataType cloudDataType, int i, int i2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || cloudDataType == null || !(i == 1 || i == 2)) {
            el3.d(TAG, "stopRecoveryMetaData, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "stopRecoveryMetaData, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            try {
                el3.d(TAG, "before mCloudSyncService stopRecoveryMetaData module:" + str + LOG_ZONE + str2 + LOG_CLOUD_DATATYPE + cloudDataType + LOG_STOP_TYPE + i + LOG_BIZ_SUBCODE + i2);
                CloudMetaDataSyncMgr.stopRecovery(cloudDataType, str, str2, i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.d(TAG, "stopRecoveryMetaData, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError stopRecoveryMetaDataByModule(String str, CloudDataType cloudDataType, int i, int i2) {
        if (TextUtils.isEmpty(str) || cloudDataType == null || !(i == 1 || i == 2)) {
            el3.d(TAG, "stopRecoveryMetaDataByModule, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "stopRecoveryMetaDataByModule, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            try {
                el3.d(TAG, "before mCloudSyncService stopRecoveryMetaDataByModule module:" + str + LOG_CLOUD_DATATYPE + cloudDataType + LOG_STOP_TYPE + i + LOG_BIZ_SUBCODE + i2);
                CloudMetaDataSyncMgr.stopRecoveryByModule(cloudDataType, str, i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.d(TAG, "stopRecoveryMetaDataByModule, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError stopTransferFilesByDataType(CloudDataType cloudDataType, int i, int i2) {
        if (cloudDataType == null) {
            el3.b(TAG, "stopTransferFilesByDataType cloudDataType is null");
            return CloudKitError.IO_INPUT_PARAM;
        }
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "stopTransferFilesByDataType shutdown cloudDataType:" + cloudDataType + checkShutDown);
            return checkShutDown;
        } else if (this.mCloudSyncService == null) {
            el3.d(TAG, "stopTransferFilesByDataType mCloudSyncService == null cloudDataType:" + cloudDataType + LOG_STOP_TYPE + i + LOG_LIMIT_ERROR_CODE + i2);
            return CloudKitError.NO_ERROR;
        } else {
            try {
                el3.d(TAG, "stopTransferFilesByDataType cloudDataType:" + cloudDataType + LOG_STOP_TYPE + i + LOG_LIMIT_ERROR_CODE + i2);
                this.mCloudSyncService.stopTransferFilesByDataType(cloudDataType, i, i2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.b(TAG, "stopTransferFilesByDataType exception " + e.getMessage() + LOG_STOP_TYPE + i + LOG_CLOUD_DATATYPE + cloudDataType);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }

    @WorkerThread
    public CloudKitError completeRecoveryMetaData(String str, String str2, boolean z, CloudDataType cloudDataType, long j, String str3, IGetBizMetaDataDbAgent iGetBizMetaDataDbAgent, ICompleteRecoveryCallback iCompleteRecoveryCallback) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || cloudDataType == null) {
            el3.d(TAG, "completeRecoveryMetaData, input params is null");
            return CloudKitError.ERROR_INPUT_PARAM;
        } else if (this.serverShutdownSyncService) {
            el3.d(TAG, "completeRecoveryMetaData, server shutdown");
            return CloudKitError.ERROR_SERVER_SHUTDOWN;
        } else {
            checkIsUserChanged(cloudDataType);
            try {
                el3.d(TAG, "before mCloudSyncService completeRecoveryMetaData module:" + str + LOG_ZONE + str2 + ", isSuccess:" + z + LOG_CLOUD_DATATYPE + cloudDataType + LOG_METADATA_TOTAL_COUNT + j);
                CloudMetaDataSyncMgr.completeRecovery(str, str2, z, cloudDataType, j, str3, iGetBizMetaDataDbAgent, iCompleteRecoveryCallback);
                CloudMetaDataTrack.completeRecoveryMetaData("CloudSyncManager.completeRecoveryMetaData", z, cloudDataType.getType());
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.d(TAG, "completeRecoveryMetaData, call service failed, Exception e = " + e.toString());
                return CloudKitError.ERROR_CALL_SERVICE;
            }
        }
    }

    @WorkerThread
    public CloudKitError deleteTransferFilesByModule(String str, String str2) {
        CloudKitError checkShutDown = checkShutDown();
        if (!checkShutDown.isSuccess()) {
            el3.b(TAG, "deleteTransferFilesByModule shutdown module:" + str + LOG_ZONE + str2 + checkShutDown);
            return checkShutDown;
        } else if (!bindCloudSyncServiceIfNeed(checkIsUserChanged(CloudDataType.PRIVATE))) {
            return CloudKitError.IO_BINDER_SERVICE_ERROR;
        } else {
            try {
                this.mCloudSyncService.deleteTransferFilesByModuleZone(str, str2);
                return CloudKitError.NO_ERROR;
            } catch (Exception e) {
                el3.b(TAG, "deleteTransferFileByModule exception " + e.getMessage() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str);
                return CloudKitError.IO_CALL_SERVICE_ERROR;
            }
        }
    }
}
