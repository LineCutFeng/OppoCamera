package com.oplus.aiunit.vision;

import android.util.Base64;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* compiled from: EciesSceneData.java */
/* loaded from: classes.dex */
public final class x06 extends ffj {
    public SecretKey f;
    public v06 g;
    public long h;

    @Override // com.oplus.aiunit.vision.ffj
    public final JSONObject a() {
        JSONObject a2 = super.a();
        SecretKey secretKey = this.f;
        if (secretKey != null) {
            a2.put("encryptKey", Base64.encodeToString(secretKey.getEncoded(), 2));
        }
        v06 v06 = this.g;
        if (v06 != null) {
            JSONObject jSONObject = new JSONObject();
            byte[] bArr = v06.f11049a;
            if (bArr != null) {
                jSONObject.put("t_pub", Base64.encodeToString(bArr, 2));
            }
            byte[] bArr2 = v06.b;
            if (bArr2 != null) {
                jSONObject.put("salt", Base64.encodeToString(bArr2, 2));
            }
            byte[] bArr3 = v06.c;
            if (bArr3 != null) {
                jSONObject.put("info", Base64.encodeToString(bArr3, 2));
            }
            a2.put("ec_info", jSONObject);
        }
        a2.put("cert_version", this.h);
        return a2;
    }

    @Override // com.oplus.aiunit.vision.ffj
    public final boolean c(JSONObject jSONObject) {
        super.c(jSONObject);
        String optString = jSONObject.optString("encryptKey");
        if (optString.equals("")) {
            return false;
        }
        this.f = new SecretKeySpec(Base64.decode(optString, 2), "AES");
        long optLong = jSONObject.optLong("cert_version", 0);
        if (optLong == 0) {
            return false;
        }
        this.h = optLong;
        JSONObject optJSONObject = jSONObject.optJSONObject("ec_info");
        if (optJSONObject == null) {
            return false;
        }
        v06 v06 = new v06();
        this.g = v06;
        String optString2 = optJSONObject.optString("t_pub");
        if (optString2.equals("")) {
            return false;
        }
        v06.f11049a = Base64.decode(optString2, 2);
        String optString3 = optJSONObject.optString("salt");
        if (!optString3.equals("")) {
            v06.b = Base64.decode(optString3, 2);
        }
        String optString4 = optJSONObject.optString("info");
        if (!optString4.equals("")) {
            v06.c = Base64.decode(optString4, 2);
        }
        return true;
    }
}
