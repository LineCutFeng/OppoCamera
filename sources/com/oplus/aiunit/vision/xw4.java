package com.oplus.aiunit.vision;

/* compiled from: CrcUtil.java */
/* loaded from: classes9.dex */
public final class xw4 {

    /* renamed from: a  reason: collision with root package name */
    public static final long[] f12297a = new long[256];

    static {
        long j;
        for (int i = 0; i < 256; i++) {
            long j2 = (long) i;
            for (int i2 = 0; i2 < 8; i2++) {
                if ((((int) j2) & 1) != 0) {
                    j = -7661587058870466123L;
                } else {
                    j = 0;
                }
                j2 = (j2 >> 1) ^ j;
            }
            f12297a[i] = j2;
        }
    }

    public static boolean a(byte[] bArr, byte[] bArr2) {
        if (bArr.length != bArr2.length) {
            return false;
        }
        boolean z = true;
        for (int i = 0; i < bArr.length; i++) {
            if (bArr[i] == bArr2[i]) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                break;
            }
        }
        return z;
    }

    public static int b(byte[] bArr) {
        return ((bArr[0] & 255) << 24) | (bArr[3] & 255) | ((bArr[2] & 255) << 8) | ((bArr[1] & 255) << 16);
    }

    public static long c(String str) {
        if (str == null || str.length() == 0) {
            return 0;
        }
        return d(e(str));
    }

    public static long d(byte[] bArr) {
        long j = -1;
        for (byte b : bArr) {
            j = (j >> 8) ^ f12297a[(b ^ ((int) j)) & 255];
        }
        return j;
    }

    public static byte[] e(String str) {
        byte[] bArr = new byte[str.length() * 2];
        char[] charArray = str.toCharArray();
        int i = 0;
        for (char c : charArray) {
            int i2 = i + 1;
            bArr[i] = (byte) (c & 255);
            i = i2 + 1;
            bArr[i2] = (byte) (c >> '\b');
        }
        return bArr;
    }
}
