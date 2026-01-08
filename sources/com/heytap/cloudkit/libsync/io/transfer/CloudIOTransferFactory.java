package com.heytap.cloudkit.libsync.io.transfer;

import android.content.Context;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOType;
import com.heytap.cloudkit.libsync.io.transfer.download.CloudIODownloadTask;
import com.heytap.cloudkit.libsync.io.transfer.download.CloudUrlDownloadTask;
import com.heytap.cloudkit.libsync.io.transfer.upload.CloudIOUploadTask;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudDownloadSubType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;

/* loaded from: classes6.dex */
public class CloudIOTransferFactory {
    private CloudIOTransferFactory() {
        throw new IllegalStateException("new CloudIOTransferFactory");
    }

    public static ICloudIOTransferTask create(Context context, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        if (cloudIOFile.getType() != CloudIOType.DOWNLOAD.getType()) {
            return new CloudIOUploadTask(context, cloudIOFile, cloudDataType, cloudIOTransferListener);
        }
        if (cloudIOFile.getSubDownloadType() == CloudDownloadSubType.URL.getType()) {
            return new CloudUrlDownloadTask(context, cloudIOFile, cloudDataType, cloudIOTransferListener);
        }
        return new CloudIODownloadTask(context, cloudIOFile, cloudDataType, cloudIOTransferListener);
    }
}
