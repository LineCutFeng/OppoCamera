package com.oplus.aiunit.vision;

import org.json.JSONObject;

/* compiled from: RsaCryptoConfig.java */
/* loaded from: classes.dex */
public final class z6j implements rz4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f12866a;
    public final long b;
    public final long c;

    public z6j(String str, long j, long j2) {
        this.f12866a = str;
        this.b = j;
        this.c = j2;
    }

    @Override // com.oplus.aiunit.vision.rz4
    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protectedKey", this.f12866a);
        jSONObject.put("version", this.b);
        jSONObject.put("certVersion", this.c);
        return jSONObject;
    }
}
