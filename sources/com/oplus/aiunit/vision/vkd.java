package com.oplus.aiunit.vision;

import android.util.Base64;
import com.allawn.cryptography.noiseprotocol.entity.NoiseCipherEnum;
import com.allawn.cryptography.noiseprotocol.entity.NonceModeEnum;
import org.json.JSONObject;

/* compiled from: NoiseSceneData.java */
/* loaded from: classes.dex */
public final class vkd extends ffj {
    public bgo f;

    @Override // com.oplus.aiunit.vision.ffj
    public final JSONObject a() {
        JSONObject a2 = super.a();
        bgo bgo = this.f;
        if (bgo != null) {
            byte[] bArr = ((ob3) bgo.f2363a).b;
            byte[] bArr2 = ((ob3) bgo.b).b;
            if (bArr != null) {
                a2.put("send_k", Base64.encodeToString(bArr, 2));
            }
            if (bArr2 != null) {
                a2.put("recv_k", Base64.encodeToString(bArr2, 2));
            }
        }
        return a2;
    }

    @Override // com.oplus.aiunit.vision.ffj
    public final boolean c(JSONObject jSONObject) {
        super.c(jSONObject);
        NoiseCipherEnum noiseCipherEnum = NoiseCipherEnum.AESGCM;
        NonceModeEnum nonceModeEnum = NonceModeEnum.RANDOM_IV;
        ob3 ob3 = new ob3(noiseCipherEnum, nonceModeEnum);
        ob3 ob32 = new ob3(noiseCipherEnum, nonceModeEnum);
        String optString = jSONObject.optString("send_k");
        String optString2 = jSONObject.optString("recv_k");
        if (optString.equals("") || optString2.equals("")) {
            return false;
        }
        ob3.b = Base64.decode(optString, 2);
        ob3.f7965a = 0;
        ob32.b = Base64.decode(optString2, 2);
        ob32.f7965a = 0;
        this.f = new bgo(ob3, ob32);
        return true;
    }
}
