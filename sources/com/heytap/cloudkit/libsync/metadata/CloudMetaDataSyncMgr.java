package com.heytap.cloudkit.libsync.metadata;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.bean.CloudGetMetaDataResult;
import com.heytap.cloudkit.libsync.bean.CloudQueryMetaDataRequest;
import com.heytap.cloudkit.libsync.ext.ICloudBackupMetaData;
import com.heytap.cloudkit.libsync.ext.ICloudGetMetaDataCallback;
import com.heytap.cloudkit.libsync.ext.ICloudRecoveryMetaData;
import com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncImpl;
import com.heytap.cloudkit.libsync.metadata.CloudMetaDataSyncMgr;
import com.heytap.cloudkit.libsync.metadata.ICompleteRecoveryCallback;
import com.heytap.cloudkit.libsync.metadata.IGetBizMetaDataDbAgent;
import com.heytap.cloudkit.libsync.metadata.adapter.CloudMetaDataBackupIpcAdapter;
import com.heytap.cloudkit.libsync.metadata.adapter.CloudMetaDataBackupNoIpcAdapter;
import com.heytap.cloudkit.libsync.metadata.adapter.CloudMetaDataRecoveryIpcAdapter;
import com.heytap.cloudkit.libsync.metadata.adapter.CloudMetaDataRecoveryNoIpcAdapter;
import com.heytap.cloudkit.libsync.metadata.helper.MetaDataFileHelper;
import com.heytap.cloudkit.libsync.metadata.helper.Utils;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudMetaDataServerCount;
import com.heytap.cloudkit.libsync.service.ICloudBackupMetaDataInterface;
import com.heytap.cloudkit.libsync.service.ICloudRecoveryMetaDataInterface;
import com.oplus.aiunit.vision.cl2;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.im3;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.vl3;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes6.dex */
public class CloudMetaDataSyncMgr {
    private static final String LOG_TAG_INVALID_PARAMS;
    private static final String LOG_TAG_STOP_TYPE;
    private static final String TAG;
    private static final int WAIT_SECOND;

    public static CloudKitError clearSysVersion(String str, String str2, CloudDataType cloudDataType) {
        AtomicReference atomicReference = new AtomicReference();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        dv3.d(new Runnable(atomicReference, str, str2, cloudDataType, countDownLatch) { // from class: com.oplus.aiunit.vision.tm3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ AtomicReference f10414a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ CloudDataType d;
            public final /* synthetic */ CountDownLatch e;

            {
                this.f10414a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.lambda$clearSysVersion$29(this.f10414a, this.b, this.c, this.d, this.e);
            }
        });
        try {
            if (!countDownLatch.await(5, TimeUnit.SECONDS)) {
                el3.b(TAG, "clearSysVersion timed out");
                atomicReference.set(CloudKitError.CLEAR_SYS_VERSION_WAIT_FAIL);
            }
        } catch (InterruptedException e) {
            el3.b(TAG, "clearSysVersion clear fail:" + e.getMessage());
            atomicReference.set(CloudKitError.CLEAR_SYS_VERSION_WAIT_FAIL);
            Thread.currentThread().interrupt();
        }
        return (CloudKitError) atomicReference.get();
    }

    public static void clearSysVersionByDataType(CloudDataType cloudDataType) {
        dv3.d(new vl3(cloudDataType, 0));
    }

    public static void clearSysVersionByModule(String str, CloudDataType cloudDataType) {
        dv3.d(new cl2(1, str, cloudDataType));
    }

    public static void completeRecovery(String str, String str2, boolean z, CloudDataType cloudDataType, long j) {
        completeRecovery(str, str2, z, cloudDataType, j, "", null, null);
    }

    public static void deleteBackupResponseFile(CloudDataType cloudDataType, String str, String str2) {
        dv3.d(new Runnable(str, str2) { // from class: com.oplus.aiunit.vision.jm3
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doDeleteBackupResponseFile(CloudDataType.this, this.b, this.c);
            }
        });
    }

    public static void deleteRecoveryResponseFile(CloudDataType cloudDataType, String str, String str2) {
        dv3.d(new Runnable(str, str2) { // from class: com.oplus.aiunit.vision.zl3
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doDeleteRecoveryResponseFile(CloudDataType.this, this.b, this.c);
            }
        });
    }

    private static CloudKitError doClearSysVersion(String str, String str2, CloudDataType cloudDataType) {
        el3.d(TAG, String.format("clearSysVersion module = %s, zone = %s, cloudDataType = %s", str, str2, cloudDataType));
        if (Utils.checkNotNull(str, str2, cloudDataType)) {
            return CloudMetaDataSyncImpl.getInstance().clearSysVersion(str, str2, cloudDataType);
        }
        el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        return CloudKitError.CLEAR_SYS_VERSION_INVALID_PARAM_FAIL;
    }

    public static void doClearSysVersionByDataType(CloudDataType cloudDataType) {
        el3.d(TAG, String.format("clearSysVersionByDataType cloudDataType = %s", cloudDataType));
        if (Utils.checkNotNull(cloudDataType)) {
            CloudMetaDataSyncImpl.getInstance().clearSysVersionByDataType(cloudDataType);
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void doClearSysVersionByModule(String str, CloudDataType cloudDataType) {
        el3.d(TAG, String.format("clearSysVersionByModule module = %s, cloudDataType = %s", str, cloudDataType));
        if (Utils.checkNotNull(str, cloudDataType)) {
            CloudMetaDataSyncImpl.getInstance().clearSysVersionByModule(str, cloudDataType);
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void doCompleteRecovery(String str, String str2, boolean z, CloudDataType cloudDataType, long j, String str3, IGetBizMetaDataDbAgent iGetBizMetaDataDbAgent, ICompleteRecoveryCallback iCompleteRecoveryCallback) {
        el3.d(TAG, String.format("completeRecovery module = %s, zone = %s, isSuccess = %s, cloudDataType = %s, metaDataTotalCount = %s", str, str2, Boolean.valueOf(z), cloudDataType, Long.valueOf(j)));
        if (Utils.checkNotNull(str, str2, cloudDataType)) {
            CloudMetaDataSyncImpl.getInstance().completeRecovery(str, str2, z, cloudDataType, j, str3, iGetBizMetaDataDbAgent, iCompleteRecoveryCallback);
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void doDeleteBackupResponseFile(CloudDataType cloudDataType, String str, String str2) {
        MetaDataFileHelper.deleteFile(tsb.b, MetaDataFileHelper.getBackupResponseFilePath(Utils.getKey(cloudDataType, str, str2)));
    }

    public static void doDeleteRecoveryResponseFile(CloudDataType cloudDataType, String str, String str2) {
        MetaDataFileHelper.deleteFile(tsb.b, MetaDataFileHelper.getRecoveryResponseFilePath(Utils.getKey(cloudDataType, str, str2)));
    }

    public static void doStartBackup(String str, String str2, String str3, CloudDataType cloudDataType, int i, String str4, ICloudBackupMetaDataInterface iCloudBackupMetaDataInterface) {
        el3.d(TAG, String.format("startBackup module = %s, zone = %s, requestSource = %s, cloudDataType = %s, recordTypeVersion = %s, fileUri = %s", str, str2, str3, cloudDataType, Integer.valueOf(i), str4));
        if (Utils.checkNotNull(str, str2, str3, cloudDataType, str4, iCloudBackupMetaDataInterface)) {
            dv3.c(new Runnable(str, str2, str3, cloudDataType, i, str4, iCloudBackupMetaDataInterface) { // from class: com.oplus.aiunit.vision.hm3

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f5134a;
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;
                public final /* synthetic */ CloudDataType d;
                public final /* synthetic */ int e;
                public final /* synthetic */ String f;
                public final /* synthetic */ ICloudBackupMetaDataInterface g;

                {
                    this.f5134a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                    this.g = r7;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CloudMetaDataSyncMgr.lambda$doStartBackup$1(this.f5134a, this.b, this.c, this.d, this.e, this.f, this.g);
                }
            });
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void doStartRecovery(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudRecoveryMetaDataInterface iCloudRecoveryMetaDataInterface) {
        el3.d(TAG, String.format("startRecovery module = %s, zone = %s, requestSource = %s, cloudDataType = %s, recordTypeVersion = %s, ICloudRecoveryMetaDataInterface", str, str2, str3, cloudDataType, Integer.valueOf(i)));
        if (Utils.checkNotNull(str, str2, str3, cloudDataType, iCloudRecoveryMetaDataInterface)) {
            dv3.c(new Runnable(str, str2, str3, cloudDataType, i, iCloudRecoveryMetaDataInterface) { // from class: com.oplus.aiunit.vision.yl3

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f12594a;
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;
                public final /* synthetic */ CloudDataType d;
                public final /* synthetic */ int e;
                public final /* synthetic */ ICloudRecoveryMetaDataInterface f;

                {
                    this.f12594a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CloudMetaDataSyncMgr.lambda$doStartRecovery$5(this.f12594a, this.b, this.c, this.d, this.e, this.f);
                }
            });
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void doStopAllBackup(int i, int i2) {
        el3.d(TAG, String.format("stopAllBackup, stopType = %s, bizSubErrorCode = %s", Integer.valueOf(i), Integer.valueOf(i2)));
        dv3.c(new Runnable(i, i2) { // from class: com.oplus.aiunit.vision.mm3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f7230a;
            public final /* synthetic */ int b;

            {
                this.f7230a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.lambda$doStopAllBackup$17(this.f7230a, this.b);
            }
        });
    }

    public static void doStopAllBackupAndRecovery(int i, int i2) {
        el3.d(TAG, String.format("stopAllBackupAndRecovery, stopType = %s, bizSubErrorCode = %s", Integer.valueOf(i), Integer.valueOf(i2)));
        dv3.c(new Runnable(i, i2) { // from class: com.oplus.aiunit.vision.bm3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f2427a;
            public final /* synthetic */ int b;

            {
                this.f2427a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.lambda$doStopAllBackupAndRecovery$27(this.f2427a, this.b);
            }
        });
    }

    public static void doStopAllRecovery(int i, int i2) {
        el3.d(TAG, String.format("stopAllRecovery, stopType = %s, bizSubErrorCode = %s", Integer.valueOf(i), Integer.valueOf(i2)));
        dv3.c(new Runnable(i, i2) { // from class: com.oplus.aiunit.vision.dm3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f3328a;
            public final /* synthetic */ int b;

            {
                this.f3328a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.lambda$doStopAllRecovery$25(this.f3328a, this.b);
            }
        });
    }

    public static void doStopBackup(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
        el3.d(TAG, String.format("stopBackup, cloudDataType = %s, module = %s, zone = %s, stopType = %s, bizSubErrorCode = %s", cloudDataType, str, str2, Integer.valueOf(i), Integer.valueOf(i2)));
        if (Utils.checkNotNull(cloudDataType, str, str2)) {
            dv3.c(new Runnable(str, str2, i, i2) { // from class: com.oplus.aiunit.vision.xm3
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;
                public final /* synthetic */ int d;
                public final /* synthetic */ int e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CloudMetaDataSyncMgr.lambda$doStopBackup$11(CloudDataType.this, this.b, this.c, this.d, this.e);
                }
            });
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void doStopBackupByDataType(CloudDataType cloudDataType, int i, int i2) {
        el3.d(TAG, String.format("stopBackupByDataType, cloudDataType = %s, stopType = %s, bizSubErrorCode = %s", cloudDataType, Integer.valueOf(i), Integer.valueOf(i2)));
        if (Utils.checkNotNull(cloudDataType)) {
            dv3.c(new Runnable(i, i2) { // from class: com.oplus.aiunit.vision.wl3
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CloudMetaDataSyncMgr.lambda$doStopBackupByDataType$15(CloudDataType.this, this.b, this.c);
                }
            });
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void doStopBackupByModule(CloudDataType cloudDataType, String str, int i, int i2) {
        el3.d(TAG, String.format("stopBackupByModule, cloudDataType = %s, module = %s, stopType = %s, bizSubErrorCode = %s", cloudDataType, str, Integer.valueOf(i), Integer.valueOf(i2)));
        if (Utils.checkNotNull(cloudDataType, str)) {
            dv3.c(new Runnable(str, i, i2) { // from class: com.oplus.aiunit.vision.vm3
                public final /* synthetic */ String b;
                public final /* synthetic */ int c;
                public final /* synthetic */ int d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CloudMetaDataSyncMgr.lambda$doStopBackupByModule$13(CloudDataType.this, this.b, this.c, this.d);
                }
            });
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void doStopRecovery(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
        el3.d(TAG, String.format("stopRecovery, cloudDataType = %s, module = %s, zone = %s, stopType = %s, bizSubErrorCode = %s", cloudDataType, str, str2, Integer.valueOf(i), Integer.valueOf(i2)));
        if (Utils.checkNotNull(cloudDataType, str, str2)) {
            dv3.c(new Runnable(str, str2, i, i2) { // from class: com.oplus.aiunit.vision.qm3
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;
                public final /* synthetic */ int d;
                public final /* synthetic */ int e;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CloudMetaDataSyncMgr.lambda$doStopRecovery$19(CloudDataType.this, this.b, this.c, this.d, this.e);
                }
            });
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void doStopRecoveryByDataType(CloudDataType cloudDataType, int i, int i2) {
        el3.d(TAG, String.format("stopRecoveryByDataType, cloudDataType = %s, stopType = %s, bizSubErrorCode = %s", cloudDataType, Integer.valueOf(i), Integer.valueOf(i2)));
        if (Utils.checkNotNull(cloudDataType)) {
            dv3.c(new Runnable(i, i2) { // from class: com.oplus.aiunit.vision.rm3
                public final /* synthetic */ int b;
                public final /* synthetic */ int c;

                {
                    this.b = r2;
                    this.c = r3;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CloudMetaDataSyncMgr.lambda$doStopRecoveryByDataType$23(CloudDataType.this, this.b, this.c);
                }
            });
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void doStopRecoveryByModule(CloudDataType cloudDataType, String str, int i, int i2) {
        el3.d(TAG, String.format("stopRecoveryByModule, cloudDataType = %s, module = %s, stopType = %s, bizSubErrorCode = %s", cloudDataType, str, Integer.valueOf(i), Integer.valueOf(i2)));
        if (Utils.checkNotNull(cloudDataType, str)) {
            dv3.c(new Runnable(str, i, i2) { // from class: com.oplus.aiunit.vision.km3
                public final /* synthetic */ String b;
                public final /* synthetic */ int c;
                public final /* synthetic */ int d;

                {
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CloudMetaDataSyncMgr.lambda$doStopRecoveryByModule$21(CloudDataType.this, this.b, this.c, this.d);
                }
            });
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void getMetaDataList(String str, String str2, String str3, CloudDataType cloudDataType, List<String> list, ICloudGetMetaDataCallback iCloudGetMetaDataCallback) {
        CloudGetMetaDataResult cloudGetMetaDataResult;
        if (Utils.checkNotNull(str, str2, str3, cloudDataType)) {
            cloudGetMetaDataResult = CloudMetaDataSyncImpl.getInstance().getMetaDataList(str, str2, str3, cloudDataType, list);
        } else {
            el3.b(TAG, "getMetaDataLis invalid input params");
            cloudGetMetaDataResult = new CloudGetMetaDataResult(CloudKitError.ERROR_INPUT_PARAM);
        }
        iCloudGetMetaDataCallback.onResult(cloudGetMetaDataResult);
    }

    public static CloudMetaDataServerCount getServerCount(String str, String str2, String str3, CloudDataType cloudDataType, int i) {
        el3.d(TAG, String.format("getServerCount module = %s, zone = %s, requestSource = %s, cloudDataType = %s, recordTypeVersion = %s", str, str2, str3, cloudDataType, Integer.valueOf(i)));
        if (Utils.checkNotNull(str, str2, str3, cloudDataType)) {
            return CloudMetaDataSyncImpl.getInstance().getServerCount(str, str2, str3, cloudDataType, i);
        }
        el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        return new CloudMetaDataServerCount(0, CloudKitError.ERROR_INPUT_PARAM);
    }

    public static /* synthetic */ void lambda$clearSysVersion$29(AtomicReference atomicReference, String str, String str2, CloudDataType cloudDataType, CountDownLatch countDownLatch) {
        atomicReference.set(doClearSysVersion(str, str2, cloudDataType));
        countDownLatch.countDown();
    }

    public static /* synthetic */ void lambda$doStartBackup$1(String str, String str2, String str3, CloudDataType cloudDataType, int i, String str4, ICloudBackupMetaDataInterface iCloudBackupMetaDataInterface) {
        CloudMetaDataSyncImpl.getInstance().startBackup(str, str2, str3, cloudDataType, i, new CloudMetaDataBackupIpcAdapter(str, str2, str3, cloudDataType, i, str4, iCloudBackupMetaDataInterface));
    }

    public static /* synthetic */ void lambda$doStartBackup$3(String str, String str2, String str3, CloudDataType cloudDataType, int i, List list, ICloudBackupMetaData iCloudBackupMetaData) {
        CloudMetaDataSyncImpl.getInstance().startBackup(str, str2, str3, cloudDataType, i, new CloudMetaDataBackupNoIpcAdapter(str, str2, str3, cloudDataType, i, list, iCloudBackupMetaData));
    }

    public static /* synthetic */ void lambda$doStartRecovery$5(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudRecoveryMetaDataInterface iCloudRecoveryMetaDataInterface) {
        CloudMetaDataSyncImpl.getInstance().startRecovery(str, str2, str3, cloudDataType, i, new CloudMetaDataRecoveryIpcAdapter(str, str2, str3, cloudDataType, i, iCloudRecoveryMetaDataInterface));
    }

    public static /* synthetic */ void lambda$doStartRecovery$7(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudRecoveryMetaData iCloudRecoveryMetaData) {
        CloudMetaDataSyncImpl.getInstance().startRecovery(str, str2, str3, cloudDataType, i, new CloudMetaDataRecoveryNoIpcAdapter(str, str2, str3, cloudDataType, i, iCloudRecoveryMetaData));
    }

    public static /* synthetic */ void lambda$doStopAllBackup$17(int i, int i2) {
        CloudMetaDataSyncImpl.getInstance().stopAllBackup(i, i2);
    }

    public static /* synthetic */ void lambda$doStopAllBackupAndRecovery$27(int i, int i2) {
        CloudMetaDataSyncImpl.getInstance().stopAllBackupAndRecovery(i, i2);
    }

    public static /* synthetic */ void lambda$doStopAllRecovery$25(int i, int i2) {
        CloudMetaDataSyncImpl.getInstance().stopAllRecovery(i, i2);
    }

    public static /* synthetic */ void lambda$doStopBackup$11(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
        CloudMetaDataSyncImpl.getInstance().stopBackup(cloudDataType, str, str2, i, i2);
    }

    public static /* synthetic */ void lambda$doStopBackupByDataType$15(CloudDataType cloudDataType, int i, int i2) {
        CloudMetaDataSyncImpl.getInstance().stopBackupByDataType(cloudDataType, i, i2);
    }

    public static /* synthetic */ void lambda$doStopBackupByModule$13(CloudDataType cloudDataType, String str, int i, int i2) {
        CloudMetaDataSyncImpl.getInstance().stopBackupByModule(cloudDataType, str, i, i2);
    }

    public static /* synthetic */ void lambda$doStopRecovery$19(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
        CloudMetaDataSyncImpl.getInstance().stopRecovery(cloudDataType, str, str2, i, i2);
    }

    public static /* synthetic */ void lambda$doStopRecoveryByDataType$23(CloudDataType cloudDataType, int i, int i2) {
        CloudMetaDataSyncImpl.getInstance().stopRecoveryByDataType(cloudDataType, i, i2);
    }

    public static /* synthetic */ void lambda$doStopRecoveryByModule$21(CloudDataType cloudDataType, String str, int i, int i2) {
        CloudMetaDataSyncImpl.getInstance().stopRecoveryByModule(cloudDataType, str, i, i2);
    }

    public static /* synthetic */ void lambda$reportSyncEnd$32(String str, String str2, CloudDataType cloudDataType, String str3, CloudMetaDataSyncImpl.ReportSyncEndCallBack reportSyncEndCallBack) {
        CloudMetaDataSyncImpl.getInstance().reportSyncEnd(str, str2, cloudDataType, str3, reportSyncEndCallBack);
    }

    public static void reportSyncEnd(String str, String str2, CloudDataType cloudDataType, String str3, CloudMetaDataSyncImpl.ReportSyncEndCallBack reportSyncEndCallBack) {
        if (!Utils.checkNotNull(str, cloudDataType)) {
            el3.b(TAG, "reportSyncEnd  invalid input params");
            reportSyncEndCallBack.onError(CloudKitError.ERROR_INPUT_PARAM);
        }
        dv3.d(new im3(str, str2, cloudDataType, str3, reportSyncEndCallBack));
    }

    public static void startBackup(String str, String str2, String str3, CloudDataType cloudDataType, int i, String str4, ICloudBackupMetaDataInterface iCloudBackupMetaDataInterface) {
        dv3.d(new Runnable(str, str2, str3, cloudDataType, i, str4, iCloudBackupMetaDataInterface) { // from class: com.oplus.aiunit.vision.lm3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f6832a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ CloudDataType d;
            public final /* synthetic */ int e;
            public final /* synthetic */ String f;
            public final /* synthetic */ ICloudBackupMetaDataInterface g;

            {
                this.f6832a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStartBackup(this.f6832a, this.b, this.c, this.d, this.e, this.f, this.g);
            }
        });
    }

    public static void startRecovery(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudRecoveryMetaDataInterface iCloudRecoveryMetaDataInterface) {
        dv3.d(new Runnable(str, str2, str3, cloudDataType, i, iCloudRecoveryMetaDataInterface) { // from class: com.oplus.aiunit.vision.om3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f8113a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ CloudDataType d;
            public final /* synthetic */ int e;
            public final /* synthetic */ ICloudRecoveryMetaDataInterface f;

            {
                this.f8113a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStartRecovery(this.f8113a, this.b, this.c, this.d, this.e, this.f);
            }
        });
    }

    public static void stopAllBackup(int i, int i2) {
        dv3.d(new Runnable(i, i2) { // from class: com.oplus.aiunit.vision.ul3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f10846a;
            public final /* synthetic */ int b;

            {
                this.f10846a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStopAllBackup(this.f10846a, this.b);
            }
        });
    }

    public static void stopAllBackupAndRecovery(int i, int i2) {
        dv3.d(new Runnable(i, i2) { // from class: com.oplus.aiunit.vision.um3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f10878a;
            public final /* synthetic */ int b;

            {
                this.f10878a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStopAllBackupAndRecovery(this.f10878a, this.b);
            }
        });
    }

    public static void stopAllRecovery(int i, int i2) {
        dv3.d(new Runnable(i, i2) { // from class: com.oplus.aiunit.vision.cm3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ int f2891a;
            public final /* synthetic */ int b;

            {
                this.f2891a = r1;
                this.b = r2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStopAllRecovery(this.f2891a, this.b);
            }
        });
    }

    public static void stopBackup(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
        dv3.d(new Runnable(str, str2, i, i2) { // from class: com.oplus.aiunit.vision.tl3
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStopBackup(CloudDataType.this, this.b, this.c, this.d, this.e);
            }
        });
    }

    public static void stopBackupByDataType(CloudDataType cloudDataType, int i, int i2) {
        dv3.d(new Runnable(i, i2) { // from class: com.oplus.aiunit.vision.em3
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStopBackupByDataType(CloudDataType.this, this.b, this.c);
            }
        });
    }

    public static void stopBackupByModule(CloudDataType cloudDataType, String str, int i, int i2) {
        dv3.d(new Runnable(str, i, i2) { // from class: com.oplus.aiunit.vision.pm3
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStopBackupByModule(CloudDataType.this, this.b, this.c, this.d);
            }
        });
    }

    public static void stopRecovery(CloudDataType cloudDataType, String str, String str2, int i, int i2) {
        dv3.d(new Runnable(str, str2, i, i2) { // from class: com.oplus.aiunit.vision.xl3
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ int d;
            public final /* synthetic */ int e;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStopRecovery(CloudDataType.this, this.b, this.c, this.d, this.e);
            }
        });
    }

    public static void stopRecoveryByDataType(CloudDataType cloudDataType, int i, int i2) {
        dv3.d(new Runnable(i, i2) { // from class: com.oplus.aiunit.vision.gm3
            public final /* synthetic */ int b;
            public final /* synthetic */ int c;

            {
                this.b = r2;
                this.c = r3;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStopRecoveryByDataType(CloudDataType.this, this.b, this.c);
            }
        });
    }

    public static void stopRecoveryByModule(CloudDataType cloudDataType, String str, int i, int i2) {
        dv3.d(new Runnable(str, i, i2) { // from class: com.oplus.aiunit.vision.nm3
            public final /* synthetic */ String b;
            public final /* synthetic */ int c;
            public final /* synthetic */ int d;

            {
                this.b = r2;
                this.c = r3;
                this.d = r4;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStopRecoveryByModule(CloudDataType.this, this.b, this.c, this.d);
            }
        });
    }

    public static void completeRecovery(String str, String str2, boolean z, CloudDataType cloudDataType, long j, String str3, IGetBizMetaDataDbAgent iGetBizMetaDataDbAgent, ICompleteRecoveryCallback iCompleteRecoveryCallback) {
        dv3.d(new Runnable(str, str2, z, cloudDataType, j, str3, iGetBizMetaDataDbAgent, iCompleteRecoveryCallback) { // from class: com.oplus.aiunit.vision.ym3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f12609a;
            public final /* synthetic */ String b;
            public final /* synthetic */ boolean c;
            public final /* synthetic */ CloudDataType d;
            public final /* synthetic */ long e;
            public final /* synthetic */ String f;
            public final /* synthetic */ IGetBizMetaDataDbAgent g;
            public final /* synthetic */ ICompleteRecoveryCallback h;

            {
                this.f12609a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r7;
                this.g = r8;
                this.h = r9;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doCompleteRecovery(this.f12609a, this.b, this.c, this.d, this.e, this.f, this.g, this.h);
            }
        });
    }

    public static void startBackup(String str, String str2, String str3, CloudDataType cloudDataType, int i, List<CloudMetaDataRecord> list, ICloudBackupMetaData iCloudBackupMetaData) {
        dv3.d(new Runnable(str, str2, str3, cloudDataType, i, list, iCloudBackupMetaData) { // from class: com.oplus.aiunit.vision.sm3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f9986a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ CloudDataType d;
            public final /* synthetic */ int e;
            public final /* synthetic */ List f;
            public final /* synthetic */ ICloudBackupMetaData g;

            {
                this.f9986a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
                this.g = r7;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStartBackup(this.f9986a, this.b, this.c, this.d, this.e, this.f, this.g);
            }
        });
    }

    public static void startRecovery(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudRecoveryMetaData iCloudRecoveryMetaData) {
        dv3.d(new Runnable(str, str2, str3, cloudDataType, i, iCloudRecoveryMetaData) { // from class: com.oplus.aiunit.vision.fm3

            /* renamed from: a  reason: collision with root package name */
            public final /* synthetic */ String f4201a;
            public final /* synthetic */ String b;
            public final /* synthetic */ String c;
            public final /* synthetic */ CloudDataType d;
            public final /* synthetic */ int e;
            public final /* synthetic */ ICloudRecoveryMetaData f;

            {
                this.f4201a = r1;
                this.b = r2;
                this.c = r3;
                this.d = r4;
                this.e = r5;
                this.f = r6;
            }

            @Override // java.lang.Runnable
            public final void run() {
                CloudMetaDataSyncMgr.doStartRecovery(this.f4201a, this.b, this.c, this.d, this.e, this.f);
            }
        });
    }

    public static void doStartBackup(String str, String str2, String str3, CloudDataType cloudDataType, int i, List<CloudMetaDataRecord> list, ICloudBackupMetaData iCloudBackupMetaData) {
        el3.d(TAG, String.format("startBackup module = %s, zone = %s, requestSource = %s, cloudDataType = %s, recordTypeVersion = %s", str, str2, str3, cloudDataType, Integer.valueOf(i)));
        if (Utils.checkNotNull(str, str2, str3, cloudDataType, list, iCloudBackupMetaData)) {
            dv3.c(new Runnable(str, str2, str3, cloudDataType, i, list, iCloudBackupMetaData) { // from class: com.oplus.aiunit.vision.am3

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f1985a;
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;
                public final /* synthetic */ CloudDataType d;
                public final /* synthetic */ int e;
                public final /* synthetic */ List f;
                public final /* synthetic */ ICloudBackupMetaData g;

                {
                    this.f1985a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                    this.g = r7;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CloudMetaDataSyncMgr.lambda$doStartBackup$3(this.f1985a, this.b, this.c, this.d, this.e, this.f, this.g);
                }
            });
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void doStartRecovery(String str, String str2, String str3, CloudDataType cloudDataType, int i, ICloudRecoveryMetaData iCloudRecoveryMetaData) {
        el3.d(TAG, String.format("startRecovery module = %s, zone = %s, requestSource = %s, cloudDataType = %s, recordTypeVersion = %s, ICloudRecoveryMetaData", str, str2, str3, cloudDataType, Integer.valueOf(i)));
        if (Utils.checkNotNull(str, str2, str3, cloudDataType, iCloudRecoveryMetaData)) {
            dv3.c(new Runnable(str, str2, str3, cloudDataType, i, iCloudRecoveryMetaData) { // from class: com.oplus.aiunit.vision.wm3

                /* renamed from: a  reason: collision with root package name */
                public final /* synthetic */ String f11758a;
                public final /* synthetic */ String b;
                public final /* synthetic */ String c;
                public final /* synthetic */ CloudDataType d;
                public final /* synthetic */ int e;
                public final /* synthetic */ ICloudRecoveryMetaData f;

                {
                    this.f11758a = r1;
                    this.b = r2;
                    this.c = r3;
                    this.d = r4;
                    this.e = r5;
                    this.f = r6;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    CloudMetaDataSyncMgr.lambda$doStartRecovery$7(this.f11758a, this.b, this.c, this.d, this.e, this.f);
                }
            });
        } else {
            el3.d(TAG, LOG_TAG_INVALID_PARAMS);
        }
    }

    public static void getMetaDataList(String str, CloudDataType cloudDataType, CloudQueryMetaDataRequest cloudQueryMetaDataRequest, ICloudGetMetaDataCallback iCloudGetMetaDataCallback) {
        CloudGetMetaDataResult cloudGetMetaDataResult;
        if (Utils.checkNotNull(str, cloudDataType)) {
            cloudGetMetaDataResult = CloudMetaDataSyncImpl.getInstance().getMetaDataList(str, cloudDataType, cloudQueryMetaDataRequest);
        } else {
            el3.b(TAG, "getMetaDataLis cloudQueryMetaDataRequest invalid input params");
            cloudGetMetaDataResult = new CloudGetMetaDataResult(CloudKitError.ERROR_INPUT_PARAM);
        }
        iCloudGetMetaDataCallback.onResult(cloudGetMetaDataResult);
    }
}
