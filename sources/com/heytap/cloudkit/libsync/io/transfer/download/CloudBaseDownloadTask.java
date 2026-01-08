package com.heytap.cloudkit.libsync.io.transfer.download;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.slicerule.CloudSliceRuleController;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOBaseTask;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener;
import com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.tsb;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* loaded from: classes6.dex */
public abstract class CloudBaseDownloadTask extends CloudIOBaseTask {
    private static final String TAG = "CloudBaseDownloadTask";

    public CloudBaseDownloadTask(Context context, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        super(new TransferContext(context), cloudIOFile, cloudDataType, cloudIOTransferListener);
    }

    public static CloudKitError getDownloadStopError(CloudIOFile cloudIOFile, int i, int i2) {
        CloudKitError cloudKitError;
        if (i == 2) {
            cloudKitError = CloudKitError.STOP_DOWNLOAD_LIMIT;
        } else {
            cloudKitError = CloudKitError.STOP_DOWNLOAD_MANUAL;
        }
        cloudIOFile.setErrorCode(cloudKitError.getInnerErrorCode());
        cloudIOFile.setErrorMsg(cloudKitError.getErrorMsg());
        cloudIOFile.setSubErrorCode(i2);
        return CloudKitError.createStopError(cloudKitError, i2);
    }

    private void insertOrUpdateTask(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        insertOrUpdateTask(cloudIOFile, CloudDataBase.k(cloudDataType).f().c(cloudIOFile), cloudDataType);
    }

    private void runRealDownloadTask() {
        getRealDownloadTask().run();
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public void abort(CloudIOFile cloudIOFile, CloudKitError cloudKitError) {
        if (needAbort(cloudKitError)) {
            el3.a(TAG, "download abort " + getLogMsg());
            setAbort(cloudKitError);
        }
    }

    public boolean checkStop(String str) {
        if (!this.transferContext.isStop()) {
            return false;
        }
        el3.d(TAG, "download checkStop stop success call finish stopType:" + this.transferContext.getStopType() + ", limitErrorCode" + this.transferContext.getLimitErrorCode() + ", from:" + str + getLogMsg());
        onFinishUpdateStatus(getDownloadStopError(this.cloudIOFile, this.transferContext.getStopType(), this.transferContext.getLimitErrorCode()), this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
        return true;
    }

    public CloudIOTransferListener createDownloadFileTransferListener(final CloudIOTransferListener cloudIOTransferListener) {
        return new CloudIOTransferListener() { // from class: com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseDownloadTask.1
            @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener
            public void onFinish(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
                if (!CloudBaseDownloadTask.this.checkStop("onFinish download stop")) {
                    CloudBaseDownloadTask.this.onFinishUpdateStatus(cloudKitError, cloudIOFile, cloudIOTransferListener, cloudDataType);
                }
            }

            @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener
            public void onProcess(CloudIOFile cloudIOFile, CloudDataType cloudDataType, long j, long j2) {
                cloudIOTransferListener.onProcess(cloudIOFile, cloudDataType, j, j2);
            }

            @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener
            public void onProcessLimitCall(CloudIOFile cloudIOFile, CloudDataType cloudDataType, long j, long j2) {
                cloudIOTransferListener.onProcessLimitCall(cloudIOFile, cloudDataType, j, j2);
            }

            @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener
            public void onResumeProgress(long j, CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
                cloudIOTransferListener.onResumeProgress(j, cloudIOFile, cloudDataType);
            }

            @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener
            public void onStart(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
                cloudIOTransferListener.onStart(cloudIOFile, cloudDataType);
            }
        };
    }

    public CloudDataBase getCloudDataBase() {
        return CloudDataBase.k(this.cloudDataType);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public CloudDataType getCloudDataType() {
        return this.cloudDataType;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public CloudIOFile getCloudIOFile() {
        return this.cloudIOFile;
    }

    public abstract ICloudIOTransferTask getRealDownloadTask();

    public abstract boolean preGetDownloadInfo();

    @Override // java.lang.Runnable
    public void run() {
        if (!checkAbort("run first download abort") && !checkStop("run first download stop ")) {
            CloudIOLogger.i(TAG, "run start " + getLogMsg());
            this.cloudIOTransferListener.onStart(this.cloudIOFile, this.cloudDataType);
            if (this.cloudDataType.equals(CloudDataType.SHARE) || TextUtils.isEmpty(this.cloudIOFile.getCloudThumbInfo())) {
                insertOrUpdateTask(this.cloudIOFile, this.cloudDataType);
                if (preGetDownloadInfo()) {
                    if (TextUtils.isEmpty(this.cloudIOFile.getSliceRuleId())) {
                        String lastSliceRuleId = CloudSliceRuleController.getLastSliceRuleId(this.cloudIOFile.getModule(), this.cloudDataType);
                        if (TextUtils.isEmpty(lastSliceRuleId)) {
                            CloudIOLogger.e(TAG, "run getLastSliceRuleId failed,  " + getLogMsg());
                            onFinishUpdateStatus(CloudKitError.GET_LAST_SLICE_RULE_FAIL, this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
                            return;
                        }
                        this.cloudIOFile.setSliceRuleId(lastSliceRuleId);
                        int f = getCloudDataBase().f().f(lastSliceRuleId, this.cloudIOFile);
                        CloudIOLogger.i(TAG, "run lastSliceRuleId:" + lastSliceRuleId + " result:" + f);
                    }
                } else {
                    return;
                }
            } else {
                CloudIOLogger.i(TAG, "download thumb file don not need getSliceRuleId");
            }
            if (!checkStop("run ready download but real stop ")) {
                long availableStorage = CloudDownloadCacheUtil.availableStorage();
                if (availableStorage - this.cloudIOFile.getFileSize() <= tsb.c.getMinAvailableLocalSpace()) {
                    CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.DOWNLOAD_NOT_LOCAL_SPACE, String.valueOf(availableStorage), String.valueOf(tsb.c.getMinAvailableLocalSpace()));
                    CloudIOLogger.e(TAG, "download fail no local space " + createByFormat.getErrorMsg() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getLogMsg());
                    onFinishUpdateStatus(createByFormat, this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
                    return;
                }
                runRealDownloadTask();
            }
        }
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public void stop(int i, int i2) {
        this.transferContext.stop(i, i2);
    }
}
