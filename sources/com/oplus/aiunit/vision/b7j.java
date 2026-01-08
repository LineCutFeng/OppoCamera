package com.oplus.aiunit.vision;

import android.util.Base64;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.EncryptAlgorithmEnum;
import com.allawn.cryptography.entity.EncryptEnum;
import com.allawn.cryptography.exception.BizDataNotFoundException;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.exception.SceneNotFoundException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.util.HashMap;
import java.util.Map;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.json.JSONException;

/* compiled from: RsaDigitalEnvelopeFunction.java */
/* loaded from: classes.dex */
public final class b7j implements ad8 {

    /* renamed from: a  reason: collision with root package name */
    public final a05 f2249a;
    public final s0k b;
    public final Map<String, rz4> c;
    public final Object d = new Object();
    public final Object e = new Object();

    public b7j(a05 a05, s0k s0k, HashMap hashMap) {
        this.f2249a = a05;
        this.b = s0k;
        this.c = hashMap;
    }

    @Override // com.oplus.aiunit.vision.ad8
    public final String a(String str, String str2, byte[] bArr) {
        try {
            ffj e = e(str, str2);
            if (!(e instanceof d7j)) {
                e = c(str, str2);
            }
            if (!this.c.containsKey(str2)) {
                synchronized (this.e) {
                    if (!this.c.containsKey(str2)) {
                        z6j d = d(str, (d7j) e);
                        a0c.a("RsaDigitalEnvelopeFunction", "encrypt start packing digital envelopes, using server public key version " + d.c);
                        this.c.put(str2, d);
                    }
                }
            }
            SecretKey secretKey = ((d7j) e).f;
            EncryptAlgorithmEnum encryptAlgorithmEnum = e.b;
            if (EncryptEnum.AES == encryptAlgorithmEnum.getAlgorithm()) {
                CryptoParameters.b bVar = new CryptoParameters.b();
                bVar.c = CryptoParameters.AlgorithmEnum.getAlgorithm(encryptAlgorithmEnum.getMethod());
                bVar.f476a = bArr;
                bVar.b = secretKey;
                return nj5.d(kw.b(bVar.a()));
            }
            throw new InvalidAlgorithmException(encryptAlgorithmEnum.getAlgorithm().name());
        } catch (InvalidAlgorithmException | InvalidArgumentException | SceneNotFoundException | InvalidKeyException | NoSuchAlgorithmException | InvalidKeySpecException | JSONException e2) {
            throw new EncryptException(e2);
        }
    }

    @Override // com.oplus.aiunit.vision.ad8
    public final byte[] b(String str, String str2, String str3) {
        try {
            mb3 a2 = nj5.a(str);
            byte[] bArr = (byte[]) a2.f7102a;
            byte[] bArr2 = (byte[]) a2.b;
            ffj e = e(str2, str3);
            if (e != null) {
                SecretKey secretKey = ((d7j) e).f;
                EncryptAlgorithmEnum encryptAlgorithmEnum = e.b;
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
        } catch (EncryptException | InvalidAlgorithmException | InvalidArgumentException | SceneNotFoundException | InvalidKeySpecException | JSONException e2) {
            throw new EncryptException(e2);
        }
    }

    public final d7j c(String str, String str2) {
        dfj d = this.f2249a.d(str2);
        a05 a05 = this.f2249a;
        Object obj = c7j.f2673a;
        d7j d7j = new d7j();
        qfj.h(d, d7j);
        EncryptAlgorithmEnum encryptAlgorithmEnum = d.b;
        EncryptEnum algorithm = encryptAlgorithmEnum.getAlgorithm();
        int keyLength = encryptAlgorithmEnum.getKeyLength();
        if (EncryptEnum.AES == algorithm) {
            KeyGenerator instance = KeyGenerator.getInstance("AES");
            instance.init(keyLength);
            d7j.f = instance.generateKey();
            a0c.a("RsaDigitalEnvelopeUtil", "createAndSaveSceneData generate a latest secret key.");
            if (d.e) {
                synchronized (c7j.f2673a) {
                    ffj e = a05.e(str, d.f3249a);
                    if (e != null && !e.b() && (e instanceof d7j)) {
                        d7j = (d7j) e;
                    }
                    a0c.a("RsaDigitalEnvelopeUtil", "createAndSaveSceneData adopt and save to cryptoCore");
                    a05.h(str, d7j);
                }
            }
            synchronized (this.d) {
                ffj d2 = this.b.d(str, str2);
                if (!(d2 instanceof d7j)) {
                    a0c.a("RsaDigitalEnvelopeFunction", "createAndSaveSceneData adopt and save to session");
                    this.b.c(str, d7j);
                    this.c.remove(str2);
                } else {
                    d7j = (d7j) d2;
                }
            }
            return d7j;
        }
        throw new InvalidAlgorithmException(algorithm.name());
    }

    public final z6j d(String str, d7j d7j) {
        a05 a05 = this.f2249a;
        boolean f = a05.f(str);
        y52 y52 = a05.j;
        PublicKey publicKey = null;
        long j = 0;
        if (!f) {
            try {
                if (a05.b(str)) {
                    n6n c = y52.c(str).c();
                    publicKey = c.d.getPublicKey();
                    j = c.e;
                }
            } catch (BizDataNotFoundException unused) {
                a0c.a("RsaDigitalEnvelopeFunction", "createRsaCryptoConfig No valid domain name set.");
            }
            if (publicKey == null) {
                a0c.a("RsaDigitalEnvelopeFunction", "createRsaCryptoConfig missing " + str + " online certificate.");
            }
        }
        if (publicKey == null) {
            y52.a(str);
            if (publicKey == null) {
                a0c.a("RsaDigitalEnvelopeFunction", "createRsaCryptoConfig missing " + str + " hardcoded public key.");
            }
        }
        if (publicKey == null) {
            throw new InvalidKeyException("Missing biz public key.");
        } else if (publicKey.getAlgorithm().equals("RSA")) {
            byte[] a2 = c7j.a(d7j.f, publicKey);
            return new z6j(Base64.encodeToString(a2, 2), d7j.d, j);
        } else {
            throw new InvalidKeyException("Current scene only supports rsa key, not " + publicKey.getAlgorithm() + ". Please specify the correct biz or biz public Key.");
        }
    }

    public final ffj e(String str, String str2) {
        a05 a05 = this.f2249a;
        dfj d = a05.d(str2);
        s0k s0k = this.b;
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
