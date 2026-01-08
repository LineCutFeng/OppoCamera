package com.oplus.aiunit.vision;

import android.util.Base64;
import org.json.JSONObject;

/* compiled from: CipherInfo.java */
/* loaded from: classes.dex */
public final class nb3 {

    /* renamed from: a  reason: collision with root package name */
    public int f7516a = -1;
    public byte[] b = null;
    public long c = -1;
    public byte[] d = null;

    public static nb3 a(String str) {
        nb3 nb3 = new nb3();
        JSONObject jSONObject = new JSONObject(str);
        int optInt = jSONObject.optInt("nonce", -1);
        String optString = jSONObject.optString("iv");
        long optLong = jSONObject.optLong("time", -1);
        String optString2 = jSONObject.optString("cipher");
        if (optInt != -1) {
            nb3.f7516a = optInt;
        }
        if (!optString.isEmpty()) {
            nb3.b = Base64.decode(optString, 2);
        }
        if (optLong != -1) {
            nb3.c = optLong;
        }
        if (!optString2.isEmpty()) {
            nb3.d = Base64.decode(optString2, 2);
        }
        return nb3;
    }

    public final String b() {
        JSONObject jSONObject = new JSONObject();
        int i = this.f7516a;
        if (i != -1) {
            jSONObject.put("nonce", i);
        }
        byte[] bArr = this.b;
        if (bArr != null) {
            jSONObject.put("iv", Base64.encodeToString(bArr, 2));
        }
        long j = this.c;
        if (j != -1) {
            jSONObject.put("time", j);
        }
        byte[] bArr2 = this.d;
        if (bArr2 != null) {
            jSONObject.put("cipher", Base64.encodeToString(bArr2, 2));
        }
        return jSONObject.toString();
    }
}
