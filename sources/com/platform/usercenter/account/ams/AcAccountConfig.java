package com.platform.usercenter.account.ams;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.platform.usercenter.common.util.AcJsonUtils;
import com.platform.usercenter.common.util.AcLogUtil;
import java.io.Serializable;

@Keep
/* loaded from: classes4.dex */
public class AcAccountConfig implements Serializable {
    public static long DEFAULT_REQ_TIMEOUT = 30000;
    public static String TAG = "AcAccountConfig";
    String appId;
    String appKey;
    boolean isHost;
    boolean isOpHeytap;
    long timeout;

    public AcAccountConfig(long j, String str, String str2, boolean z, boolean z2) {
        this.timeout = j;
        this.appId = str;
        this.appKey = str2;
        this.isOpHeytap = z;
        this.isHost = z2;
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public boolean isHost() {
        return this.isHost;
    }

    public boolean isOpHeytap() {
        return this.isOpHeytap;
    }

    @Override // java.lang.Object
    @NonNull
    public String toString() {
        return AcJsonUtils.toJson(this);
    }

    @Keep
    /* loaded from: classes4.dex */
    public static class Builder {
        String appId;
        String appKey;
        long timeout = AcAccountConfig.DEFAULT_REQ_TIMEOUT;
        boolean isOpHeytap = false;
        boolean isHost = false;

        public AcAccountConfig create() {
            String str = this.appId;
            String str2 = this.appKey;
            if (TextUtils.isEmpty(str)) {
                throw new IllegalStateException("Please add appid into AmsSignInConfig");
            } else if (!TextUtils.isEmpty(str2)) {
                return new AcAccountConfig(this.timeout, str, str2, this.isOpHeytap, this.isHost);
            } else {
                throw new IllegalStateException("Please add appKey into AmsSignInConfig");
            }
        }

        public Builder setAppId(String str) {
            this.appId = str;
            return this;
        }

        public Builder setAppKey(String str) {
            this.appKey = str;
            return this;
        }

        public Builder setIsHost(boolean z) {
            this.isHost = z;
            String str = AcAccountConfig.TAG;
            AcLogUtil.i(str, "setIsHost " + z);
            return this;
        }

        public Builder setIsOpHeytap(boolean z) {
            this.isOpHeytap = z;
            String str = AcAccountConfig.TAG;
            AcLogUtil.i(str, "setIsOpHeytap " + z);
            return this;
        }

        public Builder setTimeout(long j) {
            if (j >= 0) {
                this.timeout = j;
                return this;
            }
            throw new IllegalStateException("timeout must be a positive Long");
        }

        @Deprecated
        public Builder setHostConfig(HostConfig hostConfig) {
            return this;
        }
    }
}
