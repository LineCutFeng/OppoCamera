package com.heytap.msp.push.encrypt;

import com.google.common.base.Ascii;
import java.math.BigInteger;
import kotlin.io.encoding.Base64;
import okio.Utf8;
import org.apache.commons.codec.binary.StringUtils;

/* loaded from: classes6.dex */
public class a extends b {
    private static final int m = 6;
    private static final int n = 3;
    private static final int o = 4;
    private static final int s = 63;
    private final byte[] t;
    private final byte[] u;
    private final byte[] v;
    private final int w;
    private final int x;
    private int y;

    /* renamed from: a  reason: collision with root package name */
    static final byte[] f1544a = {Ascii.CR, 10};
    private static final byte[] p = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    private static final byte[] q = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
    private static final byte[] r = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};

    public a() {
        this(0);
    }

    public static byte[] c(byte[] bArr) {
        return a(bArr, false);
    }

    public static String d(byte[] bArr) {
        return StringUtils.newStringUtf8(a(bArr, false));
    }

    public static byte[] e(byte[] bArr) {
        return a(bArr, false, true);
    }

    public static String f(byte[] bArr) {
        return StringUtils.newStringUtf8(a(bArr, false, true));
    }

    public static byte[] g(byte[] bArr) {
        return a(bArr, true);
    }

    public static byte[] h(byte[] bArr) {
        return new a().decode(bArr);
    }

    public static BigInteger i(byte[] bArr) {
        return new BigInteger(1, h(bArr));
    }

    @Override // com.heytap.msp.push.encrypt.b
    public void a(byte[] bArr, int i, int i2) {
        if (!this.j) {
            if (i2 < 0) {
                this.j = true;
                if (!(this.l == 0 && this.g == 0)) {
                    a(this.x);
                    int i3 = this.i;
                    int i4 = this.l;
                    if (i4 == 1) {
                        byte[] bArr2 = this.h;
                        int i5 = i3 + 1;
                        byte[] bArr3 = this.t;
                        int i6 = this.y;
                        bArr2[i3] = bArr3[(i6 >> 2) & 63];
                        int i7 = i5 + 1;
                        this.i = i7;
                        bArr2[i5] = bArr3[(i6 << 4) & 63];
                        if (bArr3 == p) {
                            int i8 = i7 + 1;
                            bArr2[i7] = Base64.padSymbol;
                            this.i = i8 + 1;
                            bArr2[i8] = Base64.padSymbol;
                        }
                    } else if (i4 == 2) {
                        byte[] bArr4 = this.h;
                        int i9 = i3 + 1;
                        byte[] bArr5 = this.t;
                        int i10 = this.y;
                        bArr4[i3] = bArr5[(i10 >> 10) & 63];
                        int i11 = i9 + 1;
                        bArr4[i9] = bArr5[(i10 >> 4) & 63];
                        int i12 = i11 + 1;
                        this.i = i12;
                        bArr4[i11] = bArr5[(i10 << 2) & 63];
                        if (bArr5 == p) {
                            this.i = i12 + 1;
                            bArr4[i12] = Base64.padSymbol;
                        }
                    }
                    int i13 = this.k;
                    int i14 = this.i;
                    int i15 = (i14 - i3) + i13;
                    this.k = i15;
                    if (this.g > 0 && i15 > 0) {
                        byte[] bArr6 = this.v;
                        System.arraycopy(bArr6, 0, this.h, i14, bArr6.length);
                        this.i += this.v.length;
                        return;
                    }
                    return;
                }
                return;
            }
            for (int i16 = 0; i16 < i2; i16++) {
                a(this.x);
                int i17 = (this.l + 1) % 3;
                this.l = i17;
                i++;
                byte b = bArr[i];
                int i18 = b;
                if (b < 0) {
                    i18 = b + 256;
                }
                int i19 = (this.y << 8) + (i18 == 1 ? 1 : 0);
                this.y = i19;
                if (i17 == 0) {
                    byte[] bArr7 = this.h;
                    int i20 = this.i;
                    int i21 = i20 + 1;
                    byte[] bArr8 = this.t;
                    bArr7[i20] = bArr8[(i19 >> 18) & 63];
                    int i22 = i21 + 1;
                    bArr7[i21] = bArr8[(i19 >> 12) & 63];
                    int i23 = i22 + 1;
                    bArr7[i22] = bArr8[(i19 >> 6) & 63];
                    int i24 = i23 + 1;
                    this.i = i24;
                    bArr7[i23] = bArr8[i19 & 63];
                    int i25 = this.k + 4;
                    this.k = i25;
                    int i26 = this.g;
                    if (i26 > 0 && i26 <= i25) {
                        byte[] bArr9 = this.v;
                        System.arraycopy(bArr9, 0, bArr7, i24, bArr9.length);
                        this.i += this.v.length;
                        this.k = 0;
                    }
                }
            }
        }
    }

    @Override // com.heytap.msp.push.encrypt.b
    public void b(byte[] bArr, int i, int i2) {
        byte b;
        if (!this.j) {
            if (i2 < 0) {
                this.j = true;
            }
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    break;
                }
                a(this.w);
                i++;
                byte b2 = bArr[i];
                if (b2 == 61) {
                    this.j = true;
                    break;
                }
                if (b2 >= 0) {
                    byte[] bArr2 = r;
                    if (b2 < bArr2.length && (b = bArr2[b2]) >= 0) {
                        int i4 = (this.l + 1) % 4;
                        this.l = i4;
                        int i5 = (this.y << 6) + b;
                        this.y = i5;
                        if (i4 == 0) {
                            byte[] bArr3 = this.h;
                            int i6 = this.i;
                            int i7 = i6 + 1;
                            bArr3[i6] = (byte) ((i5 >> 16) & 255);
                            int i8 = i7 + 1;
                            bArr3[i7] = (byte) ((i5 >> 8) & 255);
                            this.i = i8 + 1;
                            bArr3[i8] = (byte) (i5 & 255);
                        }
                    }
                }
                i3++;
            }
            if (this.j && this.l != 0) {
                a(this.w);
                int i9 = this.l;
                if (i9 == 2) {
                    int i10 = this.y >> 4;
                    this.y = i10;
                    byte[] bArr4 = this.h;
                    int i11 = this.i;
                    this.i = i11 + 1;
                    bArr4[i11] = (byte) (i10 & 255);
                } else if (i9 == 3) {
                    int i12 = this.y >> 2;
                    this.y = i12;
                    byte[] bArr5 = this.h;
                    int i13 = this.i;
                    int i14 = i13 + 1;
                    bArr5[i13] = (byte) ((i12 >> 8) & 255);
                    this.i = i14 + 1;
                    bArr5[i14] = (byte) (i12 & 255);
                }
            }
        }
    }

    public a(int i) {
        this(i, f1544a);
    }

    public boolean a() {
        return this.t == q;
    }

    @Override // com.heytap.msp.push.encrypt.b
    public boolean b(byte b) {
        if (b >= 0) {
            byte[] bArr = this.u;
            if (b < bArr.length && bArr[b] != -1) {
                return true;
            }
        }
        return false;
    }

    public a(int i, byte[] bArr) {
        this(i, bArr, false);
    }

    public static boolean a(byte b) {
        if (b != 61) {
            if (b >= 0) {
                byte[] bArr = r;
                if (b >= bArr.length || bArr[b] == -1) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean b(byte[] bArr) {
        for (int i = 0; i < bArr.length; i++) {
            if (!(a(bArr[i]) || b.c(bArr[i]))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0049  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public a(int r5, byte[] r6, boolean r7) {
        /*
            r4 = this;
            r0 = 0
            if (r6 != 0) goto L_0x0005
            r1 = r0
            goto L_0x0006
        L_0x0005:
            int r1 = r6.length
        L_0x0006:
            r2 = 3
            r3 = 4
            r4.<init>(r2, r3, r5, r1)
            byte[] r1 = com.heytap.msp.push.encrypt.a.r
            r4.u = r1
            r1 = 0
            if (r6 == 0) goto L_0x003a
            boolean r2 = r4.l(r6)
            if (r2 != 0) goto L_0x0028
            if (r5 <= 0) goto L_0x003a
            int r5 = r6.length
            int r5 = r5 + r3
            r4.x = r5
            int r5 = r6.length
            byte[] r5 = new byte[r5]
            r4.v = r5
            int r1 = r6.length
            java.lang.System.arraycopy(r6, r0, r5, r0, r1)
            goto L_0x003e
        L_0x0028:
            java.lang.String r4 = org.apache.commons.codec.binary.StringUtils.newStringUtf8(r6)
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "lineSeparator must not contain base64 characters: ["
            java.lang.String r7 = "]"
            java.lang.String r4 = com.oplus.aiunit.vision.if3.a(r6, r4, r7)
            r5.<init>(r4)
            throw r5
        L_0x003a:
            r4.x = r3
            r4.v = r1
        L_0x003e:
            int r5 = r4.x
            int r5 = r5 + -1
            r4.w = r5
            if (r7 == 0) goto L_0x0049
            byte[] r5 = com.heytap.msp.push.encrypt.a.q
            goto L_0x004b
        L_0x0049:
            byte[] r5 = com.heytap.msp.push.encrypt.a.p
        L_0x004b:
            r4.t = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.heytap.msp.push.encrypt.a.<init>(int, byte[], boolean):void");
    }

    public static boolean a(String str) {
        return b(StringUtils.getBytesUtf8(str));
    }

    public static byte[] b(String str) {
        return new a().c(str);
    }

    public static boolean a(byte[] bArr) {
        return b(bArr);
    }

    public static byte[] b(BigInteger bigInteger) {
        int bitLength = ((bigInteger.bitLength() + 7) >> 3) << 3;
        byte[] byteArray = bigInteger.toByteArray();
        int i = 1;
        if (bigInteger.bitLength() % 8 != 0 && (bigInteger.bitLength() / 8) + 1 == bitLength / 8) {
            return byteArray;
        }
        int length = byteArray.length;
        if (bigInteger.bitLength() % 8 == 0) {
            length--;
        } else {
            i = 0;
        }
        int i2 = bitLength / 8;
        int i3 = i2 - length;
        byte[] bArr = new byte[i2];
        System.arraycopy(byteArray, i, bArr, i3, length);
        return bArr;
    }

    public static byte[] a(BigInteger bigInteger) {
        if (bigInteger != null) {
            return a(b(bigInteger), false);
        }
        throw new NullPointerException("encodeInteger called with null parameter");
    }

    public static byte[] a(byte[] bArr, boolean z) {
        return a(bArr, z, false);
    }

    public static byte[] a(byte[] bArr, boolean z, boolean z2) {
        return a(bArr, z, z2, Integer.MAX_VALUE);
    }

    public static byte[] a(byte[] bArr, boolean z, boolean z2, int i) {
        if (bArr == null || bArr.length == 0) {
            return bArr;
        }
        a aVar = z ? new a(z2) : new a(0, f1544a, z2);
        long m2 = aVar.m(bArr);
        if (m2 <= ((long) i)) {
            return aVar.encode(bArr);
        }
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + m2 + ") than the specified maximum size of " + i);
    }

    public a(boolean z) {
        this(76, f1544a, z);
    }
}
