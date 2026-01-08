package com.heytap.cloudkit.libsync.io.transfer.download;

import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.limit.CloudSpeedLimitController;
import com.heytap.cloudkit.libsync.io.net.CloudIOCommHeader;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudParseSliceMd5Result;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudSliceFileResult;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.vq3;
import com.oplus.aiunit.vision.xf3;
import com.oplus.aiunit.vision.xv2;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.HashMap;
import java.util.Map;
import okhttp3.ResponseBody;

/* loaded from: classes6.dex */
class CloudSliceFileDownloadTask extends CloudBaseSliceFileDownloadTask {
    private static final String TAG = "CloudSliceFileDownloadTask";

    public CloudSliceFileDownloadTask(TransferContext transferContext, vq3 vq3, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudSliceFileListener cloudSliceFileListener) {
        super(transferContext, vq3, cloudIOFile, cloudDataType, cloudSliceFileListener);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseSliceFileDownloadTask
    public xv2<ResponseBody> createDownloadSliceCall(CloudIOFile cloudIOFile, Map<String, String> map) {
        return ((CloudHostService) xf3.b(cloudIOFile)).downloadFile(cloudIOFile.getIoUrl(), map, null);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseSliceFileDownloadTask
    public Map<String, String> getHeaders(CloudIOFile cloudIOFile) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(cloudIOFile.getShareInfo())) {
            hashMap.put(CloudIOCommHeader.KEY_SHARE_ID, cloudIOFile.getShareInfo());
        }
        return hashMap;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseSliceFileDownloadTask
    public boolean isDownloadSliceRspSuccess(int i) {
        if (i == 200) {
            return true;
        }
        return false;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseSliceFileDownloadTask
    public CloudParseSliceMd5Result parseSliceMd5(nyi<ResponseBody> nyi, CloudIOFile cloudIOFile, String str) {
        CloudKitError cloudKitError;
        String str2 = nyi.f7838a.headers().get("CLOUD-KIT-OOS-DOWNLOAD");
        if (str2 == null || TextUtils.isEmpty(str2)) {
            return new CloudParseSliceMd5Result(setDownloadSliceResult(CloudKitError.DOWNLOAD_BIG_FILE_SLICE_RSP_HEAD_ERROR, str), "");
        }
        String str3 = new String(Base64.decode(str2, 2));
        CloudBaseResponse cloudBaseResponse = (CloudBaseResponse) new Gson().fromJson(str3, new TypeToken<CloudBaseResponse<CloudSmallFileDownloadData>>() { // from class: com.heytap.cloudkit.libsync.io.transfer.download.CloudSliceFileDownloadTask.1
        }.getType());
        StringBuilder sb = new StringBuilder("download slice file size:");
        sb.append(cloudIOFile.getFileSize());
        sb.append(",response ");
        sb.append(str3);
        sb.append(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        k90.b(sb, getLogMsg(str), TAG);
        int i = cloudBaseResponse.code;
        if (i != 200) {
            if (i == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
                cloudKitError = CloudKitError.DOWNLOAD_BIG_FILE_CODE_RSP_NETWORK_ERROR;
            } else {
                cloudKitError = CloudKitError.DOWNLOAD_BIG_FILE_CODE_RSP_FAIL;
            }
            CloudKitError createByFormat = CloudKitError.createByFormat(cloudKitError, String.valueOf(cloudBaseResponse.code), cloudBaseResponse.errmsg);
            CloudKitError.setServerRspInfo(createByFormat, cloudBaseResponse);
            return new CloudParseSliceMd5Result(setDownloadSliceResult(createByFormat, str), "");
        }
        CloudSpeedLimitController.getInstance().setServerLimitConfig(((CloudSmallFileDownloadData) cloudBaseResponse.data).getLimitSpeedMin());
        String str4 = ((CloudSmallFileDownloadData) cloudBaseResponse.data).bizResult.rangeMd5;
        if (TextUtils.isEmpty(str4)) {
            return new CloudParseSliceMd5Result(setDownloadSliceResult(CloudKitError.DOWNLOAD_BIG_FILE_SLICE_RSP_MD5_NULL, str), "");
        }
        return new CloudParseSliceMd5Result(new CloudSliceFileResult(CloudKitError.NO_ERROR), true, str4);
    }
}
