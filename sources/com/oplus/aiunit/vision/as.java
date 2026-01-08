package com.oplus.aiunit.vision;

import android.content.Context;
import com.google.gson.GsonBuilder;
import com.oplus.account.netrequest.intercepter.AcCode301Interceptor;
import com.oplus.account.netrequest.intercepter.AcNetLoggingInterceptor;
import com.oplus.aiunit.vision.u4j;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* compiled from: AcRetrofitManager.java */
/* loaded from: classes6.dex */
public final class as {

    /* renamed from: a  reason: collision with root package name */
    public Context f2050a;
    public rr b;
    public List<Interceptor> c;
    public volatile u4j d;

    /* compiled from: AcRetrofitManager.java */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final as f2051a = new as();
    }

    public final u4j a() {
        ArrayList arrayList = new ArrayList();
        List<Interceptor> list = this.c;
        if (list != null && list.size() > 0) {
            arrayList.addAll(this.c);
        }
        kr krVar = new kr(this.f2050a);
        ur urVar = new ur();
        new uq(this.f2050a);
        ds dsVar = new ds();
        new AcCode301Interceptor(this.f2050a);
        new vr();
        cs csVar = new cs();
        vq vqVar = new vq();
        AcNetLoggingInterceptor acNetLoggingInterceptor = new AcNetLoggingInterceptor(new yr());
        AcNetLoggingInterceptor.Level level = AcNetLoggingInterceptor.Level.BODY;
        if (level != null) {
            acNetLoggingInterceptor.b = level;
            yq yqVar = new yq(this.f2050a);
            wr wrVar = new wr(this.f2050a);
            xr xrVar = new xr();
            hr hrVar = new hr();
            arrayList.add(krVar);
            arrayList.add(urVar);
            arrayList.add(dsVar);
            arrayList.add(csVar);
            arrayList.add(vqVar);
            arrayList.add(acNetLoggingInterceptor);
            arrayList.add(yqVar);
            arrayList.add(wrVar);
            arrayList.add(xrVar);
            arrayList.add(hrVar);
            OkHttpClient.Builder builder = new OkHttpClient.Builder();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            builder.connectTimeout((long) this.b.d, timeUnit);
            builder.writeTimeout((long) this.b.e, timeUnit);
            builder.readTimeout((long) this.b.f, timeUnit);
            try {
                TrustManager[] trustManagerArr = {new zr()};
                SSLContext instance = SSLContext.getInstance("TLS");
                instance.init(null, trustManagerArr, new SecureRandom());
                builder.sslSocketFactory(instance.getSocketFactory(), (X509TrustManager) trustManagerArr[0]);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    builder.addInterceptor((Interceptor) it.next());
                }
                OkHttpClient build = builder.build();
                u4j.b bVar = new u4j.b();
                bVar.b(new dr(new GsonBuilder().disableHtmlEscaping().create()));
                bVar.c(this.b.c);
                bVar.e(build);
                return bVar.d();
            } catch (KeyManagementException e) {
                throw new RuntimeException(e);
            } catch (NoSuchAlgorithmException e2) {
                throw new RuntimeException(e2);
            }
        } else {
            throw new NullPointerException("level == null. Use Level.NONE instead.");
        }
    }
}
