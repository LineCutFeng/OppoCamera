package com.heytap.cloudkit.libsync.netrequest.metadata;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes6.dex */
public class ReportDetailRspData {
    private boolean needRepairData;
    private boolean needReportDb;
    private boolean needSyncAll;
    private String reportDbId;

    public String getReportDbId() {
        return this.reportDbId;
    }

    public boolean isNeedRepairData() {
        return this.needRepairData;
    }

    public boolean isNeedReportDb() {
        return this.needReportDb;
    }

    public boolean isNeedSyncAll() {
        return this.needSyncAll;
    }

    public void setNeedRepairData(boolean z) {
        this.needRepairData = z;
    }

    public void setNeedReportDb(boolean z) {
        this.needReportDb = z;
    }

    public void setNeedSyncAll(boolean z) {
        this.needSyncAll = z;
    }

    public void setReportDbId(String str) {
        this.reportDbId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ReportDetailRspData{needReportDb=");
        sb.append(this.needReportDb);
        sb.append(", needSyncAll=");
        sb.append(this.needSyncAll);
        sb.append(", needRepairData=");
        sb.append(this.needRepairData);
        sb.append(", reportDbId='");
        return vdo.a(sb, this.reportDbId, "'}");
    }
}
