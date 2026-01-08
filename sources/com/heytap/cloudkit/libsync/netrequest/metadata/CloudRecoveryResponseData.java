package com.heytap.cloudkit.libsync.netrequest.metadata;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;
import java.util.List;

@Keep
/* loaded from: classes6.dex */
public class CloudRecoveryResponseData {
    private boolean hasMore;
    private List<CloudMetaDataRecord> records;
    private long remainderCount;
    private long sysVersion;
    private long totalCount;
    private String transparent;

    public List<CloudMetaDataRecord> getRecords() {
        return this.records;
    }

    public long getRemainderCount() {
        return this.remainderCount;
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

    public boolean isHasMore() {
        return this.hasMore;
    }

    public void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public void setRecords(List<CloudMetaDataRecord> list) {
        this.records = list;
    }

    public void setRemainderCount(long j) {
        this.remainderCount = j;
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

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudRecoveryResponseData{, sysVersion=");
        sb.append(this.sysVersion);
        sb.append(", hasMore=");
        sb.append(this.hasMore);
        sb.append(", totalCount=");
        sb.append(this.totalCount);
        sb.append(", remainderCount=");
        sb.append(this.remainderCount);
        sb.append(", transparent='");
        return vdo.a(sb, this.transparent, "'}");
    }
}
