package com.heytap.cloudkit.libsync.netrequest.metadata;

import com.oplus.aiunit.vision.kj1;
import java.util.List;

/* loaded from: classes6.dex */
public class CloudBackupRequest {
    private int recordTypeVersion;
    private List<CloudMetaDataRecord> records;
    private String requestSource;
    private String transparent;
    private String zone;

    public int getRecordTypeVersion() {
        return this.recordTypeVersion;
    }

    public List<CloudMetaDataRecord> getRecords() {
        return this.records;
    }

    public String getRequestSource() {
        return this.requestSource;
    }

    public String getTransparent() {
        return this.transparent;
    }

    public String getZone() {
        return this.zone;
    }

    public void setRecordTypeVersion(int i) {
        this.recordTypeVersion = i;
    }

    public void setRecords(List<CloudMetaDataRecord> list) {
        this.records = list;
    }

    public void setRequestSource(String str) {
        this.requestSource = str;
    }

    public void setTransparent(String str) {
        this.transparent = str;
    }

    public void setZone(String str) {
        this.zone = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudBackupRequest{records=");
        sb.append(this.records);
        sb.append(", zone='");
        sb.append(this.zone);
        sb.append("', requestSource='");
        sb.append(this.requestSource);
        sb.append("', transparent='");
        sb.append(this.transparent);
        sb.append("', recordTypeVersion=");
        return kj1.a(sb, this.recordTypeVersion, '}');
    }
}
