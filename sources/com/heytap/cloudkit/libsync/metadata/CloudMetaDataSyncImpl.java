package com.heytap.cloudkit.libsync.metadata;

import android.text.TextUtils;
import androidx.annotation.WorkerThread;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.bean.CloudGetMetaDataResult;
import com.heytap.cloudkit.libsync.bean.CloudQueryMetaDataRequest;
import com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataBackupAction;
import com.heytap.cloudkit.libsync.metadata.bean.CloudMetaDataStopParam;
import com.heytap.cloudkit.libsync.metadata.check.CloudMetaDataChecker;
import com.heytap.cloudkit.libsync.metadata.helper.Utils;
import com.heytap.cloudkit.libsync.metadata.repository.CloudMetaDataRepository;
import com.heytap.cloudkit.libsync.metadata.track.CloudMetaDataTrack;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupResponseData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudGetMetaDataRspData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryResponseData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudReportEndRspData;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudReportSyncEndRequest;
import com.heytap.cloudkit.libsync.netrequest.metadata.ReportDetailRspData;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudMetaDataServerCount;
import com.heytap.cloudkit.libsync.service.ReportDbInfo;
import com.oplus.aiunit.vision.ehc;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.fk3;
import com.oplus.aiunit.vision.jd3;
import com.oplus.aiunit.vision.s65;
import com.oplus.aiunit.vision.t65;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.xdo;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes6.dex */
public class CloudMetaDataSyncImpl implements ICloudMetaDataSync {
    private static final int BATCH_UPLOAD_COUNT = 50;
    private static final long DEFAULT_BIZ_METADATA_TOTAL_COUNT = -1;
    private static final long DEFAULT_SYS_VERSION = -1;
    private static final long INIT_SYS_VERSION = 0;
    private static final String KEY_FULL_RECOVERY_TAG_PREFIX = "full_recovery_tag_";
    private static final String KEY_FULL_RECOVERY_TRAN_PREFIX = "full_recovery_tran_";
    private static final String KEY_SYS_VERSION_PREFIX = "sys_version_";
    private static final String LOG_TAG_AFTER_TRANSFER_STOP = "after transfer to stop, result = ";
    private static final String LOG_TAG_BACKUP_STOPPED = "backup stopped reset status, result = ";
    private static final String LOG_TAG_DATA_TYPE = ", cloudDataType = ";
    private static final String LOG_TAG_MODULE = ", module = ";
    private static final String LOG_TAG_RECORD_TYPE_VERSION = ", recordTypeVersion = ";
    private static final String LOG_TAG_REQUEST_SOURCE = ", requestSource = ";
    private static final String LOG_TAG_ZONE = ", zone = ";
    private static final String METHOD_NAME_START_BACKUP = "CloudMetaDataSyncImpl.startBackup";
    private static final String METHOD_NAME_START_RECOVERY = "CloudMetaDataSyncImpl.startRecovery";
    private static final String TAG = "CloudMetaDataSyncImpl";
    private static volatile CloudMetaDataSyncImpl sInstance;
    private int mBatchUploadCount;
    private final Map<String, CloudMetaDataStopParam> mBackupStoppedMap = new ConcurrentHashMap();
    private final Map<String, CloudMetaDataStopParam> mRecoveryStoppedMap = new ConcurrentHashMap();
    private final ReentrantLock mLock = new ReentrantLock();
    private final ReentrantLock mDBLock = new ReentrantLock();
    private final ReentrantLock mStopLock = new ReentrantLock();
    private final Map<String, Boolean> mBackupRunningMap = new ConcurrentHashMap();
    private final Map<String, Boolean> mRecoveryRunningMap = new ConcurrentHashMap();
    private final Map<String, Long> mSysVersionMap = new ConcurrentHashMap();
    private final Map<String, String> mTransparentMap = new ConcurrentHashMap();
    private final Map<String, Boolean> mHasMoreDataMap = new ConcurrentHashMap();

    /* renamed from: com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncImpl$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$heytap$cloudkit$libsync$metadata$CloudMetaDataSyncImpl$TYPE;

        static {
            int[] iArr = new int[TYPE.values().length];
            $SwitchMap$com$heytap$cloudkit$libsync$metadata$CloudMetaDataSyncImpl$TYPE = iArr;
            try {
                iArr[TYPE.BACKUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$heytap$cloudkit$libsync$metadata$CloudMetaDataSyncImpl$TYPE[TYPE.RECOVERY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$heytap$cloudkit$libsync$metadata$CloudMetaDataSyncImpl$TYPE[TYPE.GET_SERVER_COUNT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$heytap$cloudkit$libsync$metadata$CloudMetaDataSyncImpl$TYPE[TYPE.GET_META_DATA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$heytap$cloudkit$libsync$metadata$CloudMetaDataSyncImpl$TYPE[TYPE.QUERY_META_DATA.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$heytap$cloudkit$libsync$metadata$CloudMetaDataSyncImpl$TYPE[TYPE.REPORT_SYNC_END.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes6.dex */
    public interface ReportSyncEndCallBack {
        void onError(CloudKitError cloudKitError);

        void onSuccess(boolean z);
    }

    /* loaded from: classes6.dex */
    public enum TYPE {
        BACKUP,
        RECOVERY,
        GET_SERVER_COUNT,
        GET_META_DATA,
        QUERY_META_DATA,
        REPORT_SYNC_END
    }

    private CloudMetaDataSyncImpl() {
        int i;
        this.mBatchUploadCount = 50;
        CloudServerConfig cloudServerConfig = tsb.e;
        if (cloudServerConfig != null && (i = cloudServerConfig.batchUploadCount) > 0) {
            this.mBatchUploadCount = i;
        }
    }

    private void clearFullRecoveryTransparent(CloudDataType cloudDataType, String str, String str2) {
        el3.d(TAG, String.format("clearFullRecoveryTransparent, cloudDataType = %s, module = %s, zone = %s", cloudDataType, str, str2));
        try {
            ehc.m(cloudDataType, KEY_FULL_RECOVERY_TRAN_PREFIX + Utils.getKey(str, str2), "");
        } catch (Exception e) {
            s65.a(e, new StringBuilder("clearFullRecoveryTransparent error:"), TAG);
        }
    }

    private <T> CloudKitError getError(TYPE type, CloudBaseResponse<T> cloudBaseResponse) {
        CloudKitError cloudKitError;
        switch (AnonymousClass1.$SwitchMap$com$heytap$cloudkit$libsync$metadata$CloudMetaDataSyncImpl$TYPE[type.ordinal()]) {
            case 1:
                if (cloudBaseResponse.code != CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
                    cloudKitError = CloudKitError.ERROR_BACKUP_RESPONSE;
                    break;
                } else {
                    cloudKitError = CloudKitError.ERROR_BACKUP_NETWORK_EXCEPTION;
                    break;
                }
            case 2:
                if (cloudBaseResponse.code != CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
                    cloudKitError = CloudKitError.ERROR_RECOVERY_RESPONSE;
                    break;
                } else {
                    cloudKitError = CloudKitError.ERROR_RECOVERY_NETWORK_EXCEPTION;
                    break;
                }
            case 3:
                if (cloudBaseResponse.code != CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
                    cloudKitError = CloudKitError.ERROR_GET_SERVER_COUNT;
                    break;
                } else {
                    cloudKitError = CloudKitError.ERROR_GET_SERVER_COUNT_NETWORK_EXCEPTION;
                    break;
                }
            case 4:
                if (cloudBaseResponse.code != CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
                    cloudKitError = CloudKitError.ERROR_GET_META_DATA;
                    break;
                } else {
                    cloudKitError = CloudKitError.ERROR_GET_META_DATA_NETWORK_EXCEPTION;
                    break;
                }
            case 5:
                if (cloudBaseResponse.code != CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
                    cloudKitError = CloudKitError.ERROR_QUERY_META_DATA;
                    break;
                } else {
                    cloudKitError = CloudKitError.ERROR_QUERY_META_DATA_NETWORK_EXCEPTION;
                    break;
                }
            case 6:
                if (cloudBaseResponse.code != CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
                    cloudKitError = CloudKitError.ERROR_REPORT_SYNC_END;
                    break;
                } else {
                    cloudKitError = CloudKitError.ERROR_REPORT_SYNC_END_NETWORK_EXCEPTION;
                    break;
                }
            default:
                cloudKitError = CloudKitError.ERROR_OTHER;
                break;
        }
        CloudKitError createByFormat = CloudKitError.createByFormat(cloudKitError, String.valueOf(cloudBaseResponse.code), cloudBaseResponse.errmsg);
        CloudKitError.setServerRspInfo(createByFormat, cloudBaseResponse);
        return createByFormat;
    }

    private boolean getFullRecoveryTag(CloudDataType cloudDataType, String str, String str2) {
        el3.d(TAG, String.format("getFullRecoveryTag, cloudDataType = %s, module = %s, zone = %s", cloudDataType, str, str2));
        String a2 = CloudDataBase.k(cloudDataType).h().a(KEY_FULL_RECOVERY_TAG_PREFIX + Utils.getKey(str, str2));
        if (TextUtils.isEmpty(a2)) {
            return true;
        }
        return Boolean.parseBoolean(a2);
    }

    public static CloudMetaDataSyncImpl getInstance() {
        if (sInstance == null) {
            synchronized (CloudMetaDataSyncImpl.class) {
                if (sInstance == null) {
                    sInstance = new CloudMetaDataSyncImpl();
                }
            }
        }
        return sInstance;
    }

    private CloudMetaDataStopParam getStopParam(int i, int i2, boolean z) {
        CloudKitError cloudKitError;
        if (z) {
            if (i == 2) {
                cloudKitError = CloudKitError.ERROR_BACKUP_STOPPED_LIMIT;
            } else {
                cloudKitError = CloudKitError.ERROR_BACKUP_STOPPED_MANUAL;
            }
        } else if (i == 2) {
            cloudKitError = CloudKitError.ERROR_RECOVERY_STOPPED_LIMIT;
        } else {
            cloudKitError = CloudKitError.ERROR_RECOVERY_STOPPED_MANUAL;
        }
        CloudMetaDataStopParam cloudMetaDataStopParam = new CloudMetaDataStopParam();
        cloudMetaDataStopParam.setCloudKitError(CloudKitError.createStopError(cloudKitError, i2));
        el3.d(TAG, "getStopParam, " + cloudMetaDataStopParam);
        return cloudMetaDataStopParam;
    }

    @WorkerThread
    private long getSysVersion(String str, String str2, CloudDataType cloudDataType) {
        String a2 = CloudDataBase.k(cloudDataType).h().a(KEY_SYS_VERSION_PREFIX + Utils.getKey(str, str2));
        if (TextUtils.isEmpty(a2)) {
            return 0;
        }
        return Long.parseLong(a2);
    }

    private boolean hasMoreDownloadData(CloudRecoveryResponseData cloudRecoveryResponseData) {
        if (cloudRecoveryResponseData == null) {
            return false;
        }
        return cloudRecoveryResponseData.isHasMore();
    }

    private <T> boolean isResponseSuccess(CloudBaseResponse<T> cloudBaseResponse) {
        if (cloudBaseResponse != null && cloudBaseResponse.code == 200) {
            return true;
        }
        return false;
    }

    private void removeFullRecoveryIfNeeded(CloudDataType cloudDataType, String str, String str2, boolean z) {
        el3.d(TAG, String.format("removeFullRecoveryIfNeeded, cloudDataType = %s, module = %s, zone = %s, hasMoreData = %s", cloudDataType, str, str2, Boolean.valueOf(z)));
        if (!z) {
            setFullRecoveryTag(cloudDataType, str, str2, false);
            clearFullRecoveryTransparent(cloudDataType, str, str2);
        }
    }

    private ReportDetailRspData reportSysVersion(String str, String str2, CloudDataType cloudDataType, long j, long j2, String str3, boolean z) {
        String str4;
        String str5;
        ReportDbInfo e = jd3.e();
        ReportDetailRspData reportDetailRspData = null;
        if (e == null || TextUtils.isEmpty(e.reportDbFileId)) {
            str5 = null;
            str4 = null;
        } else {
            String str6 = e.reportId;
            str5 = e.reportDbFileId;
            str4 = str6;
        }
        CloudBaseResponse<String> reportMetaDataSysVersion = CloudMetaDataRepository.getInstance().reportMetaDataSysVersion(str, str2, cloudDataType, j, j2, str3, z, str4, str5);
        if (reportMetaDataSysVersion.code == 200 && !TextUtils.isEmpty(str5)) {
            el3.d(TAG, "reportSysVersion unload success, clear reportDbFileId and reportDbId");
            jd3.j(null);
        }
        if (!TextUtils.isEmpty(reportMetaDataSysVersion.data)) {
            reportDetailRspData = (ReportDetailRspData) t65.c(ReportDetailRspData.class, reportMetaDataSysVersion.data);
        }
        el3.d(TAG, "reportSysVersion, response = " + reportMetaDataSysVersion);
        return reportDetailRspData;
    }

    private void setFullRecoveryIfNeeded(CloudDataType cloudDataType, String str, String str2, long j) {
        el3.d(TAG, String.format("setFullRecoveryIfNeeded, cloudDataType = %s, module = %s, zone = %s, sysVersion = %s", cloudDataType, str, str2, Long.valueOf(j)));
        if (j == 0) {
            setFullRecoveryTag(cloudDataType, str, str2, true);
        }
    }

    private void setFullRecoveryTag(CloudDataType cloudDataType, String str, String str2, boolean z) {
        try {
            ehc.l(KEY_FULL_RECOVERY_TAG_PREFIX + Utils.getKey(str, str2), z, cloudDataType);
        } catch (Exception e) {
            s65.a(e, new StringBuilder("setFullRecoveryTag exception "), TAG);
        }
    }

    private void setFullRecoveryTransparent(CloudDataType cloudDataType, String str, String str2, String str3) {
        try {
            ehc.m(cloudDataType, KEY_FULL_RECOVERY_TRAN_PREFIX + Utils.getKey(str, str2), str3);
            el3.d(TAG, String.format("setFullRecoveryTransparent, cloudDataType = %s, module = %s, zone = %s, transparent = %s", cloudDataType, str, str2, str3));
        } catch (Exception e) {
            s65.a(e, new StringBuilder("setTransparent exception "), TAG);
        }
    }

    @WorkerThread
    private long setSysVersion(String str, String str2, long j, CloudDataType cloudDataType) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return 0;
        }
        String str3 = KEY_SYS_VERSION_PREFIX + Utils.getKey(str, str2);
        try {
            String valueOf = String.valueOf(j);
            fk3 fk3 = new fk3();
            fk3.a(str3);
            fk3.b = valueOf;
            return CloudDataBase.k(cloudDataType).h().c(fk3);
        } catch (Exception unused) {
            el3.b(TAG, "setSysVersion exception ");
            return 0;
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public CloudKitError clearSysVersion(String str, String str2, CloudDataType cloudDataType) {
        this.mDBLock.lock();
        CloudKitError cloudKitError = CloudKitError.NO_ERROR;
        try {
            el3.d(TAG, "clearSysVersion module = " + str + LOG_TAG_ZONE + str2 + LOG_TAG_DATA_TYPE + cloudDataType);
            if (cloudDataType != null) {
                long sysVersion = setSysVersion(str, str2, 0, cloudDataType);
                clearFullRecoveryTransparent(cloudDataType, str, str2);
                CloudMetaDataTrack.clearSysVersionImpl("CloudMetaDataSyncImpl.clearSysVersion", cloudDataType.getType());
                if (sysVersion <= 0) {
                    el3.b(TAG, "clearSysVersion module = " + str + LOG_TAG_ZONE + str2 + LOG_TAG_DATA_TYPE + cloudDataType + "fail :" + sysVersion);
                    cloudKitError = CloudKitError.RESET_SYS_VERSION_FAIL;
                }
            }
            return cloudKitError;
        } finally {
            this.mDBLock.unlock();
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void clearSysVersionByDataType(CloudDataType cloudDataType) {
        this.mDBLock.lock();
        try {
            el3.d(TAG, "clearSysVersionByDataType cloudDataType:" + cloudDataType);
            if (cloudDataType != null) {
                try {
                    int c = ehc.c(cloudDataType, KEY_SYS_VERSION_PREFIX);
                    el3.d(TAG, "clearSysVersionByDataType delete count:" + c);
                    int c2 = ehc.c(cloudDataType, KEY_FULL_RECOVERY_TRAN_PREFIX);
                    el3.d(TAG, "clearRecoveryTransparentByDataType result :" + c2);
                } catch (Exception e) {
                    el3.b(TAG, "clearSysVersionByDataType deleteByPrefix " + e.getMessage());
                }
                CloudMetaDataTrack.clearSysVersionImpl("CloudMetaDataSyncImpl.clearSysVersionByDataType", cloudDataType.getType());
            }
        } finally {
            this.mDBLock.unlock();
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void clearSysVersionByModule(String str, CloudDataType cloudDataType) {
        this.mDBLock.lock();
        try {
            el3.d(TAG, "clearSysVersionByModule module = " + str + LOG_TAG_DATA_TYPE + cloudDataType);
            if (cloudDataType != null) {
                try {
                    int c = ehc.c(cloudDataType, KEY_SYS_VERSION_PREFIX + str);
                    el3.d(TAG, "clearSysVersionByModule delete count:" + c);
                    int c2 = ehc.c(cloudDataType, KEY_FULL_RECOVERY_TRAN_PREFIX + str);
                    el3.d(TAG, "clearRecoveryTransparentByModule result :" + c2);
                } catch (Exception e) {
                    el3.b(TAG, "clearSysVersionByModule exception " + e.getMessage());
                }
                CloudMetaDataTrack.clearSysVersionImpl("CloudMetaDataSyncImpl.clearSysVersionByModule", cloudDataType.getType());
            }
        } finally {
            this.mDBLock.unlock();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0130 A[Catch: all -> 0x018c, TryCatch #0 {all -> 0x018c, blocks: (B:3:0x0029, B:5:0x0064, B:7:0x0075, B:11:0x0084, B:13:0x008c, B:15:0x009f, B:17:0x00bc, B:19:0x00c1, B:20:0x00d7, B:22:0x0106, B:26:0x0110, B:27:0x0115, B:29:0x0130, B:31:0x0143, B:34:0x0152, B:36:0x0167, B:38:0x0171, B:39:0x0179, B:41:0x017f, B:42:0x0186, B:46:0x018f, B:48:0x01a3, B:49:0x01b1), top: B:54:0x0029 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void completeRecovery(java.lang.String r23, java.lang.String r24, boolean r25, com.heytap.cloudkit.libsync.service.CloudDataType r26, long r27, java.lang.String r29, com.heytap.cloudkit.libsync.metadata.IGetBizMetaDataDbAgent r30, com.heytap.cloudkit.libsync.metadata.ICompleteRecoveryCallback r31) {
        /*
        // Method dump skipped, instructions count: 459
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncImpl.completeRecovery(java.lang.String, java.lang.String, boolean, com.heytap.cloudkit.libsync.service.CloudDataType, long, java.lang.String, com.heytap.cloudkit.libsync.metadata.IGetBizMetaDataDbAgent, com.heytap.cloudkit.libsync.metadata.ICompleteRecoveryCallback):void");
    }

    public String getFullRecoveryTransparent(CloudDataType cloudDataType, String str, String str2) {
        String a2 = CloudDataBase.k(cloudDataType).h().a(KEY_FULL_RECOVERY_TRAN_PREFIX + Utils.getKey(str, str2));
        el3.d(TAG, String.format("getFullRecoveryTransparent, cloudDataType = %s, module = %s, zone = %s, transparent = %s", cloudDataType, str, str2, a2));
        if (a2 == null) {
            return "";
        }
        return a2;
    }

    public CloudGetMetaDataResult getMetaDataList(String str, String str2, String str3, CloudDataType cloudDataType, List<String> list) {
        CloudKitError cloudKitError = CloudKitError.NO_ERROR;
        el3.d(TAG, String.format("getMetaDataLis module:%s, zone:%s, requestSource:%s, cloudDataType:%s, recordIds:%s", str, str2, str3, cloudDataType, list));
        CloudBaseResponse<CloudGetMetaDataRspData> metaDataList = CloudMetaDataRepository.getInstance().getMetaDataList(str, str2, str3, cloudDataType, list);
        if (metaDataList == null) {
            el3.b(TAG, "getMetaDataLis response is null");
            return new CloudGetMetaDataResult(CloudKitError.ERROR_GET_META_DATA_RSP_NULL);
        } else if (!isResponseSuccess(metaDataList)) {
            el3.b(TAG, "getMetaDataLis rsp error code:" + metaDataList.code + ", errmsg:" + metaDataList.errmsg);
            return new CloudGetMetaDataResult(getError(TYPE.GET_META_DATA, metaDataList));
        } else {
            CloudGetMetaDataRspData cloudGetMetaDataRspData = metaDataList.data;
            if (cloudGetMetaDataRspData != null) {
                return new CloudGetMetaDataResult(cloudKitError, cloudGetMetaDataRspData.getRecords());
            }
            el3.b(TAG, "getMetaDataLis responseData is null");
            return new CloudGetMetaDataResult(CloudKitError.ERROR_GET_META_DATA_RSP_DATA_NULL);
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public CloudMetaDataServerCount getServerCount(String str, String str2, String str3, CloudDataType cloudDataType, int i) {
        Long l;
        long j;
        CloudKitError cloudKitError = CloudKitError.NO_ERROR;
        StringBuilder a2 = xdo.a("getServerCount module = ", str, LOG_TAG_ZONE, str2, LOG_TAG_REQUEST_SOURCE);
        a2.append(str3);
        a2.append(LOG_TAG_DATA_TYPE);
        a2.append(cloudDataType);
        a2.append(LOG_TAG_RECORD_TYPE_VERSION);
        a2.append(i);
        el3.d(TAG, a2.toString());
        CloudBaseResponse<Long> serverMetaCount = CloudMetaDataRepository.getInstance().getServerMetaCount(str, cloudDataType, str2, str3);
        if (isResponseSuccess(serverMetaCount)) {
            l = serverMetaCount.data;
        } else {
            cloudKitError = getError(TYPE.GET_SERVER_COUNT, serverMetaCount);
            l = null;
        }
        if (l != null) {
            j = l.longValue();
        } else {
            j = 0;
        }
        el3.d(TAG, "getServerCount totalCount = " + j + ", cloudKitError = " + cloudKitError);
        return new CloudMetaDataServerCount(j, cloudKitError);
    }

    public void reportSyncEnd(String str, String str2, CloudDataType cloudDataType, String str3, ReportSyncEndCallBack reportSyncEndCallBack) {
        boolean z;
        if (this.mBackupRunningMap.size() > 0) {
            el3.b(TAG, "reportSyncEnd error , backup is running");
            reportSyncEndCallBack.onError(CloudKitError.ERROR_BACKUP_IMPL_ALREADY_RUNNING);
        }
        if (this.mRecoveryRunningMap.size() > 0) {
            el3.b(TAG, "reportSyncEnd error , recovery is running");
            reportSyncEndCallBack.onError(CloudKitError.ERROR_RECOVERY_IMPL_ALREADY_RUNNING);
        }
        CloudBaseResponse<CloudReportEndRspData> reportSyncEnd = CloudMetaDataRepository.getInstance().reportSyncEnd(str, cloudDataType, new CloudReportSyncEndRequest(str2, getSysVersion(str, str2, cloudDataType), str3));
        el3.d(TAG, "reportSyncEnd result:" + reportSyncEnd);
        if (isResponseSuccess(reportSyncEnd)) {
            CloudReportEndRspData cloudReportEndRspData = reportSyncEnd.data;
            if (cloudReportEndRspData == null || !cloudReportEndRspData.isNeedReportDetail()) {
                z = false;
            } else {
                z = true;
            }
            reportSyncEndCallBack.onSuccess(z);
            return;
        }
        reportSyncEndCallBack.onError(getError(TYPE.REPORT_SYNC_END, reportSyncEnd));
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void startBackup(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudMetaDataBackupAction iCloudMetaDataBackupAction) {
        CloudKitError check;
        CloudKitError cloudKitError;
        String str4;
        String str5;
        CloudKitError cloudKitError2;
        CloudKitError cloudKitError3;
        String str6;
        ICloudMetaDataBackupAction iCloudMetaDataBackupAction2;
        CloudKitError obtainBatchUploadList;
        CloudBackupResponseData cloudBackupResponseData;
        String str7 = str3;
        ICloudMetaDataBackupAction iCloudMetaDataBackupAction3 = iCloudMetaDataBackupAction;
        if (!Utils.checkNotNull(str, str2, str7, cloudDataType, iCloudMetaDataBackupAction3)) {
            el3.d(TAG, "invalid input params");
            return;
        }
        this.mLock.lock();
        Boolean bool = this.mBackupRunningMap.get(Utils.getKey(cloudDataType, str, str2));
        String str8 = METHOD_NAME_START_BACKUP;
        if (bool != null) {
            this.mLock.unlock();
            el3.d(TAG, "startBackup, metadata backup is already running");
            CloudKitError cloudKitError4 = CloudKitError.ERROR_BACKUP_IMPL_ALREADY_RUNNING;
            CloudMetaDataTrack.onBackupImplError(str, str8, cloudKitError4.getInnerErrorCode(), cloudKitError4.getErrorMsg());
            iCloudMetaDataBackupAction3.onError(cloudKitError4);
        } else if (this.mRecoveryRunningMap.get(Utils.getKey(cloudDataType, str, str2)) != null) {
            this.mLock.unlock();
            el3.d(TAG, "startBackup, metadata recovery is already running");
            CloudKitError cloudKitError5 = CloudKitError.ERROR_RECOVERY_IMPL_ALREADY_RUNNING;
            CloudMetaDataTrack.onBackupImplError(str, str8, cloudKitError5.getInnerErrorCode(), cloudKitError5.getErrorMsg());
            iCloudMetaDataBackupAction3.onError(cloudKitError5);
        } else {
            this.mBackupRunningMap.put(Utils.getKey(cloudDataType, str, str2), Boolean.TRUE);
            this.mLock.unlock();
            iCloudMetaDataBackupAction3.init(this.mBatchUploadCount);
            CloudKitError checkInputDataSource = iCloudMetaDataBackupAction.checkInputDataSource();
            CloudKitError cloudKitError6 = CloudKitError.NO_ERROR;
            String str9 = LOG_TAG_BACKUP_STOPPED;
            String str10 = LOG_TAG_AFTER_TRANSFER_STOP;
            if (checkInputDataSource != cloudKitError6) {
                el3.d(TAG, "checkInputDataSource failed, result = " + checkInputDataSource);
                this.mStopLock.lock();
                CloudMetaDataStopParam cloudMetaDataStopParam = this.mBackupStoppedMap.get(Utils.getKey(cloudDataType, str, str2));
                if (cloudMetaDataStopParam != null) {
                    this.mBackupStoppedMap.remove(Utils.getKey(cloudDataType, str, str2));
                    el3.d(TAG, str9 + checkInputDataSource);
                    checkInputDataSource = cloudMetaDataStopParam.getCloudKitError();
                    el3.d(TAG, str10 + checkInputDataSource);
                }
                this.mBackupRunningMap.remove(Utils.getKey(cloudDataType, str, str2));
                this.mStopLock.unlock();
                iCloudMetaDataBackupAction3.onError(checkInputDataSource);
                CloudMetaDataTrack.onBackupImplError(str, str8, checkInputDataSource.getInnerErrorCode(), checkInputDataSource.getErrorMsg());
                return;
            }
            iCloudMetaDataBackupAction.prepareNextBackup();
            CloudMetaDataChecker cloudMetaDataChecker = new CloudMetaDataChecker();
            ArrayList arrayList = new ArrayList();
            while (true) {
                check = cloudMetaDataChecker.check();
                cloudKitError = CloudKitError.NO_ERROR;
                if (check != cloudKitError) {
                    break;
                }
                obtainBatchUploadList = iCloudMetaDataBackupAction3.obtainBatchUploadList(arrayList);
                if (obtainBatchUploadList != cloudKitError) {
                    el3.d(TAG, "obtainBatchUploadList failed, result = " + obtainBatchUploadList);
                    break;
                } else if (arrayList.isEmpty()) {
                    el3.d(TAG, "batchList is empty");
                    break;
                } else {
                    CloudMetaDataStopParam cloudMetaDataStopParam2 = this.mBackupStoppedMap.get(Utils.getKey(cloudDataType, str, str2));
                    if (cloudMetaDataStopParam2 != null) {
                        check = cloudMetaDataStopParam2.getCloudKitError();
                        el3.d(TAG, str10 + check);
                        el3.d(TAG, "backup stopped, before uploadBatchMetaDataSync");
                        break;
                    }
                    StringBuilder a2 = xdo.a("performBatchUpload module = ", str, LOG_TAG_ZONE, str2, LOG_TAG_REQUEST_SOURCE);
                    a2.append(str7);
                    a2.append(LOG_TAG_DATA_TYPE);
                    a2.append(cloudDataType);
                    a2.append(LOG_TAG_RECORD_TYPE_VERSION);
                    a2.append(i);
                    el3.d(TAG, a2.toString());
                    long sysVersion = getSysVersion(str, str2, cloudDataType);
                    el3.d(TAG, "performBatchUpload, sysVersion = " + sysVersion);
                    cloudKitError2 = cloudKitError;
                    str5 = str9;
                    str4 = str8;
                    CloudBaseResponse<CloudBackupResponseData> uploadBatchMetaDataSync = CloudMetaDataRepository.getInstance().uploadBatchMetaDataSync(str, str2, str3, cloudDataType, sysVersion, i, arrayList);
                    if (isResponseSuccess(uploadBatchMetaDataSync)) {
                        cloudBackupResponseData = uploadBatchMetaDataSync.data;
                        cloudKitError3 = obtainBatchUploadList;
                    } else {
                        CloudMetaDataStopParam cloudMetaDataStopParam3 = this.mBackupStoppedMap.get(Utils.getKey(cloudDataType, str, str2));
                        if (cloudMetaDataStopParam3 != null) {
                            cloudKitError3 = cloudMetaDataStopParam3.getCloudKitError();
                            el3.d(TAG, str10 + cloudKitError3);
                            el3.d(TAG, "backup stopped, network cancelled, code = " + uploadBatchMetaDataSync.code + ", errMsg = " + uploadBatchMetaDataSync.errmsg);
                        } else {
                            cloudKitError3 = getError(TYPE.BACKUP, uploadBatchMetaDataSync);
                        }
                        cloudBackupResponseData = null;
                    }
                    if (cloudKitError3 != cloudKitError2) {
                        el3.d(TAG, "performBatchUpload failed, result = " + cloudKitError3);
                        iCloudMetaDataBackupAction2 = iCloudMetaDataBackupAction;
                        str6 = str10;
                        break;
                    }
                    iCloudMetaDataBackupAction2 = iCloudMetaDataBackupAction;
                    str6 = str10;
                    cloudKitError3 = iCloudMetaDataBackupAction2.saveBatchResponseData(cloudBackupResponseData);
                    if (cloudKitError3 != cloudKitError2) {
                        el3.d(TAG, "saveBatchResponseData failed, result = " + cloudKitError3);
                        break;
                    }
                    CloudMetaDataStopParam cloudMetaDataStopParam4 = this.mBackupStoppedMap.get(Utils.getKey(cloudDataType, str, str2));
                    if (cloudMetaDataStopParam4 != null) {
                        cloudKitError3 = cloudMetaDataStopParam4.getCloudKitError();
                        el3.d(TAG, str6 + cloudKitError3);
                        el3.d(TAG, "backup stopped, before next loop");
                        break;
                    }
                    iCloudMetaDataBackupAction.prepareNextBackup();
                    str7 = str3;
                    iCloudMetaDataBackupAction3 = iCloudMetaDataBackupAction2;
                    str10 = str6;
                    arrayList = arrayList;
                    str9 = str5;
                    str8 = str4;
                }
            }
            check = obtainBatchUploadList;
            cloudKitError2 = cloudKitError;
            str6 = str10;
            str5 = str9;
            str4 = str8;
            iCloudMetaDataBackupAction2 = iCloudMetaDataBackupAction3;
            cloudKitError3 = check;
            if (cloudKitError3 != cloudKitError2) {
                el3.d(TAG, "onError, result = " + cloudKitError3);
                this.mStopLock.lock();
                CloudMetaDataStopParam cloudMetaDataStopParam5 = this.mBackupStoppedMap.get(Utils.getKey(cloudDataType, str, str2));
                if (cloudMetaDataStopParam5 != null) {
                    this.mBackupStoppedMap.remove(Utils.getKey(cloudDataType, str, str2));
                    el3.d(TAG, str5 + cloudKitError3);
                    cloudKitError3 = cloudMetaDataStopParam5.getCloudKitError();
                    el3.d(TAG, str6 + cloudKitError3);
                }
                this.mBackupRunningMap.remove(Utils.getKey(cloudDataType, str, str2));
                this.mStopLock.unlock();
                iCloudMetaDataBackupAction2.onError(cloudKitError3);
                CloudMetaDataTrack.onBackupImplError(str, str4, cloudKitError3.getInnerErrorCode(), cloudKitError3.getErrorMsg());
                return;
            }
            el3.d(TAG, "onBackupSuccess");
            this.mStopLock.lock();
            if (this.mBackupStoppedMap.get(Utils.getKey(cloudDataType, str, str2)) != null) {
                this.mBackupStoppedMap.remove(Utils.getKey(cloudDataType, str, str2));
                el3.d(TAG, str5 + cloudKitError3);
            }
            this.mBackupRunningMap.remove(Utils.getKey(cloudDataType, str, str2));
            this.mStopLock.unlock();
            iCloudMetaDataBackupAction.onSuccess();
            iCloudMetaDataBackupAction2.afterSuccess(str4);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x02ce  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x035e  */
    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @androidx.annotation.WorkerThread
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void startRecovery(java.lang.String r28, java.lang.String r29, java.lang.String r30, com.heytap.cloudkit.libsync.service.CloudDataType r31, int r32, com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataRecoveryAction r33) {
        /*
        // Method dump skipped, instructions count: 934
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncImpl.startRecovery(java.lang.String, java.lang.String, java.lang.String, com.heytap.cloudkit.libsync.service.CloudDataType, int, com.heytap.cloudkit.libsync.metadata.adapter.ICloudMetaDataRecoveryAction):void");
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void stopAllBackup(int i, int i2) {
        this.mStopLock.lock();
        if (this.mBackupRunningMap.size() == 0) {
            el3.d(TAG, "stopAllBackup, No backup is running");
            this.mStopLock.unlock();
            return;
        }
        for (String str : this.mBackupRunningMap.keySet()) {
            this.mBackupStoppedMap.put(str, getStopParam(i, i2, true));
            el3.d(TAG, "stopAllBackup, key = " + str);
            CloudMetaDataRepository.getInstance().stopUpload(str, i, i2);
        }
        this.mStopLock.unlock();
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void stopAllBackupAndRecovery(int i, int i2) {
        el3.d(TAG, "stopAllBackupAndRecovery");
        stopAllBackup(i, i2);
        stopAllRecovery(i, i2);
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void stopAllRecovery(int i, int i2) {
        this.mStopLock.lock();
        if (this.mRecoveryRunningMap.size() == 0) {
            el3.d(TAG, "stopAllRecovery, No recovery is running");
            this.mStopLock.unlock();
            return;
        }
        for (String str : this.mRecoveryRunningMap.keySet()) {
            this.mRecoveryStoppedMap.put(str, getStopParam(i, i2, false));
            el3.d(TAG, "stopAllRecovery, key = " + str);
            CloudMetaDataRepository.getInstance().stopDownload(str, i, i2);
        }
        this.mStopLock.unlock();
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void stopBackup(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
        if (cloudDataType != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.mStopLock.lock();
            if (this.mBackupRunningMap.get(Utils.getKey(cloudDataType, str, str2)) != null) {
                this.mBackupStoppedMap.put(Utils.getKey(cloudDataType, str, str2), getStopParam(i, i2, true));
                el3.d(TAG, "stopBackup, cloudDataType = " + cloudDataType.getType() + LOG_TAG_MODULE + str + LOG_TAG_ZONE + str2);
                this.mStopLock.unlock();
                CloudMetaDataRepository.getInstance().stopUpload(Utils.getKey(cloudDataType, str, str2), i, i2);
                return;
            }
            el3.d(TAG, "No specified backup is running, cloudDataType = " + cloudDataType.getType() + LOG_TAG_MODULE + str + LOG_TAG_ZONE + str2);
            this.mStopLock.unlock();
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void stopBackupByDataType(CloudDataType cloudDataType, int i, int i2) {
        if (cloudDataType != null) {
            this.mStopLock.lock();
            if (this.mBackupRunningMap.size() == 0) {
                el3.d(TAG, "stopBackupByDataType, No backup is running, cloudDataType = " + cloudDataType.getType());
                this.mStopLock.unlock();
                return;
            }
            boolean z = false;
            for (String str : this.mBackupRunningMap.keySet()) {
                if (str.startsWith(cloudDataType.getType())) {
                    this.mBackupStoppedMap.put(str, getStopParam(i, i2, true));
                    el3.d(TAG, "stopBackupByDataType, cloudDataType = " + cloudDataType.getType());
                    CloudMetaDataRepository.getInstance().stopUpload(str, i, i2);
                    z = true;
                }
            }
            if (!z) {
                el3.d(TAG, "stopBackupByDataType, No specified backup is running, cloudDataType = " + cloudDataType.getType());
            }
            this.mStopLock.unlock();
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void stopBackupByModule(CloudDataType cloudDataType, String str, int i, int i2) {
        if (!(cloudDataType == null || TextUtils.isEmpty(str))) {
            this.mStopLock.lock();
            if (this.mBackupRunningMap.size() == 0) {
                el3.d(TAG, "stopBackupByModule, No backup is running, cloudDataType = " + cloudDataType.getType() + LOG_TAG_MODULE + str);
                this.mStopLock.unlock();
                return;
            }
            boolean z = false;
            for (String str2 : this.mBackupRunningMap.keySet()) {
                if (str2.startsWith(Utils.getKey(cloudDataType, str))) {
                    this.mBackupStoppedMap.put(str2, getStopParam(i, i2, true));
                    el3.d(TAG, "stopBackupByModule, cloudDataType = " + cloudDataType.getType() + LOG_TAG_MODULE + str);
                    CloudMetaDataRepository.getInstance().stopUpload(str2, i, i2);
                    z = true;
                }
            }
            if (!z) {
                el3.d(TAG, "stopBackupByModule, No specified backup is running, cloudDataType = " + cloudDataType.getType() + LOG_TAG_MODULE + str);
            }
            this.mStopLock.unlock();
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void stopRecovery(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
        if (cloudDataType != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            this.mStopLock.lock();
            if (this.mRecoveryRunningMap.get(Utils.getKey(cloudDataType, str, str2)) != null) {
                this.mRecoveryStoppedMap.put(Utils.getKey(cloudDataType, str, str2), getStopParam(i, i2, false));
                el3.d(TAG, "stopRecovery, cloudDataType = " + cloudDataType.getType() + LOG_TAG_MODULE + str + LOG_TAG_ZONE + str2);
                this.mStopLock.unlock();
                CloudMetaDataRepository.getInstance().stopDownload(Utils.getKey(cloudDataType, str, str2), i, i2);
                return;
            }
            el3.d(TAG, "No specified recovery is running, cloudDataType = " + cloudDataType.getType() + LOG_TAG_MODULE + str + LOG_TAG_ZONE + str2);
            this.mStopLock.unlock();
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void stopRecoveryByDataType(CloudDataType cloudDataType, int i, int i2) {
        if (cloudDataType != null) {
            this.mStopLock.lock();
            if (this.mRecoveryRunningMap.size() == 0) {
                el3.d(TAG, "stopRecoveryByDataType, No recovery is running, cloudDataType = " + cloudDataType.getType());
                this.mStopLock.unlock();
                return;
            }
            boolean z = false;
            for (String str : this.mRecoveryRunningMap.keySet()) {
                if (str.startsWith(cloudDataType.getType())) {
                    this.mRecoveryStoppedMap.put(str, getStopParam(i, i2, false));
                    el3.d(TAG, "stopRecoveryByDataType, cloudDataType = " + cloudDataType.getType());
                    CloudMetaDataRepository.getInstance().stopDownload(str, i, i2);
                    z = true;
                }
            }
            if (!z) {
                el3.d(TAG, "stopRecoveryByDataType, No specified recovery is running, cloudDataType = " + cloudDataType.getType());
            }
            this.mStopLock.unlock();
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void stopRecoveryByModule(CloudDataType cloudDataType, String str, int i, int i2) {
        if (!(cloudDataType == null || TextUtils.isEmpty(str))) {
            this.mStopLock.lock();
            if (this.mRecoveryRunningMap.size() == 0) {
                el3.d(TAG, "stopRecoveryByModule, No recovery is running, cloudDataType = " + cloudDataType.getType() + LOG_TAG_MODULE + str);
                this.mStopLock.unlock();
                return;
            }
            boolean z = false;
            for (String str2 : this.mRecoveryRunningMap.keySet()) {
                if (str2.startsWith(Utils.getKey(cloudDataType, str))) {
                    this.mRecoveryStoppedMap.put(str2, getStopParam(i, i2, false));
                    el3.d(TAG, "stopRecoveryByModule, cloudDataType = " + cloudDataType.getType() + LOG_TAG_MODULE + str);
                    CloudMetaDataRepository.getInstance().stopDownload(str2, i, i2);
                    z = true;
                }
            }
            if (!z) {
                el3.d(TAG, "stopRecoveryByModule, No specified recovery is running, cloudDataType = " + cloudDataType.getType() + LOG_TAG_MODULE + str);
            }
            this.mStopLock.unlock();
        }
    }

    public CloudGetMetaDataResult getMetaDataList(String str, CloudDataType cloudDataType, CloudQueryMetaDataRequest cloudQueryMetaDataRequest) {
        CloudKitError cloudKitError = CloudKitError.NO_ERROR;
        el3.d(TAG, String.format("getMetaDataLis cloudQueryMetaDataRequest module:%s, cloudDataType:%s, cloudQueryMetaDataRequest:%s", str, cloudDataType, cloudQueryMetaDataRequest));
        CloudBaseResponse<CloudGetMetaDataRspData> metaDataList = CloudMetaDataRepository.getInstance().getMetaDataList(str, cloudDataType, cloudQueryMetaDataRequest);
        if (metaDataList == null) {
            el3.b(TAG, "getMetaDataLis cloudQueryMetaDataRequest response is null");
            return new CloudGetMetaDataResult(CloudKitError.ERROR_QUERY_META_DATA_RSP_NULL);
        } else if (!isResponseSuccess(metaDataList)) {
            el3.b(TAG, "getMetaDataLis cloudQueryMetaDataRequest rsp error code:" + metaDataList.code + ", errmsg:" + metaDataList.errmsg);
            return new CloudGetMetaDataResult(getError(TYPE.QUERY_META_DATA, metaDataList));
        } else {
            CloudGetMetaDataRspData cloudGetMetaDataRspData = metaDataList.data;
            if (cloudGetMetaDataRspData != null) {
                return new CloudGetMetaDataResult(cloudKitError, cloudGetMetaDataRspData.getRecords());
            }
            el3.b(TAG, "getMetaDataLis cloudQueryMetaDataRequest responseData is null");
            return new CloudGetMetaDataResult(CloudKitError.ERROR_QUERY_META_DATA_RSP_DATA_NULL);
        }
    }

    @Override // com.heytap.cloudkit.libsync.metadata.ICloudMetaDataSync
    @WorkerThread
    public void completeRecovery(String str, String str2, boolean z, CloudDataType cloudDataType, long j) {
        completeRecovery(str, str2, z, cloudDataType, j, "", null, null);
    }
}
