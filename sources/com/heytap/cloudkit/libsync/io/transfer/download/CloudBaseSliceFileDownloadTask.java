package com.heytap.cloudkit.libsync.io.transfer.download;

import android.net.Uri;
import com.google.common.net.HttpHeaders;
import com.heytap.cloudkit.libcommon.bean.io.CloudSliceStatus;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.CloudNetworkException;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.ext.ReadNetIOException;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudIStopListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudParseSliceMd5Result;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.io.transfer.download.CloudDownloadSaveUtil;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudSliceFileResult;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.lda;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.vq3;
import com.oplus.aiunit.vision.wq3;
import com.oplus.aiunit.vision.xv2;
import com.oplus.aiunit.vision.yxh;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Callable;
import okhttp3.ResponseBody;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public abstract class CloudBaseSliceFileDownloadTask implements Callable<CloudSliceFileResult>, CloudIStopListener {
    private static final String TAG = "CloudBaseSliceFileDownloadTask";
    private final CloudDataType cloudDataType;
    private final CloudIOFile cloudIOFile;
    private final vq3 cloudSliceFile;
    private final CloudSliceFileListener cloudSliceFileListener;
    private volatile xv2<ResponseBody> downloadSliceCall;
    private int retryCount = 0;
    private final TransferContext transferContext;

    public CloudBaseSliceFileDownloadTask(TransferContext transferContext, vq3 vq3, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudSliceFileListener cloudSliceFileListener) {
        this.cloudSliceFile = vq3;
        this.cloudIOFile = cloudIOFile;
        this.cloudDataType = cloudDataType;
        this.cloudSliceFileListener = cloudSliceFileListener;
        this.transferContext = transferContext;
        transferContext.addCloudIStopListener(this);
    }

    private boolean checkStop() {
        return this.transferContext.isStop();
    }

    private CloudKitError doDownloadStreamSuccess(CloudDownloadSaveUtil.CloudDownloadSaveResult cloudDownloadSaveResult, String str) {
        if (cloudDownloadSaveResult.isSuccess) {
            return CloudKitError.NO_ERROR;
        }
        if (cloudDownloadSaveResult.isMd5NotMatchError) {
            CloudKitError cloudKitError = CloudKitError.DOWNLOAD_BIG_FILE_SLICE_MD5_FAIL;
            return CloudKitError.createByFormat(cloudKitError, cloudDownloadSaveResult.errorMsg + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str);
        }
        CloudKitError cloudKitError2 = CloudKitError.DOWNLOAD_BIG_FILE_SAVE_SLICE_FAIL;
        String str2 = cloudDownloadSaveResult.errorMsg;
        if (str2 == null) {
            str2 = "";
        }
        return CloudKitError.createByFormat(cloudKitError2, str2);
    }

    private CloudKitError doExceptionError(Exception exc) {
        String str;
        if (checkStop()) {
            return CloudKitError.createFormatErrorByStopType(CloudKitError.DOWNLOAD_BIG_FILE_STOP_SLICE, this.transferContext.getStopType(), this.transferContext.getLimitErrorCode(), "download run stop request ");
        }
        el3.b(TAG, "download slice file downloadSlices fail exception :" + exc.getMessage());
        if (CloudNetworkException.doException(exc) == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
            return CloudKitError.createByFormat(CloudKitError.DOWNLOAD_BIG_FILE_SAVE_SLICE_NETWORK_ERROR, exc.getMessage());
        }
        CloudKitError cloudKitError = CloudKitError.DOWNLOAD_BIG_FILE_SAVE_SLICE_EXCEPTION;
        if (exc.getMessage() == null) {
            str = "";
        } else {
            str = exc.getMessage();
        }
        return CloudKitError.createByFormat(cloudKitError, str);
    }

    private CloudSliceFileResult downloadAndSaveSlice(String str) {
        Map<String, String> headers = getHeaders(this.cloudIOFile);
        headers.put(HttpHeaders.RANGE, str);
        this.downloadSliceCall = createDownloadSliceCall(this.cloudIOFile, headers);
        nyi<ResponseBody> execute = this.downloadSliceCall.execute();
        if (checkStop()) {
            return setDownloadSliceResult(CloudKitError.createFormatErrorByStopType(CloudKitError.DOWNLOAD_BIG_FILE_STOP_SLICE, this.transferContext.getStopType(), this.transferContext.getLimitErrorCode(), "download slice after rsp stop "), str);
        }
        CloudKitError isDownloadSliceRspSuccess = isDownloadSliceRspSuccess(execute);
        if (!isDownloadSliceRspSuccess.isSuccess()) {
            return setDownloadSliceResult(isDownloadSliceRspSuccess, str);
        }
        CloudParseSliceMd5Result parseSliceMd5 = parseSliceMd5(execute, this.cloudIOFile, str);
        if (!parseSliceMd5.getSliceFileResult().cloudSyncError.isSuccess()) {
            return parseSliceMd5.getSliceFileResult();
        }
        File file = new File(Uri.parse(this.cloudIOFile.getCacheUri()).getPath());
        vq3 vq3 = this.cloudSliceFile;
        CloudDownloadSaveUtil.CloudDownloadSaveResult writeSlice = CloudDownloadSaveUtil.writeSlice(file, ((long) (vq3.c - 1)) * vq3.b, parseSliceMd5.isNeedCheckSliceMd5(), parseSliceMd5.getRangeMd5(), execute.b.byteStream(), execute.b.contentLength(), new CloudDownloadSaveUtil.CloudDownloadSaveProgress() { // from class: com.heytap.cloudkit.libsync.io.transfer.download.b
            @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudDownloadSaveUtil.CloudDownloadSaveProgress
            public final void onProgress(long j, long j2) {
                CloudBaseSliceFileDownloadTask.a(CloudBaseSliceFileDownloadTask.this, j, j2);
            }
        });
        if (checkStop()) {
            return setDownloadSliceResult(CloudKitError.createFormatErrorByStopType(CloudKitError.DOWNLOAD_BIG_FILE_STOP_SLICE, this.transferContext.getStopType(), this.transferContext.getLimitErrorCode(), "download slice file after save stop"), str);
        }
        return setDownloadSliceResult(doDownloadStreamSuccess(writeSlice, str), str);
    }

    private CloudDataBase getCloudDataBase() {
        return CloudDataBase.k(this.cloudDataType);
    }

    private String getRange() {
        StringBuilder sb = new StringBuilder("bytes=");
        vq3 vq3 = this.cloudSliceFile;
        sb.append(vq3.b * ((long) (vq3.c - 1)));
        sb.append("-");
        vq3 vq32 = this.cloudSliceFile;
        sb.append(((vq32.b * ((long) (vq32.c - 1))) + vq32.d) - 1);
        return sb.toString();
    }

    private CloudKitError isAllowCall() {
        if (checkStop()) {
            return CloudKitError.createFormatErrorByStopType(CloudKitError.DOWNLOAD_BIG_FILE_STOP_SLICE, this.transferContext.getStopType(), this.transferContext.getLimitErrorCode(), "download slice file call start stop");
        }
        if (this.transferContext.isFail()) {
            return this.transferContext.getFailCloudKitError();
        }
        return CloudKitError.NO_ERROR;
    }

    private CloudKitError isDownloadSliceRspSuccess(nyi<ResponseBody> nyi) {
        if (!isDownloadSliceRspSuccess(nyi.a())) {
            CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.DOWNLOAD_BIG_FILE_SLICE_RSP_FAIL, String.valueOf(nyi.a()), nyi.c());
            createByFormat.setSubServerErrorCode(nyi.a());
            return createByFormat;
        } else if (nyi.b == null) {
            return CloudKitError.DOWNLOAD_BIG_FILE_SLICE_RSP_BODY_NULL;
        } else {
            return CloudKitError.NO_ERROR;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$downloadAndSaveSlice$0(long j, long j2) {
        this.cloudSliceFileListener.onProgress(this.cloudIOFile, this.cloudSliceFile, j, j2);
    }

    private synchronized void releaseCall() {
        this.downloadSliceCall = null;
    }

    public abstract xv2<ResponseBody> createDownloadSliceCall(CloudIOFile cloudIOFile, Map<String, String> map);

    public abstract Map<String, String> getHeaders(CloudIOFile cloudIOFile);

    public String getLogMsg(String str) {
        StringBuilder a2 = yxh.a(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR, str, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        a2.append(CloudIOLogger.getPrintLog(this.cloudDataType, this.cloudIOFile));
        return a2.toString();
    }

    public abstract boolean isDownloadSliceRspSuccess(int i);

    @Override // com.heytap.cloudkit.libsync.io.transfer.bean.CloudIStopListener
    public synchronized void onStop(int i, int i2) {
        if (this.downloadSliceCall != null) {
            CloudIOLogger.i(TAG, "onStop download slice stopType:" + i + " limitErrorCode:" + i2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getLogMsg(getRange()));
            this.downloadSliceCall.cancel();
        }
    }

    public abstract CloudParseSliceMd5Result parseSliceMd5(nyi<ResponseBody> nyi, CloudIOFile cloudIOFile, String str);

    public CloudSliceFileResult setDownloadSliceResult(CloudKitError cloudKitError, String str) {
        String errorMsg = cloudKitError.getErrorMsg();
        this.cloudSliceFile.f = cloudKitError.getInnerErrorCode();
        this.cloudSliceFile.g = errorMsg;
        if (cloudKitError.getInnerErrorCode() != CloudKitError.NO_ERROR.getInnerErrorCode()) {
            this.transferContext.setFail(cloudKitError);
            wq3 i = getCloudDataBase().i();
            int status = CloudSliceStatus.FAIL.getStatus();
            vq3 vq3 = this.cloudSliceFile;
            int h = i.h(status, vq3.f, vq3.f11374a, vq3.c, vq3.g);
            StringBuilder sb = new StringBuilder("download slice file fail setDownloadSliceResult fileTaskId:");
            sb.append(this.cloudIOFile.getId());
            sb.append(" db.result:");
            sb.append(h);
            sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            sb.append(cloudKitError.getErrorMsg());
            k90.b(sb, getLogMsg(str), TAG);
        } else {
            wq3 i2 = getCloudDataBase().i();
            int status2 = CloudSliceStatus.SUCCESS.getStatus();
            vq3 vq32 = this.cloudSliceFile;
            int h2 = i2.h(status2, vq32.f, vq32.f11374a, vq32.c, vq32.g);
            StringBuilder sb2 = new StringBuilder("download slice file success setDownloadSliceResult fileTaskId:");
            sb2.append(this.cloudIOFile.getId());
            sb2.append(" db.result:");
            sb2.append(h2);
            k90.b(sb2, getLogMsg(str), TAG);
        }
        this.cloudSliceFileListener.onFinish(this.cloudIOFile, this.cloudSliceFile, cloudKitError);
        return new CloudSliceFileResult(this.cloudIOFile, this.cloudSliceFile, cloudKitError);
    }

    @Override // java.util.concurrent.Callable
    public CloudSliceFileResult call() {
        String range = getRange();
        while (this.retryCount < 3) {
            CloudKitError isAllowCall = isAllowCall();
            if (!isAllowCall.isSuccess()) {
                return setDownloadSliceResult(isAllowCall, range);
            }
            CloudIOLogger.i(TAG, "download slice file call start size: " + this.cloudIOFile.getFileSize() + getLogMsg(range) + "retryCount:" + this.retryCount);
            try {
                return downloadAndSaveSlice(range);
            } catch (Exception e) {
                if (!(e instanceof ReadNetIOException) || this.retryCount >= 3) {
                    return setDownloadSliceResult(doExceptionError(e), range);
                }
                el3.b(TAG, "download slice file downloadSlices fail exception network error :" + e.getMessage() + "retryCount:" + this.retryCount);
                int i = this.retryCount + 1;
                this.retryCount = i;
                Thread.sleep(((long) i) * 3000);
            } catch (InterruptedException e2) {
                el3.b(TAG, "intercept retry interruptedException maxRetryCount:" + this.retryCount + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + e2.getMessage());
                return setDownloadSliceResult(doExceptionError(e), range);
            } finally {
                releaseCall();
            }
        }
        return setDownloadSliceResult(CloudKitError.DOWNLOAD_BIG_FILE_SAVE_SLICE_NETWORK_ERROR, lda.b("after retry 3 times still fail ", range));
    }
}
