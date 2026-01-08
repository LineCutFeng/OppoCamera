package com.heytap.cloudkit.libsync.io.transfer.upload;

import android.content.Context;
import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.bean.io.CloudSliceStatus;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.bean.ProgressHandler;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.file.CloudFileIOUtil;
import com.heytap.cloudkit.libsync.io.net.CloudIOCommHeader;
import com.heytap.cloudkit.libsync.io.net.CloudIOHttpProxy;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudIStopListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudSliceFileResult;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudTransferRequestBody;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.be8;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.pd3;
import com.oplus.aiunit.vision.vq3;
import com.oplus.aiunit.vision.wq3;
import com.oplus.aiunit.vision.xf3;
import com.oplus.aiunit.vision.xv2;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* access modifiers changed from: package-private */
/* loaded from: classes6.dex */
public class CloudSliceFileUploadTask implements Callable<CloudSliceFileResult>, CloudIStopListener, ProgressHandler {
    private static final String TAG = "CloudSliceFileUploadTask";
    private final CloudDataType cloudDataType;
    private final CloudIOFile cloudIOFile;
    private final vq3 cloudSliceFile;
    private CloudSliceFileListener cloudSliceFileListener;
    private volatile CloudSliceFileResult cloudSliceFileResult;
    private final Context context;
    private final TransferContext transferContext;
    private volatile xv2<CloudBaseResponse<CloudSliceFileUploadData>> uploadSliceFileCall;

    public CloudSliceFileUploadTask(Context context, TransferContext transferContext, vq3 vq3, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudSliceFileListener cloudSliceFileListener) {
        this.context = context;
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

    private CloudDataBase getCloudDataBase() {
        return CloudDataBase.k(this.cloudDataType);
    }

    private String getLogMsg() {
        return this.cloudSliceFile + CloudIOLogger.getPrintLog(this.cloudDataType, this.cloudIOFile);
    }

    private synchronized void releaseCall() {
        this.uploadSliceFileCall = null;
    }

    private CloudSliceFileResult setUploadSliceResult(CloudKitError cloudKitError) {
        String errorMsg = cloudKitError.getErrorMsg();
        this.cloudSliceFile.f = cloudKitError.getInnerErrorCode();
        this.cloudSliceFile.g = errorMsg;
        if (cloudKitError.getInnerErrorCode() != CloudKitError.NO_ERROR.getInnerErrorCode()) {
            this.transferContext.setFail(cloudKitError);
            vq3 vq3 = this.cloudSliceFile;
            CloudSliceStatus cloudSliceStatus = CloudSliceStatus.FAIL;
            vq3.e = cloudSliceStatus.getStatus();
            wq3 i = getCloudDataBase().i();
            int status = cloudSliceStatus.getStatus();
            vq3 vq32 = this.cloudSliceFile;
            pd3.a(be8.a("upload slice file fail db.result:", i.h(status, vq32.f, vq32.f11374a, vq32.c, vq32.g), " setUploadSliceResult "), getLogMsg(), TAG);
        } else {
            vq3 vq33 = this.cloudSliceFile;
            CloudSliceStatus cloudSliceStatus2 = CloudSliceStatus.SUCCESS;
            vq33.e = cloudSliceStatus2.getStatus();
            wq3 i2 = getCloudDataBase().i();
            int status2 = cloudSliceStatus2.getStatus();
            vq3 vq34 = this.cloudSliceFile;
            k90.b(be8.a("upload slice file success db.result:", i2.h(status2, vq34.f, vq34.f11374a, vq34.c, vq34.g), " setUploadSliceResult "), getLogMsg(), TAG);
        }
        this.cloudSliceFileResult = new CloudSliceFileResult(this.cloudIOFile, this.cloudSliceFile, cloudKitError);
        this.cloudSliceFileListener.onFinish(this.cloudIOFile, this.cloudSliceFile, cloudKitError);
        return this.cloudSliceFileResult;
    }

    public vq3 getCloudSliceFile() {
        return this.cloudSliceFile;
    }

    public CloudSliceFileResult getCloudSliceFileResult() {
        return this.cloudSliceFileResult;
    }

    public int getSliceStatus() {
        return this.cloudSliceFile.e;
    }

    @Override // com.heytap.cloudkit.libcommon.netrequest.bean.ProgressHandler
    public void onProgress(long j, long j2) {
        this.cloudSliceFileListener.onProgress(this.cloudIOFile, this.cloudSliceFile, j, j2);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.bean.CloudIStopListener
    public synchronized void onStop(int i, int i2) {
        if (this.uploadSliceFileCall != null) {
            CloudIOLogger.i(TAG, "onStop cancel " + this.cloudSliceFile);
            this.uploadSliceFileCall.cancel();
        }
    }

    public void setCloudSliceFileListener(CloudSliceFileListener cloudSliceFileListener) {
        this.cloudSliceFileListener = cloudSliceFileListener;
    }

    public boolean setRunning() {
        vq3 vq3 = this.cloudSliceFile;
        CloudSliceStatus cloudSliceStatus = CloudSliceStatus.RUNNING;
        vq3.e = cloudSliceStatus.getStatus();
        wq3 i = getCloudDataBase().i();
        int status = cloudSliceStatus.getStatus();
        vq3 vq32 = this.cloudSliceFile;
        int j = i.j(status, vq32.c, vq32.f11374a);
        this.cloudSliceFileResult = null;
        if (j > 0) {
            return true;
        }
        return false;
    }

    public void setSliceSuccessResult() {
        CloudKitError cloudKitError = CloudKitError.NO_ERROR;
        String errorMsg = cloudKitError.getErrorMsg();
        this.cloudSliceFile.f = cloudKitError.getInnerErrorCode();
        vq3 vq3 = this.cloudSliceFile;
        vq3.g = errorMsg;
        vq3.e = CloudSliceStatus.SUCCESS.getStatus();
    }

    @Override // java.util.concurrent.Callable
    public CloudSliceFileResult call() {
        if (checkStop()) {
            return setUploadSliceResult(CloudKitError.createByFormat(CloudKitError.UPLOAD_BIG_FILE_STOP_SLICE, " from upload slice stop"));
        }
        if (this.transferContext.isFail()) {
            return setUploadSliceResult(this.transferContext.getFailCloudKitError());
        }
        k90.b(new StringBuilder("upload slice start "), getLogMsg(), TAG);
        if (checkStop()) {
            return setUploadSliceResult(CloudKitError.createByFormat(CloudKitError.UPLOAD_BIG_FILE_STOP_SLICE, "from upload slice stop2"));
        }
        HashMap hashMap = new HashMap();
        hashMap.put(CloudIOCommHeader.KEY_RULE_ID, this.cloudIOFile.getSliceRuleId());
        hashMap.put("CLOUD-KIT-OOS-PART-NUMBER", String.valueOf(this.cloudSliceFile.c));
        hashMap.put("CLOUD-KIT-OOS-PART-SIZE", String.valueOf(this.cloudSliceFile.b));
        hashMap.put("CLOUD-KIT-CHUNK-SIZE", String.valueOf(this.cloudSliceFile.d));
        hashMap.put(CloudIOCommHeader.KEY_FILE_SIZE, String.valueOf(this.cloudIOFile.getFileSize()));
        CloudIOFile cloudIOFile = this.cloudIOFile;
        vq3 vq3 = this.cloudSliceFile;
        CloudTransferRequestBody cloudTransferRequestBody = new CloudTransferRequestBody(cloudIOFile, ((long) (vq3.c - 1)) * vq3.b, (int) vq3.d, this);
        if (!TextUtils.isEmpty(this.cloudIOFile.getSpaceId())) {
            hashMap.put(CloudIOCommHeader.KEY_APPLY_ID, this.cloudIOFile.getSpaceId());
        }
        if (!TextUtils.isEmpty(this.cloudIOFile.getMd5())) {
            hashMap.put(CloudIOCommHeader.KEY_MD5, this.cloudIOFile.getMd5());
        }
        try {
            this.uploadSliceFileCall = ((CloudHostService) xf3.b(this.cloudIOFile)).uploadSliceFile(this.cloudIOFile.getIoUrl(), hashMap, cloudTransferRequestBody);
            CloudBaseResponse execute = CloudIOHttpProxy.execute(this.uploadSliceFileCall);
            if (checkStop()) {
                return setUploadSliceResult(CloudKitError.createByFormat(CloudKitError.UPLOAD_BIG_FILE_STOP_SLICE, "from upload slice stop3"));
            }
            if (!CloudFileIOUtil.isExist(this.context, this.cloudIOFile)) {
                CloudIOLogger.e(TAG, "upload slice failed not find local file " + getLogMsg());
                return setUploadSliceResult(CloudKitError.UPLOAD_NOT_FIND_LOCAL_FILE);
            } else if (execute.code == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
                return setUploadSliceResult(CloudKitError.createByFormat(CloudKitError.UPLOAD_BIG_FILE_SLICE_NETWORK_ERROR, String.valueOf(execute.code), execute.errmsg));
            } else {
                int i = execute.code;
                if (i == 200) {
                    return setUploadSliceResult(CloudKitError.NO_ERROR);
                }
                CloudKitError createByFormat = CloudKitError.createByFormat(CloudKitError.UPLOAD_BIG_FILE_SLICE_FAIL, String.valueOf(i), execute.errmsg);
                CloudKitError.setServerRspInfo(createByFormat, execute);
                return setUploadSliceResult(createByFormat);
            }
        } finally {
            releaseCall();
        }
    }

    public CloudSliceFileUploadTask(Context context, TransferContext transferContext, vq3 vq3, CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        this(context, transferContext, vq3, cloudIOFile, cloudDataType, null);
    }
}
