package com.platform.account.net.app;

import androidx.annotation.Keep;
import com.oplus.aiunit.vision.bea;
import com.oplus.aiunit.vision.bga;
import com.oplus.aiunit.vision.kka;
import com.oplus.aiunit.vision.m6a;
import com.oplus.aiunit.vision.q4a;
import com.platform.account.net.log.CloudLogLevel;

@Keep
/* loaded from: classes4.dex */
public class AppConfig {
    private AppEnv mAppEnv;
    private q4a mBizHeaderManager;
    private boolean mIsHttps;
    private CloudLogLevel mLogLevel;
    private m6a mLogProvider;
    private bea mNetConfig;
    private bga mOkHttpClientConfig;
    private String mRegion;
    private String mRequestBizKey;
    private kka mRetrofitConfig;

    public AppEnv getAppEnv() {
        return this.mAppEnv;
    }

    public q4a getBizHeaderManager() {
        return this.mBizHeaderManager;
    }

    public CloudLogLevel getLogLevel() {
        return this.mLogLevel;
    }

    public m6a getLogProvider() {
        return null;
    }

    public bea getNetConfig() {
        return null;
    }

    public bga getOkHttpClientConfig() {
        return null;
    }

    public String getRegion() {
        return this.mRegion;
    }

    public String getRequestBizKey() {
        return this.mRequestBizKey;
    }

    public kka getRetrofitConfig() {
        return null;
    }

    public boolean isHttps() {
        return this.mIsHttps;
    }

    public Builder newBuilder() {
        return new Builder(this);
    }

    public void setAppEnv(AppEnv appEnv) {
        this.mAppEnv = appEnv;
    }

    public void setBizHeaderManager(q4a q4a) {
        this.mBizHeaderManager = q4a;
    }

    public void setIsHttps(boolean z) {
        this.mIsHttps = z;
    }

    public void setLogLevel(CloudLogLevel cloudLogLevel) {
        this.mLogLevel = cloudLogLevel;
    }

    public void setRegion(String str) {
        this.mRegion = str;
    }

    public void setRequestBizKey(String str) {
        this.mRequestBizKey = str;
    }

    @Keep
    /* loaded from: classes4.dex */
    public static class Builder {
        private AppEnv mAppEnv;
        private q4a mBizHeaderManager;
        private boolean mIsHttps;
        private CloudLogLevel mLogLevel;
        private m6a mLogProvider;
        private bea mNetConfig;
        private bga mOkHttpClientConfig;
        private String mRegion;
        private String mRequestBizKey;
        private kka mRetrofitConfig;

        public Builder() {
            this.mIsHttps = true;
        }

        public AppConfig build() {
            if (this.mAppEnv == null) {
                this.mAppEnv = AppEnv.RELEASE;
            }
            return new AppConfig(this);
        }

        public Builder setAppEnv(AppEnv appEnv) {
            this.mAppEnv = appEnv;
            return this;
        }

        public Builder setBizHeaderManager(q4a q4a) {
            this.mBizHeaderManager = q4a;
            return this;
        }

        public Builder setIsHttps(boolean z) {
            this.mIsHttps = z;
            return this;
        }

        public Builder setLogLevel(CloudLogLevel cloudLogLevel) {
            this.mLogLevel = cloudLogLevel;
            return this;
        }

        public Builder setRegion(String str) {
            this.mRegion = str;
            return this;
        }

        public Builder setRequestBizKey(String str) {
            this.mRequestBizKey = str;
            return this;
        }

        public Builder(AppConfig appConfig) {
            this.mIsHttps = true;
            this.mLogLevel = appConfig.mLogLevel;
            appConfig.getClass();
            this.mAppEnv = appConfig.mAppEnv;
            this.mRegion = appConfig.mRegion;
            this.mIsHttps = appConfig.mIsHttps;
            this.mRequestBizKey = appConfig.mRequestBizKey;
            this.mBizHeaderManager = appConfig.mBizHeaderManager;
            appConfig.getClass();
            appConfig.getClass();
            appConfig.getClass();
        }

        public Builder setLogProvider(m6a m6a) {
            return this;
        }

        public Builder setNetConfig(bea bea) {
            return this;
        }

        public Builder setOkHttpClientConfig(bga bga) {
            return this;
        }

        public Builder setRetrofitConfig(kka kka) {
            return this;
        }
    }

    private AppConfig(Builder builder) {
        this.mLogLevel = builder.mLogLevel;
        builder.getClass();
        this.mAppEnv = builder.mAppEnv;
        this.mRegion = builder.mRegion;
        this.mIsHttps = builder.mIsHttps;
        this.mRequestBizKey = builder.mRequestBizKey;
        this.mBizHeaderManager = builder.mBizHeaderManager;
        builder.getClass();
        builder.getClass();
        builder.getClass();
    }

    public void setLogProvider(m6a m6a) {
    }

    public void setNetConfig(bea bea) {
    }

    public void setOkHttpClientConfig(bga bga) {
    }

    public void setRetrofitConfig(kka kka) {
    }
}
