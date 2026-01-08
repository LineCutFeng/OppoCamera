package com.heytap.cloudkit.libsync.metadata.repository;

import android.text.TextUtils;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupRequest;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudBackupTransparent;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudMetaDataRecord;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudParallelFullRecoveryRequest;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudRecoveryRequest;
import com.heytap.cloudkit.libsync.netrequest.metadata.CloudReportSysVersionRequest;
import com.oplus.aiunit.vision.t65;
import java.util.List;

/* loaded from: classes6.dex */
public class RequestParamWrapper {
    public static CloudParallelFullRecoveryRequest getDownloadParallelMetaDataParam(String str, String str2, long j, boolean z, String str3, int i, int i2, int i3) {
        CloudParallelFullRecoveryRequest cloudParallelFullRecoveryRequest = new CloudParallelFullRecoveryRequest();
        cloudParallelFullRecoveryRequest.setPageNo(i2);
        cloudParallelFullRecoveryRequest.setBatchSize(i3);
        cloudParallelFullRecoveryRequest.setRequestSource(str2);
        cloudParallelFullRecoveryRequest.setSysVersion(j);
        cloudParallelFullRecoveryRequest.setTransparent(str3);
        cloudParallelFullRecoveryRequest.setZone(str);
        cloudParallelFullRecoveryRequest.setFullRecovery(z);
        cloudParallelFullRecoveryRequest.setRecordTypeVersion(i);
        return cloudParallelFullRecoveryRequest;
    }

    public static CloudRecoveryRequest getDownloadSinglePageMetaDataParam(String str, String str2, long j, boolean z, String str3, int i) {
        CloudRecoveryRequest cloudRecoveryRequest = new CloudRecoveryRequest();
        cloudRecoveryRequest.setRequestSource(str2);
        cloudRecoveryRequest.setSysVersion(j);
        cloudRecoveryRequest.setTransparent(str3);
        cloudRecoveryRequest.setZone(str);
        cloudRecoveryRequest.setFullRecovery(z);
        cloudRecoveryRequest.setRecordTypeVersion(i);
        return cloudRecoveryRequest;
    }

    public static RequestParam<CloudReportSysVersionRequest> getReportMetaDataSysVersionParam(String str, long j, long j2, String str2, boolean z, String str3, String str4) {
        CloudReportSysVersionRequest cloudReportSysVersionRequest = new CloudReportSysVersionRequest();
        cloudReportSysVersionRequest.setZone(str);
        cloudReportSysVersionRequest.setSysVersion(j);
        cloudReportSysVersionRequest.setTotalCount(j2);
        cloudReportSysVersionRequest.setTransparent("");
        cloudReportSysVersionRequest.setReportInfo(str2);
        cloudReportSysVersionRequest.setFullRecovery(z);
        if (!TextUtils.isEmpty(str3)) {
            cloudReportSysVersionRequest.setReportDbId(str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            cloudReportSysVersionRequest.setReportDbFileId(str4);
        }
        return new RequestParam<>(cloudReportSysVersionRequest);
    }

    public static RequestParam<CloudBackupRequest> getUploadBatchMetaDataParam(String str, String str2, List<CloudMetaDataRecord> list, long j, int i) {
        CloudBackupRequest cloudBackupRequest = new CloudBackupRequest();
        cloudBackupRequest.setRecords(list);
        cloudBackupRequest.setRequestSource(str2);
        cloudBackupRequest.setZone(str);
        CloudBackupTransparent cloudBackupTransparent = new CloudBackupTransparent();
        cloudBackupTransparent.setSysVersion(j);
        String d = t65.d(cloudBackupTransparent);
        if (d == null) {
            d = "";
        }
        cloudBackupRequest.setTransparent(d);
        cloudBackupRequest.setRecordTypeVersion(i);
        return new RequestParam<>(cloudBackupRequest);
    }
}
