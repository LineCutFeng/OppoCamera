package com.oplus.aiunit.vision;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import java.security.InvalidKeyException;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;

/* compiled from: NoiseNegotiationFunction.java */
/* loaded from: classes.dex */
public final class tkd implements ad8 {

    /* renamed from: a  reason: collision with root package name */
    public final a05 f10392a;
    public final Map<String, bhd> b;
    public final s0k c;
    public final Map<String, rz4> d;
    public final Object e = new Object();
    public final Object f = new Object();

    public tkd(a05 a05, HashMap hashMap, s0k s0k, HashMap hashMap2) {
        this.f10392a = a05;
        this.b = hashMap;
        this.c = s0k;
        this.d = hashMap2;
    }

    @Override // com.oplus.aiunit.vision.ad8
    public final String a(String str, String str2, byte[] bArr) {
        try {
            ffj d = d(str, str2);
            if (!(d instanceof vkd)) {
                d = c(str, str2);
            }
            ob3 ob3 = (ob3) ((vkd) d).f.f2363a;
            if (!this.d.containsKey(str2)) {
                synchronized (this.f) {
                    if (!this.d.containsKey(str2)) {
                        this.d.put(str2, new skd(d.d));
                    }
                }
            }
            return ob3.c(null, bArr).b();
        } catch (InvalidAlgorithmException | InvalidArgumentException | SceneNotFoundException | InvalidKeyException | TimeoutException | JSONException e) {
            throw new EncryptException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.ad8
    public final byte[] b(String str, String str2, String str3) {
        try {
            ffj d = d(str2, str3);
            if (d instanceof vkd) {
                return ((ob3) ((vkd) d).f.b).a(null, nb3.a(str));
            }
            throw new InvalidKeySpecException("The key is not generated scene(" + str3 + ")");
        } catch (SceneNotFoundException | InvalidKeySpecException | JSONException e) {
            throw new EncryptException(e);
        }
    }

    public final vkd c(String str, String str2) {
        vkd vkd;
        synchronized (this.e) {
            ffj d = this.c.d(str, str2);
            if (!(d instanceof vkd)) {
                vkd = xkd.d(this.f10392a, str, str2, this.b.get(str2));
                a0c.a("NoiseNegotiationFunction", "createAndSaveSceneData adopt and save to session");
                this.c.c(str, vkd);
                this.d.remove(str2);
            } else {
                vkd = (vkd) d;
            }
        }
        return vkd;
    }

    public final ffj d(String str, String str2) {
        a05 a05 = this.f10392a;
        dfj d = a05.d(str2);
        s0k s0k = this.c;
        ffj d2 = s0k.d(str, str2);
        if (d2 != null || !d.e) {
            return d2;
        }
        ffj e = a05.e(str, str2);
        if (e == null || e.b()) {
            return null;
        }
        s0k.c(str, e);
        return e;
    }
}
