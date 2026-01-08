package com.heytap.cloudkit.libsync.service;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes6.dex */
public class ReportDbInfo {
    public String module;
    public String reportDbFileId;
    public String reportId;

    public String getModule() {
        return this.module;
    }

    public String getReportDbFileId() {
        return this.reportDbFileId;
    }

    public String getReportId() {
        return this.reportId;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ReportDbInfo{reportId='");
        sb.append(this.reportId);
        sb.append("', reportDbFileId='");
        sb.append(this.reportDbFileId);
        sb.append("', module='");
        return vdo.a(sb, this.module, "'}");
    }
}
