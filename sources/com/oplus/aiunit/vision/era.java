package com.oplus.aiunit.vision;

import android.util.Rational;
import com.google.common.base.Ascii;
import com.oplus.gallery.foundation.exif.raw.Ifd;
import java.io.InputStream;
import java.util.Arrays;

/* compiled from: IfdEntryEnumerator.java */
/* loaded from: classes9.dex */
public final class era implements AutoCloseable {
    public int c;
    public Ifd d;
    public int e;
    public final boolean h;
    public int i;
    public final od7 j;

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f3814a = new byte[12];
    public int b = -1;
    public int f = -1;
    public int g = -1;

    /* compiled from: IfdEntryEnumerator.java */
    /* loaded from: classes9.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f3815a;

        static {
            int[] iArr = new int[Ifd.values().length];
            f3815a = iArr;
            try {
                iArr[Ifd.IFD_0.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f3815a[Ifd.EXIF.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f3815a[Ifd.GPS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public era(InputStream inputStream) {
        String str;
        boolean z;
        Integer num;
        if (inputStream != null) {
            try {
                od7 od7 = new od7(inputStream);
                this.j = od7;
                if (od7.skip(0) <= 0) {
                    kg8.e("IfdEntryEnumerator", "IfdEntryEnumerator skip maybe EOF is reached", null);
                }
                od7.mark(Integer.MAX_VALUE);
                byte[] bArr = new byte[4];
                str = "Fail to read TIFF header";
                if (s(0, bArr, 4, false)) {
                    if (bArr[0] == 73) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.h = z;
                    this.e = 4;
                    byte[] bArr2 = new byte[4];
                    if (!s((long) 4, bArr2, 4, false)) {
                        num = null;
                    } else {
                        num = Integer.valueOf(Q(0, bArr2));
                    }
                    if (num != null) {
                        this.e = 8;
                        long intValue = (long) (num.intValue() - this.e);
                        if (intValue >= 0) {
                            try {
                                if (od7.skip(intValue) <= 0) {
                                    kg8.e("IfdEntryEnumerator", "IfdEntryEnumerator skip maybe EOF is reached", null);
                                }
                            } finally {
                                RuntimeException runtimeException = new RuntimeException(str, th);
                            }
                        } else {
                            throw new RuntimeException("Invalid TIFF header");
                        }
                    } else {
                        throw new RuntimeException(str);
                    }
                } else {
                    throw new RuntimeException(str);
                }
            } catch (Throwable th) {
                str = "Fail to save stream position.";
                throw new RuntimeException(str, th);
            }
        } else {
            throw new IllegalArgumentException("No stream.");
        }
    }

    public final int Q(int i, byte[] bArr) {
        int i2;
        byte b;
        if (this.h) {
            i2 = (bArr[i + 3] << Ascii.CAN) | ((bArr[i + 2] & 255) << 16) | ((bArr[i + 1] & 255) << 8);
            b = bArr[i];
        } else {
            i2 = (bArr[i] << Ascii.CAN) | ((bArr[i + 1] & 255) << 16) | ((bArr[i + 2] & 255) << 8);
            b = bArr[i + 3];
        }
        return i2 | (b & 255);
    }

    public final short X(int i, byte[] bArr) {
        int i2;
        byte b;
        if (this.h) {
            i2 = (bArr[i + 1] & 255) << 8;
            b = bArr[i];
        } else {
            i2 = (bArr[i] & 255) << 8;
            b = bArr[i + 1];
        }
        return (short) (i2 | (b & 255));
    }

    public final byte[] a() {
        if (this.e >= 0) {
            byte[] bArr = this.f3814a;
            int Q = Q(4, bArr);
            int i = 0;
            if (Q > 0) {
                switch (this.c) {
                    case 1:
                    case 2:
                    case 6:
                    case 7:
                        i = 1;
                        break;
                    case 3:
                    case 8:
                        i = 2;
                        break;
                    case 4:
                    case 9:
                    case 11:
                        i = 4;
                        break;
                    case 5:
                    case 10:
                    case 12:
                        i = 8;
                        break;
                }
                i *= Q;
            }
            if (i <= 0) {
                return null;
            }
            if (i <= 4) {
                return Arrays.copyOfRange(bArr, 8, i + 8);
            }
            byte[] bArr2 = new byte[i];
            if (!s((long) Q(8, bArr), bArr2, i, true)) {
                return null;
            }
            return bArr2;
        }
        throw new IllegalStateException();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v1, resolved type: byte[] */
    /* JADX DEBUG: Multi-variable search result rejected for r4v0, resolved type: int[] */
    /* JADX DEBUG: Multi-variable search result rejected for r1v1, resolved type: byte */
    /* JADX DEBUG: Multi-variable search result rejected for r1v4, resolved type: byte */
    /* JADX WARN: Multi-variable type inference failed */
    public final int[] c() {
        int Q;
        if (this.e >= 0) {
            byte[] a2 = a();
            if (a2 == 0 || (Q = Q(4, this.f3814a)) <= 0) {
                return null;
            }
            int[] iArr = new int[Q];
            int i = this.c;
            int i2 = 0;
            if (i == 1) {
                int i3 = 0;
                while (i2 < Q) {
                    iArr[i2] = (a2[i3] << 24) >>> 24;
                    i2++;
                    i3++;
                }
            } else if (i == 6) {
                int i4 = 0;
                while (i2 < Q) {
                    iArr[i2] = a2[i4];
                    i2++;
                    i4++;
                }
            } else if (i != 3) {
                if (i != 4) {
                    if (i == 8) {
                        int i5 = 0;
                        while (i2 < Q) {
                            iArr[i2] = X(i5, a2);
                            i2++;
                            i5 += 2;
                        }
                    } else if (i != 9) {
                        return null;
                    }
                }
                int i6 = 0;
                while (i2 < Q) {
                    iArr[i2] = Q(i6, a2);
                    i2++;
                    i6 += 4;
                }
            } else {
                int i7 = 0;
                while (i2 < Q) {
                    iArr[i2] = (X(i7, a2) << 16) >>> 16;
                    i2++;
                    i7 += 2;
                }
            }
            return iArr;
        }
        throw new IllegalStateException();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        this.j.close();
    }

    public final Rational[] k() {
        int Q;
        if (this.e >= 0) {
            byte[] a2 = a();
            if (a2 == null || (Q = Q(4, this.f3814a)) <= 0) {
                return null;
            }
            Rational[] rationalArr = new Rational[Q];
            int i = this.c;
            if (i == 5 || i == 10) {
                int i2 = 0;
                int i3 = 0;
                while (i2 < Q) {
                    int Q2 = Q(i3, a2);
                    int Q3 = Q(i3 + 4, a2);
                    if (Q2 < 0 || Q3 < 0) {
                        Q2 >>>= 1;
                        Q3 >>>= 1;
                    }
                    rationalArr[i2] = new Rational(Q2, Q3);
                    i2++;
                    i3 += 8;
                }
            }
            return rationalArr;
        }
        throw new IllegalStateException();
    }

    /* JADX WARNING: Removed duplicated region for block: B:58:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:69:0x014a A[RETURN] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String m() {
        /*
        // Method dump skipped, instructions count: 492
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.era.m():java.lang.String");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:68:0x00d6, code lost:
        r15.e = -1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:69:0x00d8, code lost:
        return false;
     */
    /* JADX WARNING: Removed duplicated region for block: B:100:0x00d6 A[EDGE_INSN: B:100:0x00d6->B:68:0x00d6 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x00b6 A[Catch: all -> 0x0160, TryCatch #0 {all -> 0x0160, blocks: (B:6:0x000c, B:9:0x0014, B:11:0x0018, B:17:0x002e, B:19:0x0032, B:24:0x003a, B:26:0x0040, B:29:0x0046, B:31:0x0049, B:33:0x0051, B:35:0x0057, B:36:0x0060, B:37:0x0069, B:39:0x006d, B:41:0x0075, B:43:0x0078, B:45:0x0080, B:46:0x0084, B:47:0x008d, B:49:0x0091, B:51:0x0099, B:53:0x009c, B:55:0x00a4, B:56:0x00a8, B:58:0x00b2, B:60:0x00b6, B:62:0x00be, B:64:0x00c1, B:66:0x00ca, B:67:0x00cd, B:68:0x00d6, B:70:0x00d9, B:71:0x00de, B:74:0x00f0, B:76:0x00fa, B:78:0x0100, B:79:0x010a, B:81:0x0116, B:83:0x0119, B:85:0x0132, B:87:0x0139, B:88:0x0146, B:90:0x014d, B:91:0x015a), top: B:96:0x000c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean n() {
        /*
        // Method dump skipped, instructions count: 362
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.era.n():boolean");
    }

    public final boolean s(long j, byte[] bArr, int i, boolean z) {
        long j2 = j - ((long) this.e);
        boolean z2 = false;
        if (j2 < 0) {
            return false;
        }
        od7 od7 = this.j;
        if (z) {
            od7.mark((int) (((long) i) + j2));
        }
        try {
            if (od7.skip(j2) < j2) {
                if (z) {
                    try {
                        od7.reset();
                    } catch (Throwable unused) {
                        kg8.o("IfdEntryEnumerator", "readFromStream() - Fail to reset position", null);
                    }
                }
                return false;
            }
            if (od7.read(bArr, 0, i) >= i) {
                z2 = true;
            }
            if (z) {
                try {
                    od7.reset();
                } catch (Throwable unused2) {
                    kg8.o("IfdEntryEnumerator", "readFromStream() - Fail to reset position", null);
                }
            }
            return z2;
        } catch (Throwable th) {
            try {
                kg8.o("IfdEntryEnumerator", "readFromStream() - Unknown error", th);
                if (z) {
                    try {
                        od7.reset();
                    } catch (Throwable unused3) {
                        kg8.o("IfdEntryEnumerator", "readFromStream() - Fail to reset position", null);
                    }
                }
                return false;
            } catch (Throwable th2) {
                if (z) {
                    try {
                        od7.reset();
                    } catch (Throwable unused4) {
                        kg8.o("IfdEntryEnumerator", "readFromStream() - Fail to reset position", null);
                    }
                }
                throw th2;
            }
        }
    }
}
