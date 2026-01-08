package com.heytap.cloudkit.libsync.io.transfer.upload;

import androidx.annotation.Keep;
import com.heytap.cloudkit.libsync.io.net.CloudIOLimitRsp;
import com.oplus.aiunit.vision.mu7;

@Keep
/* loaded from: classes6.dex */
public class CloudSmallFileUploadData extends CloudIOLimitRsp {
    public BizResult bizResult;

    @Keep
    /* loaded from: classes6.dex */
    public static class BizResult {
        public String checkPayload;
        public long fsize;
        public String hash;
        public String ocloudId;

        public String toString() {
            StringBuilder sb = new StringBuilder("BizResult{hash='");
            sb.append(this.hash);
            sb.append("', ocloudId='");
            sb.append(this.ocloudId);
            sb.append("', fsize=");
            return mu7.a(sb, this.fsize, '}');
        }
    }
}
