package com.heytap.cloudkit.libsync.io.transfer.upload;

import com.heytap.cloudkit.libcommon.bean.io.CloudSliceStatus;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.helper.CloudOifaceBindHelper;
import com.heytap.cloudkit.libsync.io.CloudIOConfig;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.net.LimitFileProgressHelper;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudSliceFileResult;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.vq3;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes6.dex */
public class CloudSliceTaskMgr extends CompletableFuture<CloudSliceFileResult> {
    public static final String TAG = "CloudSliceTaskMgr";
    private int accumulatedSuccessMaxSliceIndex;
    private final CloudDataType cloudDataType;
    private final CloudIOFile cloudIOFile;
    private final CloudIOTransferListener cloudIOTransferListener;
    private final List<CloudSliceFileUploadTask> cloudSliceFileUploadTasks;
    private final ThreadPoolExecutor executorService;
    private final LimitFileProgressHelper limitFileProgressHelper;

    public CloudSliceTaskMgr(CloudIOFile cloudIOFile, CloudDataType cloudDataType, ThreadPoolExecutor threadPoolExecutor, int i, List<CloudSliceFileUploadTask> list, LimitFileProgressHelper limitFileProgressHelper, CloudIOTransferListener cloudIOTransferListener) {
        this.cloudIOFile = cloudIOFile;
        this.cloudDataType = cloudDataType;
        this.executorService = threadPoolExecutor;
        this.accumulatedSuccessMaxSliceIndex = i;
        this.cloudSliceFileUploadTasks = list;
        this.limitFileProgressHelper = limitFileProgressHelper;
        this.cloudIOTransferListener = cloudIOTransferListener;
    }

    private int getFailSliceNumber(CloudSliceFileResult cloudSliceFileResult) {
        vq3 vq3 = cloudSliceFileResult.cloudSliceFile;
        if (vq3 != null) {
            return vq3.c;
        }
        return -1;
    }

    private String getFileLogMsg() {
        return " CloudSliceTaskMgr" + CloudIOLogger.getPrintLog(this.cloudDataType, this.cloudIOFile);
    }

    private String getFinishSliceLogInfo(vq3 vq3) {
        StringBuilder sb = new StringBuilder(" finishSliceIndex:");
        sb.append(vq3.c - 1);
        sb.append(" finishSliceNumber:");
        sb.append(vq3.c);
        sb.append(",finishSliceErrorCode:");
        sb.append(vq3.f);
        return sb.toString();
    }

    private int getWindowSize() {
        return CloudIOConfig.getMaxParallelSliceCount(this.cloudIOFile);
    }

    private boolean isExistFailSlice(boolean z, CloudSliceFileResult cloudSliceFileResult, String str) {
        if (!z && cloudSliceFileResult != null) {
            int failSliceNumber = getFailSliceNumber(cloudSliceFileResult);
            CloudIOLogger.i(TAG, "takNextSlices complete fail failSliceNumber:" + failSliceNumber + str);
            complete(cloudSliceFileResult);
            return true;
        } else if (cloudSliceFileResult == null) {
            return false;
        } else {
            CloudIOLogger.i(TAG, "takNextSlices slice fail wait for other slice finish" + str);
            return true;
        }
    }

    private void refreshAccumulatedSuccessMaxSliceIndex() {
        for (int i = this.accumulatedSuccessMaxSliceIndex + 1; i < this.cloudSliceFileUploadTasks.size(); i++) {
            CloudSliceFileUploadTask cloudSliceFileUploadTask = this.cloudSliceFileUploadTasks.get(i);
            vq3 cloudSliceFile = cloudSliceFileUploadTask.getCloudSliceFile();
            StringBuilder a2 = be8.a("refreshAccumulatedSuccessMaxSliceIndex sliceIndex:", i, ", sliceStatus:");
            a2.append(cloudSliceFileUploadTask.getSliceStatus());
            a2.append(", accumulatedSuccessMaxSliceIndex:");
            a2.append(this.accumulatedSuccessMaxSliceIndex);
            a2.append(getFileLogMsg());
            CloudIOLogger.d(TAG, a2.toString());
            if (cloudSliceFileUploadTask.getSliceStatus() == CloudSliceStatus.SUCCESS.getStatus()) {
                int i2 = cloudSliceFile.c - 1;
                if (i2 - this.accumulatedSuccessMaxSliceIndex == 1) {
                    this.accumulatedSuccessMaxSliceIndex = i2;
                } else {
                    return;
                }
            } else {
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public synchronized void takNextSlices(vq3 vq3) {
        String str = getFinishSliceLogInfo(vq3) + getFileLogMsg();
        boolean z = true;
        if (this.accumulatedSuccessMaxSliceIndex == this.cloudSliceFileUploadTasks.size() - 1) {
            CloudIOLogger.i(TAG, "takNextSlices complete success " + str);
            complete(new CloudSliceFileResult(CloudKitError.NO_ERROR));
            return;
        }
        int windowSize = getWindowSize();
        int i = this.accumulatedSuccessMaxSliceIndex + 1;
        int i2 = i + windowSize;
        if (i2 >= this.cloudSliceFileUploadTasks.size()) {
            i2 = this.cloudSliceFileUploadTasks.size() - 1;
        }
        CloudIOLogger.i(TAG, "takNextSlices find fail slice in [" + i + "," + i2 + "] sliceCount:" + this.cloudSliceFileUploadTasks.size() + " current accumulatedSuccessMaxSliceIndex:" + this.accumulatedSuccessMaxSliceIndex + ",windowSize:" + windowSize + str);
        CloudSliceFileResult cloudSliceFileResult = null;
        boolean z2 = false;
        while (i <= i2) {
            CloudSliceFileUploadTask cloudSliceFileUploadTask = this.cloudSliceFileUploadTasks.get(i);
            int sliceStatus = cloudSliceFileUploadTask.getSliceStatus();
            if (sliceStatus == CloudSliceStatus.RUNNING.getStatus()) {
                z2 = true;
            }
            if (sliceStatus == CloudSliceStatus.FAIL.getStatus() && cloudSliceFileResult == null) {
                cloudSliceFileResult = cloudSliceFileUploadTask.getCloudSliceFileResult();
            }
            i++;
        }
        long currentTimeMillis = System.currentTimeMillis();
        refreshAccumulatedSuccessMaxSliceIndex();
        StringBuilder sb = new StringBuilder();
        sb.append("takNextSlices refresh accumulatedSuccessMaxSliceIndex:");
        sb.append(this.accumulatedSuccessMaxSliceIndex);
        sb.append(",cost:");
        sb.append(System.currentTimeMillis() - currentTimeMillis);
        sb.append(", hasRunningSlice:");
        sb.append(z2);
        sb.append(", isFail:");
        if (cloudSliceFileResult == null) {
            z = false;
        }
        sb.append(z);
        sb.append(str);
        CloudIOLogger.i(TAG, sb.toString());
        if (!isExistFailSlice(z2, cloudSliceFileResult, str)) {
            executeSliceTask();
        }
    }

    public synchronized void executeSliceTask() {
        if (this.accumulatedSuccessMaxSliceIndex == this.cloudSliceFileUploadTasks.size() - 1) {
            CloudIOLogger.i(TAG, "executeSliceTask complete success " + getFileLogMsg());
            complete(new CloudSliceFileResult(CloudKitError.NO_ERROR));
            return;
        }
        int windowSize = getWindowSize();
        int i = this.accumulatedSuccessMaxSliceIndex + 1;
        int i2 = i + windowSize;
        if (i2 >= this.cloudSliceFileUploadTasks.size()) {
            i2 = this.cloudSliceFileUploadTasks.size() - 1;
        }
        CloudIOLogger.i(TAG, "executeSliceTask find sliceIndex to run in [" + i + "," + i2 + "] sliceCount:" + this.cloudSliceFileUploadTasks.size() + " accumulatedSuccessMaxSliceIndex:" + this.accumulatedSuccessMaxSliceIndex + ", windowSize:" + windowSize + getFileLogMsg());
        while (i <= i2) {
            CloudSliceFileUploadTask cloudSliceFileUploadTask = this.cloudSliceFileUploadTasks.get(i);
            vq3 cloudSliceFile = cloudSliceFileUploadTask.getCloudSliceFile();
            if (cloudSliceFileUploadTask.getSliceStatus() == CloudSliceStatus.INIT.getStatus()) {
                cloudSliceFileUploadTask.setCloudSliceFileListener(new CloudSliceFileListener() { // from class: com.heytap.cloudkit.libsync.io.transfer.upload.CloudSliceTaskMgr.1
                    @Override // com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener
                    public void onFinish(CloudIOFile cloudIOFile, vq3 vq3, CloudKitError cloudKitError) {
                        CloudSliceTaskMgr.this.takNextSlices(vq3);
                    }

                    @Override // com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener
                    public void onProgress(CloudIOFile cloudIOFile, vq3 vq3, long j, long j2) {
                        CloudSliceTaskMgr.this.limitFileProgressHelper.onLargeFileTotalProcess(cloudIOFile, CloudSliceTaskMgr.this.cloudDataType, j, CloudSliceTaskMgr.this.cloudIOTransferListener);
                    }
                });
                CloudIOLogger.i(TAG, "executeSliceTask running setRunningResult:" + cloudSliceFileUploadTask.setRunning() + " sliceIndex:" + i + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + cloudSliceFile.a() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getFileLogMsg());
                this.executorService.submit(new dv3.b(cloudSliceFileUploadTask, CloudOifaceBindHelper.isOifaceBind(this.cloudIOFile)));
            }
            i++;
        }
    }
}
