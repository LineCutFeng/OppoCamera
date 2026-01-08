package com.oplus.aiunit.vision;

import kotlin.jvm.internal.Intrinsics;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: SpecialLimitStub.kt */
/* loaded from: classes6.dex */
public final class i3l implements Interceptor {

    /* renamed from: a  reason: collision with root package name */
    public final OkHttpClient f5338a;

    public i3l(OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter(okHttpClient, "client");
        this.f5338a = okHttpClient;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Response build;
        Request build2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        OkHttpClient okHttpClient = this.f5338a;
        if (!okHttpClient.enableSpeedLimit()) {
            return chain.proceed(chain.request());
        }
        Request request = chain.request();
        RequestBody body = request.body();
        if (!(body == null || (build2 = request.newBuilder().method(request.method(), new t3l(body, okHttpClient.getSpeedDispatcher().getSpeedDetector(), okHttpClient.getSpeedDispatcher().getSpeedManager$okhttp4_extension_release())).build()) == null)) {
            request = build2;
        }
        Response proceed = chain.proceed(request);
        ResponseBody body2 = proceed.body();
        if (body2 == null || (build = proceed.newBuilder().body(new v3l(body2, okHttpClient.getSpeedDispatcher().getSpeedDetector(), okHttpClient.getSpeedDispatcher().getSpeedManager$okhttp4_extension_release())).build()) == null) {
            return proceed;
        }
        return build;
    }
}
