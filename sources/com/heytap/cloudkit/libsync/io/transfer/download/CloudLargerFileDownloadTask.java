package com.heytap.cloudkit.libsync.io.transfer.download;

import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.CloudSliceFileListener;
import com.heytap.cloudkit.libsync.io.transfer.bean.TransferContext;
import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudSliceFileResult;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.vq3;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
class CloudLargerFileDownloadTask extends CloudBaseLargerFileDownloadTask {
    public CloudLargerFileDownloadTask(TransferContext transferContext, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        super(transferContext, cloudIOFile, cloudDataType, cloudIOTransferListener);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseLargerFileDownloadTask
    public Callable<CloudSliceFileResult> createCloudSliceCallable(TransferContext transferContext, vq3 vq3, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudSliceFileListener cloudSliceFileListener) {
        return new CloudSliceFileDownloadTask(transferContext, vq3, cloudIOFile, cloudDataType, cloudSliceFileListener);
    }
}
