package com.oplus.aiunit.vision;

import android.util.Base64;
import com.allawn.cryptography.digitalenvelope.entity.EciesCurveEnum;
import com.allawn.cryptography.digitalenvelope.entity.EciesKDFEnum;
import java.nio.charset.StandardCharsets;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.security.interfaces.ECPublicKey;
import java.security.spec.ECParameterSpec;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* compiled from: EciesDigitalEnvelopeUtil.java */
/* loaded from: classes.dex */
public final class u06 {

    /* renamed from: a  reason: collision with root package name */
    public static final Object f10598a = new Object();

    public static SecretKeySpec a(EciesCurveEnum eciesCurveEnum, EciesKDFEnum eciesKDFEnum, PublicKey publicKey, w06 w06, int i, v06 v06) {
        boolean z;
        byte[] bArr;
        if (publicKey instanceof ECPublicKey) {
            ECParameterSpec params = ((ECPublicKey) publicKey).getParams();
            EciesCurveEnum eciesCurveEnum2 = EciesCurveEnum.NIST_P;
            if (eciesCurveEnum == eciesCurveEnum2) {
                KeyPairGenerator instance = KeyPairGenerator.getInstance("EC");
                instance.initialize(params, new SecureRandom());
                KeyPair generateKeyPair = instance.generateKeyPair();
                PublicKey publicKey2 = generateKeyPair.getPublic();
                PrivateKey privateKey = generateKeyPair.getPrivate();
                v06.f11049a = publicKey2.getEncoded();
                if (eciesCurveEnum == eciesCurveEnum2) {
                    byte[] a2 = r06.a(privateKey, publicKey);
                    if (eciesKDFEnum == EciesKDFEnum.HKDF256) {
                        if (w06 != null) {
                            bArr = w06.b;
                            z = w06.f11504a;
                        } else {
                            bArr = null;
                            z = false;
                        }
                        byte[] bArr2 = new byte[32];
                        if (z) {
                            new SecureRandom().nextBytes(bArr2);
                        } else {
                            Arrays.fill(bArr2, (byte) 0);
                        }
                        if (z) {
                            v06.b = bArr2;
                        }
                        if (bArr != null) {
                            v06.c = bArr;
                        }
                        byte[] bytes = "".getBytes(StandardCharsets.UTF_8);
                        if (bArr == null) {
                            bArr = bytes;
                        }
                        return tr4.d(jz9.d(a2, bArr2, bArr, i));
                    }
                    throw new InvalidAlgorithmParameterException("Unsupported " + eciesKDFEnum);
                }
                throw new InvalidAlgorithmParameterException("Unsupported " + eciesCurveEnum);
            }
            throw new InvalidAlgorithmParameterException("Unsupported " + eciesCurveEnum);
        }
        throw new InvalidKeyException("Only supports 'ECPublicKey' type, not '".concat(publicKey.getClass().getName()));
    }

    public static String b(EciesKDFEnum eciesKDFEnum, v06 v06, mb3 mb3) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("tmpPublicKey", Base64.encodeToString(v06.f11049a, 2));
        if (eciesKDFEnum == EciesKDFEnum.HKDF256) {
            byte[] bArr = v06.b;
            if (bArr != null) {
                jSONObject.put("salt", Base64.encodeToString(bArr, 2));
            }
            byte[] bArr2 = v06.c;
            if (bArr2 != null) {
                jSONObject.put("info", Base64.encodeToString(bArr2, 2));
            }
            jSONObject.put("cipherInfo", new JSONObject(nj5.d(mb3)));
            return jSONObject.toString();
        }
        throw new InvalidAlgorithmParameterException("Unsupported " + eciesKDFEnum);
    }
}
