package com.oplus.aiunit.vision;

import android.util.Base64;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.digitalenvelope.entity.EciesCurveEnum;
import com.allawn.cryptography.digitalenvelope.entity.EciesKDFEnum;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.EncryptAlgorithmEnum;
import com.allawn.cryptography.entity.EncryptEnum;
import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.SecretKey;
import org.json.JSONException;

/* compiled from: EccDigitalEnvelopeFunction.java */
/* loaded from: classes.dex */
public final class q06 implements ad8 {

    /* renamed from: a  reason: collision with root package name */
    public final a05 f8767a;
    public final Map<String, bhd> b;
    public final s0k c;
    public final Map<String, rz4> d;
    public final Object e = new Object();
    public final Object f = new Object();

    public q06(a05 a05, HashMap hashMap, s0k s0k, HashMap hashMap2) {
        this.f8767a = a05;
        this.b = hashMap;
        this.c = s0k;
        this.d = hashMap2;
    }

    @Override // com.oplus.aiunit.vision.ad8
    public final String a(String str, String str2, byte[] bArr) {
        try {
            ffj d = d(str, str2);
            if (!(d instanceof x06)) {
                d = c(str, str2);
            }
            SecretKey secretKey = ((x06) d).f;
            EncryptAlgorithmEnum encryptAlgorithmEnum = d.b;
            if (EncryptEnum.AES == encryptAlgorithmEnum.getAlgorithm()) {
                CryptoParameters.b bVar = new CryptoParameters.b();
                bVar.c = CryptoParameters.AlgorithmEnum.getAlgorithm(encryptAlgorithmEnum.getMethod());
                bVar.f476a = bArr;
                bVar.b = secretKey;
                String d2 = nj5.d(kw.b(bVar.a()));
                if (!this.d.containsKey(str2)) {
                    synchronized (this.f) {
                        if (!this.d.containsKey(str2)) {
                            v06 v06 = ((x06) d).g;
                            String encodeToString = Base64.encodeToString(v06.f11049a, 2);
                            long j = d.d;
                            long j2 = ((x06) d).h;
                            a0c.a("EccDigitalEnvelopeFunction", "encrypt start packing digital envelopes, using server public key version " + j2);
                            this.d.put(str2, new s06(encodeToString, j, j2, v06.b, v06.c));
                        }
                    }
                }
                return d2;
            }
            throw new InvalidAlgorithmException(encryptAlgorithmEnum.getAlgorithm().name());
        } catch (InvalidAlgorithmException | InvalidArgumentException | SceneNotFoundException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | InvalidKeySpecException | JSONException e) {
            throw new EncryptException(e);
        }
    }

    @Override // com.oplus.aiunit.vision.ad8
    public final byte[] b(String str, String str2, String str3) {
        try {
            mb3 a2 = nj5.a(str);
            byte[] bArr = (byte[]) a2.f7102a;
            byte[] bArr2 = (byte[]) a2.b;
            ffj d = d(str2, str3);
            if (d != null) {
                SecretKey secretKey = ((x06) d).f;
                EncryptAlgorithmEnum encryptAlgorithmEnum = d.b;
                if (EncryptEnum.AES == encryptAlgorithmEnum.getAlgorithm()) {
                    CryptoParameters.b bVar = new CryptoParameters.b();
                    bVar.c = CryptoParameters.AlgorithmEnum.getAlgorithm(encryptAlgorithmEnum.getMethod());
                    bVar.f476a = bArr;
                    bVar.b = secretKey;
                    bVar.d = bArr2;
                    return kw.a(bVar.a());
                }
                throw new InvalidAlgorithmException(encryptAlgorithmEnum.getAlgorithm().name());
            }
            throw new InvalidKeySpecException("The key is not generated or the key has expired in scene(" + str3 + ")");
        } catch (EncryptException | InvalidAlgorithmException | InvalidArgumentException | SceneNotFoundException | InvalidKeySpecException | JSONException e) {
            throw new EncryptException(e);
        }
    }

    public final x06 c(String str, String str2) {
        dfj d = this.f8767a.d(str2);
        bhd bhd = this.b.get(str2);
        a05 a05 = this.f8767a;
        Object obj = u06.f10598a;
        PublicKey publicKey = null;
        long j = 0;
        if (!a05.f(str)) {
            try {
                if (a05.b(str)) {
                    n6n c = a05.j.c(str).c();
                    publicKey = c.d.getPublicKey();
                    j = c.e;
                }
            } catch (BizDataNotFoundException unused) {
                a0c.a("EciesDigitalEnvelopeUtil", "createAndSaveSceneData no valid domain name set");
            }
            if (publicKey == null) {
                a0c.a("EciesDigitalEnvelopeUtil", "createAndSaveSceneData missing " + str + " online certificate");
            }
        }
        if (publicKey == null) {
            a05.j.a(str);
            if (publicKey == null) {
                a0c.a("EciesDigitalEnvelopeUtil", "createAndSaveSceneData missing " + str + " hardcoded public key");
            }
        }
        if (bhd == null || (bhd instanceof w06)) {
            w06 w06 = (w06) bhd;
            if (publicKey == null) {
                throw new InvalidKeyException("Missing biz public key.");
            } else if (publicKey.getAlgorithm().equals("EC")) {
                x06 x06 = new x06();
                qfj.h(d, x06);
                v06 v06 = new v06();
                x06.f = u06.a(EciesCurveEnum.NIST_P, EciesKDFEnum.HKDF256, publicKey, w06, d.b.getKeyLength() / 8, v06);
                x06.g = v06;
                x06.h = j;
                a0c.a("EciesDigitalEnvelopeUtil", "createAndSaveSceneData negotiate a latest secret key");
                if (d.e) {
                    synchronized (u06.f10598a) {
                        ffj e = a05.e(str, d.f3249a);
                        if (e != null && !e.b() && (e instanceof x06)) {
                            x06 = (x06) e;
                        }
                        a05.h(str, x06);
                        a0c.a("EciesDigitalEnvelopeUtil", "createAndSaveSceneData adopt and save to cryptoCore");
                    }
                }
                synchronized (this.e) {
                    ffj d2 = this.c.d(str, str2);
                    if (!(d2 instanceof x06)) {
                        a0c.a("EccDigitalEnvelopeFunction", "createAndSaveSceneData adopt and save to session");
                        this.c.c(str, x06);
                        this.d.remove(str2);
                    } else {
                        x06 = (x06) d2;
                    }
                }
                return x06;
            } else {
                throw new InvalidKeyException("Current scene only supports EC key, not " + publicKey.getAlgorithm() + ". Please specify the correct biz or biz public key.");
            }
        } else {
            throw new InvalidArgumentException("Negotiation parameters only support type EciesNegotiationParam");
        }
    }

    public final ffj d(String str, String str2) {
        a05 a05 = this.f8767a;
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
