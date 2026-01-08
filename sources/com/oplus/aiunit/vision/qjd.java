package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.opengl.renderer.GLCanvas;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* compiled from: NinePatchTexture.java */
/* loaded from: classes10.dex */
public final class qjd {

    /* renamed from: a  reason: collision with root package name */
    public FloatBuffer f9024a;
    public FloatBuffer b;
    public ByteBuffer c;
    public int d;
    public int e;
    public int f;
    public int g;

    public qjd(rjd rjd, int i, int i2) {
        int i3;
        int i4;
        int i5;
        if (rjd.x == null) {
            rjd.w();
        }
        pjd pjd = rjd.x;
        if (pjd == null) {
            throw new RuntimeException("chunk is null");
        } else if (i <= 0 || i2 <= 0) {
            throw new RuntimeException("invalid dimension");
        } else {
            int[] iArr = pjd.b;
            if (iArr.length == 2 && pjd.c.length == 2) {
                float[] fArr = new float[4];
                float[] fArr2 = new float[4];
                float[] fArr3 = new float[4];
                float[] fArr4 = new float[4];
                int b = b(iArr, fArr, fArr3, rjd.getWidth(), i);
                int b2 = b(pjd.c, fArr2, fArr4, rjd.getHeight(), i2);
                int[] iArr2 = pjd.d;
                float[] fArr5 = new float[32];
                float[] fArr6 = new float[32];
                int i6 = 0;
                for (int i7 = 0; i7 < b2; i7++) {
                    int i8 = 0;
                    while (i8 < b) {
                        int i9 = i6 + 1;
                        int i10 = i6 << 1;
                        int i11 = i10 + 1;
                        fArr5[i10] = fArr[i8];
                        fArr5[i11] = fArr2[i7];
                        fArr6[i10] = fArr3[i8];
                        fArr6[i11] = fArr4[i7];
                        i8++;
                        i6 = i9;
                    }
                }
                byte[] bArr = new byte[24];
                int length = iArr2.length;
                int i12 = 1;
                int i13 = 1;
                int i14 = 0;
                int i15 = 0;
                while (true) {
                    int i16 = -1;
                    if (i14 < b2 - 1) {
                        i13--;
                        i15 ^= i12;
                        if (i15 != 0) {
                            i16 = b;
                            i3 = i12;
                            i4 = 0;
                        } else {
                            i4 = b - 1;
                            i3 = -1;
                        }
                        int i17 = i4;
                        while (i17 != i16) {
                            int i18 = (i14 * b) + i17;
                            if (i17 != i4) {
                                int i19 = ((b - 1) * i14) + i17;
                                i19 = i15 != 0 ? i19 - 1 : i19;
                                i5 = b2;
                                if (i19 < length && iArr2[i19] == 0) {
                                    bArr[i13] = bArr[i13 - 1];
                                    int i20 = i13 + 1;
                                    bArr[i20] = (byte) i18;
                                    i13 = i20 + 1;
                                }
                            } else {
                                i5 = b2;
                            }
                            int i21 = i13 + 1;
                            bArr[i13] = (byte) i18;
                            i13 = i21 + 1;
                            bArr[i21] = (byte) (i18 + b);
                            i17 += i3;
                            b2 = i5;
                            iArr2 = iArr2;
                        }
                        i14++;
                        i12 = 1;
                    } else {
                        this.g = i13;
                        int i22 = i6 * 2;
                        int i23 = i22 * 4;
                        this.f9024a = ByteBuffer.allocateDirect(i23).order(ByteOrder.nativeOrder()).asFloatBuffer();
                        this.b = ByteBuffer.allocateDirect(i23).order(ByteOrder.nativeOrder()).asFloatBuffer();
                        this.c = ByteBuffer.allocateDirect(this.g).order(ByteOrder.nativeOrder());
                        this.f9024a.put(fArr5, 0, i22).position(0);
                        this.b.put(fArr6, 0, i22).position(0);
                        this.c.put(bArr, 0, i13).position(0);
                        return;
                    }
                }
            } else {
                throw new RuntimeException("unsupported nine patch");
            }
        }
    }

    public static int b(int[] iArr, float[] fArr, float[] fArr2, int i, int i2) {
        float f = (float) i;
        float f2 = f / f;
        int length = iArr.length;
        float f3 = 0.0f;
        int i3 = 0;
        float f4 = 0.0f;
        for (int i4 = 0; i4 < length; i4 += 2) {
            f4 += (float) (iArr[i4 + 1] - iArr[i4]);
        }
        float f5 = ((float) (i2 - i)) + f4;
        fArr[0] = 0.0f;
        fArr2[0] = 0.0f;
        int length2 = iArr.length;
        float f6 = 0.0f;
        int i5 = 0;
        while (i5 < length2) {
            int i6 = i5 + 1;
            float f7 = (float) iArr[i5];
            fArr[i6] = (f7 - f3) + f6 + 0.5f;
            fArr2[i6] = Math.min((f7 + 0.5f) / f, f2);
            int i7 = iArr[i6];
            float f8 = (float) (i7 - iArr[i5]);
            float f9 = (f5 * f8) / f4;
            f5 -= f9;
            f4 -= f8;
            float f10 = fArr[i6] + f9;
            f3 = (float) i7;
            i5 += 2;
            fArr[i5] = f10 - 0.5f;
            fArr2[i5] = Math.min((f3 - 0.5f) / f, f2);
            f6 = f10;
        }
        fArr[iArr.length + 1] = (float) i2;
        fArr2[iArr.length + 1] = f2;
        int length3 = iArr.length + 2;
        for (int i8 = 1; i8 < length3; i8++) {
            float f11 = fArr[i8];
            if (f11 - fArr[i3] >= 1.0f) {
                i3++;
                fArr[i3] = f11;
                fArr2[i3] = fArr2[i8];
            }
        }
        return i3 + 1;
    }

    public final void a(GLCanvas gLCanvas) {
        if (this.f9024a == null || this.b == null || this.c == null) {
            gLCanvas.b(this.d);
            gLCanvas.b(this.e);
            gLCanvas.b(this.f);
            this.d = 0;
            this.e = 0;
        }
    }
}
