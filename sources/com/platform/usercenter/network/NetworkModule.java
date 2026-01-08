package com.platform.usercenter.network;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.heytap.okhttp.extension.HeyConfig;
import com.oplus.aiunit.vision.mg9;
import com.oplus.aiunit.vision.u4j;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.core.mvvm.calladapter.LiveDataCallAdapterFactory;
import com.platform.usercenter.network.header.IBizHeaderManager;
import com.platform.usercenter.network.header.UCDefaultBizHeader;
import com.platform.usercenter.network.interceptor.HeaderInterceptor;
import com.platform.usercenter.network.interceptor.SecurityRequestInterceptor;
import com.platform.usercenter.network.provider.INetConfigProvider;
import com.platform.usercenter.tools.datastructure.Lists;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.EventListener;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* loaded from: classes4.dex */
public final class NetworkModule {
    private static final int CONNECT_TIME = 5;
    private static final int READ_TIME = 30;
    private static final int WRITE_TIME = 30;
    EventListener eventListener;
    EventListener.Factory eventListenerFactory;
    private final String mBaseUrl;
    private final IBizHeaderManager mBizHeaderManager;
    private final HeyConfig.Builder mConfig;
    private final WeakReference<INetConfigProvider> mConfigProvider = Builder.configProvider;
    private final List<InterceptorInsertHelper> mInsertHelpers;
    private AtomicInteger mInteger;
    private final LinkedList<Interceptor> mInterceptorList;
    private final boolean mIsDebug;
    private OkHttpClient mOkHttpClient;
    private u4j mRetrofit;

    /* loaded from: classes4.dex */
    public static final class Builder {
        public static WeakReference<INetConfigProvider> configProvider;
        AtomicInteger atomicInteger;
        final String baseUrl;
        IBizHeaderManager bizHeaderManager;
        EventListener eventListener;
        EventListener.Factory eventListenerFactory;
        HeyConfig.Builder heyConfig;
        boolean isDebug;
        final LinkedList<Interceptor> interceptorList = new LinkedList<>();
        final List<InterceptorInsertHelper> insertHelpers = new ArrayList();

        public Builder(String str) {
            this.baseUrl = str;
        }

        private void countFirstInterceptors(int i) {
            this.atomicInteger.addAndGet(i);
        }

        public Builder addInterceptorInsertHelper(InterceptorInsertHelper interceptorInsertHelper) {
            this.insertHelpers.add(interceptorInsertHelper);
            return this;
        }

        public NetworkModule build() {
            return new NetworkModule(this);
        }

        public Builder eventListener(EventListener eventListener) {
            this.eventListener = eventListener;
            return this;
        }

        public Builder eventListenerFactory(EventListener.Factory factory) {
            this.eventListenerFactory = factory;
            return this;
        }

        public Builder setBizHeaderManager(IBizHeaderManager iBizHeaderManager) {
            if (iBizHeaderManager == null) {
                return this;
            }
            this.bizHeaderManager = iBizHeaderManager;
            return this;
        }

        public Builder setFirstInterceptorList(List<Interceptor> list) {
            if (Lists.isNullOrEmpty(list)) {
                return this;
            }
            int size = list.size();
            for (int i = size - 1; i >= 0; i--) {
                if (list.get(i) == null) {
                    size--;
                } else {
                    this.interceptorList.addFirst(list.get(i));
                }
            }
            if (this.atomicInteger == null) {
                this.atomicInteger = new AtomicInteger(0);
            }
            countFirstInterceptors(size);
            return this;
        }

        public Builder setFirstInterceptors(Interceptor... interceptorArr) {
            setFirstInterceptorList(Arrays.asList(interceptorArr));
            return this;
        }

        public Builder setHttpDnsConfig(HeyConfig.Builder builder) {
            this.heyConfig = builder;
            return this;
        }

        public Builder setInterceptorByIndex(int i, Interceptor interceptor) {
            if (Lists.isNullOrEmpty(this.interceptorList)) {
                return this;
            }
            this.interceptorList.add(i, interceptor);
            return this;
        }

        public Builder setInterceptorList(List<Interceptor> list) {
            if (Lists.isNullOrEmpty(list)) {
                return this;
            }
            this.interceptorList.addAll(list);
            return this;
        }

        public Builder setInterceptors(Interceptor... interceptorArr) {
            setInterceptorList(Arrays.asList(interceptorArr));
            return this;
        }

        public Builder setIsDebug(boolean z) {
            this.isDebug = z;
            return this;
        }

        public Builder setLastInterceptorList(List<Interceptor> list) {
            if (Lists.isNullOrEmpty(list)) {
                return this;
            }
            int size = list.size();
            for (int i = 0; i < size; i++) {
                if (list.get(i) != null) {
                    this.interceptorList.addLast(list.get(i));
                }
            }
            return this;
        }

        public Builder setLastInterceptors(Interceptor... interceptorArr) {
            setLastInterceptorList(Arrays.asList(interceptorArr));
            return this;
        }

        public Builder setNetConfig(INetConfigProvider iNetConfigProvider) {
            configProvider = new WeakReference<>(iNetConfigProvider);
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public interface InterceptorInsertHelper {
        default List<Interceptor> insertBeforeEncrypt() {
            return new ArrayList();
        }

        default List<Interceptor> insertFirst() {
            return new ArrayList();
        }

        default List<Interceptor> insertLast() {
            return new ArrayList();
        }
    }

    public NetworkModule(Builder builder) {
        this.mIsDebug = builder.isDebug;
        this.mBaseUrl = builder.baseUrl;
        this.mInterceptorList = builder.interceptorList;
        this.mConfig = builder.heyConfig;
        this.mBizHeaderManager = builder.bizHeaderManager;
        this.mInteger = builder.atomicInteger;
        this.eventListener = builder.eventListener;
        this.eventListenerFactory = builder.eventListenerFactory;
        this.mInsertHelpers = builder.insertHelpers;
    }

    private void callInsertFirst() {
        for (InterceptorInsertHelper interceptorInsertHelper : this.mInsertHelpers) {
            List<Interceptor> insertFirst = interceptorInsertHelper.insertFirst();
            this.mInterceptorList.addAll(this.mInteger.getAndAdd(insertFirst.size()), insertFirst);
        }
    }

    private void callInsertLast() {
        for (InterceptorInsertHelper interceptorInsertHelper : this.mInsertHelpers) {
            List<Interceptor> insertLast = interceptorInsertHelper.insertLast();
            this.mInterceptorList.addAll(this.mInteger.getAndAdd(insertLast.size()), insertLast);
        }
    }

    private void callInsertMiddle() {
        for (InterceptorInsertHelper interceptorInsertHelper : this.mInsertHelpers) {
            List<Interceptor> insertBeforeEncrypt = interceptorInsertHelper.insertBeforeEncrypt();
            this.mInterceptorList.addAll(this.mInteger.getAndAdd(insertBeforeEncrypt.size()), insertBeforeEncrypt);
        }
    }

    private void collectInterceptors(OkHttpClient.Builder builder) {
        if (!Lists.isNullOrEmpty(this.mInterceptorList)) {
            Iterator<Interceptor> it = this.mInterceptorList.iterator();
            while (it.hasNext()) {
                builder.addInterceptor(it.next());
            }
        }
    }

    private HeaderInterceptor getHeaderInterceptor() {
        IBizHeaderManager iBizHeaderManager = this.mBizHeaderManager;
        if (iBizHeaderManager == null) {
            iBizHeaderManager = new UCDefaultBizHeader();
        }
        return new HeaderInterceptor(BaseApp.mContext, iBizHeaderManager);
    }

    private Gson provideGson() {
        return new GsonBuilder().create();
    }

    private u4j.b provideNormalRetrofitBuilder(Gson gson) {
        u4j.b bVar = new u4j.b();
        WeakReference<INetConfigProvider> weakReference = this.mConfigProvider;
        if (!(weakReference == null || weakReference.get() == null)) {
            INetConfigProvider iNetConfigProvider = this.mConfigProvider.get();
            if (iNetConfigProvider.getConvertFactory() != null) {
                bVar.b(iNetConfigProvider.getConvertFactory());
            }
        }
        if (gson != null) {
            bVar.b(new mg9(gson));
            bVar.a(LiveDataCallAdapterFactory.create());
            bVar.c(this.mBaseUrl);
            return bVar;
        }
        throw new NullPointerException("gson == null");
    }

    private Interceptor provideSecurityRequestInterceptor() {
        return new SecurityRequestInterceptor(this.mBizHeaderManager);
    }

    private void setDefaultInterceptors() {
        if (this.mInteger == null) {
            this.mInteger = new AtomicInteger(0);
        }
        callInsertFirst();
        this.mInterceptorList.add(this.mInteger.getAndIncrement(), getHeaderInterceptor());
        callInsertMiddle();
        this.mInterceptorList.add(this.mInteger.getAndIncrement(), provideSecurityRequestInterceptor());
        callInsertLast();
    }

    private void setEventListener(OkHttpClient.Builder builder) {
        EventListener eventListener = this.eventListener;
        if (eventListener != null) {
            builder.eventListener(eventListener);
        }
        EventListener.Factory factory = this.eventListenerFactory;
        if (factory != null) {
            builder.eventListenerFactory(factory);
        }
    }

    private void setOkHttpClientConfig(OkHttpClient.Builder builder) {
        WeakReference<INetConfigProvider> weakReference = this.mConfigProvider;
        if (weakReference != null && weakReference.get() != null) {
            INetConfigProvider iNetConfigProvider = this.mConfigProvider.get();
            HeyConfig.Builder builder2 = this.mConfig;
            if (builder2 != null) {
                builder.config(builder2.build(BaseApp.mContext));
            }
            if (this.mIsDebug && !iNetConfigProvider.isEncryption()) {
                SSLSocketFactory sSLSocketFactory = iNetConfigProvider.getSSLSocketFactory();
                X509TrustManager trustManager = iNetConfigProvider.getTrustManager();
                HostnameVerifier hostnameVerifier = iNetConfigProvider.getHostnameVerifier();
                if (sSLSocketFactory != null && trustManager != null && hostnameVerifier != null) {
                    builder.sslSocketFactory(sSLSocketFactory, trustManager);
                    builder.hostnameVerifier(hostnameVerifier).sslSocketFactory(sSLSocketFactory, trustManager);
                }
            }
        }
    }

    public OkHttpClient provideNormalOkHttpClient() {
        if (this.mOkHttpClient == null) {
            OkHttpClient.Builder providesOkHttpBuilder = providesOkHttpBuilder();
            setOkHttpClientConfig(providesOkHttpBuilder);
            setDefaultInterceptors();
            collectInterceptors(providesOkHttpBuilder);
            setEventListener(providesOkHttpBuilder);
            this.mOkHttpClient = providesOkHttpBuilder.build();
        }
        return this.mOkHttpClient;
    }

    public u4j provideNormalRetrofit() {
        if (this.mRetrofit == null) {
            u4j.b provideNormalRetrofitBuilder = provideNormalRetrofitBuilder(provideGson());
            provideNormalRetrofitBuilder.e(provideNormalOkHttpClient());
            this.mRetrofit = provideNormalRetrofitBuilder.d();
        }
        return this.mRetrofit;
    }

    public OkHttpClient.Builder providesOkHttpBuilder() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(5, timeUnit).readTimeout(30, timeUnit).writeTimeout(30, timeUnit);
        return builder;
    }
}
