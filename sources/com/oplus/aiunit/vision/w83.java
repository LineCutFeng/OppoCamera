package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Base64;
import com.allawn.cryptography.util.cbor.CborException;
import com.allawn.cryptography.util.cbor.CborSimpleValueEnum;
import com.google.common.base.Ascii;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.math.BigInteger;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;

/* compiled from: CborHelper.java */
/* loaded from: classes.dex */
public final class w83 {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f11598a = new byte[32];

    public static z83 a(long j) {
        if (j >= 0) {
            return new g93(j);
        }
        return new y83(BigInteger.valueOf(j), -1);
    }

    public static byte[] b() {
        try {
            KeyGenerator instance = KeyGenerator.getInstance("AES");
            instance.init(256);
            return instance.generateKey().getEncoded();
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static z83 c(Object obj) {
        int i;
        if (obj == null) {
            return new c93(CborSimpleValueEnum.NULL);
        }
        if (obj instanceof z83) {
            return (z83) obj;
        }
        if (obj instanceof Integer) {
            return a((long) ((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            return a(((Long) obj).longValue());
        }
        if (obj instanceof Short) {
            return a((long) ((Short) obj).shortValue());
        }
        if (obj instanceof Float) {
            return new b93(((Float) obj).floatValue());
        }
        if (obj instanceof Double) {
            return new s83(((Double) obj).doubleValue());
        }
        if (obj instanceof byte[]) {
            return new q83((byte[]) obj);
        }
        if (obj instanceof String) {
            return new f93((String) obj);
        }
        if (obj instanceof Boolean) {
            if (((Boolean) obj).booleanValue()) {
                return new c93(CborSimpleValueEnum.TRUE);
            }
            return new c93(CborSimpleValueEnum.FALSE);
        } else if (obj instanceof Map) {
            x83 x83 = new x83();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                x83.c.put(c(entry.getKey()), c(entry.getValue()));
            }
            return x83;
        } else {
            if (obj instanceof Object[]) {
                p83 p83 = new p83();
                for (Object obj2 : (Object[]) obj) {
                    p83.c.add(c(obj2));
                }
                return p83;
            } else if (obj instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) obj;
                if (bigInteger.signum() < 0) {
                    bigInteger = BigInteger.valueOf(-1).subtract(bigInteger).abs();
                    i = 3;
                } else {
                    i = 2;
                }
                byte[] byteArray = bigInteger.toByteArray();
                if (byteArray.length <= 0 || byteArray[0] != 0) {
                    return new q83(byteArray, (long) i);
                }
                byte[] bArr = new byte[byteArray.length - 1];
                System.arraycopy(byteArray, 1, bArr, 0, byteArray.length - 1);
                return new q83(bArr, (long) i);
            } else {
                throw new CborException("Unable to convert java type \"" + obj.getClass().getCanonicalName() + "\" to CborObject");
            }
        }
    }

    public static byte[] d() {
        byte[] bArr = new byte[16];
        new SecureRandom().nextBytes(bArr);
        return bArr;
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        byte[] bytes = str.getBytes();
        int length = bytes.length;
        for (int i = 0; i < length; i++) {
            bytes[i] = (byte) (bytes[i] ^ Ascii.DC2);
        }
        return new String(bytes);
    }

    public static String f(String str, String str2, String str3) {
        String str4 = "";
        if (str3 != null && !str4.equals(str3)) {
            str4 = str3.concat(SysPerformanceCollector.APP_CPU_INFO_SEPARATOR);
        }
        String valueOf = String.valueOf(str);
        String valueOf2 = String.valueOf(str2);
        if (valueOf.equals(valueOf2)) {
            StringBuilder b = zm7.b(str4, "expected: ");
            b.append(g(str, valueOf));
            b.append(" but was: ");
            b.append(g(str2, valueOf2));
            return b.toString();
        }
        return str4 + "expected:<" + valueOf + "> but was:<" + valueOf2 + ">";
    }

    public static String g(String str, String str2) {
        String str3;
        if (str == null) {
            str3 = "null";
        } else {
            str3 = str.getClass().getName();
        }
        return v83.a(str3, "<", str2, ">");
    }

    public static byte[] h(String str, byte[] bArr) {
        byte[] decode = Base64.decode(str, 2);
        try {
            Cipher instance = Cipher.getInstance("RSA/None/OAEPWithSHA-256AndMGF1Padding");
            instance.init(1, (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(decode)));
            return instance.doFinal(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
