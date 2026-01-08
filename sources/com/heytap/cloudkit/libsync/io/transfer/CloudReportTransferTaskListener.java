package com.heytap.cloudkit.libsync.io.transfer;

import android.content.Context;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudBizError;
import com.heytap.cloudkit.libcommon.netrequest.error.CloudKitError;
import com.heytap.cloudkit.libsync.io.CloudIOLogger;
import com.heytap.cloudkit.libsync.io.report.CloudIOTrack;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.heytap.cloudkit.libsync.service.CloudIOFile;
import com.oplus.aiunit.vision.kn3;
import com.oplus.aiunit.vision.ogc;
import com.oplus.aiunit.vision.tsb;

/* loaded from: classes6.dex */
public abstract class CloudReportTransferTaskListener implements CloudIOTransferListener {
    private static final String TAG = "CloudReportTransferTaskListener";
    private long startTs = 0;
    private long startWriteByteCount = 0;
    private long currentWriteByteCount = 0;

    private void reportSpeedResult(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        long j = this.currentWriteByteCount;
        long j2 = 0;
        if (j > 0) {
            j2 = j - this.startWriteByteCount;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.startTs;
        Context context = tsb.b;
        kn3 a2 = kn3.a();
        if (a2.b == -1) {
            synchronized (a2) {
                if (a2.b == -1) {
                    a2.b = kn3.b(context);
                }
            }
        }
        int i = a2.b;
        StringBuilder sb = new StringBuilder("reportSpeedResult , transferSize:");
        sb.append(j2);
        sb.append(", networkType:");
        sb.append(i);
        ogc.b(sb, ",cost:", currentTimeMillis, ",type:");
        sb.append(cloudIOFile.getType());
        sb.append(", filePath:");
        sb.append(cloudIOFile.getFilePath());
        CloudIOLogger.i(TAG, sb.toString());
        CloudIOTrack.fileTransferSpeed(cloudIOFile, cloudDataType, i, currentTimeMillis, j2);
    }

    private void reportStop(CloudIOFile cloudIOFile, CloudKitError cloudKitError) {
        if (cloudKitError.getBizErrorCode() == CloudBizError.LIMIT_STOP.getCode()) {
            CloudIOTrack.stopReport(cloudIOFile, 2, cloudKitError.getBizSubErrorCode());
        } else if (cloudKitError.getBizErrorCode() == CloudBizError.MANUAL_STOP.getCode()) {
            CloudIOTrack.stopReport(cloudIOFile, 1, cloudKitError.getBizSubErrorCode());
        }
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener
    public void onFinish(CloudIOFile cloudIOFile, CloudDataType cloudDataType, CloudKitError cloudKitError) {
        reportSpeedResult(cloudIOFile, cloudDataType);
        reportStop(cloudIOFile, cloudKitError);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener
    public void onProcess(CloudIOFile cloudIOFile, CloudDataType cloudDataType, long j, long j2) {
        this.currentWriteByteCount = j;
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener
    public void onResumeProgress(long j, CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        this.startWriteByteCount = j;
        CloudIOLogger.i(TAG, "onResumeProgress startWriteByteCount:" + this.startWriteByteCount);
    }

    @Override // com.heytap.cloudkit.libsync.io.transfer.CloudIOTransferListener
    public void onStart(CloudIOFile cloudIOFile, CloudDataType cloudDataType) {
        this.startTs = System.currentTimeMillis();
    }
}
