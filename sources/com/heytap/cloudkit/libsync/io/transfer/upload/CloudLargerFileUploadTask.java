package com.heytap.cloudkit.libsync.io.transfer.upload;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.bean.io.CloudSliceStatus;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.helper.CloudOifaceBindHelper;
import com.heytap.cloudkit.libsync.io.CloudIOConfig;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.file.CloudFileIOUtil;
import com.heytap.cloudkit.libsync.io.net.CloudIOCommHeader;
import com.heytap.cloudkit.libsync.io.net.CloudIOHttpProxy;
import com.heytap.cloudkit.libsync.io.net.LimitFileProgressHelper;
import com.heytap.cloudkit.libsync.io.slicerule.CloudSliceHelper;
import com.heytap.cloudkit.libsync.io.slicerule.CloudSliceRuleController;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener;
import com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudCompleteUploadRequest;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudCompleteUploadRsp;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudInitUploadRsp;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudSliceFileResult;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bg3;
import com.oplus.aiunit.vision.dv3;
import com.oplus.aiunit.vision.gq;
import com.oplus.aiunit.vision.k73;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.mu4;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.pd3;
import com.oplus.aiunit.vision.vq3;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.wq3;
import com.oplus.aiunit.vision.xf3;
import com.oplus.aiunit.vision.yxh;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes6.dex */
public class CloudLargerFileUploadTask implements ICloudIOTransferTask {
    private static final String TAG = "CloudLargerFileUploadTask";
    private Future<String> calculateFileMd5Future;
    private final CloudDataType cloudDataType;
    private final CloudIOFile cloudIOFile;
    private final CloudIOTransferListener cloudIOTransferListener;
    private final ThreadPoolExecutor executorService;
    private final LimitFileProgressHelper limitFileProgressHelper;
    private int maxTryMissingSlicesCount;
    private long startUploadTs;
    private final TransferContext transferContext;

    public CloudLargerFileUploadTask(Context context, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        this(new TransferContext(context), cloudIOFile, cloudDataType, cloudIOTransferListener);
    }

    private void calculateMd5() {
        if (this.calculateFileMd5Future == null) {
            this.calculateFileMd5Future = this.executorService.submit(new dv3.a(new Callable<String>() { // from class: com.heytap.cloudkit.libsync.io.transfer.upload.CloudLargerFileUploadTask.1
                @Override // java.util.concurrent.Callable
                public String call() {
                    try {
                        long currentTimeMillis = System.currentTimeMillis();
                        String md5 = CloudFileIOUtil.getMd5(CloudLargerFileUploadTask.this.transferContext.getContext(), Uri.parse(CloudLargerFileUploadTask.this.cloudIOFile.getFileUri()));
                        CloudIOLogger.i(CloudLargerFileUploadTask.TAG, "upload big file calculateMd5 success " + md5 + " cost:" + (System.currentTimeMillis() - currentTimeMillis) + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + CloudLargerFileUploadTask.this.getLogMsg());
                        if (TextUtils.isEmpty(md5)) {
                            CloudLargerFileUploadTask.this.transferContext.setFail(CloudKitError.UPLOAD_BIG_FILE_GET_MD5_FAIL);
                        }
                        return md5;
                    } catch (InterruptedException unused) {
                        CloudIOLogger.i(CloudLargerFileUploadTask.TAG, "upload big file cancel calculateMd5 fail getMd5 exception ");
                        return null;
                    } catch (Exception e) {
                        CloudIOLogger.e(CloudLargerFileUploadTask.TAG, "upload big file calculateMd5 fail getMd5 exception " + e.getMessage() + CloudLargerFileUploadTask.this.getLogMsg());
                        CloudLargerFileUploadTask.this.transferContext.setFail(CloudKitError.UPLOAD_BIG_FILE_GET_MD5_FAIL);
                        if (CloudFileIOUtil.isExist(CloudLargerFileUploadTask.this.transferContext.getContext(), CloudLargerFileUploadTask.this.cloudIOFile)) {
                            return null;
                        }
                        CloudIOLogger.e(CloudLargerFileUploadTask.TAG, "upload slice failed not find local file " + CloudLargerFileUploadTask.this.getLogMsg());
                        CloudLargerFileUploadTask.this.transferContext.setFail(CloudKitError.UPLOAD_NOT_FIND_LOCAL_FILE);
                        return null;
                    }
                }
            }, CloudOifaceBindHelper.isOifaceBind(this.cloudIOFile)));
        }
    }

    private void cancelCalculateMd5() {
        if (!this.calculateFileMd5Future.isDone()) {
            this.calculateFileMd5Future.cancel(true);
        }
    }

    private boolean checkCalculateFileMd5Fail() {
        if (!this.calculateFileMd5Future.isDone()) {
            return false;
        }
        try {
            if (TextUtils.isEmpty(this.calculateFileMd5Future.get())) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "checkCalculateFileMd5Fail get exception:" + e.getMessage());
            return false;
        }
    }

    private boolean checkStop(String str) {
        if (!this.transferContext.isStop()) {
            return false;
        }
        StringBuilder a2 = yxh.a("upload big file stop success ", str, " stopType:");
        a2.append(this.transferContext.getStopType());
        a2.append(" limitCode:");
        a2.append(this.transferContext.getLimitErrorCode());
        k90.b(a2, getLogMsg(), TAG);
        onFinish(CloudIOUploadTask.getUploadStopError(this.cloudIOFile, this.transferContext.getStopType(), this.transferContext.getLimitErrorCode()));
        return true;
    }

    private void completeUpload() {
        String str;
        if (!checkStop("upload big file completeUpload check stop ")) {
            try {
                str = this.calculateFileMd5Future.get();
            } catch (Exception e) {
                StringBuilder sb = new StringBuilder("upload big file get file md5 fail e:");
                sb.append(e.getMessage());
                pd3.a(sb, getLogMsg(), TAG);
                str = "";
            }
            if (TextUtils.isEmpty(str)) {
                pd3.a(new StringBuilder("upload big file get file md5 fail "), getLogMsg(), TAG);
                onFinish(CloudKitError.UPLOAD_BIG_FILE_GET_MD5_FAIL);
                return;
            }
            long fileSize = this.cloudIOFile.getFileSize();
            long sliceSize = CloudSliceRuleController.getSliceSize(this.cloudIOFile.getSliceRuleId(), fileSize);
            int sliceCount = CloudSliceRuleController.getSliceCount(fileSize, sliceSize);
            long chunkSize = CloudSliceRuleController.getChunkSize(true, sliceSize, sliceCount, fileSize);
            StringBuilder a2 = gq.a("upload big file completeUpload start lastSliceSize:", chunkSize, " sliceSize:");
            a2.append(sliceSize);
            a2.append(" sliceCount:");
            a2.append(sliceCount);
            mu4.c(a2, ", calculateFileMd5:", str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            a2.append(getLogMsg());
            a2.append(", serverExtra:");
            a2.append(this.cloudIOFile.getServerExtra());
            CloudIOLogger.i(TAG, a2.toString());
            HashMap hashMap = new HashMap();
            hashMap.put(CloudIOCommHeader.KEY_RULE_ID, this.cloudIOFile.getSliceRuleId());
            hashMap.put(CloudIOCommHeader.KEY_TRANSPARENT, this.cloudIOFile.getServerExtra());
            CloudBaseResponse<CloudCompleteUploadRsp> execute = CloudIOHttpProxy.execute(((CloudHostService) xf3.b(this.cloudIOFile)).completeLargerUpload(this.cloudIOFile.getCompleteUrl(), hashMap, new CloudCompleteUploadRequest(fileSize, sliceCount, (int) sliceSize, (int) chunkSize, str, this.cloudIOFile.getSpaceId())));
            if (!isRspCompleteError(execute, fileSize, sliceSize, sliceCount)) {
                CloudCompleteUploadRsp.SuccessResult successResult = execute.data.bizResult.successResult;
                String str2 = successResult.ocloudId;
                String str3 = successResult.checkPayload;
                this.cloudIOFile.setCloudId(str2);
                this.cloudIOFile.setCheckPayload(str3);
                if (TextUtils.isEmpty(str3)) {
                    CloudIOLogger.e(TAG, "upload big file completeUpload rsp checkPayload is empty");
                } else {
                    CloudIOLogger.e(TAG, "upload big file completeUpload ocloudId:" + str2 + ", checkPayload:" + str3);
                }
                int d = getCloudDataBase().f().d(this.cloudIOFile.getCloudId(), this.cloudIOFile.getCheckPayload(), this.cloudIOFile);
                if (!checkStop("upload big file completeUpload check stop2 ")) {
                    int d2 = getCloudDataBase().i().d(this.cloudIOFile.getId());
                    StringBuilder a3 = gq.a("upload big file completeUpload success uploadCost:", System.currentTimeMillis() - this.startUploadTs, " fileSize:");
                    a3.append(fileSize);
                    a3.append(" updateCloudId result:");
                    a3.append(d);
                    a3.append(", deleteSliceResultCount:");
                    a3.append(d2);
                    a3.append(" taskId:");
                    a3.append(this.cloudIOFile.getId());
                    a3.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
                    k90.b(a3, getLogMsg(), TAG);
                    onFinish(CloudKitError.NO_ERROR);
                }
            }
        }
    }

    private boolean doMissingSlicesError(CloudCompleteUploadRsp.BizResult bizResult, long j, long j2, int i) {
        CloudCompleteUploadRsp.MissingPartsResult missingPartsResult;
        List<Integer> list;
        if (this.maxTryMissingSlicesCount <= 0) {
            CloudIOLogger.e(TAG, "doMissingSlicesError maxTryMissingSlicesCount <= 0 , " + this.maxTryMissingSlicesCount);
            return false;
        } else if (bizResult == null || (missingPartsResult = bizResult.missingPartsResult) == null || (list = missingPartsResult.missingParts) == null || list.isEmpty()) {
            CloudIOLogger.e(TAG, "doMissingSlicesError missingPartsResult is null");
            return false;
        } else {
            this.maxTryMissingSlicesCount--;
            CloudIOLogger.w(TAG, "doMissingSlicesError try uploadSlices missingParts:" + bizResult.missingPartsResult.missingParts);
            CloudSliceHelper.updateCloudSliceFileList(bizResult.missingPartsResult.missingParts, this.cloudIOFile, j, j2, i, this.cloudDataType);
            this.transferContext.reset();
            run();
            return true;
        }
    }

    private CloudDataBase getCloudDataBase() {
        return CloudDataBase.k(this.cloudDataType);
    }

    /* access modifiers changed from: private */
    public String getLogMsg() {
        return " fileTaskId:" + this.cloudIOFile.getId() + CloudIOLogger.getPrintLog(this.cloudDataType, this.cloudIOFile);
    }

    private boolean initUpload() {
        CloudInitUploadRsp.BizResult bizResult;
        if (checkStop("upload big file initUpload check stop ")) {
            return false;
        }
        if (TextUtils.isEmpty(this.cloudIOFile.getIoUrl()) || TextUtils.isEmpty(this.cloudIOFile.getCompleteUrl())) {
            HashMap hashMap = new HashMap();
            hashMap.put(CloudIOCommHeader.KEY_RULE_ID, this.cloudIOFile.getSliceRuleId());
            hashMap.put(CloudIOCommHeader.KEY_FILE_SIZE, String.valueOf(this.cloudIOFile.getFileSize()));
            if (!TextUtils.isEmpty(this.cloudIOFile.getSpaceId())) {
                hashMap.put(CloudIOCommHeader.KEY_APPLY_ID, this.cloudIOFile.getSpaceId());
            }
            if (!TextUtils.isEmpty(this.cloudIOFile.getMd5())) {
                hashMap.put(CloudIOCommHeader.KEY_MD5, this.cloudIOFile.getMd5());
            }
            CloudBaseResponse execute = CloudIOHttpProxy.execute(((CloudHostService) xf3.b(this.cloudIOFile)).initLargerUpload(this.cloudIOFile.getModule(), this.cloudDataType.getType(), hashMap));
            if (execute.code == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
                CloudKitError cloudKitError = CloudKitError.UPLOAD_BIG_FILE_INIT_NETWORK_ERROR;
                CloudKitError createByFormat = CloudKitError.createByFormat(cloudKitError, String.valueOf(execute.code), execute.errmsg);
                StringBuilder sb = new StringBuilder("upload big file initUpload fail net error code:");
                sb.append(execute.code);
                sb.append(" errMsg:");
                sb.append(execute.errmsg);
                sb.append(", innerCode:");
                sb.append(cloudKitError.getInnerErrorCode());
                sb.append(", ");
                pd3.a(sb, getLogMsg(), TAG);
                onFinish(createByFormat);
                return false;
            }
            int i = execute.code;
            if (i != 200) {
                CloudKitError cloudKitError2 = CloudKitError.UPLOAD_BIG_FILE_INIT_FAIL;
                CloudKitError createByFormat2 = CloudKitError.createByFormat(cloudKitError2, String.valueOf(i), execute.errmsg);
                CloudIOLogger.e(TAG, "upload big file initUpload fail code:" + execute.code + ", errMsg:" + execute.errmsg + " innerCode:" + cloudKitError2.getInnerErrorCode() + ", " + getLogMsg());
                CloudKitError.setServerRspInfo(createByFormat2, execute);
                onFinish(createByFormat2);
                return false;
            }
            T t = execute.data;
            if (t == 0 || (bizResult = ((CloudInitUploadRsp) t).bizResult) == null) {
                StringBuilder sb2 = new StringBuilder("upload big file initUpload fail data or bizResult is null innerCode:");
                CloudKitError cloudKitError3 = CloudKitError.UPLOAD_BIG_FILE_INIT_RSP_EMPTY;
                sb2.append(cloudKitError3.getInnerErrorCode());
                sb2.append(", ");
                pd3.a(sb2, getLogMsg(), TAG);
                onFinish(cloudKitError3);
                return false;
            } else if (TextUtils.isEmpty(bizResult.uploadPartUrl)) {
                pd3.a(new StringBuilder("upload big file initUpload fail uploadPartUrl is null "), getLogMsg(), TAG);
                onFinish(CloudKitError.UPLOAD_BIG_FILE_IO_URL_EMPTY);
                return false;
            } else if (TextUtils.isEmpty(((CloudInitUploadRsp) execute.data).bizResult.completeUrl)) {
                pd3.a(new StringBuilder("upload big file initUpload fail complete url is null "), getLogMsg(), TAG);
                onFinish(CloudKitError.UPLOAD_BIG_FILE_COMPLETE_URL_EMPTY);
                return false;
            } else {
                this.cloudIOFile.setIoUrl(((CloudInitUploadRsp) execute.data).bizResult.uploadPartUrl);
                this.cloudIOFile.setCompleteUrl(((CloudInitUploadRsp) execute.data).bizResult.completeUrl);
                bg3 f = getCloudDataBase().f();
                CloudInitUploadRsp.BizResult bizResult2 = ((CloudInitUploadRsp) execute.data).bizResult;
                String str = bizResult2.uploadPartUrl;
                String str2 = bizResult2.completeUrl;
                CloudIOFile cloudIOFile = this.cloudIOFile;
                StringBuilder a2 = be8.a("upload big file initUpload success result:", f.b().g().m(cloudIOFile.getType(), str, str2, cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getFileUri(), cloudIOFile.getMd5(), cloudIOFile.getShareInfo()), ", ");
                a2.append(getLogMsg());
                a2.append(", ioUrl:");
                a2.append(this.cloudIOFile.getIoUrl());
                a2.append(", completeUrl:");
                a2.append(this.cloudIOFile.getCompleteUrl());
                CloudIOLogger.i(TAG, a2.toString());
                return true;
            }
        } else {
            CloudIOLogger.i(TAG, "initUpload already has url " + getLogMsg() + ", ioUrl:" + this.cloudIOFile.getIoUrl() + ", completeUrl:" + this.cloudIOFile.getCompleteUrl());
            return true;
        }
    }

    private boolean isRspCompleteError(CloudBaseResponse<CloudCompleteUploadRsp> cloudBaseResponse, long j, long j2, int i) {
        if (cloudBaseResponse.code == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
            CloudKitError cloudKitError = CloudKitError.UPLOAD_BIG_FILE_COMPLETE_NETWORK_ERROR;
            CloudKitError createByFormat = CloudKitError.createByFormat(cloudKitError, String.valueOf(cloudBaseResponse.code), cloudBaseResponse.errmsg);
            StringBuilder sb = new StringBuilder("upload big file completeUpload failed code:");
            sb.append(cloudBaseResponse.code);
            sb.append(", errMsg:");
            sb.append(cloudBaseResponse.errmsg);
            sb.append(" innerCode:");
            sb.append(cloudKitError.getInnerErrorCode());
            sb.append(", ");
            pd3.a(sb, getLogMsg(), TAG);
            onFinish(createByFormat);
            return true;
        }
        int i2 = cloudBaseResponse.code;
        if (i2 == 200) {
            CloudCompleteUploadRsp cloudCompleteUploadRsp = cloudBaseResponse.data;
            if (cloudCompleteUploadRsp != null && cloudCompleteUploadRsp.bizResult != null && cloudCompleteUploadRsp.bizResult.successResult != null && !TextUtils.isEmpty(cloudCompleteUploadRsp.bizResult.successResult.ocloudId)) {
                return false;
            }
            pd3.a(wdo.a(CloudKitError.UPLOAD_BIG_FILE_COMPLETE_RSP_NULL.getErrorMsg()), getLogMsg(), TAG);
            onFinish(CloudKitError.UPLOAD_BIG_FILE_COMPLETE_FAIL);
            return true;
        } else if (i2 == 9549 && doMissingSlicesError(cloudBaseResponse.data.bizResult, j, j2, i)) {
            return true;
        } else {
            CloudKitError createByFormat2 = CloudKitError.createByFormat(CloudKitError.UPLOAD_BIG_FILE_COMPLETE_FAIL, String.valueOf(cloudBaseResponse.code), cloudBaseResponse.errmsg);
            CloudKitError.setServerRspInfo(createByFormat2, cloudBaseResponse);
            StringBuilder sb2 = new StringBuilder("upload big file completeUpload failed ");
            sb2.append(createByFormat2.getErrorMsg());
            sb2.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            pd3.a(sb2, getLogMsg(), TAG);
            onFinish(createByFormat2);
            return true;
        }
    }

    private void onFinish(CloudKitError cloudKitError) {
        String errorMsg = cloudKitError.getErrorMsg();
        this.cloudIOFile.setErrorCode(cloudKitError.getInnerErrorCode());
        this.cloudIOFile.setErrorMsg(errorMsg);
        this.cloudIOTransferListener.onFinish(this.cloudIOFile, this.cloudDataType, cloudKitError);
    }

    private boolean uploadLastFileSlice(vq3 vq3) {
        if (checkStop("upload big file uploadLastFileSlice check stop ")) {
            return false;
        }
        if (vq3.e == CloudSliceStatus.SUCCESS.getStatus()) {
            CloudIOLogger.i(TAG, "upload big file uploadLastFileSlice uploadSlices already success " + getLogMsg() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + vq3);
            return true;
        }
        CloudIOLogger.i(TAG, "upload big file uploadLastFileSlice uploadSlices start " + getLogMsg() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + vq3);
        try {
            CloudSliceFileResult cloudSliceFileResult = (CloudSliceFileResult) this.executorService.submit(new dv3.a(new CloudSliceFileUploadTask(this.transferContext.getContext(), this.transferContext, vq3, this.cloudIOFile, this.cloudDataType, new CloudSliceFileListener() { // from class: com.heytap.cloudkit.libsync.io.transfer.upload.CloudLargerFileUploadTask.2
                @Override // com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener
                public void onProgress(CloudIOFile cloudIOFile, vq3 vq32, long j, long j2) {
                    CloudLargerFileUploadTask.this.limitFileProgressHelper.onLargeFileTotalProcess(cloudIOFile, CloudLargerFileUploadTask.this.cloudDataType, j, CloudLargerFileUploadTask.this.cloudIOTransferListener);
                }

                @Override // com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener
                public void onFinish(CloudIOFile cloudIOFile, vq3 vq32, CloudKitError cloudKitError) {
                }
            }), CloudOifaceBindHelper.isOifaceBind(this.cloudIOFile))).get();
            if (checkStop("upload big file uploadLastFileSlice get check stop ")) {
                return false;
            }
            if (cloudSliceFileResult.cloudSliceFile.f != CloudKitError.NO_ERROR.getInnerErrorCode()) {
                wq3 i = getCloudDataBase().i();
                int status = CloudSliceStatus.FAIL.getStatus();
                vq3 vq32 = cloudSliceFileResult.cloudSliceFile;
                int h = i.h(status, vq32.f, vq32.f11374a, vq32.c, vq32.g);
                CloudIOLogger.d(TAG, "upload big file uploadLastFileSlice uploadSlices fail updateStatusSliceResult:" + h + " cloudSliceFile:" + cloudSliceFileResult.cloudSliceFile + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getLogMsg());
                onFinish(cloudSliceFileResult.getCloudSyncError());
                return false;
            }
            CloudIOLogger.i(TAG, "upload big file uploadLastFileSlice uploadSlices success cloudSliceFile:" + cloudSliceFileResult.cloudSliceFile + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getLogMsg());
            return true;
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "upload big file uploadLastFileSlice uploadSlices fail exception :" + e.getMessage());
            onFinish(CloudKitError.UPLOAD_BIG_FILE_LAST_SLICE_FUTURE_FAIL);
            return false;
        }
    }

    private boolean uploadSlices() {
        CloudSliceFileResult cloudSliceFileResult;
        if (checkStop("upload big file uploadSlices check stop ")) {
            return false;
        }
        long fileSize = this.cloudIOFile.getFileSize();
        long sliceSize = CloudSliceRuleController.getSliceSize(this.cloudIOFile.getSliceRuleId(), fileSize);
        if (sliceSize <= 0) {
            pd3.a(new StringBuilder("upload big file uploadSlices fail get slice size fail "), getLogMsg(), TAG);
            onFinish(CloudKitError.UPLOAD_BIG_FILE_SLICE_SIZE_FAIL);
            return false;
        }
        int sliceCount = CloudSliceRuleController.getSliceCount(fileSize, sliceSize);
        int i = getCloudDataBase().i().i(this.cloudIOFile.getId(), CloudSliceStatus.INIT.getStatus(), CloudSliceStatus.FAIL.getStatus(), CloudSliceStatus.RUNNING.getStatus());
        List<vq3> allCloudSliceFileList = CloudSliceHelper.getAllCloudSliceFileList(fileSize, sliceSize, sliceCount, this.cloudIOFile, this.cloudDataType);
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = new StringBuilder("upload big file uploadSlices ,allCloudSliceFileList.size:");
        sb.append(allCloudSliceFileList.size());
        sb.append(",sliceCount:");
        sb.append(sliceCount);
        sb.append(",fileSize:");
        sb.append(fileSize);
        ogc.b(sb, ",sliceSize:", sliceSize, ",resetFailSliceResultCount:");
        sb.append(i);
        sb.append(getLogMsg());
        CloudIOLogger.i(TAG, sb.toString());
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i2 = -1;
        long j = 0;
        for (int i3 = 0; i3 < allCloudSliceFileList.size() - 1; i3++) {
            vq3 vq3 = allCloudSliceFileList.get(i3);
            CloudSliceFileUploadTask cloudSliceFileUploadTask = new CloudSliceFileUploadTask(this.transferContext.getContext(), this.transferContext, vq3, this.cloudIOFile, this.cloudDataType);
            if (vq3.e != CloudSliceStatus.SUCCESS.getStatus()) {
                arrayList2.add(Integer.valueOf(i3));
            } else {
                int i4 = vq3.c - 1;
                if (i4 - i2 == 1) {
                    i2 = i4;
                }
                j += vq3.d;
                cloudSliceFileUploadTask.setSliceSuccessResult();
                arrayList3.add(Integer.valueOf(i3));
            }
            arrayList.add(cloudSliceFileUploadTask);
        }
        StringBuilder sb2 = new StringBuilder("upload big file uploadSlices exclude last alreadySuccessSliceCount:");
        sb2.append(arrayList3.size());
        sb2.append(",resumeSliceCount:");
        sb2.append(arrayList2.size());
        sb2.append(",accumulatedSuccessMaxSliceIndex:");
        sb2.append(i2);
        sb2.append(",successSliceIndexList:");
        sb2.append(arrayList3);
        sb2.append(", resumeSliceIndexList:");
        sb2.append(arrayList2);
        sb2.append(", byteSuccessCount:");
        sb2.append(j);
        sb2.append(", CloudSliceTaskMgr");
        k90.b(sb2, getLogMsg(), TAG);
        this.limitFileProgressHelper.resumePreProgress(this.cloudIOFile, this.cloudDataType, j, this.cloudIOTransferListener);
        CloudSliceTaskMgr cloudSliceTaskMgr = new CloudSliceTaskMgr(this.cloudIOFile, this.cloudDataType, this.executorService, i2, arrayList, this.limitFileProgressHelper, this.cloudIOTransferListener);
        cloudSliceTaskMgr.executeSliceTask();
        try {
            cloudSliceFileResult = cloudSliceTaskMgr.get();
            if (cloudSliceFileResult.cloudSyncError.isSuccess()) {
                cloudSliceFileResult = null;
            }
        } catch (Exception e) {
            CloudIOLogger.e(TAG, "upload big file uploadSlices fail exclude get exception e:" + e.getMessage() + getLogMsg());
            cloudSliceFileResult = new CloudSliceFileResult(CloudKitError.UPLOAD_BIG_FILE_SLICE_FUTURE_FAIL);
        }
        StringBuilder sb3 = new StringBuilder("upload big file uploadSlices exclude last success cost:");
        mu7.b(System.currentTimeMillis(), this.startUploadTs, sb3, " size:");
        sb3.append(this.cloudIOFile.getFileSize());
        k90.b(sb3, getLogMsg(), TAG);
        if (checkStop("upload big file uploadSlices check stop ")) {
            return false;
        }
        if (checkCalculateFileMd5Fail()) {
            onFinish(CloudKitError.UPLOAD_BIG_FILE_GET_MD5_FAIL);
            return false;
        } else if (cloudSliceFileResult == null) {
            return uploadLastFileSlice((vq3) k73.a(allCloudSliceFileList, 1));
        } else {
            CloudIOLogger.e(TAG, "upload big file fail slice fail " + getLogMsg());
            onFinish(cloudSliceFileResult.getCloudSyncError());
            return false;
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

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public boolean isAbortOtherTask() {
        return false;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.startUploadTs = System.currentTimeMillis();
        if (initUpload()) {
            calculateMd5();
            if (!uploadSlices()) {
                cancelCalculateMd5();
            } else {
                completeUpload();
            }
        }
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public void stop(int i, int i2) {
        this.transferContext.stop(i, i2);
    }

    public CloudLargerFileUploadTask(TransferContext transferContext, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        this.limitFileProgressHelper = new LimitFileProgressHelper(TAG);
        this.maxTryMissingSlicesCount = 1;
        this.transferContext = transferContext;
        this.cloudIOFile = cloudIOFile;
        this.cloudDataType = cloudDataType;
        this.cloudIOTransferListener = cloudIOTransferListener;
        this.executorService = dv3.h(CloudIOConfig.getMaxParallelSliceCount(cloudIOFile));
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public void abort(CloudIOFile cloudIOFile, CloudKitError cloudKitError) {
    }
}
