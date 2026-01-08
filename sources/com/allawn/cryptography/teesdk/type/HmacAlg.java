package com.allawn.cryptography.teesdk.type;

import com.allawn.cryptography.exception.InvalidAlgorithmException;
import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.lda;

/* loaded from: classes.dex */
public enum HmacAlg {
    HMAC_SHA1("sha1", 1),
    HMAC_SHA256("sha256", 2),
    HMAC_SHA384("sha384", 3),
    HMAC_SHA512("sha512", 4);
    
    private final int mCode;
    private final String mName;

    HmacAlg(String str, int i) {
        this.mName = str;
        this.mCode = i;
    }

    public static HmacAlg get(String str) {
        String lowerCase = str.toLowerCase();
        HmacAlg[] values = values();
        for (HmacAlg hmacAlg : values) {
            if (hmacAlg.getName().equals(lowerCase)) {
                return hmacAlg;
            }
        }
        throw new InvalidAlgorithmException(lda.b("Do not support algorithm: ", lowerCase));
    }

    public int getCode() {
        return this.mCode;
    }

    public String getName() {
        return this.mName;
    }

    public static HmacAlg get(int i) {
        HmacAlg[] values = values();
        for (HmacAlg hmacAlg : values) {
            if (hmacAlg.getCode() == i) {
                return hmacAlg;
            }
        }
        throw new InvalidAlgorithmException(bic.a("Do not support algorithm code: ", i));
    }
}
