package com.heytap.cloudkit.libsync.io.transfer.download;

import android.content.Context;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.CloudNetworkException;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.net.LimitFileProgressHelper;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener;
import com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudIStopListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudParseFileMd5Result;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.io.transfer.download.CloudDownloadSaveUtil;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.hbd;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.pd3;
import com.oplus.aiunit.vision.xv2;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.Map;
import okhttp3.ResponseBody;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public abstract class CloudBaseNotRangeDownloadTask implements ICloudIOTransferTask, CloudIStopListener {
    private static final String TAG = "CloudBaseNotRangeDownloadTask";
    private xv2<ResponseBody> call;
    private final CloudDataType cloudDataType;
    private final CloudIOFile cloudIOFile;
    private final CloudIOTransferListener cloudIOFileListener;
    private final LimitFileProgressHelper limitFileProgressHelper;
    private final TransferContext transferContext;

    public CloudBaseNotRangeDownloadTask(Context context, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        this(new TransferContext(context), cloudIOFile, cloudDataType, cloudIOTransferListener);
    }

    private boolean checkStop(String str) {
        if (!this.transferContext.isStop()) {
            return false;
        }
        StringBuilder b = hbd.b("download small file checkStop stop success, from:", str);
        b.append(getLogMsg());
        el3.d(TAG, b.toString());
        onFinish(CloudBaseDownloadTask.getDownloadStopError(this.cloudIOFile, this.transferContext.getStopType(), this.transferContext.getLimitErrorCode()));
        return true;
    }

    private void doException(Exception exc) {
        Throwable th;
        StringBuilder sb = new StringBuilder("download small file response onFailure ");
        sb.append(exc.getMessage());
        k90.b(sb, getLogMsg(), TAG);
        if (!checkStop("download small file stop in exception")) {
            if (exc.getCause() == null) {
                th = exc;
            } else {
                th = exc.getCause();
            }
            int doException = CloudNetworkException.doException(th);
            if (doException == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
                CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.DOWNLOAD_SMALL_FILE_RSP_NETWORK_ERROR, String.valueOf(doException), exc.getMessage());
                el3.b(TAG, "download small file response fail network error" + getLogMsg());
                onFinish(createByFormat);
                return;
            }
            CloudKitError cloudKitError = CloudKitError.DOWNLOAD_SMALL_FILE_RSP_FAIL;
            onFinish(CloudKitError.createByFormat(cloudKitError, "", "rsp exception " + exc.getMessage()));
        }
    }

    private CloudKitError doSaveFileFail(CloudDownloadSaveUtil.CloudDownloadSaveResult cloudDownloadSaveResult) {
        if (cloudDownloadSaveResult.isMd5NotMatchError) {
            CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.DOWNLOAD_SMALL_FILE_MD5_FAIL, cloudDownloadSaveResult.errorMsg);
            StringBuilder sb = new StringBuilder();
            sb.append(createByFormat.getErrorMsg());
            pd3.a(sb, getLogMsg(), TAG);
            return createByFormat;
        }
        k90.b(new StringBuilder("download small file save fail "), getLogMsg(), TAG);
        return CloudKitError.DOWNLOAD_SMALL_FILE_SAVE_FAIL;
    }

    private CloudDataBase getCloudDataBase() {
        return CloudDataBase.k(this.cloudDataType);
    }

    private boolean isDownloadRspError(nyi<ResponseBody> nyi, GetDownloadCacheFileResult getDownloadCacheFileResult) {
        if (checkStop("download small file after rsp real stop ")) {
            return true;
        }
        if (nyi.a() != 200) {
            CloudKitError cloudKitError = CloudKitError.DOWNLOAD_SMALL_FILE_RSP_FAIL;
            String valueOf = String.valueOf(nyi.a());
            CloudKitError createByFormat = CloudKitError.createByFormat(cloudKitError, valueOf, "HttpStatus Error " + nyi.c());
            createByFormat.setSubServerErrorCode(nyi.a());
            StringBuilder sb = new StringBuilder("download small file rsp fail ");
            sb.append(createByFormat.getErrorMsg());
            sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
            pd3.a(sb, getLogMsg(), TAG);
            onFinish(createByFormat);
            return true;
        }
        CloudParseFileMd5Result parseFileMd5 = parseFileMd5(nyi, this.cloudIOFile);
        if (!parseFileMd5.getCloudKitError().isSuccess()) {
            onFinish(parseFileMd5.getCloudKitError());
            return true;
        }
        ResponseBody responseBody = nyi.b;
        if (responseBody == null) {
            k90.b(new StringBuilder("download small file response is null "), getLogMsg(), TAG);
            onFinish(CloudKitError.DOWNLOAD_SMALL_FILE_RSP_BODY_NULL);
            return true;
        }
        CloudDownloadSaveUtil.CloudDownloadSaveResult save = CloudDownloadSaveUtil.save(getDownloadCacheFileResult.file, parseFileMd5.isNeedCheckMd5(), parseFileMd5.getFileMd5(), responseBody.byteStream(), responseBody.contentLength(), new CloudDownloadSaveUtil.CloudDownloadSaveProgress() { // from class: com.heytap.cloudkit.libsync.io.transfer.download.a
            @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudDownloadSaveUtil.CloudDownloadSaveProgress
            public final void onProgress(long j, long j2) {
                CloudBaseNotRangeDownloadTask.a(CloudBaseNotRangeDownloadTask.this, j, j2);
            }
        });
        if (checkStop("download small file after save real stop ")) {
            return true;
        }
        if (save.isSuccess) {
            return false;
        }
        onFinish(doSaveFileFail(save));
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void lambda$isDownloadRspError$0(long j, long j2) {
        this.limitFileProgressHelper.onNormalFileTotalProcess(this.cloudIOFile, this.cloudDataType, j, this.cloudIOFileListener);
    }

    private void onFinish(CloudKitError cloudKitError) {
        String errorMsg = cloudKitError.getErrorMsg();
        this.cloudIOFile.setErrorCode(cloudKitError.getInnerErrorCode());
        this.cloudIOFile.setErrorMsg(errorMsg);
        this.cloudIOFileListener.onFinish(this.cloudIOFile, this.cloudDataType, cloudKitError);
    }

    private CloudKitError parseGetDownloadCacheFileResult(GetDownloadCacheFileResult getDownloadCacheFileResult) {
        CloudKitError cloudKitError;
        if (getDownloadCacheFileResult.isSuccess) {
            return CloudKitError.NO_ERROR;
        }
        if (getDownloadCacheFileResult.isNoSpace) {
            cloudKitError = CloudKitError.DOWNLOAD_SMALL_FILE_NO_LOCAL_SPACE;
        } else {
            cloudKitError = CloudKitError.createByFormat(CloudKitError.DOWNLOAD_SMALL_FILE_CACHE_DIR_FAIL, getDownloadCacheFileResult.errorMsg);
        }
        StringBuilder sb = new StringBuilder();
        sb.append(cloudKitError.getErrorMsg());
        pd3.a(sb, getLogMsg(), TAG);
        return cloudKitError;
    }

    private synchronized void releaseCall() {
        this.call = null;
    }

    public abstract xv2<ResponseBody> createDownloadSliceCall(CloudIOFile cloudIOFile, Map<String, String> map);

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public CloudDataType getCloudDataType() {
        return this.cloudDataType;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public CloudIOFile getCloudIOFile() {
        return this.cloudIOFile;
    }

    public abstract Map<String, String> getHeaders(CloudIOFile cloudIOFile);

    public String getLogMsg() {
        return CloudIOLogger.getPrintLog(this.cloudDataType, this.cloudIOFile);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public boolean isAbortOtherTask() {
        return false;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.bean.CloudIStopListener
    public synchronized void onStop(int i, int i2) {
        if (this.call != null) {
            CloudIOLogger.i(TAG, "onStop stopType:" + i + " limitErrorCode:" + i2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getLogMsg());
            this.call.cancel();
        }
    }

    public abstract CloudParseFileMd5Result parseFileMd5(nyi<ResponseBody> nyi, CloudIOFile cloudIOFile);

    @Override // java.lang.Runnable
    public void run() {
        xv2<ResponseBody> createDownloadSliceCall;
        if (!checkStop("download small file first stop ")) {
            k90.b(new StringBuilder("start download small file "), getLogMsg(), TAG);
            GetDownloadCacheFileResult newDownloadCacheFile = CloudDownloadCacheUtil.newDownloadCacheFile(this.transferContext.getContext(), this.cloudIOFile);
            CloudKitError parseGetDownloadCacheFileResult = parseGetDownloadCacheFileResult(newDownloadCacheFile);
            if (!parseGetDownloadCacheFileResult.isSuccess()) {
                StringBuilder sb = new StringBuilder();
                sb.append(parseGetDownloadCacheFileResult.getErrorMsg());
                pd3.a(sb, getLogMsg(), TAG);
                onFinish(parseGetDownloadCacheFileResult);
                return;
            }
            StringBuilder sb2 = new StringBuilder("download small file start download, savePath:");
            sb2.append(newDownloadCacheFile.file.getAbsolutePath());
            k90.b(sb2, getLogMsg(), TAG);
            if (!checkStop("download small file second stop ")) {
                try {
                    try {
                        createDownloadSliceCall = createDownloadSliceCall(this.cloudIOFile, getHeaders(this.cloudIOFile));
                        this.call = createDownloadSliceCall;
                    } catch (Exception e) {
                        doException(e);
                    }
                    if (!isDownloadRspError(createDownloadSliceCall.execute(), newDownloadCacheFile)) {
                        this.cloudIOFile.setCacheUri(newDownloadCacheFile.file.toURI().toString());
                        getCloudDataBase().f().e(this.cloudIOFile.getCacheUri(), this.cloudIOFile);
                        CloudIOLogger.i(TAG, "download small file and save success " + getLogMsg());
                        onFinish(CloudKitError.NO_ERROR);
                    }
                } finally {
                    releaseCall();
                }
            }
        }
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public void stop(int i, int i2) {
        this.transferContext.stop(i, i2);
    }

    public CloudBaseNotRangeDownloadTask(TransferContext transferContext, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        this.limitFileProgressHelper = new LimitFileProgressHelper(TAG);
        this.cloudIOFile = cloudIOFile;
        this.cloudIOFileListener = cloudIOTransferListener;
        this.cloudDataType = cloudDataType;
        this.transferContext = transferContext;
        transferContext.addCloudIStopListener(this);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public void abort(CloudIOFile cloudIOFile, CloudKitError cloudKitError) {
    }
}
