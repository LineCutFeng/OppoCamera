package com.heytap.cloudkit.libsync.io.net;

import com.heytap.cloudkit.libcommon.config.CloudIOProgressConfig;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.tsb;

/* loaded from: classes6.dex */
public class LimitFileProgressHelper {
    private final String tag;
    private long mByteSuccessCount = 0;
    private boolean mSent = false;
    private long mLastNotifyTime = 0;

    public LimitFileProgressHelper(String str) {
        this.tag = str;
    }

    public void onFileTotalProcess(CloudIOFile cloudIOFile, CloudDataType cloudDataType, long j, CloudIOTransferListener cloudIOTransferListener, double d, long j2) {
        double fileSize;
        boolean z;
        boolean z2;
        synchronized (this) {
            long j3 = this.mByteSuccessCount + j;
            this.mByteSuccessCount = j3;
            if (j3 > cloudIOFile.getFileSize()) {
                this.mByteSuccessCount = cloudIOFile.getFileSize();
            }
            fileSize = ((double) this.mByteSuccessCount) / ((double) cloudIOFile.getFileSize());
            z = true;
            if (fileSize <= d || this.mSent) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (System.currentTimeMillis() - this.mLastNotifyTime < j2 && !z2) {
                z = false;
            }
            this.mLastNotifyTime = System.currentTimeMillis();
            this.mSent = true;
        }
        if (z) {
            CloudIOLogger.d(this.tag, String.format("onTotalProcess realCall limitType:%s, percent:%s,  mByteSucess:%s, fileSize:%s, %s", Double.valueOf(fileSize), Integer.valueOf(cloudIOFile.getLimitType()), Long.valueOf(this.mByteSuccessCount), Long.valueOf(cloudIOFile.getFileSize()), CloudIOLogger.getPrintLog(cloudIOFile)));
            cloudIOTransferListener.onProcessLimitCall(cloudIOFile, cloudDataType, this.mByteSuccessCount, cloudIOFile.getFileSize());
            return;
        }
        cloudIOTransferListener.onProcess(cloudIOFile, cloudDataType, this.mByteSuccessCount, cloudIOFile.getFileSize());
    }

    public void onLargeFileTotalProcess(CloudIOFile cloudIOFile, CloudDataType cloudDataType, long j, CloudIOTransferListener cloudIOTransferListener) {
        CloudIOProgressConfig ioProgressConfig = tsb.c.getIoProgressConfig();
        onFileTotalProcess(cloudIOFile, cloudDataType, j, cloudIOTransferListener, ioProgressConfig.minLargeFileUpdateProgress, ioProgressConfig.minLargeFileTimeInterval);
    }

    public void onNormalFileTotalProcess(CloudIOFile cloudIOFile, CloudDataType cloudDataType, long j, CloudIOTransferListener cloudIOTransferListener) {
        CloudIOProgressConfig ioProgressConfig = tsb.c.getIoProgressConfig();
        onFileTotalProcess(cloudIOFile, cloudDataType, j, cloudIOTransferListener, ioProgressConfig.minSmallFileUpdateProgress, ioProgressConfig.minSmallFileTimeInterval);
    }

    public void resumePreProgress(CloudIOFile cloudIOFile, CloudDataType cloudDataType, long j, CloudIOTransferListener cloudIOTransferListener) {
        this.mByteSuccessCount = j;
        cloudIOTransferListener.onResumeProgress(j, cloudIOFile, cloudDataType);
        CloudIOProgressConfig ioProgressConfig = tsb.c.getIoProgressConfig();
        onFileTotalProcess(cloudIOFile, cloudDataType, 0, cloudIOTransferListener, ioProgressConfig.minLargeFileUpdateProgress, ioProgressConfig.minLargeFileTimeInterval);
    }
}
