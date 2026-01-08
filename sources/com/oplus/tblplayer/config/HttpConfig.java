package com.oplus.tblplayer.config;

import com.oplus.aiunit.vision.c21;
import com.oplus.tblplayer.Constants;
import com.oplus.tblplayer.wrapper.SSLSocketFactoryWrapper;
import com.oplus.tblplayer.wrapper.SocketFactoryWrapper;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import okhttp3.CacheControl;
import okhttp3.Call;
import okhttp3.OkHttpClient;
import okhttp3.internal.Util;

/* access modifiers changed from: package-private */
/* loaded from: classes9.dex */
public class HttpConfig {
    public final CacheControl okhttpCacheControl;
    public final Call.Factory okhttpCallFactory;
    public final boolean okhttpEnable;
    public final boolean preferRedirectAddress;
    public final boolean preferSubrangeRequest;
    public final String userAgent;

    /* loaded from: classes9.dex */
    public static final class Builder {
        private String userAgent = Constants.DEFAULT_USER_AGENT;
        private boolean okhttpEnable = false;
        private OkHttpClient.Builder okhttpClientBuilder = null;
        private CacheControl okhttpCacheControl = null;
        private boolean preferRedirectAddress = false;
        private boolean preferSubrangeRequest = false;

        public HttpConfig build() {
            Call.Factory factory;
            if (!this.okhttpEnable) {
                return new HttpConfig(this.userAgent, false, null, null, false, false);
            }
            OkHttpClient.Builder builder = this.okhttpClientBuilder;
            if (builder != null) {
                factory = builder.build();
            } else {
                factory = new OkHttpClient();
            }
            String str = this.userAgent;
            if (this.preferRedirectAddress) {
                factory = HttpConfig.newOkHttpCallFactory(factory);
            }
            return new HttpConfig(str, true, factory, this.okhttpCacheControl, this.preferRedirectAddress, this.preferSubrangeRequest);
        }

        public Builder setOkhttpCacheControl(CacheControl cacheControl) {
            this.okhttpCacheControl = cacheControl;
            return this;
        }

        public Builder setOkhttpCallFactory(Call.Factory factory) {
            OkHttpClient.Builder builder;
            if (factory instanceof OkHttpClient) {
                builder = ((OkHttpClient) factory).newBuilder();
            } else {
                builder = null;
            }
            this.okhttpClientBuilder = builder;
            return this;
        }

        public Builder setOkhttpClientBuilder(OkHttpClient.Builder builder) {
            this.okhttpClientBuilder = builder;
            return this;
        }

        public Builder setOkhttpEnable(boolean z) {
            this.okhttpEnable = z;
            return this;
        }

        public Builder setPreferRedirectAddress(boolean z) {
            this.preferRedirectAddress = z;
            return this;
        }

        public Builder setPreferSubrangeRequest(boolean z) {
            this.preferSubrangeRequest = z;
            return this;
        }

        public Builder setUserAgent(String str) {
            this.userAgent = str;
            return this;
        }
    }

    public HttpConfig(String str, boolean z, Call.Factory factory, CacheControl cacheControl, boolean z2, boolean z3) {
        this.userAgent = str;
        this.okhttpEnable = z;
        this.okhttpCallFactory = factory;
        this.okhttpCacheControl = cacheControl;
        this.preferRedirectAddress = z2;
        this.preferSubrangeRequest = z3;
    }

    /* access modifiers changed from: private */
    public static Call.Factory newOkHttpCallFactory(Call.Factory factory) {
        if (!(factory instanceof OkHttpClient)) {
            return factory;
        }
        OkHttpClient okHttpClient = (OkHttpClient) factory;
        OkHttpClient.Builder newBuilder = okHttpClient.newBuilder();
        SocketFactory socketFactory = okHttpClient.socketFactory();
        SSLSocketFactory sslSocketFactory = okHttpClient.sslSocketFactory();
        newBuilder.socketFactory(new SocketFactoryWrapper(socketFactory));
        newBuilder.sslSocketFactory(new SSLSocketFactoryWrapper(sslSocketFactory), Util.platformTrustManager());
        return newBuilder.build();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("HttpConfig{userAgent=");
        sb.append(this.userAgent);
        sb.append(", okhttpEnable=");
        sb.append(this.okhttpEnable);
        sb.append(", okhttpCallFactory=");
        sb.append(this.okhttpCallFactory);
        sb.append(", okhttpCacheControl=");
        sb.append(this.okhttpCacheControl);
        sb.append(", preferRedirectAddress=");
        sb.append(this.preferRedirectAddress);
        sb.append(", preferSubrangeRequest=");
        return c21.b(sb, this.preferSubrangeRequest, "}");
    }
}
