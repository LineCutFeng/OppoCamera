package com.heytap.cloudkit.libsync.offline;

import com.oplus.dmp.sdk.index.IndexProtocol;

/* loaded from: classes6.dex */
public enum ReportOperation {
    START_DOWNLOAD("startDownload"),
    FINISH_DOWNLOAD("finishDownload"),
    DELETE(IndexProtocol.METHOD_DELETE);
    
    private String operator;

    ReportOperation(String str) {
        this.operator = str;
    }

    public String getOperator() {
        return this.operator;
    }
}
