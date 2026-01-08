package com.heytap.cloudkit.libsync.io.transfer.upload.bean;

import androidx.annotation.Keep;
import com.heytap.cloudkit.libsync.io.net.CloudIOLimitRsp;

@Keep
/* loaded from: classes6.dex */
public class CloudInitUploadRsp extends CloudIOLimitRsp {
    public BizResult bizResult;

    @Keep
    /* loaded from: classes6.dex */
    public static class BizResult {
        public String completeUrl;
        public String uploadPartUrl;
    }
}
