package com.heytap.cloudkit.libsync.io.transfer;

import com.heytap.cloudkit.libcommon.bean.io.CloudIOStatus;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.bg3;
import com.oplus.aiunit.vision.el3;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* loaded from: classes6.dex */
public abstract class CloudIOBaseTask implements ICloudIOTransferTask {
    private final String TAG = getClass().getSimpleName();
    protected final CloudDataType cloudDataType;
    protected final CloudIOFile cloudIOFile;
    private CloudKitError cloudIOResult;
    protected final CloudIOTransferListener cloudIOTransferListener;
    protected final TransferContext transferContext;

    public CloudIOBaseTask(TransferContext transferContext, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        this.transferContext = transferContext;
        this.cloudIOFile = cloudIOFile;
        this.cloudDataType = cloudDataType;
        this.cloudIOTransferListener = cloudIOTransferListener;
    }

    private void setCloudIOResult(CloudKitError cloudKitError) {
        this.cloudIOResult = cloudKitError;
    }

    public boolean checkAbort(String str) {
        if (!this.transferContext.isAbort() || this.transferContext.getAbortCloudKitError() == null) {
            return false;
        }
        if (this.cloudIOFile.getType() == CloudIOType.DOWNLOAD.getType()) {
            String str2 = this.TAG;
            el3.d(str2, "download checkAbort abort success call finish stopType:" + this.transferContext.getAbortCloudKitError() + ", from:" + str + getLogMsg());
        } else {
            String str3 = this.TAG;
            el3.d(str3, "upload checkAbort abort success call finish stopType:" + this.transferContext.getAbortCloudKitError() + ", from:" + str + getLogMsg());
        }
        onFinishUpdateStatus(this.transferContext.getAbortCloudKitError(), this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
        return true;
    }

    public String getLogMsg() {
        return CloudIOLogger.getPrintLog(this.cloudDataType, this.cloudIOFile);
    }

    public void insertOrUpdateTask(CloudIOFile cloudIOFile, CloudIOFile cloudIOFile2, CloudDataType cloudDataType) {
        CloudDataBase k = CloudDataBase.k(cloudDataType);
        String printLog = CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile);
        long currentTimeMillis = System.currentTimeMillis();
        if (cloudIOFile2 == null) {
            cloudIOFile.setUpdateTime(currentTimeMillis);
            long A = k.f().b().g().A(cloudIOFile);
            cloudIOFile.setId(A);
            String str = this.TAG;
            CloudIOLogger.i(str, "ready insert fileTaskId:" + A + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + printLog);
            return;
        }
        cloudIOFile2.setStatus(CloudIOStatus.INIT.getStatus());
        CloudKitError cloudKitError = CloudKitError.NO_ERROR;
        cloudIOFile2.setErrorCode(cloudKitError.getInnerErrorCode());
        cloudIOFile2.setSubErrorCode(cloudKitError.getBizSubErrorCode());
        cloudIOFile2.setErrorMsg(cloudKitError.getErrorMsg());
        cloudIOFile2.setUpdateTime(currentTimeMillis);
        cloudIOFile2.setPriority(cloudIOFile.getPriority());
        cloudIOFile2.setExtra(cloudIOFile.getExtra());
        cloudIOFile2.setServerExtra(cloudIOFile.getServerExtra());
        cloudIOFile2.setRecordId(cloudIOFile.getRecordId());
        cloudIOFile2.setLimitType(cloudIOFile.getLimitType());
        updateDbCloudIoFile(k, cloudIOFile2, currentTimeMillis, cloudIOFile, printLog);
        cloudIOFile.set(cloudIOFile2);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public boolean isAbortOtherTask() {
        boolean z;
        CloudKitError cloudKitError;
        if (this.transferContext.isAbort() || (cloudKitError = this.cloudIOResult) == null || !needAbort(cloudKitError)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String str = this.TAG;
            el3.d(str, "isAbortOtherTask true cloudIOResult:" + this.cloudIOResult);
        }
        return z;
    }

    public boolean needAbort(CloudKitError cloudKitError) {
        if (cloudKitError.getSubServerErrorCode() == 233 || cloudKitError.getSubServerErrorCode() == 401 || cloudKitError.getSubServerErrorCode() == 423) {
            return true;
        }
        return false;
    }

    public void onFinishUpdateStatus(CloudKitError cloudKitError, CloudIOFile cloudIOFile, CloudIOTransferListener cloudIOTransferListener, CloudDataType cloudDataType) {
        CloudIOStatus cloudIOStatus;
        int i;
        String errorMsg = cloudKitError.getErrorMsg();
        cloudIOFile.setErrorCode(cloudKitError.getInnerErrorCode());
        cloudIOFile.setErrorMsg(errorMsg);
        CloudDataBase k = CloudDataBase.k(cloudDataType);
        if (cloudIOFile.getErrorCode() == CloudKitError.NO_ERROR.getInnerErrorCode()) {
            cloudIOStatus = CloudIOStatus.SUCCESS;
            int a2 = k.f().a(cloudIOFile);
            String str = this.TAG;
            CloudIOLogger.i(str, "onFinishUpdateStatus status:" + cloudIOStatus + ",db.result:" + a2 + ", size:" + cloudIOFile.getFileSize() + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
        } else {
            cloudIOStatus = CloudIOStatus.FAIL;
            cloudIOFile.setUpdateTime(System.currentTimeMillis());
            bg3 f = k.f();
            int errorCode = cloudIOFile.getErrorCode();
            int subErrorCode = cloudIOFile.getSubErrorCode();
            String errorMsg2 = cloudIOFile.getErrorMsg();
            long updateTime = cloudIOFile.getUpdateTime();
            f.getClass();
            if (cloudIOFile.getType() == CloudIOType.UPLOAD.getType()) {
                i = f.b().g().h(cloudIOStatus.getStatus(), errorCode, subErrorCode, errorMsg2, updateTime, cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getType(), cloudIOFile.getFileUri(), cloudIOFile.getMd5(), cloudIOFile.getShareInfo());
            } else {
                i = f.b().g().i(cloudIOStatus.getStatus(), errorCode, subErrorCode, errorMsg2, updateTime, cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getType(), cloudIOFile.getFilePath(), cloudIOFile.getMd5(), cloudIOFile.getCloudId(), cloudIOFile.getCloudThumbInfo(), cloudIOFile.getShareInfo());
            }
            String str2 = this.TAG;
            CloudIOLogger.i(str2, "onFinishUpdateStatus status:" + cloudIOStatus + ",db.result:" + i + ",size:" + cloudIOFile.getFileSize() + ", " + cloudKitError + CloudIOLogger.getPrintLog(cloudDataType, cloudIOFile));
        }
        cloudIOFile.setStatus(cloudIOStatus.getStatus());
        setCloudIOResult(cloudKitError);
        cloudIOTransferListener.onFinish(cloudIOFile, cloudDataType, cloudKitError);
    }

    public void setAbort(CloudKitError cloudKitError) {
        this.transferContext.setAbort(true, cloudKitError);
    }

    public abstract void updateDbCloudIoFile(CloudDataBase cloudDataBase, CloudIOFile cloudIOFile, long j, CloudIOFile cloudIOFile2, String str);
}
