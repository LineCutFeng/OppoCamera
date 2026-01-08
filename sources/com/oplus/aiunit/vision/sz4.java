package com.oplus.aiunit.vision;

import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: CryptoConfigUtil.java */
/* loaded from: classes.dex */
public final class sz4 {
    public static String a(HashMap hashMap) {
        JSONObject jSONObject = new JSONObject();
        for (String str : hashMap.keySet()) {
            rz4 rz4 = (rz4) hashMap.get(str);
            if (rz4 != null) {
                jSONObject.put(str, rz4.a());
            } else {
                throw new NullPointerException(if3.a("scene(", str, ") not found in cryptoConfigs."));
            }
        }
        return jSONObject.toString();
    }
}
