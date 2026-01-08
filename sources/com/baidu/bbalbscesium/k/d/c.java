package com.baidu.bbalbscesium.k.d;

import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.if3;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Locale;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.OAEPParameterSpec;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* loaded from: classes.dex */
public final class c {
    private static final byte[] j = new byte[0];
    private static final int k = 1;
    private static final int l = 2;
    private static final int m = 3;
    private static final int n = 4;
    private static final String o = "NoPadding";
    public static final String p = "PKCS1Padding";
    private static final String q = "OAEP";

    /* renamed from: a  reason: collision with root package name */
    private int f535a;
    private f c;
    private byte[] e;
    private int f;
    private int g;
    private d h;
    private OAEPParameterSpec d = null;
    private String i = MessageDigestAlgorithms.SHA_1;
    private String b = p;

    public void a(int i, d dVar, SecureRandom secureRandom) {
        try {
            a(i, dVar, secureRandom, null);
        } catch (InvalidAlgorithmParameterException e) {
            InvalidKeyException invalidKeyException = new InvalidKeyException("Wrong parameters");
            invalidKeyException.initCause(e);
            throw invalidKeyException;
        }
    }

    public void b(String str) {
        String str2 = o;
        if (!str.equalsIgnoreCase(str2)) {
            str2 = p;
            if (!str.equalsIgnoreCase(str2)) {
                String lowerCase = str.toLowerCase(Locale.ENGLISH);
                if (lowerCase.equals("oaeppadding")) {
                    this.b = q;
                    return;
                } else if (!lowerCase.startsWith("oaepwith") || !lowerCase.endsWith("andmgf1padding")) {
                    throw new NoSuchPaddingException(if3.a("Padding ", str, " not supported"));
                } else {
                    this.b = q;
                    this.i = str.substring(8, str.length() - 14);
                    throw new NoSuchPaddingException("MessageDigest not available for ".concat(str));
                }
            }
        }
        this.b = str2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0021  */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00bb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(int r8, com.baidu.bbalbscesium.k.d.d r9, java.security.SecureRandom r10, java.security.spec.AlgorithmParameterSpec r11) {
        /*
            r7 = this;
            r0 = 0
            r1 = 3
            r2 = 2
            r3 = 4
            r4 = 1
            if (r8 == r4) goto L_0x001c
            if (r8 == r2) goto L_0x001a
            if (r8 == r1) goto L_0x001c
            if (r8 != r3) goto L_0x000e
            goto L_0x001a
        L_0x000e:
            java.security.InvalidKeyException r7 = new java.security.InvalidKeyException
            java.lang.String r9 = "Unknown mode: "
            java.lang.String r8 = com.oplus.aiunit.vision.bic.a(r9, r8)
            r7.<init>(r8)
            throw r7
        L_0x001a:
            r8 = r0
            goto L_0x001d
        L_0x001c:
            r8 = r4
        L_0x001d:
            boolean r5 = r9 instanceof com.baidu.bbalbscesium.k.d.d
            if (r5 == 0) goto L_0x00bb
            if (r8 == 0) goto L_0x0025
            r5 = r4
            goto L_0x0026
        L_0x0025:
            r5 = r3
        L_0x0026:
            r7.f535a = r5
            r7.h = r9
            java.math.BigInteger r9 = r9.a()
            int r9 = com.baidu.bbalbscesium.k.d.b.a(r9)
            r7.g = r9
            r7.f = r0
            java.lang.String r0 = r7.b
            java.lang.String r5 = "NoPadding"
            java.lang.String r6 = "Parameters not supported"
            if (r0 != r5) goto L_0x0051
            if (r11 != 0) goto L_0x004b
            com.baidu.bbalbscesium.k.d.f r8 = com.baidu.bbalbscesium.k.d.f.a(r1, r9, r10)
            r7.c = r8
            byte[] r8 = new byte[r9]
            r7.e = r8
            goto L_0x00b2
        L_0x004b:
            java.security.InvalidAlgorithmParameterException r7 = new java.security.InvalidAlgorithmParameterException
            r7.<init>(r6)
            throw r7
        L_0x0051:
            java.lang.String r5 = "PKCS1Padding"
            if (r0 != r5) goto L_0x0079
            if (r11 != 0) goto L_0x0073
            int r11 = r7.f535a
            if (r11 > r2) goto L_0x005c
            goto L_0x005d
        L_0x005c:
            r2 = r4
        L_0x005d:
            com.baidu.bbalbscesium.k.d.f r10 = com.baidu.bbalbscesium.k.d.f.a(r2, r9, r10)
            r7.c = r10
            if (r8 == 0) goto L_0x006e
            int r8 = r10.a()
            byte[] r8 = new byte[r8]
            r7.e = r8
            goto L_0x00b2
        L_0x006e:
            byte[] r8 = new byte[r9]
            r7.e = r8
            goto L_0x00b2
        L_0x0073:
            java.security.InvalidAlgorithmParameterException r7 = new java.security.InvalidAlgorithmParameterException
            r7.<init>(r6)
            throw r7
        L_0x0079:
            int r0 = r7.f535a
            if (r0 == r1) goto L_0x00b3
            if (r0 == r3) goto L_0x00b3
            if (r11 == 0) goto L_0x0090
            boolean r0 = r11 instanceof javax.crypto.spec.OAEPParameterSpec
            if (r0 == 0) goto L_0x0088
            javax.crypto.spec.OAEPParameterSpec r11 = (javax.crypto.spec.OAEPParameterSpec) r11
            goto L_0x009d
        L_0x0088:
            java.security.InvalidAlgorithmParameterException r7 = new java.security.InvalidAlgorithmParameterException
            java.lang.String r8 = "Wrong Parameters for OAEP Padding"
            r7.<init>(r8)
            throw r7
        L_0x0090:
            javax.crypto.spec.OAEPParameterSpec r11 = new javax.crypto.spec.OAEPParameterSpec
            java.lang.String r0 = r7.i
            java.security.spec.MGF1ParameterSpec r1 = java.security.spec.MGF1ParameterSpec.SHA1
            javax.crypto.spec.PSource$PSpecified r2 = javax.crypto.spec.PSource.PSpecified.DEFAULT
            java.lang.String r4 = "MGF1"
            r11.<init>(r0, r4, r1, r2)
        L_0x009d:
            com.baidu.bbalbscesium.k.d.f r10 = com.baidu.bbalbscesium.k.d.f.a(r3, r9, r10, r11)
            r7.c = r10
            if (r8 == 0) goto L_0x00ae
            int r8 = r10.a()
            byte[] r8 = new byte[r8]
            r7.e = r8
            goto L_0x00b2
        L_0x00ae:
            byte[] r8 = new byte[r9]
            r7.e = r8
        L_0x00b2:
            return
        L_0x00b3:
            java.security.InvalidKeyException r7 = new java.security.InvalidKeyException
            java.lang.String r8 = "OAEP cannot be used to sign or verify signatures"
            r7.<init>(r8)
            throw r7
        L_0x00bb:
            java.security.InvalidKeyException r7 = new java.security.InvalidKeyException
            java.lang.String r8 = "only support helios key"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.bbalbscesium.k.d.c.a(int, com.baidu.bbalbscesium.k.d.d, java.security.SecureRandom, java.security.spec.AlgorithmParameterSpec):void");
    }

    public void a(String str) {
        if (!str.equalsIgnoreCase("ECB")) {
            throw new NoSuchAlgorithmException("Unsupported mode ".concat(str));
        }
    }

    private byte[] a() {
        int i = this.f;
        byte[] bArr = this.e;
        if (i <= bArr.length) {
            try {
                int i2 = this.f535a;
                if (i2 == 1) {
                    return b.a(this.c.a(bArr, 0, i), this.h);
                }
                if (i2 == 2) {
                    throw new UnsupportedOperationException("only verify supported");
                } else if (i2 == 3) {
                    throw new UnsupportedOperationException("only verify supported");
                } else if (i2 == 4) {
                    return this.c.d(b.a(b.a(bArr, 0, i), this.h));
                } else {
                    throw new AssertionError("Internal error");
                }
            } finally {
                this.f = 0;
            }
        } else {
            throw new IllegalBlockSizeException(cic.a(new StringBuilder("Data must not be longer than "), this.e.length, " bytes"));
        }
    }

    private void b(byte[] bArr, int i, int i2) {
        int i3;
        if (i2 != 0 && bArr != null) {
            int i4 = this.f;
            int i5 = i4 + i2;
            byte[] bArr2 = this.e;
            if (i5 > bArr2.length) {
                i3 = bArr2.length + 1;
            } else {
                System.arraycopy(bArr, i, bArr2, i4, i2);
                i3 = this.f + i2;
            }
            this.f = i3;
        }
    }

    public byte[] a(byte[] bArr, int i, int i2) {
        b(bArr, i, i2);
        return a();
    }
}
