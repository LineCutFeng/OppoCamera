package com.heytap.cloudkit.libsync.io.transfer.upload;

import androidx.annotation.Keep;
import com.heytap.cloudkit.libsync.io.net.CloudIOLimitRsp;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes6.dex */
public class CloudSliceFileUploadData extends CloudIOLimitRsp {
    public BizResult bizResult;

    @Keep
    /* loaded from: classes6.dex */
    public static class BizResult {
        public String hash;
        public String partNumber;

        public String toString() {
            StringBuilder sb = new StringBuilder("BizResult{hash='");
            sb.append(this.hash);
            sb.append("', partNumber='");
            return vdo.a(sb, this.partNumber, "'}");
        }
    }
}
