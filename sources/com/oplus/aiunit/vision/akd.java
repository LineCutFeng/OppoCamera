package com.oplus.aiunit.vision;

import com.oplus.aiunit.vision.u4j;
import com.oplus.gallery.photopager.animationcontrol.scrollerimpl.a;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import com.platform.account.net.app.AppConfig;
import com.platform.account.net.app.AppEnv;
import com.platform.account.net.netrequest.converter.CloudGsonConverterFactory;
import com.platform.account.net.netrequest.interceptor.CloudLoggingInterceptor;
import com.platform.account.net.netrequest.service.CloudInnerService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;

/* compiled from: NoMaskFactory.kt */
/* loaded from: classes9.dex */
public final class akd implements jac, bx2 {

    /* renamed from: a  reason: collision with root package name */
    public static final akd f1966a = new akd();

    public static Object c(String str) {
        q4a q4a;
        if (nq3.f7715a == null) {
            synchronized (nq3.class) {
                if (nq3.f7715a == null) {
                    nq3.f7715a = new nq3();
                }
            }
        }
        nq3.f7715a.getClass();
        ArrayList arrayList = new ArrayList();
        AppConfig appConfig = m21.b;
        if (appConfig != null) {
            q4a = appConfig.getBizHeaderManager();
        } else {
            q4a = null;
        }
        if (q4a == null) {
            q4a = new yu1();
        }
        mu9 mu9 = new mu9(m21.f7015a, q4a);
        wf3 wf3 = new wf3();
        gq3 gq3 = new gq3();
        CloudLoggingInterceptor cloudLoggingInterceptor = new CloudLoggingInterceptor(new ij8());
        AppConfig appConfig2 = m21.b;
        if (appConfig2 == null || appConfig2.getAppEnv() == AppEnv.RELEASE) {
            cloudLoggingInterceptor.d(CloudLoggingInterceptor.Level.BASIC);
        } else {
            cloudLoggingInterceptor.d(CloudLoggingInterceptor.Level.BODY);
        }
        arrayList.add(mu9);
        arrayList.add(wf3);
        arrayList.add(gq3);
        arrayList.add(cloudLoggingInterceptor);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(arrayList);
        AppConfig appConfig3 = m21.b;
        if (appConfig3 != null) {
            appConfig3.getOkHttpClientConfig();
        }
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        long j = (long) 30;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.connectTimeout(j, timeUnit);
        builder.readTimeout(j, timeUnit);
        builder.writeTimeout(j, timeUnit);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            builder.addInterceptor((Interceptor) it.next());
        }
        OkHttpClient build = builder.build();
        u4j.b bVar = new u4j.b();
        bVar.c(str);
        bVar.e(build);
        AppConfig appConfig4 = m21.b;
        if (appConfig4 != null) {
            appConfig4.getRetrofitConfig();
        }
        bVar.b(CloudGsonConverterFactory.create());
        return bVar.d().b(CloudInnerService.class);
    }

    public static final void d(ygc ygc, a aVar) {
        Intrinsics.checkNotNullParameter(ygc, "<this>");
        Intrinsics.checkNotNullParameter(aVar, "box");
        aVar.l(ygc);
    }

    @Override // com.oplus.aiunit.vision.bx2
    public void a(pyi pyi, x41 x41) {
        Intrinsics.checkNotNullParameter(x41, "appResultCallback");
        if (pyi == null) {
            x41.onFailed(AnalyticsListener.EVENT_DRM_KEYS_REMOVED, null);
            return;
        }
        int a2 = pyi.a();
        if (a2 == 3) {
            a2 = AnalyticsListener.EVENT_DRM_SESSION_RELEASED;
        }
        if (a2 == 0) {
            x41.onSuccess(pyi.c());
        } else {
            x41.onFailed(a2, pyi.b());
        }
    }

    @Override // com.oplus.aiunit.vision.jac
    public String b(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "key");
        return str2;
    }
}
