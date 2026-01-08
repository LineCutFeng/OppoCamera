package com.oplus.aiunit.vision;

import android.util.Base64;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* compiled from: RsaSceneData.java */
/* loaded from: classes.dex */
public final class d7j extends ffj {
    public SecretKey f;

    @Override // com.oplus.aiunit.vision.ffj
    public final JSONObject a() {
        JSONObject a2 = super.a();
        SecretKey secretKey = this.f;
        if (secretKey != null) {
            a2.put("encryptKey", Base64.encodeToString(secretKey.getEncoded(), 2));
        }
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
        return true;
    }
}
