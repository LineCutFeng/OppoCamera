package com.heytap.cloudkit.libsync.service;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.mu7;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes6.dex */
public class FunctionScopeRsp {
    public static final String ACCOUNT_DISABLED = "accountDisabled";
    public static final String DEVICE_DISABLED = "deviceDisabled";
    public static final String ENABLE = "enabled";
    public String accountRegion;
    private long currentSaveTime;
    public boolean globalEnabled;
    public HttpHost httpAddr;
    public String ocloudRegionState;

    @Keep
    /* loaded from: classes6.dex */
    public class HttpHost {
        public String api;
        public String support;

        public HttpHost() {
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("HttpHost{api='");
            sb.append(this.api);
            sb.append("', support='");
            return vdo.a(sb, this.support, "'}");
        }
    }

    public long getCurrentSaveTime() {
        return this.currentSaveTime;
    }

    public String getOcloudRegionState() {
        return this.ocloudRegionState;
    }

    public boolean isGlobalEnabled() {
        return this.globalEnabled;
    }

    public void setCurrentSaveTime(long j) {
        this.currentSaveTime = j;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FunctionScopeRsp{enabled=");
        sb.append(this.globalEnabled);
        sb.append(", cloudState='");
        sb.append(this.ocloudRegionState);
        sb.append("', accountRegion='");
        sb.append(this.accountRegion);
        sb.append("', httpHost=");
        sb.append(this.httpAddr);
        sb.append(", currentSaveTime=");
        return mu7.a(sb, this.currentSaveTime, '}');
    }
}
