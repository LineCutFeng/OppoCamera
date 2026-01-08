package com.platform.usercenter.account.ams.bean;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.oplus.aiunit.vision.vdo;

@Keep
/* loaded from: classes4.dex */
public class AcOauthRequest {
    private String appId;
    private String appKey;
    private String scope;
    private String state;

    @Keep
    /* loaded from: classes4.dex */
    public static class Builder {
        private String appId;
        private String appKey;
        private String scope;
        private String state;

        public AcOauthRequest build() {
            if (TextUtils.isEmpty(this.appId)) {
                throw new IllegalArgumentException("Please set appId!");
            } else if (TextUtils.isEmpty(this.appKey)) {
                throw new IllegalArgumentException("Please set appKey!");
            } else if (TextUtils.isEmpty(this.state)) {
                throw new IllegalArgumentException("Please set state!");
            } else if (!TextUtils.isEmpty(this.scope)) {
                return new AcOauthRequest(this.appId, this.appKey, this.state, this.scope);
            } else {
                throw new IllegalArgumentException("Please set scope!");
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

        public Builder setScope(String str) {
            this.scope = str;
            return this;
        }

        public Builder setState(String str) {
            this.state = str;
            return this;
        }
    }

    public String getAppId() {
        return this.appId;
    }

    public String getAppKey() {
        return this.appKey;
    }

    public String getScope() {
        return this.scope;
    }

    public String getState() {
        return this.state;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AcOAuthRequest{appId='");
        sb.append(this.appId);
        sb.append("', appKey='");
        sb.append(this.appKey);
        sb.append("', state='");
        sb.append(this.state);
        sb.append("', scope='");
        return vdo.a(sb, this.scope, "'}");
    }

    private AcOauthRequest(String str, String str2, String str3, String str4) {
        this.appId = str;
        this.appKey = str2;
        this.state = str3;
        this.scope = str4;
    }
}
