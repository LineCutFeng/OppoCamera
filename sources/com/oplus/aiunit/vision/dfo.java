package com.oplus.aiunit.vision;

import java.io.Closeable;
import java.io.RandomAccessFile;
import java.nio.charset.Charset;

/* loaded from: classes4.dex */
public final class dfo implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final Charset f3251a;
    public final RandomAccessFile b;
    public final long c;
    public final byte[][] d;
    public final int e;
    public final int f;
    public a g;
    public boolean h = false;

    /* loaded from: classes4.dex */
    public class a {

        /* renamed from: a  reason: collision with root package name */
        public final long f3252a;
        public final byte[] b;
        public byte[] c;
        public int d;

        public a(long j, int i, byte[] bArr) {
            int i2;
            this.f3252a = j;
            if (bArr != null) {
                i2 = bArr.length;
            } else {
                i2 = 0;
            }
            int i3 = i2 + i;
            byte[] bArr2 = new byte[i3];
            this.b = bArr2;
            dfo.this.getClass();
            long j2 = (j - 1) * ((long) 4096);
            if (j > 0) {
                RandomAccessFile randomAccessFile = dfo.this.b;
                randomAccessFile.seek(j2);
                if (randomAccessFile.read(bArr2, 0, i) != i) {
                    throw new IllegalStateException("Count of requested bytes and actually read bytes don't match");
                }
            }
            if (bArr != null) {
                System.arraycopy(bArr, 0, bArr2, i, bArr.length);
            }
            this.d = i3 - 1;
            this.c = null;
        }

        public static String a(a aVar) {
            boolean z;
            dfo dfo;
            String str;
            byte[] bArr;
            int i;
            boolean z2;
            if (aVar.f3252a == 1) {
                z = true;
            } else {
                z = false;
            }
            int i2 = aVar.d;
            while (true) {
                dfo = dfo.this;
                if (i2 <= -1) {
                    break;
                }
                byte[] bArr2 = aVar.b;
                if (z || i2 >= dfo.e) {
                    byte[][] bArr3 = dfo.d;
                    int length = bArr3.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            i = 0;
                            break;
                        }
                        byte[] bArr4 = bArr3[i3];
                        boolean z3 = true;
                        for (int length2 = bArr4.length - 1; length2 >= 0; length2--) {
                            int length3 = (i2 + length2) - (bArr4.length - 1);
                            if (length3 < 0 || bArr2[length3] != bArr4[length2]) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            z3 &= z2;
                        }
                        if (z3) {
                            i = bArr4.length;
                            break;
                        }
                        i3++;
                    }
                    if (i > 0) {
                        int i4 = i2 + 1;
                        int i5 = (aVar.d - i4) + 1;
                        if (i5 >= 0) {
                            byte[] bArr5 = new byte[i5];
                            System.arraycopy(bArr2, i4, bArr5, 0, i5);
                            str = new String(bArr5, dfo.f3251a.name());
                            aVar.d = i2 - i;
                        } else {
                            throw new IllegalStateException(bic.a("Unexpected negative line length=", i5));
                        }
                    } else {
                        i2 -= dfo.f;
                        if (i2 < 0) {
                            int i6 = aVar.d + 1;
                            if (i6 > 0) {
                                byte[] bArr6 = new byte[i6];
                                aVar.c = bArr6;
                                System.arraycopy(bArr2, 0, bArr6, 0, i6);
                            } else {
                                aVar.c = null;
                            }
                            aVar.d = -1;
                        }
                    }
                } else {
                    int i7 = aVar.d + 1;
                    if (i7 > 0) {
                        byte[] bArr7 = new byte[i7];
                        aVar.c = bArr7;
                        System.arraycopy(bArr2, 0, bArr7, 0, i7);
                    } else {
                        aVar.c = null;
                    }
                    aVar.d = -1;
                }
            }
            str = null;
            if (!z || (bArr = aVar.c) == null) {
                return str;
            }
            String str2 = new String(bArr, dfo.f3251a.name());
            aVar.c = null;
            return str2;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0057  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public dfo(java.io.File r13, java.nio.charset.Charset r14) {
        /*
            r12 = this;
            r12.<init>()
            r0 = 0
            r12.h = r0
            r12.f3251a = r14
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile
            java.lang.String r2 = "r"
            r1.<init>(r13, r2)
            r12.b = r1
            long r1 = r1.length()
            r13 = 4096(0x1000, float:5.74E-42)
            long r3 = (long) r13
            long r5 = r1 % r3
            int r5 = (int) r5
            if (r5 <= 0) goto L_0x0024
            long r1 = r1 / r3
            r3 = 1
            long r1 = r1 + r3
            r12.c = r1
            goto L_0x0030
        L_0x0024:
            long r3 = r1 / r3
            r12.c = r3
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 <= 0) goto L_0x0030
            r10 = r13
            goto L_0x0031
        L_0x0030:
            r10 = r5
        L_0x0031:
            com.oplus.aiunit.vision.dfo$a r13 = new com.oplus.aiunit.vision.dfo$a
            long r8 = r12.c
            r11 = 0
            r6 = r13
            r7 = r12
            r6.<init>(r8, r10, r11)
            r12.g = r13
            java.nio.charset.Charset r13 = com.oplus.aiunit.vision.jeo.f5871a
            if (r14 != 0) goto L_0x0046
            java.nio.charset.Charset r13 = java.nio.charset.Charset.defaultCharset()
            goto L_0x0047
        L_0x0046:
            r13 = r14
        L_0x0047:
            java.nio.charset.CharsetEncoder r1 = r13.newEncoder()
            float r1 = r1.maxBytesPerChar()
            r2 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r2 = 2
            r3 = 1
            if (r1 != 0) goto L_0x005a
            r12.f = r3
            goto L_0x009c
        L_0x005a:
            java.nio.charset.Charset r1 = com.oplus.aiunit.vision.jeo.d
            if (r13 != r1) goto L_0x0061
            r12.f = r3
            goto L_0x009c
        L_0x0061:
            java.lang.String r1 = "Shift_JIS"
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)
            if (r13 != r1) goto L_0x006c
            r12.f = r3
            goto L_0x009c
        L_0x006c:
            java.nio.charset.Charset r1 = com.oplus.aiunit.vision.jeo.b
            if (r13 == r1) goto L_0x009a
            java.nio.charset.Charset r1 = com.oplus.aiunit.vision.jeo.c
            if (r13 != r1) goto L_0x0075
            goto L_0x009a
        L_0x0075:
            java.nio.charset.Charset r12 = com.oplus.aiunit.vision.jeo.f5871a
            if (r13 != r12) goto L_0x0081
            java.io.UnsupportedEncodingException r12 = new java.io.UnsupportedEncodingException
            java.lang.String r13 = "For UTF-16, you need to specify the byte order (use UTF-16BE or UTF-16LE)"
            r12.<init>(r13)
            throw r12
        L_0x0081:
            java.io.UnsupportedEncodingException r12 = new java.io.UnsupportedEncodingException
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "Encoding "
            r13.<init>(r0)
            r13.append(r14)
            java.lang.String r14 = " is not supported yet (feel free to submit a patch)"
            r13.append(r14)
            java.lang.String r13 = r13.toString()
            r12.<init>(r13)
            throw r12
        L_0x009a:
            r12.f = r2
        L_0x009c:
            r13 = 3
            byte[][] r13 = new byte[r13]
            java.lang.String r1 = r14.name()
            java.lang.String r4 = "\r\n"
            byte[] r1 = r4.getBytes(r1)
            r13[r0] = r1
            java.lang.String r1 = r14.name()
            java.lang.String r4 = "\n"
            byte[] r1 = r4.getBytes(r1)
            r13[r3] = r1
            java.lang.String r14 = r14.name()
            java.lang.String r1 = "\r"
            byte[] r14 = r1.getBytes(r14)
            r13[r2] = r14
            r12.d = r13
            r13 = r13[r0]
            int r13 = r13.length
            r12.e = r13
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.dfo.<init>(java.io.File, java.nio.charset.Charset):void");
    }

    public final String a() {
        a aVar;
        String a2 = a.a(this.g);
        while (a2 == null) {
            a aVar2 = this.g;
            if (aVar2.d <= -1) {
                long j = aVar2.f3252a;
                int i = (j > 1 ? 1 : (j == 1 ? 0 : -1));
                dfo dfo = dfo.this;
                if (i > 0) {
                    dfo.getClass();
                    aVar = new a(j - 1, 4096, aVar2.c);
                } else if (aVar2.c == null) {
                    aVar = null;
                } else {
                    throw new IllegalStateException("Unexpected leftover of the last block: leftOverOfThisFilePart=".concat(new String(aVar2.c, dfo.f3251a.name())));
                }
                this.g = aVar;
                if (aVar == null) {
                    break;
                }
                a2 = a.a(aVar);
            } else {
                throw new IllegalStateException("Current currentLastCharPos unexpectedly positive... last readLine() should have returned something! currentLastCharPos=" + aVar2.d);
            }
        }
        if (!"".equals(a2) || this.h) {
            return a2;
        }
        this.h = true;
        return a();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.b.close();
    }
}
