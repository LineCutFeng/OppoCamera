package com.oplus.aiunit.vision;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* compiled from: HttpClient.java */
/* loaded from: classes9.dex */
public final class h0a {
    public static h0a c;

    /* renamed from: a  reason: collision with root package name */
    public OkHttpClient f4876a;
    public OkHttpClient b;

    /* compiled from: HttpClient.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public long f4877a = 120;
        public long b = 120;
        public HostnameVerifier c = null;
        public final ArrayList d = new ArrayList();
    }

    public h0a(a aVar) {
        this.f4876a = new OkHttpClient();
        this.b = new OkHttpClient();
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        OkHttpClient.Builder builder2 = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(15, timeUnit);
        builder2.connectTimeout(15, timeUnit);
        long j = aVar.f4877a;
        if (j > 0) {
            builder.readTimeout(j, timeUnit);
            builder2.readTimeout(aVar.f4877a, timeUnit);
        }
        long j2 = aVar.b;
        if (j2 > 0) {
            builder.writeTimeout(j2, timeUnit);
            builder2.writeTimeout(aVar.b, timeUnit);
        }
        HostnameVerifier hostnameVerifier = aVar.c;
        if (hostnameVerifier != null) {
            builder2.hostnameVerifier(hostnameVerifier);
        }
        List<Interceptor> interceptors = builder.interceptors();
        ArrayList arrayList = aVar.d;
        interceptors.addAll(arrayList);
        builder2.interceptors().addAll(arrayList);
        this.f4876a = builder.build();
        this.b = builder2.build();
    }

    public static h0a a() {
        if (c == null) {
            qi8.d("initHttpClient");
            a aVar = new a();
            aVar.f4877a = 20;
            aVar.b = 20;
            aVar.c = new v21();
            c = new h0a(aVar);
            qi8.g();
        }
        return c;
    }
}
