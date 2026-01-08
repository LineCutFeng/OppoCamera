package com.baidu.mshield.x6.f;

import com.baidu.mshield.b.f.a;
import com.baidu.mshield.b.f.f;
import java.util.Random;

/* compiled from: EncryptUtil.java */
/* loaded from: classes.dex */
public class h {
    public static String a(int i) {
        Random random = new Random();
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < i; i2++) {
            stringBuffer.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
        }
        return stringBuffer.toString();
    }

    public static byte[] b(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0 && (bArr3 = a.b(bArr, bArr2)) != null) {
                    if (bArr3.length > 0) {
                        return bArr3;
                    }
                }
            } catch (Throwable th) {
                f.b(th);
            }
        }
        return bArr3;
    }

    public static byte[] c(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0 && (bArr3 = f.a(bArr, bArr2)) != null) {
                    if (bArr3.length > 0) {
                        return bArr3;
                    }
                }
            } catch (Throwable th) {
                f.b(th);
            }
        }
        return bArr3;
    }

    public static byte[] d(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0 && (bArr3 = f.b(bArr, bArr2)) != null) {
                    if (bArr3.length > 0) {
                        return bArr3;
                    }
                }
            } catch (Throwable th) {
                f.b(th);
            }
        }
        return bArr3;
    }

    public static byte[] a(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = null;
        if (bArr2 != null) {
            try {
                if (bArr2.length > 0 && bArr != null && bArr.length > 0 && (bArr3 = a.a(bArr, bArr2)) != null) {
                    if (bArr3.length > 0) {
                        return bArr3;
                    }
                }
            } catch (Throwable th) {
                f.b(th);
            }
        }
        return bArr3;
    }
}
