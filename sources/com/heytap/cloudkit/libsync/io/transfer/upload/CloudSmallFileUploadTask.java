package com.heytap.cloudkit.libsync.io.transfer.upload;

import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudServerConfig;
import com.heytap.cloudkit.libcommon.netrequest.bean.ProgressHandler;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.file.CloudFileIOUtil;
import com.heytap.cloudkit.libsync.io.net.CloudIOCommHeader;
import com.heytap.cloudkit.libsync.io.net.CloudIOHttpProxy;
import com.heytap.cloudkit.libsync.io.net.LimitFileProgressHelper;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener;
import com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudIStopListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudTransferRequestBody;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.hbd;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.pd3;
import com.oplus.aiunit.vision.tsb;
import com.oplus.aiunit.vision.wdo;
import com.oplus.aiunit.vision.xf3;
import com.oplus.aiunit.vision.xv2;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.HashMap;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class CloudSmallFileUploadTask implements ICloudIOTransferTask, CloudIStopListener {
    private static final String TAG = "CloudSmallFileUploadTask";
    private final CloudDataType cloudDataType;
    private final CloudIOFile cloudIOFile;
    private final CloudIOTransferListener cloudIOTransferListener;
    private final LimitFileProgressHelper limitFileProgressHelper = new LimitFileProgressHelper(TAG);
    private final TransferContext transferContext;
    private xv2<CloudBaseResponse<CloudSmallFileUploadData>> uploadSmallFileCall;

    public CloudSmallFileUploadTask(TransferContext transferContext, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        this.cloudIOFile = cloudIOFile;
        this.cloudDataType = cloudDataType;
        this.cloudIOTransferListener = cloudIOTransferListener;
        this.transferContext = transferContext;
        transferContext.addCloudIStopListener(this);
    }

    private boolean checkStop(String str) {
        if (!this.transferContext.isStop()) {
            return false;
        }
        StringBuilder b = hbd.b("upload small file checkStop stop success , from:", str);
        b.append(getLogMsg());
        el3.d(TAG, b.toString());
        onFinish(CloudIOUploadTask.getUploadStopError(this.cloudIOFile, this.transferContext.getStopType(), this.transferContext.getLimitErrorCode()));
        return true;
    }

    private String getLogMsg() {
        return CloudIOLogger.getPrintLog(this.cloudDataType, this.cloudIOFile);
    }

    private CloudKitError isUploadSmallFileRspSuccess(CloudBaseResponse<CloudSmallFileUploadData> cloudBaseResponse) {
        if (cloudBaseResponse.code == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
            StringBuilder sb = new StringBuilder("run upload small file rsp failed code:");
            sb.append(cloudBaseResponse.code);
            sb.append(", errMsg:");
            sb.append(cloudBaseResponse.errmsg);
            sb.append(" innerCode:");
            CloudKitError cloudKitError = CloudKitError.UPLOAD_SMALL_FILE_RSP_NETWORK_ERROR;
            sb.append(cloudKitError.getInnerErrorCode());
            sb.append(", ");
            pd3.a(sb, getLogMsg(), TAG);
            return CloudKitError.createByFormat(cloudKitError, String.valueOf(cloudBaseResponse.code), cloudBaseResponse.errmsg);
        } else if (cloudBaseResponse.code != 200) {
            StringBuilder sb2 = new StringBuilder("run upload small file rsp failed code:");
            sb2.append(cloudBaseResponse.code);
            sb2.append(", errMsg:");
            sb2.append(cloudBaseResponse.errmsg);
            sb2.append(" innerCode:");
            CloudKitError cloudKitError2 = CloudKitError.UPLOAD_SMALL_FILE_RSP_FAIL;
            sb2.append(cloudKitError2.getInnerErrorCode());
            sb2.append(", ");
            pd3.a(sb2, getLogMsg(), TAG);
            CloudKitError createByFormat = CloudKitError.createByFormat(cloudKitError2, String.valueOf(cloudBaseResponse.code), cloudBaseResponse.errmsg);
            CloudKitError.setServerRspInfo(createByFormat, cloudBaseResponse);
            return createByFormat;
        } else {
            CloudSmallFileUploadData cloudSmallFileUploadData = cloudBaseResponse.data;
            if (cloudSmallFileUploadData != null && cloudSmallFileUploadData.bizResult != null && !TextUtils.isEmpty(cloudSmallFileUploadData.bizResult.ocloudId)) {
                return CloudKitError.NO_ERROR;
            }
            CloudKitError cloudKitError3 = CloudKitError.UPLOAD_SMALL_FILE_RSP_ID_EMPTY;
            pd3.a(wdo.a(cloudKitError3.getErrorMsg()), getLogMsg(), TAG);
            return cloudKitError3;
        }
    }

    private void onFinish(CloudKitError cloudKitError) {
        this.cloudIOFile.setErrorCode(cloudKitError.getInnerErrorCode());
        this.cloudIOFile.setErrorMsg(cloudKitError.getErrorMsg());
        this.cloudIOTransferListener.onFinish(this.cloudIOFile, this.cloudDataType, cloudKitError);
    }

    private synchronized void releaseCall() {
        this.uploadSmallFileCall = null;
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

    @Override // com.heytap.cloudkit.libsync.io.transfer.bean.CloudIStopListener
    public synchronized void onStop(int i, int i2) {
        if (this.uploadSmallFileCall != null) {
            CloudIOLogger.i(TAG, "onStop uploadSmallFileCall.cancel stopType:" + i + " limitErrorCode:" + i2 + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getLogMsg());
            this.uploadSmallFileCall.cancel();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!checkStop("run upload small file first stop ")) {
            k90.b(new StringBuilder("run start upload small file "), getLogMsg(), TAG);
            if (!checkStop("run upload small file ready stop ")) {
                CloudIOLogger.i(TAG, "run start  upload small file get md5 success " + getLogMsg() + ", fileSize:" + this.cloudIOFile.getFileSize() + ", serverExtra:" + this.cloudIOFile.getServerExtra());
                HashMap hashMap = new HashMap();
                hashMap.put(CloudIOCommHeader.KEY_APPLY_ID, this.cloudIOFile.getSpaceId());
                hashMap.put(CloudIOCommHeader.KEY_RULE_ID, this.cloudIOFile.getSliceRuleId());
                hashMap.put("CLOUD-KIT-CHUNK-SIZE", String.valueOf(this.cloudIOFile.getFileSize()));
                hashMap.put(CloudIOCommHeader.KEY_TRANSPARENT, this.cloudIOFile.getServerExtra());
                try {
                    CloudIOFile cloudIOFile = this.cloudIOFile;
                    CloudTransferRequestBody cloudTransferRequestBody = new CloudTransferRequestBody(cloudIOFile, 0, (int) cloudIOFile.getFileSize(), new ProgressHandler() { // from class: com.heytap.cloudkit.libsync.io.transfer.upload.CloudSmallFileUploadTask.1
                        @Override // com.heytap.cloudkit.libcommon.netrequest.bean.ProgressHandler
                        public void onProgress(long j, long j2) {
                            CloudSmallFileUploadTask.this.limitFileProgressHelper.onNormalFileTotalProcess(CloudSmallFileUploadTask.this.cloudIOFile, CloudSmallFileUploadTask.this.cloudDataType, j, CloudSmallFileUploadTask.this.cloudIOTransferListener);
                        }
                    });
                    xv2<CloudBaseResponse<CloudSmallFileUploadData>> uploadSmallFile = ((CloudHostService) xf3.b(this.cloudIOFile)).uploadSmallFile(this.cloudIOFile.getModule(), this.cloudDataType.getType(), hashMap, cloudTransferRequestBody);
                    this.uploadSmallFileCall = uploadSmallFile;
                    CloudBaseResponse<CloudSmallFileUploadData> execute = CloudIOHttpProxy.execute(uploadSmallFile);
                    if (!checkStop("run upload small file rsp real stop ")) {
                        if (!CloudFileIOUtil.isExist(this.transferContext.getContext(), this.cloudIOFile)) {
                            CloudIOLogger.e(TAG, "run upload small file failed not find local file " + getLogMsg());
                            onFinish(CloudKitError.UPLOAD_NOT_FIND_LOCAL_FILE);
                            return;
                        }
                        String calculateMd5 = cloudTransferRequestBody.getCalculateMd5();
                        CloudServerConfig cloudServerConfig = tsb.e;
                        if (cloudServerConfig == null || !cloudServerConfig.isCheckFileMd5 || TextUtils.isEmpty(calculateMd5) || calculateMd5.equals(this.cloudIOFile.getMd5())) {
                            CloudKitError isUploadSmallFileRspSuccess = isUploadSmallFileRspSuccess(execute);
                            if (!isUploadSmallFileRspSuccess.isSuccess()) {
                                onFinish(isUploadSmallFileRspSuccess);
                                return;
                            }
                            CloudSmallFileUploadData cloudSmallFileUploadData = execute.data;
                            String str = cloudSmallFileUploadData.bizResult.ocloudId;
                            String str2 = cloudSmallFileUploadData.bizResult.checkPayload;
                            this.cloudIOFile.setCloudId(str);
                            this.cloudIOFile.setCheckPayload(str2);
                            if (TextUtils.isEmpty(execute.data.bizResult.checkPayload)) {
                                CloudIOLogger.e(TAG, "run upload small file rsp checkPayload is empty");
                            }
                            CloudIOLogger.i(TAG, "run upload small file success ocloudId:" + str + ", checkPayload:" + str2 + ", " + getLogMsg());
                            onFinish(CloudKitError.NO_ERROR);
                            return;
                        }
                        CloudIOLogger.e(TAG, "run upload small file failed not calculateMd5: " + calculateMd5 + getLogMsg());
                        CloudKitError cloudKitError = CloudKitError.UPLOAD_SMALL_FILE_NOT_MATCH_MD5;
                        onFinish(CloudKitError.createByFormat(cloudKitError, " calculateMd5: " + calculateMd5 + getLogMsg()));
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

    @Override // com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public void abort(CloudIOFile cloudIOFile, CloudKitError cloudKitError) {
    }
}
