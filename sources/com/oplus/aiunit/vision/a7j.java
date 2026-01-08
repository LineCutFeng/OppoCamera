package com.oplus.aiunit.vision;

import android.util.Base64;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.digitalenvelope.entity.DigitalEnvelopeCipherEnum;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.EncryptEnum;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: RsaDigitalEnvelope.java */
/* loaded from: classes.dex */
public final class a7j {

    /* renamed from: a  reason: collision with root package name */
    public final DigitalEnvelopeCipherEnum f1818a;
    public SecretKey b = null;
    public PublicKey c;

    public a7j(DigitalEnvelopeCipherEnum digitalEnvelopeCipherEnum) {
        this.f1818a = digitalEnvelopeCipherEnum;
    }

    public final String a(byte[] bArr) {
        DigitalEnvelopeCipherEnum digitalEnvelopeCipherEnum = this.f1818a;
        try {
            EncryptEnum keyType = digitalEnvelopeCipherEnum.getKeyType();
            int keyLen = digitalEnvelopeCipherEnum.getKeyLen() * 8;
            Object obj = c7j.f2673a;
            EncryptEnum encryptEnum = EncryptEnum.AES;
            if (encryptEnum == keyType) {
                KeyGenerator instance = KeyGenerator.getInstance("AES");
                instance.init(keyLen);
                this.b = instance.generateKey();
                if (encryptEnum == digitalEnvelopeCipherEnum.getKeyType()) {
                    CryptoParameters.b bVar = new CryptoParameters.b();
                    bVar.c = digitalEnvelopeCipherEnum.getAlgorithm();
                    bVar.f476a = bArr;
                    bVar.b = this.b;
                    bVar.e = null;
                    mb3 b = kw.b(bVar.a());
                    byte[] a2 = c7j.a(this.b, this.c);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("protectedKey", Base64.encodeToString(a2, 2));
                    jSONObject.put("cipherInfo", new JSONObject(nj5.d(b)));
                    return jSONObject.toString();
                }
                throw new InvalidAlgorithmException(digitalEnvelopeCipherEnum.getKeyType().name());
            }
            throw new InvalidAlgorithmException(keyType.name());
        } catch (InvalidAlgorithmException | InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException | JSONException e) {
            throw new EncryptException(e);
        }
    }
}
