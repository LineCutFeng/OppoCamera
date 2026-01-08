package com.oplus.aiunit.vision;

import java.util.Map;
import okhttp3.FormBody;
import okhttp3.Headers;
import okhttp3.HttpUrl;
import okhttp3.Request;

/* compiled from: GetOkhttpRequest.java */
/* loaded from: classes9.dex */
public final class s09 extends ns1<Map<String, Object>> {
    public final w48 e;

    public s09(String str, String str2, Map<String, String> map, tu1<Map<String, Object>> tu1) {
        super(str, str2, map, tu1);
        this.e = (w48) tu1;
    }

    @Override // com.oplus.aiunit.vision.ns1
    public final Request a() {
        w48 w48 = this.e;
        if (w48 != null) {
            w48.a();
            FormBody formBody = (FormBody) w48.a().f8694a;
            if (formBody != null && formBody.size() > 0) {
                HttpUrl.Builder newBuilder = HttpUrl.get(this.f7739a).newBuilder();
                for (int i = 0; i < formBody.size(); i++) {
                    newBuilder.addQueryParameter(formBody.name(i), formBody.value(i));
                }
                this.f7739a = newBuilder.build().toString();
            }
        }
        Request.Builder builder = new Request.Builder().tag(this.d).url(this.f7739a).get();
        Map<String, String> map = this.c;
        if (map != null && map.size() > 0) {
            builder.headers(Headers.of(map));
        }
        return builder.build();
    }
}
