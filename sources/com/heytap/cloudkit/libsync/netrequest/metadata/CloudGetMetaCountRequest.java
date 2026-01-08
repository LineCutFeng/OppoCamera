package com.heytap.cloudkit.libsync.netrequest.metadata;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes6.dex */
public class CloudGetMetaCountRequest {
    private String requestSource;
    private String transparent;
    private String zone;

    public String getRequestSource() {
        return this.requestSource;
    }

    public String getTransparent() {
        return this.transparent;
    }

    public String getZone() {
        return this.zone;
    }

    public void setRequestSource(String str) {
        this.requestSource = str;
    }

    public void setTransparent(String str) {
        this.transparent = str;
    }

    public void setZone(String str) {
        this.zone = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("CloudGetMetaCountRequest{zone='");
        sb.append(this.zone);
        sb.append("', requestSource='");
        sb.append(this.requestSource);
        sb.append("', transparent='");
        return vdo.a(sb, this.transparent, "'}");
    }
}
