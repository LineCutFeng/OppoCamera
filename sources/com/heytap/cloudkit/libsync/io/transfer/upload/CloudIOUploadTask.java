package com.heytap.cloudkit.libsync.io.transfer.upload;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOStatus;
import com.heytap.cloudkit.libcommon.bean.io.CloudSliceStatus;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.file.CloudFileIOUtil;
import com.heytap.cloudkit.libsync.io.file.ReadFileSizeResult;
import com.heytap.cloudkit.libsync.io.slicerule.CloudSliceRuleController;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOBaseTask;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.io.transfer.upload.CloudRetryHelper;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.bg3;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.yj3;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* loaded from: classes6.dex */
public class CloudIOUploadTask extends CloudIOBaseTask {
    private static final String TAG = "CloudIOUploadTask";
    private int maxTryCount = 3;

    public CloudIOUploadTask(Context context, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        super(new TransferContext(context), cloudIOFile, cloudDataType, cloudIOTransferListener);
    }

    /* access modifiers changed from: private */
    public boolean checkStop(String str) {
        if (!this.transferContext.isStop()) {
            return false;
        }
        el3.d(TAG, "upload checkStop stop success call finish stopType:" + this.transferContext.getStopType() + ", limitErrorCode" + this.transferContext.getLimitErrorCode() + ", from:" + str + getLogMsg());
        onFinishUpdateStatus(getUploadStopError(this.cloudIOFile, this.transferContext.getStopType(), this.transferContext.getLimitErrorCode()), this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
        return true;
    }

    private void clearUploadInfo() {
        this.cloudIOFile.setSpaceId("");
        this.cloudIOFile.setCloudId("");
        this.cloudIOFile.setCheckPayload("");
        this.cloudIOFile.setIoUrl("");
        this.cloudIOFile.setCompleteUrl("");
        bg3 f = getCloudDataBase().f();
        String spaceId = this.cloudIOFile.getSpaceId();
        String cloudId = this.cloudIOFile.getCloudId();
        String checkPayload = this.cloudIOFile.getCheckPayload();
        String ioUrl = this.cloudIOFile.getIoUrl();
        String completeUrl = this.cloudIOFile.getCompleteUrl();
        CloudIOFile cloudIOFile = this.cloudIOFile;
        StringBuilder a2 = bl2.a("doRetryUpload clearLocalInitInfo result:", f.b().g().E(cloudIOFile.getType(), spaceId, cloudId, checkPayload, ioUrl, completeUrl, cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getFileUri(), cloudIOFile.getMd5(), cloudIOFile.getShareInfo()), ", resetSliceResultCount:", getCloudDataBase().i().e(CloudSliceStatus.INIT.getStatus(), this.cloudIOFile.getId()), SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        a2.append(getLogMsg());
        CloudIOLogger.i(TAG, a2.toString());
        this.transferContext.reset();
    }

    private CloudIOTransferListener createUploadFileTransferListener(final CloudIOTransferListener cloudIOTransferListener) {
        return new CloudIOTransferListener() { // from class: com.heytap.cloudkit.libsync.io.transfer.upload.CloudIOUploadTask.1
            @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener
            public void onFinish(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
                if (!CloudIOUploadTask.this.checkStop("onFinish upload stop ") && !CloudIOUploadTask.this.doRetryUploadError(cloudIOFile, cloudKitError)) {
                    CloudIOUploadTask.this.onFinishUpdateStatus(cloudKitError, cloudIOFile, cloudIOTransferListener, cloudDataType);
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

    private void deleteDbRecord(CloudIOFile cloudIOFile) {
        int a2 = getCloudDataBase().f().a(cloudIOFile);
        CloudIOLogger.i(TAG, "deleteDbRecord cloudIOFileDeleteResult:" + a2 + getLogMsg());
        int d = getCloudDataBase().i().d(cloudIOFile.getId());
        CloudIOLogger.i(TAG, "deleteDbRecord taskId:" + cloudIOFile.getId() + ", deleteSliceCount:" + d + getLogMsg());
    }

    private void doRetryUpload() {
        clearUploadInfo();
        run();
    }

    /* access modifiers changed from: private */
    public boolean doRetryUploadError(CloudIOFile cloudIOFile, CloudKitError cloudKitError) {
        CloudRetryHelper.CloudRetryResult retryErrorCode = CloudRetryHelper.getRetryErrorCode(cloudKitError);
        if (!retryErrorCode.isRetry()) {
            return false;
        }
        if (cloudIOFile.getIgnoreSpaceLogic() == 1) {
            el3.h(TAG, "YES_IGNORE no need try， biz app need reTry");
            clearUploadInfo();
            return false;
        }
        int i = this.maxTryCount;
        if (i <= 0) {
            return false;
        }
        el3.b(TAG, String.format("doRetryUploadError try upload maxTryCount:%s, cloudRetryResult:%s, doRetryUpload:%s", Integer.valueOf(i), retryErrorCode, getLogMsg()));
        this.maxTryCount--;
        if (retryErrorCode.isNeedReleaseSpace()) {
            CloudSpaceController.releaseSpace(cloudIOFile.getModule(), getCloudDataType(), cloudIOFile.getSpaceId());
        }
        doRetryUpload();
        return true;
    }

    private CloudDataBase getCloudDataBase() {
        return CloudDataBase.k(this.cloudDataType);
    }

    public static CloudKitError getUploadStopError(CloudIOFile cloudIOFile, int i, int i2) {
        CloudKitError cloudKitError;
        if (i == 2) {
            cloudKitError = CloudKitError.STOP_UPLOAD_LIMIT;
        } else {
            cloudKitError = CloudKitError.STOP_UPLOAD_MANUAL;
        }
        cloudIOFile.setErrorCode(cloudKitError.getInnerErrorCode());
        cloudIOFile.setErrorMsg(cloudKitError.getErrorMsg());
        cloudIOFile.setSubErrorCode(i2);
        return CloudKitError.createStopError(cloudKitError, i2);
    }

    private boolean isExist(CloudIOFile cloudIOFile, Uri uri) {
        if (CloudFileIOUtil.isExist(this.transferContext.getContext(), uri)) {
            return true;
        }
        if (cloudIOFile == null) {
            return false;
        }
        boolean releaseSpace = CloudSpaceController.releaseSpace(cloudIOFile.getModule(), this.cloudDataType, cloudIOFile.getSpaceId());
        CloudIOLogger.i(TAG, "run not exist releaseSpace " + cloudIOFile.getSpaceId() + ", result:" + releaseSpace + getLogMsg());
        deleteDbRecord(cloudIOFile);
        return false;
    }

    private void runRealUploadTask(boolean z) {
        Runnable runnable;
        if (z) {
            runnable = new CloudSmallFileUploadTask(this.transferContext, this.cloudIOFile, this.cloudDataType, createUploadFileTransferListener(this.cloudIOTransferListener));
        } else {
            runnable = new CloudLargerFileUploadTask(this.transferContext, this.cloudIOFile, this.cloudDataType, createUploadFileTransferListener(this.cloudIOTransferListener));
        }
        runnable.run();
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public void abort(CloudIOFile cloudIOFile, CloudKitError cloudKitError) {
        if (cloudKitError.getSubServerErrorCode() == 9530) {
            long freeSpace = cloudKitError.getFreeSpace();
            if (freeSpace < 0) {
                el3.b(TAG, "upload abort fail freeSpaceResult < 0");
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            ReadFileSizeResult readFileSize = CloudFileIOUtil.readFileSize(this.transferContext.getContext(), this.cloudIOFile.getFileUri());
            if (readFileSize.isReadSuccess()) {
                el3.d(TAG, String.format("upload abort readFileSize:%s ,freeSpaceResult:%s, cost:%s, %s", readFileSize, Long.valueOf(freeSpace), yj3.a(currentTimeMillis), getLogMsg()));
                if (freeSpace < readFileSize.fileSize) {
                    setAbort(cloudKitError);
                }
            }
        } else if (needAbort(cloudKitError)) {
            el3.d(TAG, "upload abort " + getLogMsg());
            setAbort(cloudKitError);
        }
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public CloudDataType getCloudDataType() {
        return this.cloudDataType;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public CloudIOFile getCloudIOFile() {
        return this.cloudIOFile;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOBaseTask
    public boolean needAbort(CloudKitError cloudKitError) {
        if (super.needAbort(cloudKitError) || cloudKitError.getSubServerErrorCode() == 9530) {
            return true;
        }
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!checkAbort("run upload first abort ") && !checkStop("run upload first stop ")) {
            CloudIOLogger.i(TAG, "run start " + getLogMsg() + ", serverExtra:" + this.cloudIOFile.getServerExtra());
            this.cloudIOTransferListener.onStart(this.cloudIOFile, this.cloudDataType);
            CloudDataBase k = CloudDataBase.k(this.cloudDataType);
            CloudIOFile c = k.f().c(this.cloudIOFile);
            Uri parse = Uri.parse(this.cloudIOFile.getFileUri());
            if (!isExist(c, parse)) {
                CloudIOLogger.e(TAG, "run not exist failed " + getLogMsg());
                onFinishUpdateStatus(CloudKitError.UPLOAD_NOT_FIND_LOCAL_FILE, this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
                return;
            }
            if (c != null) {
                CloudIOLogger.i(TAG, "run dbCloudIoFile.spaceId:" + c.getSpaceId() + ", cloudIOFile.spaceId:" + this.cloudIOFile.getSpaceId() + ", " + getLogMsg());
            }
            insertOrUpdateTask(this.cloudIOFile, c, this.cloudDataType);
            ReadFileSizeResult readFileSize = CloudFileIOUtil.readFileSize(this.transferContext.getContext(), parse);
            if (readFileSize.isReadSuccess()) {
                long j = readFileSize.fileSize;
                if (j == 0) {
                    CloudIOLogger.e(TAG, "read file size is 0 " + getLogMsg());
                    onFinishUpdateStatus(CloudKitError.IO_FILE_SIZE_ZERO, this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
                } else if (!checkStop("run upload real stop ")) {
                    this.cloudIOFile.setFileSize(j);
                    bg3 f = k.f();
                    CloudIOFile cloudIOFile = this.cloudIOFile;
                    int u = f.b().g().u(j, cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getType(), cloudIOFile.getFileUri(), cloudIOFile.getMd5(), cloudIOFile.getShareInfo());
                    CloudIOLogger.i(TAG, "run get size success " + j + " dbResult:" + u + getLogMsg());
                    PrepareUploadResult doProcess = PrepareUploadController.doProcess(this.cloudIOFile, this.cloudDataType);
                    if (!doProcess.isSuccess()) {
                        onFinishUpdateStatus(doProcess.getCloudSyncError(), this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
                    } else if (doProcess.isExist()) {
                        onFinishUpdateStatus(doProcess.getCloudSyncError(), this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
                    } else {
                        if (TextUtils.isEmpty(this.cloudIOFile.getSliceRuleId())) {
                            String lastSliceRuleId = CloudSliceRuleController.getLastSliceRuleId(this.cloudIOFile.getModule(), this.cloudDataType);
                            if (TextUtils.isEmpty(lastSliceRuleId)) {
                                CloudIOLogger.e(TAG, "run getLastSliceRuleId failed,  " + getLogMsg());
                                onFinishUpdateStatus(CloudKitError.GET_LAST_SLICE_RULE_FAIL, this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
                                return;
                            }
                            this.cloudIOFile.setSliceRuleId(lastSliceRuleId);
                            int f2 = k.f().f(lastSliceRuleId, this.cloudIOFile);
                            CloudIOLogger.i(TAG, "run lastSliceRuleId:" + lastSliceRuleId + " result:" + f2);
                        }
                        boolean isSmallFile = CloudSliceRuleController.isSmallFile(this.cloudIOFile.getSliceRuleId(), this.cloudIOFile.getFileSize());
                        CloudIOLogger.i(TAG, "run getSliceRuleId:" + this.cloudIOFile.getSliceRuleId() + ", isSmallFile:" + isSmallFile + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getLogMsg());
                        if (!checkStop("run ready upload but real stop ")) {
                            runRealUploadTask(isSmallFile);
                        }
                    }
                }
            } else if (readFileSize.errorCode == -2) {
                CloudIOLogger.e(TAG, "run readFileSize not exist " + getLogMsg());
                onFinishUpdateStatus(CloudKitError.UPLOAD_NOT_FIND_LOCAL_FILE, this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
            } else {
                CloudIOLogger.e(TAG, "run readFileSize failed size:" + getLogMsg());
                CloudKitError cloudKitError = CloudKitError.READ_FILE_SIZE;
                onFinishUpdateStatus(CloudKitError.createByFormat(cloudKitError, getLogMsg() + readFileSize.errorMsg), this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
            }
        }
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public void stop(int i, int i2) {
        this.transferContext.stop(i, i2);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOBaseTask
    public void updateDbCloudIoFile(CloudDataBase cloudDataBase, CloudIOFile cloudIOFile, long j, CloudIOFile cloudIOFile2, String str) {
        if (cloudIOFile2.getIgnoreSpaceLogic() == 1) {
            if (TextUtils.isEmpty(cloudIOFile2.getSpaceId())) {
                CloudIOLogger.e(TAG, "insertOrUpdateTask YES_IGNORE spaceId is empty");
            }
            cloudIOFile.setSpaceId(cloudIOFile2.getSpaceId());
        }
        cloudIOFile.setIgnoreSpaceLogic(cloudIOFile2.getIgnoreSpaceLogic());
        bg3 f = cloudDataBase.f();
        CloudIOStatus cloudIOStatus = CloudIOStatus.INIT;
        int l = f.b().g().l(cloudIOStatus.getStatus(), cloudIOFile.getErrorCode(), cloudIOFile.getSubErrorCode(), cloudIOFile.getErrorMsg(), cloudIOFile.getUpdateTime(), cloudIOFile2.getPriority(), cloudIOFile2.getExtra(), cloudIOFile2.getRecordId(), cloudIOFile.getSpaceId(), cloudIOFile.getLimitType(), cloudIOFile.getIgnoreSpaceLogic(), cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getType(), cloudIOFile.getFileUri(), cloudIOFile.getMd5(), cloudIOFile.getShareInfo());
        CloudIOLogger.i(TAG, "ready exit update result:" + l + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str);
    }
}
