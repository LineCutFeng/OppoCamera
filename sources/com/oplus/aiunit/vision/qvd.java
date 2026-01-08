package com.oplus.aiunit.vision;

import android.net.SSLSessionCache;
import com.oplus.gallery.questionnaire.data.remote.BuildHeader;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.SDKConfig;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import okhttp3.Request;

/* compiled from: OkHttpClientNetworkControl.kt */
/* loaded from: classes11.dex */
public final class qvd extends hs1 {
    public static final boolean c;
    public static final OkHttpClient d;
    public final Request.Builder b = new Request.Builder();

    /* compiled from: OkHttpClientNetworkControl.kt */
    /* loaded from: classes11.dex */
    public static final class a {
    }

    static {
        boolean z;
        Object obj;
        SSLSocketFactory a2;
        new a();
        try {
            int i = hzk.f5300a;
            z = true;
        } catch (Throwable unused) {
            z = false;
        }
        c = z;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        X509TrustManager b = v8j.b();
        SSLSocketFactory sSLSocketFactory = null;
        if (b != null) {
            try {
                Result.Companion companion = Result.Companion;
                obj = Result.m99constructorimpl(new SSLSessionCache(h79.b().getDir("track_sslcache", 0)));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            a2 = v8j.a(b, (SSLSessionCache) obj);
        } else {
            a2 = null;
        }
        SSLContext instance = SSLContext.getInstance("TLS");
        if (instance != null) {
            instance.init(null, null, null);
        } else {
            instance = null;
        }
        if (b != null) {
            if (a2 != null) {
                sSLSocketFactory = a2;
            } else if (instance != null) {
                sSLSocketFactory = instance.getSocketFactory();
            }
            if (sSLSocketFactory != null) {
                builder.sslSocketFactory(sSLSocketFactory, b);
            }
        }
        if (c) {
            builder.dns(new rvd());
        }
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        d = builder.writeTimeout(SDKConfig.CWR_TIME, timeUnit).readTimeout(SDKConfig.CWR_TIME, timeUnit).connectTimeout(SDKConfig.CWR_TIME, timeUnit).addInterceptor(new bf3()).build();
    }

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public qvd(long j, rnm rnm) {
        super(rnm);
        Intrinsics.checkParameterIsNotNull(rnm, "trackRequest");
    }

    public final void b() {
        Request.Builder builder;
        rnm rnm = this.f5193a;
        Iterator<Map.Entry<String, String>> it = rnm.b.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            builder = this.b;
            if (!hasNext) {
                break;
            }
            Map.Entry<String, String> next = it.next();
            builder.addHeader(next.getKey(), next.getValue());
        }
        String str = rnm.g;
        if (str == null) {
            str = "";
        }
        builder.addHeader(BuildHeader.SIGN, str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:55:0x00c1 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x009f A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.snm c() {
        /*
        // Method dump skipped, instructions count: 377
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.qvd.c():com.oplus.aiunit.vision.snm");
    }
}
