package com.oplus.aiunit.vision;

import androidx.webkit.internal.AssetHelper;
import com.oplus.sharealbum.net.ConnectServerException;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Protocol;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: DnsInterceptor.kt */
/* loaded from: classes11.dex */
public final class mp5 implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    public volatile boolean f7269a;

    public static Response a(Interceptor.Chain chain) {
        return new Response.Builder().code(ConnectServerException.REQUEST_DNS_FROM_SERVER_FAIL).request(chain.request()).message("Get dns failed or dns is null").body(ResponseBody.Companion.create(MediaType.Companion.parse(AssetHelper.DEFAULT_MIME_TYPE), "Get dns failed or dns is null")).protocol(Protocol.HTTP_1_0).build();
    }

    public static Response b(Interceptor.Chain chain, Request request, HttpUrl httpUrl) {
        return chain.proceed(request.newBuilder().url(request.url().newBuilder().scheme(httpUrl.scheme()).host(httpUrl.host()).port(httpUrl.port()).build()).build());
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(4:6|(2:10|(1:(1:16))(4:14|(3:24|(1:26)|27)|28|(2:30|(2:32|(2:34|45)(2:35|46))(2:36|47))(2:37|48)))|43|17) */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x008c, code lost:
        r4 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x008d, code lost:
        com.oplus.aiunit.vision.kg8.o("FaqAndDnsRequestManager", "getDNS response close e = " + r4.getMessage(), null);
     */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00db  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00fc  */
    @Override // okhttp3.Interceptor
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final okhttp3.Response intercept(okhttp3.Interceptor.Chain r10) {
        /*
        // Method dump skipped, instructions count: 277
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mp5.intercept(okhttp3.Interceptor$Chain):okhttp3.Response");
    }
}
