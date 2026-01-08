package com.oplus.aiunit.vision;

import com.google.common.base.Ascii;
import kotlin.io.encoding.Base64;
import okio.Utf8;

/* loaded from: classes6.dex */
public final class mbo extends lco {
    public static final byte[] j = {Ascii.CR, 10};
    public static final byte[] k = {65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    public static final byte[] l = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, Utf8.REPLACEMENT_BYTE, 52, 53, 54, 55, 56, 57, 58, 59, 60, Base64.padSymbol, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, Ascii.VT, Ascii.FF, Ascii.CR, Ascii.SO, Ascii.SI, Ascii.DLE, 17, Ascii.DC2, 19, Ascii.DC4, Ascii.NAK, Ascii.SYN, Ascii.ETB, Ascii.CAN, Ascii.EM, -1, -1, -1, -1, Utf8.REPLACEMENT_BYTE, -1, Ascii.SUB, Ascii.ESC, Ascii.FS, Ascii.GS, Ascii.RS, Ascii.US, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};
    public final int h;
    public int i;

    /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0024 A[LOOP:0: B:3:0x0008->B:14:0x0024, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0027 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public mbo() {
        /*
            r8 = this;
            byte[] r0 = com.oplus.aiunit.vision.mbo.j
            r1 = 2
            r8.<init>(r1)
            r2 = 0
            r3 = r2
        L_0x0008:
            if (r3 >= r1) goto L_0x0028
            byte r4 = r0[r3]
            r5 = 61
            r6 = 1
            if (r5 == r4) goto L_0x0027
            if (r4 < 0) goto L_0x0020
            byte[] r5 = com.oplus.aiunit.vision.mbo.l
            r7 = 123(0x7b, float:1.72E-43)
            if (r4 >= r7) goto L_0x0020
            byte r4 = r5[r4]
            r5 = -1
            if (r4 == r5) goto L_0x0020
            r4 = r6
            goto L_0x0021
        L_0x0020:
            r4 = r2
        L_0x0021:
            if (r4 == 0) goto L_0x0024
            goto L_0x0027
        L_0x0024:
            int r3 = r3 + 1
            goto L_0x0008
        L_0x0027:
            r2 = r6
        L_0x0028:
            if (r2 != 0) goto L_0x002e
            r0 = 3
            r8.h = r0
            return
        L_0x002e:
            java.lang.String r8 = org.apache.commons.codec.binary.StringUtils.newStringUtf8(r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "lineSeparator must not contain base64 characters: ["
            java.lang.String r2 = "]"
            java.lang.String r8 = com.oplus.aiunit.vision.if3.a(r1, r8, r2)
            r0.<init>(r8)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mbo.<init>():void");
    }

    @Override // com.oplus.aiunit.vision.lco
    public final void b(byte[] bArr, int i, int i2) {
        if (!this.e) {
            byte[] bArr2 = k;
            int i3 = this.f6712a;
            if (i2 < 0) {
                this.e = true;
                if (this.g != 0 || i3 != 0) {
                    a(4);
                    int i4 = this.c;
                    int i5 = this.g;
                    if (i5 == 1) {
                        byte[] bArr3 = this.b;
                        int i6 = i4 + 1;
                        int i7 = this.i;
                        bArr3[i4] = bArr2[(i7 >> 2) & 63];
                        int i8 = i6 + 1;
                        bArr3[i6] = bArr2[(i7 << 4) & 63];
                        int i9 = i8 + 1;
                        bArr3[i8] = Base64.padSymbol;
                        this.c = i9 + 1;
                        bArr3[i9] = Base64.padSymbol;
                    } else if (i5 == 2) {
                        byte[] bArr4 = this.b;
                        int i10 = i4 + 1;
                        int i11 = this.i;
                        bArr4[i4] = bArr2[(i11 >> 10) & 63];
                        int i12 = i10 + 1;
                        bArr4[i10] = bArr2[(i11 >> 4) & 63];
                        int i13 = i12 + 1;
                        bArr4[i12] = bArr2[(i11 << 2) & 63];
                        this.c = i13 + 1;
                        bArr4[i13] = Base64.padSymbol;
                    }
                    int i14 = (this.c - i4) + this.f;
                    this.f = i14;
                    if (i3 > 0 && i14 > 0) {
                        throw null;
                    }
                    return;
                }
                return;
            }
            int i15 = 0;
            int i16 = 0;
            while (i15 < i2) {
                a(4);
                int i17 = (this.g + 1) % 3;
                this.g = i17;
                int i18 = i16 + 1;
                byte b = bArr[i16];
                int i19 = b;
                if (b < 0) {
                    i19 = b + 256;
                }
                int i20 = (this.i << 8) + (i19 == 1 ? 1 : 0);
                this.i = i20;
                if (i17 == 0) {
                    byte[] bArr5 = this.b;
                    int i21 = this.c;
                    int i22 = i21 + 1;
                    bArr5[i21] = bArr2[(i20 >> 18) & 63];
                    int i23 = i22 + 1;
                    bArr5[i22] = bArr2[(i20 >> 12) & 63];
                    int i24 = i23 + 1;
                    bArr5[i23] = bArr2[(i20 >> 6) & 63];
                    this.c = i24 + 1;
                    bArr5[i24] = bArr2[i20 & 63];
                    int i25 = this.f + 4;
                    this.f = i25;
                    if (i3 > 0 && i3 <= i25) {
                        throw null;
                    }
                }
                i15++;
                i16 = i18;
            }
        }
    }

    @Override // com.oplus.aiunit.vision.lco
    public final void c(byte[] bArr, int i, int i2) {
        int i3;
        byte b;
        if (!this.e) {
            if (i2 < 0) {
                this.e = true;
            }
            int i4 = 0;
            int i5 = 0;
            while (true) {
                i3 = this.h;
                if (i4 >= i2) {
                    break;
                }
                a(i3);
                int i6 = i5 + 1;
                byte b2 = bArr[i5];
                if (b2 == 61) {
                    this.e = true;
                    break;
                }
                if (b2 >= 0 && b2 < 123 && (b = l[b2]) >= 0) {
                    int i7 = (this.g + 1) % 4;
                    this.g = i7;
                    int i8 = (this.i << 6) + b;
                    this.i = i8;
                    if (i7 == 0) {
                        byte[] bArr2 = this.b;
                        int i9 = this.c;
                        int i10 = i9 + 1;
                        bArr2[i9] = (byte) ((i8 >> 16) & 255);
                        int i11 = i10 + 1;
                        bArr2[i10] = (byte) ((i8 >> 8) & 255);
                        this.c = i11 + 1;
                        bArr2[i11] = (byte) (i8 & 255);
                    }
                }
                i4++;
                i5 = i6;
            }
            if (this.e && this.g != 0) {
                a(i3);
                int i12 = this.g;
                if (i12 == 2) {
                    int i13 = this.i >> 4;
                    this.i = i13;
                    byte[] bArr3 = this.b;
                    int i14 = this.c;
                    this.c = i14 + 1;
                    bArr3[i14] = (byte) (i13 & 255);
                } else if (i12 == 3) {
                    int i15 = this.i >> 2;
                    this.i = i15;
                    byte[] bArr4 = this.b;
                    int i16 = this.c;
                    int i17 = i16 + 1;
                    bArr4[i16] = (byte) ((i15 >> 8) & 255);
                    this.c = i17 + 1;
                    bArr4[i17] = (byte) (i15 & 255);
                }
            }
        }
    }
}
