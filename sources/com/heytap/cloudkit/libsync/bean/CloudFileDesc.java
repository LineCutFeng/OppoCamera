package com.heytap.cloudkit.libsync.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes6.dex */
public class CloudFileDesc {
    private String md5;
    private String ocloudId;
    private long size;

    public CloudFileDesc(String str, long j, String str2) {
        this.md5 = str;
        this.size = j;
        this.ocloudId = str2;
    }

    public String getMd5() {
        return this.md5;
    }

    public String getOcloudId() {
        return this.ocloudId;
    }

    public long getSize() {
        return this.size;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("{md5='");
        sb.append(this.md5);
        sb.append("', size=");
        sb.append(this.size);
        sb.append(", ocloudId='");
        return vdo.a(sb, this.ocloudId, "'}");
    }

    public CloudFileDesc(String str, long j) {
        this.md5 = str;
        this.size = j;
    }
}
