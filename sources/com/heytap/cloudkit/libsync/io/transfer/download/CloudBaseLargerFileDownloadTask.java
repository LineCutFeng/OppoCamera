package com.heytap.cloudkit.libsync.io.transfer.download;

import android.net.Uri;
import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.bean.io.CloudSliceStatus;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.helper.CloudOifaceBindHelper;
import com.heytap.cloudkit.libsync.io.CloudIOConfig;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.file.CloudFileIOUtil;
import com.heytap.cloudkit.libsync.io.net.LimitFileProgressHelper;
import com.heytap.cloudkit.libsync.io.report.CloudIOTrack;
import com.heytap.cloudkit.libsync.io.slicerule.CloudSliceHelper;
import com.heytap.cloudkit.libsync.io.slicerule.CloudSliceRuleController;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener;
import com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudSliceFileResult;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.hbd;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.pd3;
import com.oplus.aiunit.vision.vq3;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.yxh;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public abstract class CloudBaseLargerFileDownloadTask implements ICloudIOTransferTask {
    private static final String TAG = "CloudBaseLargerFileDownloadTask";
    private final CloudDataType cloudDataType;
    private final CloudIOFile cloudIOFile;
    private final CloudIOTransferListener cloudIOTransferListener;
    private final ExecutorService executorService;
    private final LimitFileProgressHelper limitFileProgressHelper = new LimitFileProgressHelper(TAG);
    private long startDownloadTs;
    private final TransferContext transferContext;

    public CloudBaseLargerFileDownloadTask(TransferContext transferContext, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        this.transferContext = transferContext;
        this.cloudIOFile = cloudIOFile;
        this.cloudIOTransferListener = cloudIOTransferListener;
        this.cloudDataType = cloudDataType;
        this.executorService = dv3.h(CloudIOConfig.getMaxParallelSliceCount(cloudIOFile));
    }

    private boolean checkStop(String str) {
        if (!this.transferContext.isStop()) {
            return false;
        }
        k90.b(hbd.b("download big file stop success by ", str), getLogMsg(), TAG);
        onFinish(CloudBaseDownloadTask.getDownloadStopError(this.cloudIOFile, this.transferContext.getStopType(), this.transferContext.getLimitErrorCode()));
        return true;
    }

    private boolean downloadSlices() {
        if (checkStop("download big file downloadSlices1 checkStop ")) {
            return false;
        }
        long fileSize = this.cloudIOFile.getFileSize();
        if (fileSize <= 0) {
            CloudIOLogger.e(TAG, "download big file downloadSlices fileSize <= 0");
            return false;
        }
        long sliceSize = CloudSliceRuleController.getSliceSize(this.cloudIOFile.getSliceRuleId(), fileSize);
        if (sliceSize <= 0) {
            pd3.a(new StringBuilder("download big file downloadSlices get slice size fail "), getLogMsg(), TAG);
            onFinish(CloudKitError.DOWNLOAD_BIG_FILE_GET_SIZE_FAIL);
            return false;
        }
        int f = getCloudDataBase().i().f(CloudSliceStatus.INIT.getStatus(), this.cloudIOFile.getId(), CloudSliceStatus.FAIL.getStatus());
        int sliceCount = CloudSliceRuleController.getSliceCount(fileSize, sliceSize);
        List<vq3> allCloudSliceFileList = CloudSliceHelper.getAllCloudSliceFileList(fileSize, sliceSize, sliceCount, this.cloudIOFile, this.cloudDataType);
        CloudIOLogger.i(TAG, "download big file downloadSlices cloudIOFileId:" + this.cloudIOFile.getId() + " db.allCloudSliceFileList.size: " + allCloudSliceFileList.size() + " sliceCount:" + sliceCount + " resetFailSliceResultCount:" + f);
        ArrayList<Future<CloudSliceFileResult>> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        long j = 0;
        for (int i = 0; i < allCloudSliceFileList.size(); i++) {
            vq3 vq3 = allCloudSliceFileList.get(i);
            if (vq3.e != CloudSliceStatus.SUCCESS.getStatus()) {
                arrayList2.add(Integer.valueOf(i));
                arrayList.add(this.executorService.submit(new dv3.a(createCloudSliceCallable(this.transferContext, vq3, this.cloudIOFile, this.cloudDataType, new CloudSliceFileListener() { // from class: com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseLargerFileDownloadTask.1
                    @Override // com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener
                    public void onProgress(CloudIOFile cloudIOFile, vq3 vq32, long j2, long j3) {
                        CloudBaseLargerFileDownloadTask.this.limitFileProgressHelper.onLargeFileTotalProcess(cloudIOFile, CloudBaseLargerFileDownloadTask.this.cloudDataType, j2, CloudBaseLargerFileDownloadTask.this.cloudIOTransferListener);
                    }

                    @Override // com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener
                    public void onFinish(CloudIOFile cloudIOFile, vq3 vq32, CloudKitError cloudKitError) {
                    }
                }), CloudOifaceBindHelper.isOifaceBind(this.cloudIOFile))));
            } else {
                j += vq3.d;
                arrayList3.add(Integer.valueOf(i));
            }
        }
        StringBuilder sb = new StringBuilder("download big file downloadSlices alreadySuccessSliceCount:");
        sb.append(arrayList3.size());
        sb.append(", resumeSliceCount:");
        sb.append(arrayList2.size());
        sb.append(", byteSuccessCount:");
        sb.append(j);
        sb.append(",successSliceIndexList:");
        sb.append(arrayList3);
        sb.append(", resumeSliceIndexList:");
        sb.append(arrayList2);
        k90.b(sb, getLogMsg(), TAG);
        this.limitFileProgressHelper.resumePreProgress(this.cloudIOFile, this.cloudDataType, j, this.cloudIOTransferListener);
        return waitCloudSliceDownloadTaskResult(arrayList);
    }

    private void downloadSuccess() {
        if (!checkStop("download big file downloadSuccess checkStop")) {
            int d = getCloudDataBase().i().d(this.cloudIOFile.getId());
            long currentTimeMillis = System.currentTimeMillis() - this.startDownloadTs;
            StringBuilder sb = new StringBuilder("download big file and save success downloadCost:");
            sb.append(currentTimeMillis);
            sb.append(", deleteSliceResultCount:");
            sb.append(d);
            k90.b(sb, getLogMsg(), TAG);
            onFinish(CloudKitError.NO_ERROR);
        }
    }

    private CloudDataBase getCloudDataBase() {
        return CloudDataBase.k(this.cloudDataType);
    }

    private String getLogMsg() {
        return " fileTaskId:" + this.cloudIOFile.getId() + CloudIOLogger.getPrintLog(this.cloudDataType, this.cloudIOFile);
    }

    private void onFinish(CloudKitError cloudKitError) {
        this.cloudIOFile.setErrorCode(cloudKitError.getInnerErrorCode());
        this.cloudIOFile.setErrorMsg(cloudKitError.getErrorMsg());
        this.cloudIOTransferListener.onFinish(this.cloudIOFile, this.cloudDataType, cloudKitError);
    }

    private boolean validDownloadFileMd5() {
        String str;
        long j;
        if (checkStop("download big file validDownloadFileMd5 checkStop ")) {
            return false;
        }
        if (TextUtils.isEmpty(this.cloudIOFile.getServerMd5())) {
            k90.b(new StringBuilder("download big file serverMd5 is empty no need validDownloadFileMd5, "), getLogMsg(), TAG);
            return true;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            Uri parse = Uri.parse(this.cloudIOFile.getCacheUri());
            CloudIOLogger.d(TAG, "download big file calculateMd5 start " + parse);
            str = CloudFileIOUtil.getMd5(this.transferContext.getContext(), parse);
            CloudIOLogger.i(TAG, "download big file calculateMd5 " + str + " cost:" + (System.currentTimeMillis() - currentTimeMillis) + getLogMsg());
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "download big file calculateMd5 getMd5 exception " + e.getMessage());
            str = "";
        }
        if (checkStop("download big file validDownloadFileMd5 checkStop ")) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            pd3.a(new StringBuilder("download big file calculateFileMd5 is null, "), getLogMsg(), TAG);
            onFinish(CloudKitError.DOWNLOAD_BIG_FILE_GET_MD5_NULL);
            return false;
        }
        boolean equals = str.equals(this.cloudIOFile.getServerMd5());
        if (!equals) {
            Uri parse2 = Uri.parse(this.cloudIOFile.getCacheUri());
            if (parse2 != null) {
                File file = new File(parse2.getPath());
                j = file.length();
                boolean delete = file.delete();
                CloudIOTrack.downloadFileInValidMd5(this.cloudIOFile, str, j);
                CloudIOLogger.w(TAG, "download big file md5 not match server delete file:" + delete);
            } else {
                j = 0;
            }
            StringBuilder a2 = yxh.a("download big file md5 not match server, calculateFileMd5:", str, ", ServerMd5:");
            a2.append(this.cloudIOFile.getServerMd5());
            pd3.a(a2, getLogMsg(), TAG);
            CloudKitError cloudKitError = CloudKitError.DOWNLOAD_BIG_FILE_NOT_MATCH_MD5;
            StringBuilder a3 = yxh.a("calculateFileMd5:", str, ", ServerMd5:");
            a3.append(this.cloudIOFile.getServerMd5());
            a3.append(", localFileSize:");
            a3.append(j);
            a3.append(", serverSize:");
            a3.append(this.cloudIOFile.getFileSize());
            onFinish(CloudKitError.createByFormat(cloudKitError, a3.toString()));
        }
        return equals;
    }

    private boolean waitCloudSliceDownloadTaskResult(ArrayList<Future<CloudSliceFileResult>> arrayList) {
        Iterator<Future<CloudSliceFileResult>> it = arrayList.iterator();
        CloudSliceFileResult cloudSliceFileResult = null;
        while (it.hasNext()) {
            try {
                CloudSliceFileResult cloudSliceFileResult2 = it.next().get();
                if (cloudSliceFileResult2.getCloudSyncError().getInnerErrorCode() != CloudKitError.NO_ERROR.getInnerErrorCode() && cloudSliceFileResult == null) {
                    cloudSliceFileResult = cloudSliceFileResult2;
                }
            } catch (Exception e) {
                if (cloudSliceFileResult == null) {
                    cloudSliceFileResult = new CloudSliceFileResult(CloudKitError.DOWNLOAD_BIG_FILE_SLICE_FUTURE_FAIL);
                }
                StringBuilder sb = new StringBuilder("download big file downloadSlices fail exception :");
                sb.append(e.getMessage());
                pd3.a(sb, getLogMsg(), TAG);
            }
        }
        if (checkStop("download big file downloadSlices checkStop ")) {
            return false;
        }
        if (cloudSliceFileResult == null) {
            return true;
        }
        CloudIOLogger.e(TAG, "download big file downloadSlices fail " + getLogMsg());
        onFinish(cloudSliceFileResult.getCloudSyncError());
        return false;
    }

    public abstract Callable<CloudSliceFileResult> createCloudSliceCallable(TransferContext transferContext, vq3 vq3, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudSliceFileListener cloudSliceFileListener);

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public CloudDataType getCloudDataType() {
        return this.cloudDataType;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public CloudIOFile getCloudIOFile() {
        return this.cloudIOFile;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public boolean isAbortOtherTask() {
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        CloudKitError cloudKitError;
        if (!checkStop("download big file first checkStop ")) {
            this.startDownloadTs = System.currentTimeMillis();
            GetDownloadCacheFileResult downloadCacheFile = CloudDownloadCacheUtil.getDownloadCacheFile(this.transferContext.getContext(), this.cloudIOFile);
            if (!downloadCacheFile.isSuccess) {
                CloudKitError cloudKitError2 = CloudKitError.DOWNLOAD_BIG_FILE_CACHE_DIR_FAIL;
                String format = String.format(cloudKitError2.getErrorMsg(), downloadCacheFile.errorMsg);
                pd3.a(wdo.a(format), getLogMsg(), TAG);
                if (downloadCacheFile.isNoSpace) {
                    cloudKitError = CloudKitError.DOWNLOAD_BIG_FILE_NO_LOCAL_SPACE;
                } else {
                    cloudKitError = CloudKitError.createByFormat(cloudKitError2, format);
                }
                onFinish(cloudKitError);
                return;
            }
            StringBuilder sb = new StringBuilder("download big file cache file: ");
            sb.append(downloadCacheFile.file);
            k90.b(sb, getLogMsg(), TAG);
            this.cloudIOFile.setCacheUri(downloadCacheFile.file.toURI().toString());
            getCloudDataBase().f().e(this.cloudIOFile.getCacheUri(), this.cloudIOFile);
            if (!downloadCacheFile.isContinue) {
                int d = getCloudDataBase().i().d(this.cloudIOFile.getId());
                StringBuilder sb2 = new StringBuilder("download big file new cache file, delete preSliceCount:");
                sb2.append(d);
                k90.b(sb2, getLogMsg(), TAG);
            }
            if (downloadSlices() && validDownloadFileMd5()) {
                downloadSuccess();
            }
        }
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public void stop(int i, int i2) {
        this.transferContext.stop(i, i2);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public void abort(CloudIOFile cloudIOFile, CloudKitError cloudKitError) {
    }
}
