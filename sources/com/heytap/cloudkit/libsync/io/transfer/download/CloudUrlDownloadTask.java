package com.heytap.cloudkit.libsync.io.transfer.download;

import android.content.Context;
import com.heytap.cloudkit.libcommon.bean.io.CloudIOStatus;
import com.heytap.cloudkit.libcommon.db.CloudDataBase;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener;
import com.heytap.cloudkit.libsync.io.transfer.ICloudIOTransferTask;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.heytap.cloudkit.libsync.service.CloudUrlRangeType;
import com.oplus.aiunit.vision.bg3;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;

/* loaded from: classes6.dex */
public class CloudUrlDownloadTask extends CloudBaseDownloadTask {
    private static final String TAG = "CloudUrlDownloadTask";

    public CloudUrlDownloadTask(Context context, CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudIOTransferListener cloudIOTransferListener) {
        super(context, cloudIOFile, cloudDataType, cloudIOTransferListener);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseDownloadTask
    public ICloudIOTransferTask getRealDownloadTask() {
        boolean z;
        if (this.cloudIOFile.getIsSupportRange() == CloudUrlRangeType.YES.getType()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            CloudIOLogger.i(TAG, "runReal start CloudUrlRangeDownloadTask " + getLogMsg());
            return new CloudUrlRangeDownloadTask(this.transferContext, this.cloudIOFile, this.cloudDataType, createDownloadFileTransferListener(this.cloudIOTransferListener));
        }
        CloudIOLogger.i(TAG, "runReal start CloudUrlNotRangeDownloadTask " + getLogMsg());
        return new CloudUrlNotRangeDownloadTask(this.transferContext, this.cloudIOFile, this.cloudDataType, createDownloadFileTransferListener(this.cloudIOTransferListener));
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.download.CloudBaseDownloadTask
    public boolean preGetDownloadInfo() {
        CloudIOLogger.i(TAG, "preGetDownloadInfo IoUrl:" + this.cloudIOFile.getIoUrl() + ",FileSize:" + this.cloudIOFile.getFileSize() + ",ServerMd5:" + this.cloudIOFile.getServerMd5() + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + getLogMsg());
        return true;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOBaseTask
    public void updateDbCloudIoFile(CloudDataBase cloudDataBase, CloudIOFile cloudIOFile, long j, CloudIOFile cloudIOFile2, String str) {
        cloudIOFile.setIoUrl(cloudIOFile2.getIoUrl());
        cloudIOFile.setFileSize(cloudIOFile2.getFileSize());
        bg3 f = cloudDataBase.f();
        CloudIOStatus cloudIOStatus = CloudIOStatus.INIT;
        int r = f.b().g().r(cloudIOStatus.getStatus(), cloudIOFile.getErrorCode(), cloudIOFile.getSubErrorCode(), cloudIOFile.getErrorMsg(), cloudIOFile.getUpdateTime(), cloudIOFile2.getPriority(), cloudIOFile2.getExtra(), cloudIOFile2.getRecordId(), cloudIOFile.getLimitType(), cloudIOFile.getFileSize(), cloudIOFile.getModule(), cloudIOFile.getZone(), cloudIOFile.getType(), cloudIOFile.getFilePath(), cloudIOFile.getMd5(), cloudIOFile.getCloudId(), cloudIOFile.getCloudThumbInfo(), cloudIOFile.getShareInfo());
        CloudIOLogger.i(TAG, "ready exit update result:" + r + SysPerformanceCollector.APP_CPU_INFO_SEPARATOR + str);
    }
}
