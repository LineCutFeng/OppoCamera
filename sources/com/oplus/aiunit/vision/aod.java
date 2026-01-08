package com.oplus.aiunit.vision;

import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import okhttp3.OkHttpClient;

/* compiled from: OKHttpRequestHandler.kt */
/* loaded from: classes6.dex */
public final class aod extends Lambda implements Function0<OkHttpClient> {
    final /* synthetic */ bod this$0;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    public aod(bod bod) {
        super(0);
        this.this$0 = bod;
    }

    @Override // kotlin.jvm.functions.Function0
    public final OkHttpClient invoke() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        this.this$0.getClass();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpClient.Builder connectTimeout = builder.connectTimeout(3000, timeUnit);
        this.this$0.getClass();
        OkHttpClient.Builder readTimeout = connectTimeout.readTimeout(3000, timeUnit);
        this.this$0.getClass();
        return readTimeout.writeTimeout(3000, timeUnit).build();
    }
}
