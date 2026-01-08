package com.oplus.aiunit.vision;

import com.allawn.cryptography.teesdk.type.CeMemType;
import com.allawn.cryptography.teesdk.type.CryptoEngCmdType;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* compiled from: MethodBuffer.java */
/* loaded from: classes.dex */
public final class e0d {

    /* renamed from: a  reason: collision with root package name */
    public final CryptoEngCmdType f3498a;
    public int b = 0;
    public byte[] c = null;

    public e0d(CryptoEngCmdType cryptoEngCmdType) {
        this.f3498a = cryptoEngCmdType;
    }

    public static byte[] c(byte[] bArr, byte[] bArr2) {
        if (bArr == null || bArr.length == 0) {
            return bArr2;
        }
        if (bArr2 == null || bArr2.length == 0) {
            return bArr;
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length + bArr2.length);
        System.arraycopy(bArr2, 0, copyOf, bArr.length, bArr2.length);
        return copyOf;
    }

    public static byte[] d(CeMemType ceMemType, byte[] bArr) {
        String str;
        if (ceMemType != null) {
            try {
                if (!j9n.c(bArr)) {
                    byte[] b = j9n.b(ceMemType.getCode());
                    byte[] b2 = j9n.b(bArr.length);
                    if (!j9n.c(b) && !j9n.c(bArr) && !j9n.c(b2)) {
                        return c(c(b, b2), bArr);
                    }
                    a0c.d("MethodBuffer", "getParamBuffer at least one array is empty");
                    return null;
                }
            } catch (Exception e) {
                e.printStackTrace();
                return null;
            }
        }
        StringBuilder sb = new StringBuilder("getParamBuffer methodParamType = ");
        sb.append(ceMemType);
        sb.append(", paramBuffer = ");
        if (bArr == null) {
            str = null;
        } else {
            str = new String(bArr, StandardCharsets.UTF_8);
        }
        sb.append(str);
        a0c.d("MethodBuffer", sb.toString());
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: java.io.DataOutputStream */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x00c5  */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x00e6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:66:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(com.allawn.cryptography.teesdk.type.CeMemType r10, java.lang.String r11) {
        /*
        // Method dump skipped, instructions count: 252
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.e0d.a(com.allawn.cryptography.teesdk.type.CeMemType, java.lang.String):void");
    }

    public final byte[] b() {
        CryptoEngCmdType cryptoEngCmdType = this.f3498a;
        if (cryptoEngCmdType == null) {
            return null;
        }
        byte[] c = c(j9n.b(cryptoEngCmdType.getCode()), j9n.b(10000));
        byte[] b = j9n.b(this.b);
        return c(c(c, b), this.c);
    }
}
