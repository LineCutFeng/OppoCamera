package com.heytap.cloudkit.libsync.netrequest.metadata;

import com.oplus.aiunit.vision.vdo;

/* loaded from: classes6.dex */
public class CloudMetaDataFileInfo {
    private String fileCheckPayload;
    private String ocloudId;

    public CloudMetaDataFileInfo(String str, String str2) {
        this.ocloudId = str;
        this.fileCheckPayload = str2;
    }

    public String getFileCheckPayload() {
        return this.fileCheckPayload;
    }

    public String getOcloudId() {
        return this.ocloudId;
    }

    public void setFileCheckPayload(String str) {
        this.fileCheckPayload = str;
    }

    public void setOcloudId(String str) {
        this.ocloudId = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudMetaDataFileInfo{ocloudId='");
        sb.append(this.ocloudId);
        sb.append("', fileCheckPayload='");
        return vdo.a(sb, this.fileCheckPayload, "'}");
    }
}
