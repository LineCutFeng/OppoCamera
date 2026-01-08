package com.oplus.aiunit.vision;

import java.util.HashMap;
import java.util.Map;
import okhttp3.FormBody;

/* compiled from: FormRequestParam.java */
/* loaded from: classes9.dex */
public final class w48 extends os1<Map<String, Object>> {
    public w48() {
        throw null;
    }

    public w48(HashMap hashMap) {
        super(hashMap, null);
    }

    @Override // com.oplus.aiunit.vision.os1
    public final pui a() {
        FormBody.Builder builder = new FormBody.Builder();
        Map map = (Map) this.f10521a;
        if (map != null && map.size() > 0) {
            for (Map.Entry entry : map.entrySet()) {
                builder.add((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return new pui(builder.build(), this.b);
    }
}
