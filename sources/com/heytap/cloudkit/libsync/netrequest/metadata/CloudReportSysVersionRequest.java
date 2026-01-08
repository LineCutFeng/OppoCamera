package com.heytap.cloudkit.libsync.netrequest.metadata;

import com.oplus.aiunit.vision.c21;

/* loaded from: classes6.dex */
public class CloudReportSysVersionRequest {
    private boolean fullRecovery;
    private String reportDbFileId;
    private String reportDbId;
    private String reportInfo;
    private long sysVersion;
    private long totalCount;
    private String transparent;
    private String zone;

    public String getReportDbFileId() {
        return this.reportDbFileId;
    }

    public String getReportDbId() {
        return this.reportDbId;
    }

    public String getReportInfo() {
        return this.reportInfo;
    }

    public long getSysVersion() {
        return this.sysVersion;
    }

    public long getTotalCount() {
        return this.totalCount;
    }

    public String getTransparent() {
        return this.transparent;
    }

    public String getZone() {
        return this.zone;
    }

    public boolean isFullRecovery() {
        return this.fullRecovery;
    }

    public void setFullRecovery(boolean z) {
        this.fullRecovery = z;
    }

    public void setReportDbFileId(String str) {
        this.reportDbFileId = str;
    }

    public void setReportDbId(String str) {
        this.reportDbId = str;
    }

    public void setReportInfo(String str) {
        this.reportInfo = str;
    }

    public void setSysVersion(long j) {
        this.sysVersion = j;
    }

    public void setTotalCount(long j) {
        this.totalCount = j;
    }

    public void setTransparent(String str) {
        this.transparent = str;
    }

    public void setZone(String str) {
        this.zone = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudReportSysVersionRequest{sysVersion=");
        sb.append(this.sysVersion);
        sb.append(", totalCount=");
        sb.append(this.totalCount);
        sb.append(", zone='");
        sb.append(this.zone);
        sb.append("', transparent='");
        sb.append(this.transparent);
        sb.append("', fullRecovery='");
        return c21.b(sb, this.fullRecovery, "'}");
    }
}
