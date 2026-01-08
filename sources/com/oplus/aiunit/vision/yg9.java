package com.oplus.aiunit.vision;

import android.util.Base64;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.teesdk.TAInterfaceException;
import com.allawn.cryptography.teesdk.type.HmacAlg;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: GukManager.java */
/* loaded from: classes.dex */
public final class yg9 {

    /* renamed from: a  reason: collision with root package name */
    public xg9 f12549a;
    public String b;
    public String c = null;

    public yg9() {
        CryptoParameters.AlgorithmEnum algorithmEnum = CryptoParameters.AlgorithmEnum.AES_GCM_NoPadding;
        xg9 xg9 = new xg9();
        this.f12549a = xg9;
        this.b = xg9.f12108a;
    }

    public static String a(String str, xg9 xg9) {
        try {
            return b05.c(str, xg9.c, xg9.b, xg9.d, HmacAlg.get(xg9.e));
        } catch (TAInterfaceException unused) {
            throw new TAInterfaceException("The current phone version does not support 'group key' function.");
        }
    }

    public final zg9 b(byte[] bArr) {
        try {
            JSONObject jSONObject = new JSONObject(a(this.b, this.f12549a));
            String string = jSONObject.getString("okm");
            this.c = jSONObject.getString("version");
            byte[] g = tt0.g(bArr);
            byte[] f = pz9.f(g, Base64.decode(string, 2));
            zg9 zg9 = new zg9();
            zg9.f12987a = f;
            zg9.b = g;
            zg9.c = this.b;
            zg9.d = this.c;
            xg9 xg9 = this.f12549a;
            zg9.e = xg9.b;
            zg9.f = xg9.c;
            zg9.g = xg9.d;
            zg9.h = xg9.e;
            return zg9;
        } catch (InvalidAlgorithmException | TAInterfaceException | NoSuchAlgorithmException | JSONException e) {
            throw new EncryptException(e);
        }
    }
}
