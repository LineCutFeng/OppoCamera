package com.heytap.cloudkit.libcommon.netrequest.bean;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.cic;

/* access modifiers changed from: package-private */
@Keep
/* loaded from: classes6.dex */
public class CloudFullRecoveryBatchConfig {
    private String appId;
    private int batchSize;
    private String container;

    public String getAppId() {
        return this.appId;
    }

    public int getBatchSize() {
        return this.batchSize;
    }

    public String getContainer() {
        return this.container;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudFullRecoveryBatchConfig{appId='");
        sb.append(this.appId);
        sb.append("', container='");
        sb.append(this.container);
        sb.append("', batchSize='");
        return cic.a(sb, this.batchSize, "'}");
    }
}
