package com.oplus.aiunit.vision;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.digitalenvelope.entity.DigitalEnvelopeCipherEnum;
import com.allawn.cryptography.digitalenvelope.entity.EciesCurveEnum;
import com.allawn.cryptography.digitalenvelope.entity.EciesKDFEnum;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.entity.EncryptEnum;
import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONException;

/* compiled from: EciesDigitalEnvelope.java */
/* loaded from: classes.dex */
public final class t06 {
    public final DigitalEnvelopeCipherEnum c;
    public PublicKey e;

    /* renamed from: a  reason: collision with root package name */
    public final EciesCurveEnum f10161a = EciesCurveEnum.NIST_P;
    public final EciesKDFEnum b = EciesKDFEnum.HKDF256;
    public SecretKeySpec d = null;

    public t06(DigitalEnvelopeCipherEnum digitalEnvelopeCipherEnum) {
        this.c = digitalEnvelopeCipherEnum;
    }

    public final String a(byte[] bArr) {
        DigitalEnvelopeCipherEnum digitalEnvelopeCipherEnum = this.c;
        try {
            v06 v06 = new v06();
            this.d = u06.a(this.f10161a, this.b, this.e, null, digitalEnvelopeCipherEnum.getKeyLen(), v06);
            if (EncryptEnum.AES == digitalEnvelopeCipherEnum.getKeyType()) {
                CryptoParameters.b bVar = new CryptoParameters.b();
                bVar.c = digitalEnvelopeCipherEnum.getAlgorithm();
                bVar.f476a = bArr;
                bVar.b = this.d;
                bVar.e = null;
                return u06.b(this.b, v06, kw.b(bVar.a()));
            }
            throw new InvalidAlgorithmException(digitalEnvelopeCipherEnum.getKeyType().name());
        } catch (InvalidAlgorithmException | InvalidArgumentException | InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | JSONException e) {
            throw new EncryptException(e);
        }
    }
}
