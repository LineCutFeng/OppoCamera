package com.oplus.aiunit.vision;

import android.util.Log;
import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.exception.InvalidArgumentException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: HmacUtil.java */
/* loaded from: classes.dex */
public final class pz9 {
    public static void a(int i, String str, String str2) {
        if (i >= 3) {
            String concat = "OcrClient.".concat(str);
            if (i == 2) {
                Log.v(concat, str2);
            } else if (i == 3) {
                Log.d(concat, str2);
            } else if (i == 4) {
                Log.i(concat, str2);
            } else if (i == 5) {
                Log.w(concat, str2);
            } else if (i == 6) {
                Log.e(concat, str2);
            }
        }
    }

    public static final nn4 b(ra7 ra7, co4 co4) {
        Intrinsics.checkNotNullParameter(ra7, "<this>");
        Intrinsics.checkNotNullParameter(co4, "type");
        nn4 e = e(ra7, co4);
        if (e != null) {
            return e;
        }
        String name = ra7.getName();
        throw new NullPointerException("Entity('" + name + "') have no component of type '" + co4 + "', check your query condition!");
    }

    public static final nn4 c(ra7 ra7, co4 co4) {
        Intrinsics.checkNotNullParameter(ra7, "<this>");
        Intrinsics.checkNotNullParameter(co4, "type");
        return e(ra7, co4);
    }

    public static void d(String str, Exception exc) {
        a(6, "OcrClient", str + ": " + exc);
    }

    public static final nn4 e(ra7 ra7, co4 co4) {
        x44 x44;
        nn4<?> nn4;
        Intrinsics.checkNotNullParameter(ra7, "<this>");
        Intrinsics.checkNotNullParameter(co4, "type");
        if (ra7 instanceof x44) {
            x44 = (x44) ra7;
        } else {
            x44 = null;
        }
        if (x44 == null) {
            return null;
        }
        x44 x442 = (x44) ra7;
        x442.f11964a.getClass();
        Intrinsics.checkNotNullParameter(x442, "<this>");
        Intrinsics.checkNotNullParameter(co4, "type");
        nn4<?> nn42 = x442.b.d.get(co4);
        if (nn42 instanceof nn4) {
            nn4 = nn42;
        } else {
            nn4 = null;
        }
        if (nn4 instanceof nn4) {
            return nn4;
        }
        return null;
    }

    public static byte[] f(byte[] bArr, byte[] bArr2) {
        if (bArr2 != null) {
            try {
                if (bArr2.length != 0) {
                    Mac instance = Mac.getInstance("HmacSHA256");
                    instance.init(new SecretKeySpec(bArr2, "HmacSHA256"));
                    return instance.doFinal(bArr);
                }
            } catch (InvalidArgumentException | InvalidKeyException | NoSuchAlgorithmException e) {
                throw new EncryptException(e);
            }
        }
        throw new InvalidArgumentException("key is null or empty");
    }
}
