package com.oplus.aiunit.vision;

import android.util.Log;
import com.oplus.gallery.foundation.exif.oplus.OplusExifInvalidFormatException;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.TreeMap;
import kotlin.UShort;

/* compiled from: OplusExifParser.java */
/* loaded from: classes9.dex */
public final class dhe {
    public static final Charset s = Charset.forName("US-ASCII");
    public static final short t = (short) ahe.E;
    public static final short u = (short) ahe.F;
    public static final short v = (short) ahe.p0;
    public static final short w = (short) ahe.G;
    public static final short x = (short) ahe.H;
    public static final short y = (short) ahe.k;
    public static final short z = (short) ahe.o;

    /* renamed from: a  reason: collision with root package name */
    public final uge f3271a;
    public final int b;
    public int e;
    public ehe f;
    public c g;
    public ehe h;
    public ehe i;
    public boolean j;
    public final boolean k;
    public int l;
    public int m;
    public final byte[] n;
    public final int o;
    public int p;
    public final ahe q;
    public int c = 0;
    public int d = 0;
    public final TreeMap<Integer, Object> r = new TreeMap<>();

    /* compiled from: OplusExifParser.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final ehe f3272a;
        public final boolean b;

        public a(ehe ehe, boolean z) {
            this.f3272a = ehe;
            this.b = z;
        }
    }

    /* compiled from: OplusExifParser.java */
    /* loaded from: classes9.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f3273a;
        public final boolean b;

        public b(int i, boolean z) {
            this.f3273a = i;
            this.b = z;
        }
    }

    public dhe(InputStream inputStream, int i, ahe ahe) {
        boolean z2;
        boolean z3;
        this.k = false;
        this.m = 0;
        if (inputStream != null) {
            this.q = ahe;
            uge uge = new uge(inputStream);
            if (uge.readShort() == -40) {
                for (short readShort = uge.readShort(); readShort != -39; readShort = uge.readShort()) {
                    z2 = true;
                    if (readShort < -64 || readShort > -49 || readShort == -60 || readShort == -56 || readShort == -52) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        break;
                    }
                    int readShort2 = uge.readShort() & UShort.MAX_VALUE;
                    if (readShort == -31 && readShort2 >= 8) {
                        int readInt = uge.readInt();
                        short readShort3 = uge.readShort();
                        readShort2 -= 6;
                        if (readInt == 1165519206 && readShort3 == 0) {
                            int i2 = uge.f10797a;
                            this.p = i2;
                            this.l = readShort2;
                            this.m = i2 + readShort2;
                            break;
                        }
                    }
                    if (readShort2 >= 2) {
                        long j = (long) (readShort2 - 2);
                        if (j == uge.skip(j)) {
                        }
                    }
                    Log.w("ExifParser", "Invalid JPEG format.");
                    break;
                }
                z2 = false;
                this.k = z2;
                uge uge2 = new uge(inputStream);
                this.f3271a = uge2;
                this.b = i;
                if (z2) {
                    short readShort4 = uge2.readShort();
                    ByteBuffer byteBuffer = uge2.c;
                    if (18761 == readShort4) {
                        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
                    } else if (19789 == readShort4) {
                        byteBuffer.order(ByteOrder.BIG_ENDIAN);
                    } else {
                        throw new OplusExifInvalidFormatException("Invalid TIFF header");
                    }
                    if (uge2.readShort() == 42) {
                        long readInt2 = ((long) uge2.readInt()) & 4294967295L;
                        if (readInt2 <= 2147483647L) {
                            int i3 = (int) readInt2;
                            this.o = i3;
                            this.e = 0;
                            if (c(0) || e()) {
                                j(0, readInt2);
                                if (readInt2 != 8) {
                                    byte[] bArr = new byte[i3 - 8];
                                    this.n = bArr;
                                    uge2.read(bArr);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        throw new OplusExifInvalidFormatException(aw.a("Invalid offset ", readInt2));
                    }
                    throw new OplusExifInvalidFormatException("Invalid TIFF header");
                }
                return;
            }
            throw new OplusExifInvalidFormatException("Invalid JPEG format");
        }
        throw new IOException("Null argument inputStream to ExifParser");
    }

    public final boolean a(int i, int i2) {
        int i3 = this.q.j().get(i2);
        if (i3 == 0) {
            return false;
        }
        int[] iArr = hhe.d;
        int i4 = i3 >>> 24;
        for (int i5 = 0; i5 < 5; i5++) {
            if (i == iArr[i5] && ((i4 >> i5) & 1) == 1) {
                return true;
            }
        }
        return false;
    }

    public final void b(ehe ehe) {
        if (ehe.d != 0) {
            int i = ehe.e;
            int i2 = 0;
            short s2 = t;
            short s3 = ehe.f3691a;
            if (s3 != s2 || !a(i, ahe.E)) {
                if (s3 != u || !a(i, ahe.F)) {
                    if (s3 != v || !a(i, ahe.p0)) {
                        TreeMap<Integer, Object> treeMap = this.r;
                        if (s3 != w || !a(i, ahe.G)) {
                            if (s3 != x || !a(i, ahe.H)) {
                                boolean z2 = true;
                                if (s3 != y || !a(i, ahe.k)) {
                                    if (s3 == z && a(i, ahe.o) && d()) {
                                        if (ehe.f != null) {
                                            i2 = 1;
                                        }
                                        if (i2 != 0) {
                                            this.h = ehe;
                                        }
                                    }
                                } else if (d()) {
                                    if (ehe.f == null) {
                                        z2 = false;
                                    }
                                    if (z2) {
                                        while (i2 < ehe.d) {
                                            treeMap.put(Integer.valueOf((int) ehe.g(i2)), new c(i2));
                                            i2++;
                                        }
                                        return;
                                    }
                                    treeMap.put(Integer.valueOf(ehe.g), new a(ehe, false));
                                }
                            } else if (d()) {
                                this.i = ehe;
                            }
                        } else if (d()) {
                            treeMap.put(Integer.valueOf((int) ehe.g(0)), new c());
                        }
                    } else if (c(3)) {
                        j(3, ehe.g(0));
                    }
                } else if (c(4)) {
                    j(4, ehe.g(0));
                }
            } else if (c(2) || c(3)) {
                j(2, ehe.g(0));
            }
        }
    }

    public final boolean c(int i) {
        int i2 = this.b;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (i2 & 8) != 0) {
                            return true;
                        }
                        return false;
                    } else if ((i2 & 16) != 0) {
                        return true;
                    } else {
                        return false;
                    }
                } else if ((i2 & 4) != 0) {
                    return true;
                } else {
                    return false;
                }
            } else if ((i2 & 2) != 0) {
                return true;
            } else {
                return false;
            }
        } else if ((i2 & 1) != 0) {
            return true;
        } else {
            return false;
        }
    }

    public final boolean d() {
        if ((this.b & 32) != 0) {
            return true;
        }
        return false;
    }

    public final boolean e() {
        int i = this.e;
        if (i != 0) {
            if (i == 1) {
                return d();
            }
            if (i != 2) {
                return false;
            }
            return c(3);
        } else if (c(2) || c(4) || c(3) || c(1)) {
            return true;
        } else {
            return false;
        }
    }

    public final int f() {
        int i;
        if (!this.k) {
            return 5;
        }
        uge uge = this.f3271a;
        int i2 = uge.f10797a;
        int i3 = (this.d * 12) + this.c + 2;
        if (i2 < i3) {
            ehe h = h();
            this.f = h;
            if (h == null) {
                return f();
            }
            if (this.j) {
                b(h);
            }
            return 1;
        }
        TreeMap<Integer, Object> treeMap = this.r;
        if (i2 == i3) {
            if (this.e == 0) {
                long i4 = i();
                if ((c(1) || d()) && i4 != 0) {
                    j(1, i4);
                }
            } else {
                if (treeMap.size() > 0) {
                    i = treeMap.firstEntry().getKey().intValue() - uge.f10797a;
                } else {
                    i = 4;
                }
                if (i < 4) {
                    Log.w("ExifParser", "Invalid size of link to next IFD: " + i);
                } else {
                    long i5 = i();
                    if (i5 != 0) {
                        Log.w("ExifParser", "Invalid link to next IFD: " + i5);
                    }
                }
            }
        }
        while (treeMap.size() != 0) {
            Map.Entry<Integer, Object> pollFirstEntry = treeMap.pollFirstEntry();
            Object value = pollFirstEntry.getValue();
            try {
                l(pollFirstEntry.getKey().intValue());
                if (value instanceof b) {
                    b bVar = (b) value;
                    this.e = bVar.f3273a;
                    this.d = uge.readShort() & UShort.MAX_VALUE;
                    int intValue = pollFirstEntry.getKey().intValue();
                    this.c = intValue;
                    if (nl.a(this.d, 12, intValue, 2) > this.l) {
                        Log.w("ExifParser", "Invalid size of IFD " + this.e);
                        return 5;
                    }
                    this.j = e();
                    if (bVar.b) {
                        return 0;
                    }
                    k();
                } else if (value instanceof c) {
                    c cVar = (c) value;
                    this.g = cVar;
                    return cVar.b;
                } else {
                    a aVar = (a) value;
                    ehe ehe = aVar.f3272a;
                    this.f = ehe;
                    if (ehe.b != 7) {
                        g(ehe);
                        b(this.f);
                    }
                    if (aVar.b) {
                        return 2;
                    }
                }
            } catch (IOException unused) {
                Log.w("ExifParser", "Failed to skip to data at: " + pollFirstEntry.getKey() + " for " + value.getClass().getName() + ", the file may be broken.");
            }
        }
        return 5;
    }

    public final void g(ehe ehe) {
        String str;
        try {
            short s2 = ehe.b;
            uge uge = this.f3271a;
            if (s2 == 2 || s2 == 7 || s2 == 1) {
                int i = ehe.d;
                TreeMap<Integer, Object> treeMap = this.r;
                if (treeMap.size() > 0 && treeMap.firstEntry().getKey().intValue() < uge.f10797a + i) {
                    Object value = treeMap.firstEntry().getValue();
                    if (value instanceof c) {
                        Log.w("ExifParser", "Thumbnail overlaps value for tag: \n" + ehe.toString());
                        Map.Entry<Integer, Object> pollFirstEntry = treeMap.pollFirstEntry();
                        Log.w("ExifParser", "Invalid thumbnail offset: " + pollFirstEntry.getKey());
                    } else {
                        if (value instanceof b) {
                            Log.w("ExifParser", "Ifd " + ((b) value).f3273a + " overlaps value for tag: \n" + ehe.toString());
                        } else if (value instanceof a) {
                            Log.w("ExifParser", "Tag value for tag: \n" + ((a) value).f3272a.toString() + " overlaps value for tag: \n" + ehe.toString());
                        }
                        int intValue = treeMap.firstEntry().getKey().intValue() - uge.f10797a;
                        Log.w("ExifParser", "Invalid size of tag: \n" + ehe.toString() + " setting count to: " + intValue);
                        ehe.d = intValue;
                    }
                }
            }
            int i2 = 0;
            switch (ehe.b) {
                case 1:
                case 7:
                    byte[] bArr = new byte[ehe.d];
                    uge.read(bArr);
                    ehe.k(bArr);
                    return;
                case 2:
                    int i3 = ehe.d;
                    if (i3 > 0) {
                        uge.getClass();
                        byte[] bArr2 = new byte[i3];
                        if (uge.read(bArr2, 0, i3) == i3) {
                            str = new String(bArr2, s);
                        } else {
                            throw new EOFException();
                        }
                    } else {
                        str = "";
                    }
                    ehe.j(str);
                    return;
                case 3:
                    int i4 = ehe.d;
                    int[] iArr = new int[i4];
                    while (i2 < i4) {
                        iArr[i2] = uge.readShort() & UShort.MAX_VALUE;
                        i2++;
                    }
                    ehe.l(iArr);
                    return;
                case 4:
                    int i5 = ehe.d;
                    long[] jArr = new long[i5];
                    while (i2 < i5) {
                        jArr[i2] = i();
                        i2++;
                    }
                    ehe.m(jArr);
                    return;
                case 5:
                    int i6 = ehe.d;
                    she[] sheArr = new she[i6];
                    while (i2 < i6) {
                        sheArr[i2] = new she(i(), i());
                        i2++;
                    }
                    ehe.n(sheArr);
                    return;
                case 6:
                case 8:
                default:
                    return;
                case 9:
                    int i7 = ehe.d;
                    int[] iArr2 = new int[i7];
                    while (i2 < i7) {
                        iArr2[i2] = uge.readInt();
                        i2++;
                    }
                    ehe.l(iArr2);
                    return;
                case 10:
                    int i8 = ehe.d;
                    she[] sheArr2 = new she[i8];
                    while (i2 < i8) {
                        sheArr2[i2] = new she((long) uge.readInt(), (long) uge.readInt());
                        i2++;
                    }
                    ehe.n(sheArr2);
                    return;
            }
        } catch (Throwable th) {
            Log.e("ExifParser", "readFullTagValue e = " + th);
        }
    }

    public final ehe h() {
        boolean z2;
        boolean z3;
        uge uge = this.f3271a;
        short readShort = uge.readShort();
        short readShort2 = uge.readShort();
        long readInt = ((long) uge.readInt()) & 4294967295L;
        if (readInt <= 2147483647L) {
            Charset charset = ehe.h;
            if (readShort2 == 1 || readShort2 == 2 || readShort2 == 3 || readShort2 == 4 || readShort2 == 5 || readShort2 == 7 || readShort2 == 9 || readShort2 == 10) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!z2) {
                Log.w("ExifParser", String.format("Tag %04x: Invalid data type %d", Short.valueOf(readShort), Short.valueOf(readShort2)));
                uge.skip(4);
                return null;
            }
            int i = (int) readInt;
            int i2 = this.e;
            if (i != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            ehe ehe = new ehe(readShort, readShort2, i, i2, z3);
            int d = ehe.d();
            if (d > 4) {
                long readInt2 = ((long) uge.readInt()) & 4294967295L;
                if (readInt2 > 2147483647L) {
                    throw new OplusExifInvalidFormatException("offset is larger then Integer.MAX_VALUE");
                } else if (readInt2 >= ((long) this.o) || readShort2 != 7) {
                    ehe.g = (int) readInt2;
                    return ehe;
                } else {
                    byte[] bArr = new byte[i];
                    System.arraycopy(this.n, ((int) readInt2) - 8, bArr, 0, i);
                    ehe.k(bArr);
                    return ehe;
                }
            } else {
                boolean z4 = ehe.c;
                ehe.c = false;
                g(ehe);
                ehe.c = z4;
                uge.skip((long) (4 - d));
                ehe.g = uge.f10797a - 4;
                return ehe;
            }
        } else {
            throw new OplusExifInvalidFormatException("Number of component is larger then Integer.MAX_VALUE");
        }
    }

    public final long i() {
        return ((long) this.f3271a.readInt()) & 4294967295L;
    }

    public final void j(int i, long j) {
        this.r.put(Integer.valueOf((int) j), new b(i, c(i)));
    }

    public final void k() {
        int i = (this.d * 12) + this.c + 2;
        int i2 = this.f3271a.f10797a;
        if (i2 <= i) {
            if (this.j) {
                while (i2 < i) {
                    ehe h = h();
                    this.f = h;
                    i2 += 12;
                    if (h != null) {
                        b(h);
                    }
                }
            } else {
                l(i);
            }
            long i3 = i();
            if (this.e != 0) {
                return;
            }
            if ((c(1) || d()) && i3 > 0) {
                j(1, i3);
            }
        }
    }

    public final void l(int i) {
        uge uge = this.f3271a;
        long j = ((long) i) - ((long) uge.f10797a);
        if (uge.skip(j) == j) {
            while (true) {
                TreeMap<Integer, Object> treeMap = this.r;
                if (!treeMap.isEmpty() && treeMap.firstKey().intValue() < i) {
                    treeMap.pollFirstEntry();
                } else {
                    return;
                }
            }
        } else {
            throw new EOFException();
        }
    }

    /* compiled from: OplusExifParser.java */
    /* loaded from: classes9.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        public final int f3274a;
        public final int b;

        public c() {
            this.f3274a = 0;
            this.b = 3;
        }

        public c(int i) {
            this.b = 4;
            this.f3274a = i;
        }
    }
}
