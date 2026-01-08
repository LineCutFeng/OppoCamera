package com.oplus.aiunit.vision;

import java.util.Map;
import okhttp3.Headers;
import okhttp3.Request;

/* compiled from: PostOkhttpRequest.java */
/* loaded from: classes9.dex */
public final class qkh extends ns1<Object> {
    @Override // com.oplus.aiunit.vision.ns1
    public final Request a() {
        Request.Builder post = new Request.Builder().tag(this.d).url(this.f7739a).post(((os1) this.b).a());
        Map<String, String> map = this.c;
        if (map != null && map.size() > 0) {
            post.headers(Headers.of(map));
        }
        return post.build();
    }
}
