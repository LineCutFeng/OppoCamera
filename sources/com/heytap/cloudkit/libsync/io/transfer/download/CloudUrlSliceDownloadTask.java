package com.heytap.cloudkit.libsync.io.transfer.download;

import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudParseSliceMd5Result;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudSliceFileResult;
import com.heytap.cloudkit.libsync.netrequest.CloudHostService;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.vq3;
import com.oplus.aiunit.vision.xf3;
import com.oplus.aiunit.vision.xv2;
import java.util.HashMap;
import java.util.Map;
import okhttp3.ResponseBody;

/* loaded from: classes6.dex */
class CloudUrlSliceDownloadTask extends CloudBaseSliceFileDownloadTask {
    public CloudUrlSliceDownloadTask(TransferContext transferContext, vq3 vq3, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudSliceFileListener cloudSliceFileListener) {
        super(transferContext, vq3, cloudIOFile, cloudDataType, cloudSliceFileListener);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseSliceFileDownloadTask
    public xv2<ResponseBody> createDownloadSliceCall(CloudIOFile cloudIOFile, Map<String, String> map) {
        return ((CloudHostService) xf3.b(cloudIOFile)).downloadFileForUrl(cloudIOFile.getIoUrl(), map);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseSliceFileDownloadTask
    public Map<String, String> getHeaders(CloudIOFile cloudIOFile) {
        return new HashMap();
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseSliceFileDownloadTask
    public boolean isDownloadSliceRspSuccess(int i) {
        if (i == 200 || i == 206) {
            return true;
        }
        return false;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseSliceFileDownloadTask
    public CloudParseSliceMd5Result parseSliceMd5(nyi<ResponseBody> nyi, CloudIOFile cloudIOFile, String str) {
        return new CloudParseSliceMd5Result(new CloudSliceFileResult(CloudKitError.NO_ERROR), false, "");
    }
}
