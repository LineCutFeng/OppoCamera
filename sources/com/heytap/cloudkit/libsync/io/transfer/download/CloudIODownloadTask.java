package com.heytap.cloudkit.libsync.io.transfer.download;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOStatus;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.net.CloudIOCommHeader;
import com.heytap.cloudkit.libsync.io.slicerule.CloudSliceRuleController;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener;
import com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.bg3;
import com.oplus.aiunit.vision.xf3;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class CloudIODownloadTask extends CloudBaseDownloadTask {
    private static final String TAG = "CloudIODownloadTask";

    public CloudIODownloadTask(Context context, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        super(context, cloudIOFile, cloudDataType, cloudIOTransferListener);
    }

    private Map<String, String> getHeaders() {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(this.cloudIOFile.getShareInfo())) {
            hashMap.put(CloudIOCommHeader.KEY_SHARE_ID, this.cloudIOFile.getShareInfo());
        }
        return hashMap;
    }

    private CloudKitError isGetFileInfoRspSuccess(CloudBaseResponse<GetFileInfoRspData> cloudBaseResponse) {
        if (cloudBaseResponse.code == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
            CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.GET_FILE_RSP_NETWORK_ERROR, String.valueOf(cloudBaseResponse.code), cloudBaseResponse.errmsg);
            CloudIOLogger.e(TAG, "getFileInfo failed net error " + createByFormat.getErrorMsg() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getLogMsg());
            return createByFormat;
        }
        int i = cloudBaseResponse.code;
        if (i != 200) {
            CloudKitError createByFormat2 = CloudKitError.createByFormat(CloudKitError.GET_FILE_RSP_FAIL, String.valueOf(i), cloudBaseResponse.errmsg);
            CloudKitError.setServerRspInfo(createByFormat2, cloudBaseResponse);
            CloudIOLogger.e(TAG, "getFileInfo failed rsp error " + createByFormat2.getErrorMsg() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getLogMsg());
            return createByFormat2;
        }
        GetFileInfoRspData getFileInfoRspData = cloudBaseResponse.data;
        if (getFileInfoRspData == null || getFileInfoRspData.bizResult == null) {
            CloudIOLogger.e(TAG, "getFileInfo failed bizResult is null  " + getLogMsg());
            return CloudKitError.GET_FILE_RSP_NULL;
        }
        CloudIOLogger.i(TAG, "getFileInfo rsp " + cloudBaseResponse.data.bizResult + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getLogMsg());
        GetFileInfoRspData getFileInfoRspData2 = cloudBaseResponse.data;
        if (getFileInfoRspData2.bizResult.downloadUrl != null && !TextUtils.isEmpty(getFileInfoRspData2.bizResult.downloadUrl)) {
            return CloudKitError.NO_ERROR;
        }
        CloudIOLogger.e(TAG, "getFileInfo failed downloadUrl is empty " + getLogMsg());
        return CloudKitError.GET_FILE_RSP_DOWNLOAD_URL_NULL;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseDownloadTask
    public ICloudIOTransferTask getRealDownloadTask() {
        boolean z;
        if (!TextUtils.isEmpty(this.cloudIOFile.getCloudThumbInfo()) || CloudSliceRuleController.isSmallFile(this.cloudIOFile.getSliceRuleId(), this.cloudIOFile.getFileSize())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            CloudIOLogger.i(TAG, "runReal start CloudSmallFileDownloadTask " + getLogMsg());
            return new CloudSmallFileDownloadTask(this.transferContext, this.cloudIOFile, this.cloudDataType, createDownloadFileTransferListener(this.cloudIOTransferListener));
        }
        CloudIOLogger.i(TAG, "runReal start CloudBigFileDownloadTask " + getLogMsg());
        return new CloudLargerFileDownloadTask(this.transferContext, this.cloudIOFile, this.cloudDataType, createDownloadFileTransferListener(this.cloudIOTransferListener));
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseDownloadTask
    public boolean preGetDownloadInfo() {
        CloudBaseResponse<GetFileInfoRspData> execute = CloudHttpProxy.execute(((CloudHostService) xf3.b(this.cloudIOFile)).getFileInfo(this.cloudIOFile.getModule(), this.cloudDataType.getType(), this.cloudIOFile.getCloudId(), getHeaders()));
        if (checkStop("run real download stop after getFileInfo ")) {
            return false;
        }
        CloudKitError isGetFileInfoRspSuccess = isGetFileInfoRspSuccess(execute);
        if (!isGetFileInfoRspSuccess.isSuccess()) {
            onFinishUpdateStatus(isGetFileInfoRspSuccess, this.cloudIOFile, this.cloudIOTransferListener, this.cloudDataType);
            return false;
        }
        this.cloudIOFile.setFileSize(execute.data.bizResult.size);
        this.cloudIOFile.setIoUrl(execute.data.bizResult.downloadUrl);
        bg3 f = getCloudDataBase().f();
        String ioUrl = this.cloudIOFile.getIoUrl();
        long fileSize = this.cloudIOFile.getFileSize();
        CloudIOFile cloudIOFile = this.cloudIOFile;
        StringBuilder a2 = be8.a("getFileInfo success dbResult:", f.b().g().B(ioUrl, fileSize, cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getType(), cloudIOFile.getFilePath(), cloudIOFile.getMd5(), cloudIOFile.getCloudId(), cloudIOFile.getCloudThumbInfo(), cloudIOFile.getShareInfo()), " size:");
        a2.append(execute.data.bizResult.size);
        a2.append(", downloadUrl:");
        a2.append(execute.data.bizResult.downloadUrl);
        a2.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        a2.append(getLogMsg());
        CloudIOLogger.i(TAG, a2.toString());
        String str = execute.data.bizResult.md5;
        if (str != null && !str.equals(this.cloudIOFile.getMd5())) {
            CloudIOLogger.e(TAG, "getFileInfo bizResult.md5:" + execute.data.bizResult.md5 + " not equals " + this.cloudIOFile.getMd5());
        }
        this.cloudIOFile.setServerMd5(execute.data.bizResult.md5);
        return true;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOBaseTask
    public void updateDbCloudIoFile(CloudDataBase cloudDataBase, CloudIOFile cloudIOFile, long j, CloudIOFile cloudIOFile2, String str) {
        bg3 f = cloudDataBase.f();
        CloudIOStatus cloudIOStatus = CloudIOStatus.INIT;
        int v = f.b().g().v(cloudIOStatus.getStatus(), cloudIOFile.getErrorCode(), cloudIOFile.getSubErrorCode(), cloudIOFile.getErrorMsg(), cloudIOFile.getUpdateTime(), cloudIOFile2.getPriority(), cloudIOFile2.getExtra(), cloudIOFile2.getRecordId(), cloudIOFile.getLimitType(), cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getType(), cloudIOFile.getFilePath(), cloudIOFile.getMd5(), cloudIOFile.getCloudId(), cloudIOFile.getCloudThumbInfo(), cloudIOFile.getShareInfo());
        CloudIOLogger.i(TAG, "ready exit update result:" + v + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str);
    }
}
