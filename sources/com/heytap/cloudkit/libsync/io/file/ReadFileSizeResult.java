package com.heytap.cloudkit.libsync.io.file;

/* loaded from: classes6.dex */
public class ReadFileSizeResult {
    public static final int NO_LOCAL_FILE = -2;
    public static final int READ_FAIL = -1;
    public static final int READ_SUCCESS = 0;
    public int errorCode;
    public String errorMsg;
    public long fileSize;

    public ReadFileSizeResult(int i, String str) {
        this.errorCode = i;
        this.errorMsg = str;
    }

    public boolean isReadSuccess() {
        if (this.errorCode == 0) {
            return true;
        }
        return false;
    }

    public ReadFileSizeResult(int i, long j) {
        this.errorCode = i;
        this.fileSize = j;
    }
}
