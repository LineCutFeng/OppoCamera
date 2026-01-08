package com.heytap.cloudkit.libsync.io.transfer.bean;

import com.heytap.cloudkit.libsync.io.transfer.upload.bean.CloudSliceFileResult;

/* loaded from: classes6.dex */
public class CloudParseSliceMd5Result {
    private final boolean needCheckSliceMd5;
    private final String rangeMd5;
    private final CloudSliceFileResult sliceFileResult;

    public CloudParseSliceMd5Result(CloudSliceFileResult cloudSliceFileResult, String str) {
        this(cloudSliceFileResult, false, str);
    }

    public String getRangeMd5() {
        return this.rangeMd5;
    }

    public CloudSliceFileResult getSliceFileResult() {
        return this.sliceFileResult;
    }

    public boolean isNeedCheckSliceMd5() {
        return this.needCheckSliceMd5;
    }

    public CloudParseSliceMd5Result(CloudSliceFileResult cloudSliceFileResult, boolean z, String str) {
        this.sliceFileResult = cloudSliceFileResult;
        this.needCheckSliceMd5 = z;
        this.rangeMd5 = str;
    }
}
