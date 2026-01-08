package com.baidu.bbalbscesium.o;

import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;

/* loaded from: classes.dex */
public class a {
    public static final String d = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567=";
    public static final String e = "0123456789ABCDEFGHIJKLMNOPQRSTUV=";

    /* renamed from: a  reason: collision with root package name */
    private String f543a;
    private boolean b;
    private boolean c;

    public a(String str, boolean z, boolean z2) {
        this.f543a = str;
        this.b = z;
        this.c = z2;
    }

    private static int a(int i) {
        if (i == 1) {
            return 6;
        }
        if (i == 2) {
            return 4;
        }
        if (i == 3) {
            return 3;
        }
        if (i != 4) {
            return i != 5 ? -1 : 0;
        }
        return 1;
    }

    private static int b(int i) {
        if (i == 0) {
            return 5;
        }
        if (i == 1) {
            return 4;
        }
        if (i == 3) {
            return 3;
        }
        if (i == 4) {
            return 2;
        }
        if (i != 6) {
            return -1;
        }
        return 1;
    }

    public String a(byte[] bArr) {
        int i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (int i2 = 0; i2 < (bArr.length + 4) / 5; i2++) {
            short[] sArr = new short[5];
            int[] iArr = new int[8];
            int i3 = 5;
            for (int i4 = 0; i4 < 5; i4++) {
                int i5 = (i2 * 5) + i4;
                if (i5 < bArr.length) {
                    sArr[i4] = (short) (bArr[i5] & 255);
                } else {
                    sArr[i4] = 0;
                    i3--;
                }
            }
            int a2 = a(i3);
            short s = sArr[0];
            iArr[0] = (byte) ((s >> 3) & 31);
            short s2 = sArr[1];
            iArr[1] = (byte) (((s & 7) << 2) | ((s2 >> 6) & 3));
            iArr[2] = (byte) ((s2 >> 1) & 31);
            short s3 = sArr[2];
            iArr[3] = (byte) (((s2 & 1) << 4) | ((s3 >> 4) & 15));
            short s4 = sArr[3];
            iArr[4] = (byte) (((s3 & 15) << 1) | (1 & (s4 >> 7)));
            iArr[5] = (byte) ((s4 >> 2) & 31);
            short s5 = sArr[4];
            iArr[6] = (byte) (((s5 >> 5) & 7) | ((s4 & 3) << 3));
            iArr[7] = (byte) (s5 & 31);
            int i6 = 0;
            while (true) {
                i = 8 - a2;
                if (i6 >= i) {
                    break;
                }
                char charAt = this.f543a.charAt(iArr[i6]);
                if (this.c) {
                    charAt = Character.toLowerCase(charAt);
                }
                byteArrayOutputStream.write(charAt);
                i6++;
            }
            if (this.b) {
                while (i < 8) {
                    byteArrayOutputStream.write(61);
                    i++;
                }
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }

    public byte[] a(String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        for (byte b : str.getBytes()) {
            char c = (char) b;
            if (!Character.isWhitespace(c)) {
                byteArrayOutputStream.write((byte) Character.toUpperCase(c));
            }
        }
        if (!this.b) {
            while (byteArrayOutputStream.size() % 8 != 0) {
                byteArrayOutputStream.write(61);
            }
        } else if (byteArrayOutputStream.size() % 8 != 0) {
            return null;
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        byteArrayOutputStream.reset();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        for (int i = 0; i < byteArray.length / 8; i++) {
            short[] sArr = new short[8];
            int[] iArr = new int[5];
            int i2 = 8;
            for (int i3 = 0; i3 < 8; i3++) {
                byte b2 = byteArray[(i * 8) + i3];
                if (((char) b2) == '=') {
                    break;
                }
                short indexOf = (short) this.f543a.indexOf(b2);
                sArr[i3] = indexOf;
                if (indexOf < 0) {
                    return null;
                }
                i2--;
            }
            int b3 = b(i2);
            if (b3 < 0) {
                return null;
            }
            short s = sArr[1];
            iArr[0] = (sArr[0] << 3) | (s >> 2);
            int i4 = ((s & 3) << 6) | (sArr[2] << 1);
            short s2 = sArr[3];
            iArr[1] = i4 | (s2 >> 4);
            short s3 = sArr[4];
            iArr[2] = ((s2 & 15) << 4) | ((s3 >> 1) & 15);
            short s4 = sArr[6];
            iArr[3] = (s3 << 7) | (sArr[5] << 2) | (s4 >> 3);
            iArr[4] = sArr[7] | ((s4 & 7) << 5);
            for (int i5 = 0; i5 < b3; i5++) {
                try {
                    dataOutputStream.writeByte((byte) (iArr[i5] & 255));
                } catch (IOException unused) {
                }
            }
        }
        return byteArrayOutputStream.toByteArray();
    }
}
