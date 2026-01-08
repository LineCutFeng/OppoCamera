package com.oplus.aiunit.vision;

import android.util.Base64;
import com.allawn.cryptography.EncryptException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: GroupKeyAuth.java */
/* loaded from: classes.dex */
public final class o99 extends yd1 {

    /* renamed from: a  reason: collision with root package name */
    public final yg9 f7948a = new yg9();

    public static String c(zg9 zg9) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("label", zg9.c);
        jSONObject.put("version", zg9.d);
        xg9 xg9 = new xg9();
        if (!Arrays.equals(zg9.e, xg9.b)) {
            jSONObject.put("info", Base64.encodeToString(zg9.e, 2));
        }
        if (!Arrays.equals(zg9.f, xg9.c)) {
            jSONObject.put("salt", Base64.encodeToString(zg9.f, 2));
        }
        int i = zg9.g;
        if (i != xg9.d) {
            jSONObject.put("l", i);
        }
        if (!zg9.h.equals(xg9.e)) {
            jSONObject.put("hash", zg9.h);
        }
        jSONObject.put("dataDgst", Base64.encodeToString(zg9.b, 2));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("m", jSONObject);
        jSONObject2.put("mac", Base64.encodeToString(zg9.f12987a, 2));
        return jSONObject2.toString();
    }

    @Override // com.oplus.aiunit.vision.yd1
    public final void a(w3a w3a) {
        if (w3a instanceof xg9) {
            xg9 xg9 = (xg9) w3a;
            yg9 yg9 = this.f7948a;
            yg9.f12549a = xg9;
            yg9.b = xg9.f12108a;
            yg9.c = null;
        }
    }

    @Override // com.oplus.aiunit.vision.yd1
    public final String b(String str) {
        try {
            return c(this.f7948a.b(str.getBytes(StandardCharsets.UTF_8)));
        } catch (JSONException e) {
            throw new EncryptException(e);
        }
    }
}
