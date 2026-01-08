package com.heytap.cloudkit.libsync.io.transfer.download;

import androidx.annotation.Keep;
import com.heytap.cloudkit.libsync.io.net.CloudIOLimitRsp;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes6.dex */
public class CloudSmallFileDownloadData extends CloudIOLimitRsp {
    public BizResult bizResult;

    @Keep
    /* loaded from: classes6.dex */
    public static class BizResult {
        public String fileMd5;
        public String rangeMd5;

        public String toString() {
            StringBuilder sb = new StringBuilder("BizResult{fileMd5='");
            sb.append(this.fileMd5);
            sb.append("', rangeMd5='");
            return vdo.a(sb, this.rangeMd5, "'}");
        }
    }
}
