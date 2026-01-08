package com.oplus.aiunit.vision;

import org.json.JSONObject;

/* compiled from: NoiseCryptoConfig.java */
/* loaded from: classes.dex */
public final class skd implements rz4 {

    /* renamed from: a  reason: collision with root package name */
    public final long f9966a;

    public skd(long j) {
        this.f9966a = j;
    }

    @Override // com.oplus.aiunit.vision.rz4
    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("version", this.f9966a);
        return jSONObject;
    }
}
