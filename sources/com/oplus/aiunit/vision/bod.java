package com.oplus.aiunit.vision;

import android.util.Pair;
import com.google.common.net.HttpHeaders;
import com.oplus.dmp.sdk.search.SearchProtocol;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;

/* compiled from: OKHttpRequestHandler.kt */
/* loaded from: classes6.dex */
public final class bod implements aka {

    /* renamed from: a  reason: collision with root package name */
    public final Lazy f2454a = LazyKt.lazy(new aod(this));

    /* compiled from: OKHttpRequestHandler.kt */
    /* loaded from: classes6.dex */
    public static final class a extends Lambda implements Function0<byte[]> {
        final /* synthetic */ byte[] $bytes;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public a(byte[] bArr) {
            super(0);
            this.$bytes = bArr;
        }

        @Override // kotlin.jvm.functions.Function0
        public final byte[] invoke() {
            return this.$bytes;
        }
    }

    /* compiled from: OKHttpRequestHandler.kt */
    /* loaded from: classes6.dex */
    public static final class b extends Lambda implements Function0<Long> {
        final /* synthetic */ Long $contentLength;

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public b(Long l) {
            super(0);
            this.$contentLength = l;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return this.$contentLength;
        }
    }

    @Override // com.oplus.aiunit.vision.aka
    public final eka a(yja yja) {
        boolean z;
        HttpUrl httpUrl;
        String str;
        byte[] bArr;
        Long l;
        Intrinsics.checkNotNullParameter(yja, SearchProtocol.ARG_REQUEST);
        Request.Builder builder = new Request.Builder();
        OkHttpClient okHttpClient = (OkHttpClient) this.f2454a.getValue();
        String str2 = yja.b.get(HttpHeaders.HOST);
        if (str2 == null || str2.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str3 = null;
        String str4 = yja.f12577a;
        if (!z) {
            httpUrl = HttpUrl.Companion.parse(str4);
        } else {
            httpUrl = null;
        }
        e8n e8n = new e8n(str4);
        Map<String, String> map = yja.c;
        if (map != null && map.size() > 0) {
            for (String str5 : map.keySet()) {
                e8n.f3585a.add(new Pair<>(str5, map.get(str5)));
            }
        }
        Request.Builder url = builder.url(e8n.a());
        Map<String, String> map2 = yja.b;
        Intrinsics.checkNotNullParameter(map2, "$this$toHeaders");
        Headers.Builder builder2 = new Headers.Builder();
        for (Map.Entry<String, String> entry : map2.entrySet()) {
            builder2.add(entry.getKey(), entry.getValue());
        }
        Request.Builder domain = url.headers(builder2.build()).domain(str2);
        if (httpUrl != null) {
            str = httpUrl.host();
        } else {
            str = null;
        }
        Request build = domain.ip(str).build();
        Response execute = okHttpClient.newCall(build).execute();
        Headers headers = execute.headers();
        Intrinsics.checkNotNullParameter(headers, "$this$toMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (String str6 : headers.names()) {
            String str7 = headers.get(str6);
            if (str7 != null) {
                linkedHashMap.put(str6, str7);
            }
        }
        ResponseBody body = execute.body();
        if (body != null) {
            bArr = body.bytes();
        } else {
            bArr = null;
        }
        if (body != null) {
            l = Long.valueOf(body.contentLength());
        } else {
            l = null;
        }
        Intrinsics.checkNotNullParameter(build, SearchProtocol.ARG_REQUEST);
        nui a2 = fke.a(build);
        if (a2 != null) {
            str3 = a2.j;
        }
        if (str3 == null) {
            str3 = "";
        }
        yja.d.put("targetIp", str3);
        return new eka(execute.code(), "", linkedHashMap, new a(bArr), new b(l), yja.d);
    }
}
