package com.heytap.cloudkit.libsync.netrequest.metadata;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;
import java.util.List;

@Keep
/* loaded from: classes6.dex */
public class CloudBackupResponseData {
    private List<CloudBackupResponseErrorRecord> errorRecords;
    private List<CloudBackupResponseRecord> successRecords;
    private String transparent;

    public List<CloudBackupResponseErrorRecord> getErrorRecords() {
        return this.errorRecords;
    }

    public List<CloudBackupResponseRecord> getSuccessRecords() {
        return this.successRecords;
    }

    public String getTransparent() {
        return this.transparent;
    }

    public void setErrorRecords(List<CloudBackupResponseErrorRecord> list) {
        this.errorRecords = list;
    }

    public void setSuccessRecords(List<CloudBackupResponseRecord> list) {
        this.successRecords = list;
    }

    public void setTransparent(String str) {
        this.transparent = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudBackupResponseData{successRecords=");
        sb.append(this.successRecords);
        sb.append(", errorRecords=");
        sb.append(this.errorRecords);
        sb.append(", transparent='");
        return vdo.a(sb, this.transparent, "'}");
    }
}
