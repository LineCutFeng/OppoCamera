package com.oplus.aiunit.vision;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* compiled from: XTSAESCipher.java */
/* loaded from: classes.dex */
public final class x6o {

    /* renamed from: a  reason: collision with root package name */
    public final e f11998a;
    public final e b;
    public final e c;

    public x6o(byte[] bArr) {
        e eVar = new e();
        this.f11998a = eVar;
        e eVar2 = new e();
        this.c = eVar2;
        e eVar3 = new e();
        this.b = eVar3;
        byte[] copyOfRange = Arrays.copyOfRange(bArr, 0, bArr.length / 2);
        byte[] copyOfRange2 = Arrays.copyOfRange(bArr, bArr.length / 2, bArr.length);
        eVar.a(true, new veb(copyOfRange));
        eVar3.a(true, new veb(copyOfRange2));
        eVar2.a(false, new veb(copyOfRange));
    }

    public static byte[] c(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(0, j);
        return allocate.array();
    }

    public static void d(byte[] bArr) {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (i2 < bArr.length) {
            byte b = bArr[i2];
            if (((byte) (b >> 7)) < 0) {
                i = 1;
            } else {
                i = 0;
            }
            bArr[i2] = (byte) ((b << 1) + i3);
            i2++;
            i3 = i;
        }
        if (i3 != 0) {
            bArr[0] = (byte) (bArr[0] ^ 135);
        }
    }

    public final void a(long j, byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            throw new IllegalArgumentException("Check the length of plainText and plainText");
        } else if (bArr.length % 16 == 0) {
            byte[] bArr3 = new byte[16];
            System.arraycopy(c(ByteBuffer.wrap(c(j)).order(ByteOrder.LITTLE_ENDIAN).getLong()), 0, bArr3, 0, 8);
            this.b.c(bArr3, bArr3);
            int i = 0;
            int i2 = 0;
            while (i < bArr.length) {
                int i3 = i + 16;
                byte[] copyOfRange = Arrays.copyOfRange(bArr, i, i3);
                byte[] copyOfRange2 = Arrays.copyOfRange(bArr2, i, i3);
                for (int i4 = 0; i4 < 16; i4++) {
                    copyOfRange2[i4] = (byte) (copyOfRange[i4] ^ bArr3[i4]);
                }
                this.c.c(copyOfRange2, copyOfRange2);
                for (int i5 = 0; i5 < 16; i5++) {
                    copyOfRange2[i5] = (byte) (copyOfRange2[i5] ^ bArr3[i5]);
                }
                int i6 = 0;
                while (i6 < copyOfRange2.length) {
                    bArr2[i2] = copyOfRange2[i6];
                    i6++;
                    i2++;
                }
                d(bArr3);
                i = i3;
            }
        } else {
            throw new IllegalArgumentException("cipherText length is not multiple of 16");
        }
    }

    public final void b(long j, byte[] bArr, byte[] bArr2) {
        if (bArr2.length < bArr.length) {
            throw new IllegalArgumentException("Check the length of plainText and plainText");
        } else if (bArr.length % 16 == 0) {
            byte[] bArr3 = new byte[16];
            System.arraycopy(c(ByteBuffer.wrap(c(j)).order(ByteOrder.LITTLE_ENDIAN).getLong()), 0, bArr3, 0, 8);
            this.b.c(bArr3, bArr3);
            byte[] bArr4 = new byte[16];
            byte[] bArr5 = new byte[16];
            int i = 0;
            int i2 = 0;
            while (i < bArr.length) {
                System.arraycopy(bArr2, i, bArr4, 0, 16);
                System.arraycopy(bArr, i, bArr5, 0, 16);
                i += 16;
                for (int i3 = 0; i3 < 16; i3++) {
                    bArr4[i3] = (byte) (bArr5[i3] ^ bArr3[i3]);
                }
                this.f11998a.c(bArr4, bArr4);
                for (int i4 = 0; i4 < 16; i4++) {
                    bArr4[i4] = (byte) (bArr4[i4] ^ bArr3[i4]);
                }
                int i5 = 0;
                while (i5 < 16) {
                    bArr2[i2] = bArr4[i5];
                    i5++;
                    i2++;
                }
                d(bArr3);
            }
        } else {
            throw new IllegalArgumentException("plainText length is not multiple of 16");
        }
    }
}
