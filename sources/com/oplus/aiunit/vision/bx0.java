package com.oplus.aiunit.vision;

import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import java.io.FileOutputStream;
import java.lang.reflect.Array;
import java.util.Arrays;

/* compiled from: AnimatedGIFWriter.java */
/* loaded from: classes8.dex */
public final class bx0 {
    public static final int[] r = {0, 1, 3, 7, 15, 31, 63, 127, 255};

    /* renamed from: a  reason: collision with root package name */
    public int f2562a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int[] i;
    public final boolean j;
    public int n;
    public int o;
    public boolean p;
    public int f = 8;
    public int g = 8;
    public final byte[] h = new byte[256];
    public final int[] k = new int[4097];
    public final int[] l = new int[4097];
    public final int[] m = new int[4097];
    public boolean q = true;

    /* compiled from: AnimatedGIFWriter.java */
    /* loaded from: classes8.dex */
    public static class a<E> {

        /* renamed from: a  reason: collision with root package name */
        public C0124a<E>[] f2563a = new C0124a[AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES];
        public int b = 0;

        /* compiled from: AnimatedGIFWriter.java */
        /* renamed from: com.oplus.aiunit.vision.bx0$a$a  reason: collision with other inner class name */
        /* loaded from: classes8.dex */
        public static class C0124a<V> {

            /* renamed from: a  reason: collision with root package name */
            public final int f2564a;
            public final V b;

            /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
            /* JADX WARN: Multi-variable type inference failed */
            public C0124a(int i, Object obj) {
                this.f2564a = i;
                this.b = obj;
            }
        }

        public a() {
            int i = 0;
            while (true) {
                C0124a<E>[] aVarArr = this.f2563a;
                if (i < aVarArr.length) {
                    aVarArr[i] = null;
                    i++;
                } else {
                    return;
                }
            }
        }

        public final int a(int i) {
            int length = (Integer.MAX_VALUE & i) % this.f2563a.length;
            int i2 = 0;
            while (true) {
                C0124a<E>[] aVarArr = this.f2563a;
                C0124a<E> aVar = aVarArr[length];
                if (aVar == null || aVar.f2564a == i) {
                    break;
                }
                i2++;
                length += (i2 * 2) - 1;
                if (length >= aVarArr.length) {
                    length -= aVarArr.length;
                }
            }
            return length;
        }

        /* JADX WARNING: Removed duplicated region for block: B:27:0x0049 A[LOOP:0: B:13:0x002b->B:27:0x0049, LOOP_END] */
        /* JADX WARNING: Removed duplicated region for block: B:36:0x004c A[EDGE_INSN: B:36:0x004c->B:28:0x004c ?: BREAK  , SYNTHETIC] */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public final void b(int r6, E r7) {
            /*
                r5 = this;
                int r0 = r5.a(r6)
                com.oplus.aiunit.vision.bx0$a$a<E>[] r1 = r5.f2563a
                r2 = r1[r0]
                r3 = 0
                r4 = 1
                if (r2 == 0) goto L_0x000e
                r2 = r4
                goto L_0x000f
            L_0x000e:
                r2 = r3
            L_0x000f:
                if (r2 == 0) goto L_0x0012
                return
            L_0x0012:
                com.oplus.aiunit.vision.bx0$a$a r2 = new com.oplus.aiunit.vision.bx0$a$a
                r2.<init>(r6, r7)
                r1[r0] = r2
                int r6 = r5.b
                int r6 = r6 + r4
                r5.b = r6
                int r7 = r1.length
                r0 = 2
                int r7 = r7 / r0
                if (r6 <= r7) goto L_0x0063
                int r6 = r1.length
                int r6 = r6 * r0
                int r7 = r6 % 2
                if (r7 != 0) goto L_0x002b
                int r6 = r6 + 1
            L_0x002b:
                if (r6 == r0) goto L_0x0046
                r7 = 3
                if (r6 != r7) goto L_0x0031
                goto L_0x0046
            L_0x0031:
                if (r6 == r4) goto L_0x0044
                int r2 = r6 % 2
                if (r2 != 0) goto L_0x0038
                goto L_0x0044
            L_0x0038:
                int r2 = r7 * r7
                if (r2 > r6) goto L_0x0046
                int r2 = r6 % r7
                if (r2 != 0) goto L_0x0041
                goto L_0x0044
            L_0x0041:
                int r7 = r7 + 2
                goto L_0x0038
            L_0x0044:
                r7 = r3
                goto L_0x0047
            L_0x0046:
                r7 = r4
            L_0x0047:
                if (r7 != 0) goto L_0x004c
                int r6 = r6 + 2
                goto L_0x002b
            L_0x004c:
                com.oplus.aiunit.vision.bx0$a$a[] r6 = new com.oplus.aiunit.vision.bx0.a.C0124a[r6]
                r5.f2563a = r6
                r5.b = r3
            L_0x0052:
                int r6 = r1.length
                if (r3 >= r6) goto L_0x0063
                r6 = r1[r3]
                if (r6 == 0) goto L_0x0060
                int r7 = r6.f2564a
                V r6 = r6.b
                r5.b(r7, r6)
            L_0x0060:
                int r3 = r3 + 1
                goto L_0x0052
            L_0x0063:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bx0.a.b(int, java.lang.Object):void");
        }
    }

    /* compiled from: AnimatedGIFWriter.java */
    /* loaded from: classes8.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f2565a;
        public int b;
        public int[] c;
        public final int[] d;
        public int e = -1;
        public final float[][][] f = (float[][][]) Array.newInstance(Float.TYPE, 33, 33, 33);
        public final long[][][] g;
        public final long[][][] h;
        public final long[][][] i;
        public final long[][][] j;

        /* compiled from: AnimatedGIFWriter.java */
        /* loaded from: classes8.dex */
        public static final class a {

            /* renamed from: a  reason: collision with root package name */
            public int f2566a;
            public int b;
            public int c;
            public int d;
            public int e;
            public int f;
            public int g;
        }

        public b(int[] iArr, int i) {
            Class cls = Long.TYPE;
            this.g = (long[][][]) Array.newInstance(cls, 33, 33, 33);
            this.h = (long[][][]) Array.newInstance(cls, 33, 33, 33);
            this.i = (long[][][]) Array.newInstance(cls, 33, 33, 33);
            this.j = (long[][][]) Array.newInstance(cls, 33, 33, 33);
            this.d = iArr;
            this.f2565a = iArr.length;
            this.b = i;
        }

        public static long a(a aVar, int i, long[][][] jArr) {
            if (i == 0) {
                long[][] jArr2 = jArr[aVar.b];
                int i2 = aVar.d;
                long[] jArr3 = jArr2[i2];
                int i3 = aVar.e;
                int i4 = aVar.c;
                long[][] jArr4 = jArr[aVar.f2566a];
                return (((-jArr3[i3]) + jArr2[i4][i3]) + jArr4[i2][i3]) - jArr4[i4][i3];
            } else if (i == 1) {
                long[][] jArr5 = jArr[aVar.b];
                int i5 = aVar.c;
                long[] jArr6 = jArr5[i5];
                int i6 = aVar.f;
                int i7 = aVar.e;
                long[] jArr7 = jArr[aVar.f2566a][i5];
                return (((-jArr6[i6]) + jArr6[i7]) + jArr7[i6]) - jArr7[i7];
            } else if (i != 2) {
                return 0;
            } else {
                long[][] jArr8 = jArr[aVar.f2566a];
                long[] jArr9 = jArr8[aVar.d];
                int i8 = aVar.f;
                int i9 = aVar.e;
                long[] jArr10 = jArr8[aVar.c];
                return (((-jArr9[i8]) + jArr9[i9]) + jArr10[i8]) - jArr10[i9];
            }
        }

        public static void d(long[][][] jArr, long[][][] jArr2, long[][][] jArr3, long[][][] jArr4, float[][][] fArr) {
            int i = 33;
            int[] iArr = new int[33];
            int[] iArr2 = new int[33];
            int[] iArr3 = new int[33];
            int[] iArr4 = new int[33];
            float[] fArr2 = new float[33];
            int i2 = 1;
            while (i2 < i) {
                int i3 = 0;
                for (int i4 = 0; i4 < i; i4++) {
                    iArr4[i4] = 0;
                    iArr3[i4] = 0;
                    iArr2[i4] = 0;
                    iArr[i4] = 0;
                    fArr2[i4] = (float) 0;
                }
                int i5 = 1;
                while (i5 < i) {
                    float f = (float) i3;
                    int i6 = i3;
                    int i7 = i6;
                    int i8 = i7;
                    int i9 = i8;
                    int i10 = 1;
                    while (i10 < i) {
                        long j = (long) i6;
                        long[] jArr5 = jArr[i2][i5];
                        int i11 = (int) (j + jArr5[i10]);
                        long[] jArr6 = jArr2[i2][i5];
                        i7 = (int) (((long) i7) + jArr6[i10]);
                        long j2 = (long) i8;
                        long[] jArr7 = jArr3[i2][i5];
                        int i12 = (int) (j2 + jArr7[i10]);
                        long[] jArr8 = jArr4[i2][i5];
                        i9 = (int) (((long) i9) + jArr8[i10]);
                        float[] fArr3 = fArr[i2][i5];
                        f += fArr3[i10];
                        iArr[i10] = iArr[i10] + i11;
                        iArr2[i10] = iArr2[i10] + i7;
                        iArr3[i10] = iArr3[i10] + i12;
                        int i13 = iArr4[i10] + i9;
                        iArr4[i10] = i13;
                        float f2 = fArr2[i10] + f;
                        fArr2[i10] = f2;
                        int i14 = i2 - 1;
                        jArr5[i10] = jArr[i14][i5][i10] + ((long) iArr[i10]);
                        jArr6[i10] = jArr2[i14][i5][i10] + ((long) iArr2[i10]);
                        jArr7[i10] = jArr3[i14][i5][i10] + ((long) iArr3[i10]);
                        jArr8[i10] = jArr4[i14][i5][i10] + ((long) i13);
                        fArr3[i10] = fArr[i14][i5][i10] + f2;
                        i10++;
                        fArr2 = fArr2;
                        iArr = iArr;
                        i6 = i11;
                        iArr4 = iArr4;
                        i8 = i12;
                        i = 33;
                    }
                    i5++;
                    i = 33;
                    i3 = 0;
                }
                i2++;
                i = 33;
            }
        }

        public static long f(a aVar, int i, int i2, long[][][] jArr) {
            long j;
            long j2;
            if (i == 0) {
                long[][] jArr2 = jArr[aVar.b];
                int i3 = aVar.d;
                long j3 = jArr2[i3][i2];
                int i4 = aVar.c;
                long[][] jArr3 = jArr[aVar.f2566a];
                j2 = (j3 - jArr2[i4][i2]) - jArr3[i3][i2];
                j = jArr3[i4][i2];
            } else if (i == 1) {
                long[] jArr4 = jArr[aVar.b][i2];
                int i5 = aVar.f;
                long j4 = jArr4[i5];
                int i6 = aVar.e;
                long[] jArr5 = jArr[aVar.f2566a][i2];
                j2 = (j4 - jArr4[i6]) - jArr5[i5];
                j = jArr5[i6];
            } else if (i != 2) {
                return 0;
            } else {
                long[][] jArr6 = jArr[i2];
                long[] jArr7 = jArr6[aVar.d];
                int i7 = aVar.f;
                long j5 = jArr7[i7];
                int i8 = aVar.e;
                long[] jArr8 = jArr6[aVar.c];
                j2 = (j5 - jArr7[i8]) - jArr8[i7];
                j = jArr8[i8];
            }
            return j2 + j;
        }

        public static long h(a aVar, long[][][] jArr) {
            long[][] jArr2 = jArr[aVar.b];
            int i = aVar.d;
            long[] jArr3 = jArr2[i];
            int i2 = aVar.f;
            long j = jArr3[i2];
            int i3 = aVar.e;
            int i4 = aVar.c;
            long[] jArr4 = jArr2[i4];
            long[][] jArr5 = jArr[aVar.f2566a];
            long[] jArr6 = jArr5[i];
            long[] jArr7 = jArr5[i4];
            return ((((((j - jArr3[i3]) - jArr4[i2]) + jArr4[i3]) - jArr6[i2]) + jArr6[i3]) + jArr7[i2]) - jArr7[i3];
        }

        public final boolean b(a aVar, a aVar2) {
            boolean z;
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int[] iArr3 = new int[1];
            long h = h(aVar, this.h);
            long h2 = h(aVar, this.i);
            long h3 = h(aVar, this.j);
            long h4 = h(aVar, this.g);
            float e = e(aVar, 2, aVar.f2566a + 1, aVar.b, iArr, h, h2, h3, h4);
            float e2 = e(aVar, 1, aVar.c + 1, aVar.d, iArr2, h, h2, h3, h4);
            float e3 = e(aVar, 0, aVar.e + 1, aVar.f, iArr3, h, h2, h3, h4);
            if (e < e2 || e < e3) {
                if (e2 < e || e2 < e3) {
                    z = false;
                } else {
                    z = true;
                }
            } else if (iArr[0] < 0) {
                return false;
            } else {
                z = true;
            }
            aVar2.b = aVar.b;
            aVar2.d = aVar.d;
            aVar2.f = aVar.f;
            if (!z) {
                int i = iArr3[0];
                aVar.f = i;
                aVar2.e = i;
                aVar2.f2566a = aVar.f2566a;
                aVar2.c = aVar.c;
            } else if (z) {
                int i2 = iArr2[0];
                aVar.d = i2;
                aVar2.c = i2;
                aVar2.f2566a = aVar.f2566a;
                aVar2.e = aVar.e;
            } else if (z) {
                int i3 = iArr[0];
                aVar.b = i3;
                aVar2.f2566a = i3;
                aVar2.c = aVar.c;
                aVar2.e = aVar.e;
            }
            aVar.g = (aVar.f - aVar.e) * (aVar.d - aVar.c) * (aVar.b - aVar.f2566a);
            aVar2.g = (aVar2.f - aVar2.e) * (aVar2.d - aVar2.c) * (aVar2.b - aVar2.f2566a);
            return true;
        }

        public final void c(long[][][] jArr, long[][][] jArr2, long[][][] jArr3, long[][][] jArr4, float[][][] fArr) {
            int[] iArr = new int[256];
            for (int i = 0; i < 256; i++) {
                iArr[i] = i * i;
            }
            int i2 = this.f2565a;
            this.c = new int[i2];
            for (int i3 = 0; i3 < i2; i3++) {
                int i4 = this.d[i3];
                if ((i4 >>> 24) < 128 && this.e < 0) {
                    this.e = i4;
                }
                int i5 = (i4 >> 16) & 255;
                int i6 = (i4 >> 8) & 255;
                int i7 = i4 & 255;
                int i8 = (i5 >> 3) + 1;
                int i9 = (i6 >> 3) + 1;
                int i10 = (i7 >> 3) + 1;
                this.c[i3] = (i8 << 10) + (i8 << 6) + i8 + (i9 << 5) + i9 + i10;
                long[] jArr5 = jArr[i8][i9];
                jArr5[i10] = jArr5[i10] + 1;
                long[] jArr6 = jArr2[i8][i9];
                jArr6[i10] = jArr6[i10] + ((long) i5);
                long[] jArr7 = jArr3[i8][i9];
                jArr7[i10] = jArr7[i10] + ((long) i6);
                long[] jArr8 = jArr4[i8][i9];
                jArr8[i10] = jArr8[i10] + ((long) i7);
                float[] fArr2 = fArr[i8][i9];
                fArr2[i10] = fArr2[i10] + ((float) (iArr[i5] + iArr[i6] + iArr[i7]));
            }
        }

        public final float e(a aVar, int i, int i2, int i3, int[] iArr, long j, long j2, long j3, long j4) {
            long[][][] jArr;
            long j5;
            a aVar2 = aVar;
            int i4 = i;
            long[][][] jArr2 = this.h;
            long a2 = a(aVar2, i4, jArr2);
            long[][][] jArr3 = this.i;
            long a3 = a(aVar2, i4, jArr3);
            long[][][] jArr4 = this.j;
            long a4 = a(aVar2, i4, jArr4);
            long[][][] jArr5 = this.g;
            long a5 = a(aVar2, i4, jArr5);
            iArr[0] = -1;
            float f = 0.0f;
            int i5 = i2;
            while (i5 < i3) {
                long f2 = f(aVar2, i4, i5, jArr2) + a2;
                long f3 = f(aVar2, i4, i5, jArr3) + a3;
                long f4 = f(aVar2, i4, i5, jArr4) + a4;
                long f5 = f(aVar2, i4, i5, jArr5) + a5;
                if (f5 == 0) {
                    jArr = jArr2;
                } else {
                    jArr = jArr2;
                    float f6 = ((float) ((f4 * f4) + ((f3 * f3) + (f2 * f2)))) / ((float) f5);
                    long j6 = j - f2;
                    long j7 = j2 - f3;
                    long j8 = j3 - f4;
                    long j9 = j4 - f5;
                    if (j9 != 0) {
                        long j10 = (j7 * j7) + (j6 * j6);
                        j5 = a2;
                        float f7 = (((float) ((j8 * j8) + j10)) / ((float) j9)) + f6;
                        if (f7 > f) {
                            iArr[0] = i5;
                            f = f7;
                            i5++;
                            aVar2 = aVar;
                            i4 = i;
                            a2 = j5;
                            jArr5 = jArr5;
                            jArr2 = jArr;
                        }
                        i5++;
                        aVar2 = aVar;
                        i4 = i;
                        a2 = j5;
                        jArr5 = jArr5;
                        jArr2 = jArr;
                    }
                }
                j5 = a2;
                i5++;
                aVar2 = aVar;
                i4 = i;
                a2 = j5;
                jArr5 = jArr5;
                jArr2 = jArr;
            }
            return f;
        }

        public final float g(a aVar) {
            float h = (float) h(aVar, this.h);
            float h2 = (float) h(aVar, this.i);
            float h3 = (float) h(aVar, this.j);
            int i = aVar.b;
            float[][][] fArr = this.f;
            float[][] fArr2 = fArr[i];
            int i2 = aVar.d;
            float[] fArr3 = fArr2[i2];
            int i3 = aVar.f;
            float f = fArr3[i3];
            int i4 = aVar.e;
            float f2 = f - fArr3[i4];
            int i5 = aVar.c;
            float[] fArr4 = fArr2[i5];
            float f3 = (f2 - fArr4[i3]) + fArr4[i4];
            float[][] fArr5 = fArr[aVar.f2566a];
            float[] fArr6 = fArr5[i2];
            float[] fArr7 = fArr5[i5];
            return ((((f3 - fArr6[i3]) + fArr6[i4]) + fArr7[i3]) - fArr7[i4]) - (((h3 * h3) + ((h2 * h2) + (h * h))) / ((float) h(aVar, this.g)));
        }
    }

    public bx0(boolean z) {
        this.j = z;
    }

    public static void d(FileOutputStream fileOutputStream, int i, int i2, int i3) {
        byte[] bArr = new byte[10];
        bArr[0] = 44;
        byte b2 = (byte) 0;
        bArr[1] = b2;
        byte b3 = (byte) 0;
        bArr[2] = b3;
        bArr[3] = b2;
        bArr[4] = b3;
        bArr[5] = (byte) (i & 255);
        bArr[6] = (byte) ((i >> 8) & 255);
        bArr[7] = (byte) (i2 & 255);
        bArr[8] = (byte) ((i2 >> 8) & 255);
        bArr[9] = 32;
        if (i3 >= 0) {
            bArr[9] = (byte) (32 | i3 | 128);
        }
        fileOutputStream.write(bArr, 0, 10);
    }

    public final void a(int i) {
        int i2 = 1 << i;
        this.c = i2;
        int i3 = i2 + 1;
        this.d = i3;
        this.f2562a = i + 1;
        this.b = i3 + 1;
        Arrays.fill(this.k, 0);
        Arrays.fill(this.l, 0);
        Arrays.fill(this.m, 0);
    }

    public final void b(FileOutputStream fileOutputStream, int i) {
        int i2 = this.f2562a;
        int i3 = this.e;
        byte[] bArr = this.h;
        byte b2 = bArr[i3];
        int[] iArr = r;
        int i4 = this.f;
        bArr[i3] = (byte) (b2 | ((iArr[i4] & i) << (8 - i4)));
        int i5 = i >> i4;
        int i6 = i2 - i4;
        while (i6 > 0) {
            int i7 = this.e + 1;
            this.e = i7;
            if (i7 >= 255) {
                fileOutputStream.write(255);
                fileOutputStream.write(bArr, 0, 255);
                this.e = 0;
                Arrays.fill(bArr, 0, 255, (byte) 0);
            }
            int i8 = this.e;
            bArr[i8] = (byte) (bArr[i8] | (i5 & 255));
            i5 >>= 8;
            i6 -= 8;
        }
        this.f = -i6;
    }

    /* JADX WARNING: Removed duplicated region for block: B:214:0x056b  */
    /* JADX WARNING: Removed duplicated region for block: B:229:0x0643  */
    /* JADX WARNING: Removed duplicated region for block: B:232:0x0679  */
    /* JADX WARNING: Removed duplicated region for block: B:235:0x0687  */
    /* JADX WARNING: Removed duplicated region for block: B:236:0x0692  */
    /* JADX WARNING: Removed duplicated region for block: B:239:0x06a6  */
    /* JADX WARNING: Removed duplicated region for block: B:242:0x06c1  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void c(java.io.FileOutputStream r33, android.graphics.Bitmap r34, int r35) {
        /*
        // Method dump skipped, instructions count: 1874
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.bx0.c(java.io.FileOutputStream, android.graphics.Bitmap, int):void");
    }

    public final void e(FileOutputStream fileOutputStream, int i) {
        int i2 = i * 3;
        byte[] bArr = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            int i5 = i4 + 1;
            int i6 = this.i[i3];
            bArr[i4] = (byte) ((i6 >> 16) & 255);
            int i7 = i5 + 1;
            bArr[i5] = (byte) ((i6 >> 8) & 255);
            bArr[i7] = (byte) (i6 & 255);
            i3++;
            i4 = i7 + 1;
        }
        fileOutputStream.write(bArr, 0, i2);
    }
}
