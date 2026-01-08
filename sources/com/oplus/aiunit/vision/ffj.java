package com.oplus.aiunit.vision;

import com.allawn.cryptography.entity.EncryptAlgorithmEnum;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SceneData.java */
/* loaded from: classes.dex */
public abstract class ffj {

    /* renamed from: a  reason: collision with root package name */
    public String f4115a;
    public EncryptAlgorithmEnum b;
    public long c;
    public long d;
    public long e;

    public JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("scene", this.f4115a);
        EncryptAlgorithmEnum encryptAlgorithmEnum = this.b;
        if (encryptAlgorithmEnum != null) {
            jSONObject.put("encrypt_alg", encryptAlgorithmEnum.name());
        }
        jSONObject.put("version", this.d);
        return jSONObject;
    }

    public final boolean b() {
        if (System.currentTimeMillis() > this.e) {
            return true;
        }
        return false;
    }

    public boolean c(JSONObject jSONObject) {
        try {
            this.f4115a = jSONObject.getString("scene");
            String optString = jSONObject.optString("encrypt_alg");
            if (!optString.equals("")) {
                this.b = EncryptAlgorithmEnum.getType(optString);
            }
            this.d = jSONObject.getLong("version");
            return true;
        } catch (JSONException e) {
            a0c.b("SceneData", "restore error. " + e);
            return false;
        }
    }
}
