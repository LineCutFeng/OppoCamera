package com.heytap.cloudkit.libsync.io.transfer.download;

import android.content.Context;
import android.text.TextUtils;
import android.util.Base64;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.limit.CloudSpeedLimitController;
import com.heytap.cloudkit.libsync.io.net.CloudIOCommHeader;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudParseFileMd5Result;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.k90;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.xf3;
import com.oplus.aiunit.vision.xv2;
import com.oplus.aiunit.vision.yxh;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.HashMap;
import java.util.Map;
import okhttp3.ResponseBody;

/* loaded from: classes6.dex */
public class CloudSmallFileDownloadTask extends CloudBaseNotRangeDownloadTask {
    private static final String TAG = "CloudSmallFileDownloadTask";

    public CloudSmallFileDownloadTask(Context context, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        super(context, cloudIOFile, cloudDataType, cloudIOTransferListener);
    }

    private String getThumbInfo(CloudIOFile cloudIOFile) {
        return cloudIOFile.getCloudThumbInfo();
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseNotRangeDownloadTask, com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public /* bridge */ /* synthetic */ void abort(CloudIOFile cloudIOFile, CloudKitError cloudKitError) {
        super.abort(cloudIOFile, cloudKitError);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseNotRangeDownloadTask
    public xv2<ResponseBody> createDownloadSliceCall(CloudIOFile cloudIOFile, Map<String, String> map) {
        String str;
        if (TextUtils.isEmpty(getThumbInfo(cloudIOFile))) {
            str = null;
        } else {
            str = getThumbInfo(cloudIOFile);
        }
        if (!TextUtils.isEmpty(cloudIOFile.getIoUrl())) {
            return ((CloudHostService) xf3.b(cloudIOFile)).downloadFile(cloudIOFile.getIoUrl(), map, str);
        }
        return ((CloudHostService) xf3.b(cloudIOFile)).downloadThumbFile(cloudIOFile.getModule(), getCloudDataType().getType(), cloudIOFile.getCloudId(), map, str);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseNotRangeDownloadTask, com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public /* bridge */ /* synthetic */ CloudDataType getCloudDataType() {
        return super.getCloudDataType();
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseNotRangeDownloadTask, com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public /* bridge */ /* synthetic */ CloudIOFile getCloudIOFile() {
        return super.getCloudIOFile();
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseNotRangeDownloadTask
    public Map<String, String> getHeaders(CloudIOFile cloudIOFile) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(cloudIOFile.getShareInfo())) {
            hashMap.put(CloudIOCommHeader.KEY_SHARE_ID, cloudIOFile.getShareInfo());
        }
        return hashMap;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseNotRangeDownloadTask, com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public /* bridge */ /* synthetic */ boolean isAbortOtherTask() {
        return super.isAbortOtherTask();
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseNotRangeDownloadTask, com.heytap.cloudkit.libsync.io.transfer.bean.CloudIStopListener
    public /* bridge */ /* synthetic */ void onStop(int i, int i2) {
        super.onStop(i, i2);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseNotRangeDownloadTask
    public CloudParseFileMd5Result parseFileMd5(nyi<ResponseBody> nyi, CloudIOFile cloudIOFile) {
        String str = nyi.f7838a.headers().get("CLOUD-KIT-OOS-DOWNLOAD");
        if (str == null || TextUtils.isEmpty(str)) {
            CloudIOLogger.i(TAG, "download small file response header CLOUD-KIT-OOS-DOWNLOAD is null " + getLogMsg());
            return new CloudParseFileMd5Result(CloudKitError.DOWNLOAD_SMALL_FILE_RSP_HEAD_ERROR);
        }
        String str2 = new String(Base64.decode(str, 2));
        CloudBaseResponse cloudBaseResponse = (CloudBaseResponse) new Gson().fromJson(str2, new TypeToken<CloudBaseResponse<CloudSmallFileDownloadData>>() { // from class: com.heytap.cloudkit.libsync.io.transfer.download.CloudSmallFileDownloadTask.1
        }.getType());
        k90.b(yxh.a("download small file response ", str2, SysPerformanceCollector.APP_CPU_INFO_SEPARATOR), getLogMsg(), TAG);
        int i = cloudBaseResponse.code;
        if (i != 200) {
            CloudKitError cloudKitError = CloudKitError.DOWNLOAD_SMALL_FILE_RSP_FAIL;
            String valueOf = String.valueOf(i);
            CloudKitError createByFormat = CloudKitError.createByFormat(cloudKitError, valueOf, "biz Error " + cloudBaseResponse.errmsg);
            CloudKitError.setServerRspInfo(createByFormat, cloudBaseResponse);
            CloudIOLogger.e(TAG, "download small file rsp biz fail " + createByFormat.getErrorMsg() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getLogMsg());
            return new CloudParseFileMd5Result(createByFormat);
        }
        CloudSpeedLimitController.getInstance().setServerLimitConfig(((CloudSmallFileDownloadData) cloudBaseResponse.data).getLimitSpeedMin());
        String str3 = ((CloudSmallFileDownloadData) cloudBaseResponse.data).bizResult.fileMd5;
        if (!TextUtils.isEmpty(str3)) {
            return new CloudParseFileMd5Result(CloudKitError.NO_ERROR, true, str3);
        }
        CloudIOLogger.i(TAG, "download small file response md5 is null " + getLogMsg());
        return new CloudParseFileMd5Result(CloudKitError.DOWNLOAD_SMALL_FILE_RSP_MD5_NULL);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseNotRangeDownloadTask, java.lang.Runnable
    public /* bridge */ /* synthetic */ void run() {
        super.run();
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseNotRangeDownloadTask, com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask
    public /* bridge */ /* synthetic */ void stop(int i, int i2) {
        super.stop(i, i2);
    }

    public CloudSmallFileDownloadTask(TransferContext transferContext, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        super(transferContext, cloudIOFile, cloudDataType, cloudIOTransferListener);
    }
}
