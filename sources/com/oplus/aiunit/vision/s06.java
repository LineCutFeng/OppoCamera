package com.oplus.aiunit.vision;

import android.util.Base64;
import org.json.JSONObject;

/* compiled from: EciesCryptoConfig.java */
/* loaded from: classes.dex */
public final class s06 implements rz4 {

    /* renamed from: a  reason: collision with root package name */
    public final String f9708a;
    public final long b;
    public final long c;
    public final byte[] d;
    public final byte[] e;

    public s06(String str, long j, long j2, byte[] bArr, byte[] bArr2) {
        this.f9708a = str;
        this.b = j;
        this.c = j2;
        this.d = bArr;
        this.e = bArr2;
    }

    @Override // com.oplus.aiunit.vision.rz4
    public final JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tmpPublicKey", this.f9708a);
        jSONObject.put("version", this.b);
        jSONObject.put("certVersion", this.c);
        byte[] bArr = this.d;
        if (bArr != null) {
            jSONObject.put("salt", Base64.encodeToString(bArr, 2));
        }
        byte[] bArr2 = this.e;
        if (bArr2 != null) {
            jSONObject.put("info", Base64.encodeToString(bArr2, 2));
        }
        return jSONObject;
    }
}
