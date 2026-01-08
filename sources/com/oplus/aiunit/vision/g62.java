package com.oplus.aiunit.vision;

import com.oplus.decoder.CommonCodec;
import java.io.Closeable;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.Arrays;
import java.util.zip.Adler32;

/* compiled from: BlobCache.java */
/* loaded from: classes9.dex */
public final class g62 implements Closeable {

    /* renamed from: a  reason: collision with root package name */
    public final RandomAccessFile f4436a;
    public final RandomAccessFile b;
    public final RandomAccessFile c;
    public FileChannel d;
    public MappedByteBuffer e;
    public int f;
    public int g;
    public int h;
    public int i;
    public int j;
    public final int k;
    public RandomAccessFile l;
    public RandomAccessFile m;
    public int n;
    public int o;
    public byte[] p = new byte[32];
    public final byte[] q = new byte[20];
    public final Adler32 r = new Adler32();
    public final a s = new a();
    public int t;
    public int u;

    /* compiled from: BlobCache.java */
    /* loaded from: classes9.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public long f4437a;
        public byte[] b;
        public int c;
    }

    public g62(int i, String str, int i2, int i3) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(eq.a(str, ".idx"), "rw");
        this.f4436a = randomAccessFile;
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(eq.a(str, ".0"), "rw");
        this.b = randomAccessFile2;
        RandomAccessFile randomAccessFile3 = new RandomAccessFile(eq.a(str, ".1"), "rw");
        this.c = randomAccessFile3;
        this.k = i3;
        if (!s()) {
            randomAccessFile.setLength(0);
            randomAccessFile.setLength((long) ((i * 12 * 2) + 32));
            randomAccessFile.seek(0);
            byte[] bArr = this.p;
            U0(0, -1289277392, bArr);
            U0(4, i, bArr);
            U0(8, i2, bArr);
            U0(12, 0, bArr);
            U0(16, 0, bArr);
            U0(20, 4, bArr);
            U0(24, i3, bArr);
            U0(28, a(28, bArr), bArr);
            randomAccessFile.write(CommonCodec.encodeByteArray(bArr));
            randomAccessFile2.setLength(0);
            randomAccessFile3.setLength(0);
            randomAccessFile2.seek(0);
            randomAccessFile3.seek(0);
            U0(0, -1121680112, bArr);
            randomAccessFile2.write(bArr, 0, 4);
            randomAccessFile3.write(bArr, 0, 4);
            if (!s()) {
                FileChannel fileChannel = this.d;
                if (fileChannel != null) {
                    try {
                        fileChannel.close();
                    } catch (Throwable unused) {
                    }
                }
                RandomAccessFile randomAccessFile4 = this.f4436a;
                if (randomAccessFile4 != null) {
                    try {
                        randomAccessFile4.close();
                    } catch (Throwable unused2) {
                    }
                }
                RandomAccessFile randomAccessFile5 = this.b;
                if (randomAccessFile5 != null) {
                    try {
                        randomAccessFile5.close();
                    } catch (Throwable unused3) {
                    }
                }
                RandomAccessFile randomAccessFile6 = this.c;
                if (randomAccessFile6 != null) {
                    try {
                        randomAccessFile6.close();
                    } catch (Throwable unused4) {
                    }
                }
                throw new IOException("unable to load index");
            }
        }
    }

    public static void U0(int i, int i2, byte[] bArr) {
        for (int i3 = 0; i3 < 4; i3++) {
            bArr[i + i3] = (byte) (i2 & 255);
            i2 >>= 8;
        }
    }

    public static int n0(int i, byte[] bArr) {
        return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
    }

    public final void G0() {
        byte[] bArr = this.p;
        U0(28, a(28, bArr), bArr);
        this.e.position(0);
        this.e.put(CommonCodec.encodeByteArray(this.p));
    }

    public final boolean Q(a aVar) {
        if (X(this.n, aVar.f4437a) && k(this.l, this.u, aVar)) {
            return true;
        }
        int i = this.t;
        if (!X(this.o, aVar.f4437a) || !k(this.m, this.u, aVar)) {
            return false;
        }
        int i2 = aVar.c;
        if (this.j + 20 + i2 <= this.g && this.i * 2 < this.f) {
            this.t = i;
            try {
                n(aVar.f4437a, aVar.b, i2, true);
                int i3 = this.i + 1;
                this.i = i3;
                U0(16, i3, this.p);
                G0();
            } catch (Throwable unused) {
                kg8.n("BlobCache", "cannot copy over");
            }
        }
        return true;
    }

    public final boolean X(int i, long j) {
        int i2 = this.f;
        int i3 = (int) (j % ((long) i2));
        if (i3 < 0) {
            i3 += i2;
        }
        int i4 = i3;
        while (true) {
            int i5 = (i4 * 12) + i;
            long j2 = this.e.getLong(i5);
            int i6 = this.e.getInt(i5 + 8);
            if (i6 == 0) {
                this.t = i5;
                return false;
            } else if (j2 == j) {
                this.t = i5;
                this.u = i6;
                return true;
            } else {
                i4++;
                if (i4 >= this.f) {
                    i4 = 0;
                }
                if (i4 == i3) {
                    kg8.I("BlobCache", "corrupted index: clear the slot.");
                    this.e.putInt((i4 * 12) + i + 8, 0);
                }
            }
        }
    }

    public final int a(int i, byte[] bArr) {
        Adler32 adler32 = this.r;
        adler32.reset();
        adler32.update(bArr, 0, i);
        return (int) adler32.getValue();
    }

    public final void c(long j) {
        if (X(this.n, j)) {
            byte[] bArr = this.q;
            Arrays.fill(bArr, (byte) 0);
            this.l.seek((long) this.u);
            this.l.write(bArr);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        RandomAccessFile randomAccessFile = this.c;
        RandomAccessFile randomAccessFile2 = this.b;
        try {
            this.e.force();
        } catch (Throwable th) {
            kg8.K("BlobCache", "sync index failed", th);
        }
        try {
            randomAccessFile2.getFD().sync();
        } catch (Throwable th2) {
            kg8.K("BlobCache", "sync data file 0 failed", th2);
        }
        try {
            randomAccessFile.getFD().sync();
        } catch (Throwable th3) {
            kg8.K("BlobCache", "sync data file 1 failed", th3);
        }
        FileChannel fileChannel = this.d;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (Throwable unused) {
            }
        }
        RandomAccessFile randomAccessFile3 = this.f4436a;
        if (randomAccessFile3 != null) {
            try {
                randomAccessFile3.close();
            } catch (Throwable unused2) {
            }
        }
        if (randomAccessFile2 != null) {
            try {
                randomAccessFile2.close();
            } catch (Throwable unused3) {
            }
        }
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (Throwable unused4) {
            }
        }
    }

    public final boolean k(RandomAccessFile randomAccessFile, int i, a aVar) {
        byte[] bArr = this.q;
        long filePointer = randomAccessFile.getFilePointer();
        try {
            randomAccessFile.seek((long) i);
            if (randomAccessFile.read(bArr) != 20) {
                kg8.K("BlobCache", "cannot read blob header", null);
                randomAccessFile.seek(filePointer);
                return false;
            }
            byte[] decodeByteArray = CommonCodec.decodeByteArray(bArr);
            long j = (long) (decodeByteArray[7] & 255);
            for (int i2 = 6; i2 >= 0; i2--) {
                j = (j << 8) | ((long) (decodeByteArray[0 + i2] & 255));
            }
            if (j == 0) {
                randomAccessFile.seek(filePointer);
                return false;
            } else if (j != aVar.f4437a) {
                kg8.K("BlobCache", "blob key does not match: " + j, null);
                randomAccessFile.seek(filePointer);
                return false;
            } else {
                int n0 = n0(8, decodeByteArray);
                int n02 = n0(12, decodeByteArray);
                if (n02 != i) {
                    kg8.K("BlobCache", "blob offset does not match: " + n02, null);
                    randomAccessFile.seek(filePointer);
                    return false;
                }
                int n03 = n0(16, decodeByteArray);
                if (bi8.k()) {
                    kg8.e("BlobCache", "DEBUG_BYTE_ARRAY blob length: " + n03, null);
                }
                if (n03 >= 0 && n03 <= (this.g - i) - 20) {
                    byte[] bArr2 = aVar.b;
                    if (bArr2 == null || bArr2.length < n03) {
                        if (bArr2 != null) {
                            bi2.c(new ai2(bArr2));
                        }
                        aVar.b = bi2.a(n03).c;
                    }
                    byte[] bArr3 = aVar.b;
                    aVar.c = n03;
                    if (randomAccessFile.read(bArr3, 0, n03) != n03) {
                        kg8.K("BlobCache", "cannot read blob data", null);
                        randomAccessFile.seek(filePointer);
                        return false;
                    }
                    int a2 = a(n03, bArr3);
                    if (a2 != n0) {
                        kg8.K("BlobCache", "getBlob, blob checksum does not match, sum: " + n0 + ", checkSum:" + a2, null);
                        c(j);
                        randomAccessFile.seek(filePointer);
                        return false;
                    }
                    randomAccessFile.seek(filePointer);
                    return true;
                }
                kg8.K("BlobCache", "invalid blob length: " + n03, null);
                randomAccessFile.seek(filePointer);
                return false;
            }
        } catch (Throwable th) {
            try {
                kg8.o("BlobCache", "getBlob failed.", th);
                randomAccessFile.seek(filePointer);
                return false;
            } catch (Throwable th2) {
                randomAccessFile.seek(filePointer);
                throw th2;
            }
        }
    }

    public final void m(long j, byte[] bArr) {
        int length = bArr.length + 24;
        int i = this.g;
        if (length <= i) {
            if (this.j + 20 + bArr.length > i || this.i * 2 >= this.f) {
                int i2 = 1 - this.h;
                this.h = i2;
                this.i = 0;
                this.j = 4;
                U0(12, i2, this.p);
                U0(16, this.i, this.p);
                U0(20, this.j, this.p);
                G0();
                t0();
                byte[] bArr2 = new byte[1024];
                this.e.position(this.n);
                int i3 = this.f * 12;
                while (i3 > 0) {
                    int min = Math.min(i3, 1024);
                    this.e.put(bArr2, 0, min);
                    i3 -= min;
                }
                try {
                    this.e.force();
                } catch (Throwable th) {
                    kg8.K("BlobCache", "sync index failed", th);
                }
            }
            if (!X(this.n, j)) {
                int i4 = this.i + 1;
                this.i = i4;
                U0(16, i4, this.p);
            }
            n(j, bArr, bArr.length, false);
            G0();
            return;
        }
        throw new RuntimeException("blob is too large!");
    }

    public final void n(long j, byte[] bArr, int i, boolean z) {
        int i2;
        if (z) {
            i2 = a(i, bArr);
        } else {
            Adler32 adler32 = this.r;
            adler32.reset();
            adler32.update(bArr);
            i2 = (int) adler32.getValue();
        }
        long j2 = j;
        int i3 = 0;
        while (true) {
            byte[] bArr2 = this.q;
            if (i3 < 8) {
                bArr2[0 + i3] = (byte) ((int) (255 & j2));
                j2 >>= 8;
                i3++;
            } else {
                U0(8, i2, bArr2);
                U0(12, this.j, bArr2);
                U0(16, i, bArr2);
                this.l.write(CommonCodec.encodeByteArray(bArr2));
                this.l.write(bArr, 0, i);
                this.e.putLong(this.t, j);
                this.e.putInt(this.t + 8, this.j);
                int i4 = i + 20 + this.j;
                this.j = i4;
                U0(20, i4, this.p);
                return;
            }
        }
    }

    public final boolean s() {
        RandomAccessFile randomAccessFile = this.c;
        RandomAccessFile randomAccessFile2 = this.b;
        RandomAccessFile randomAccessFile3 = this.f4436a;
        try {
            randomAccessFile3.seek(0);
            randomAccessFile2.seek(0);
            randomAccessFile.seek(0);
            byte[] bArr = this.p;
            if (randomAccessFile3.read(bArr) != 32) {
                kg8.K("BlobCache", "cannot read header", null);
                return false;
            }
            byte[] decodeByteArray = CommonCodec.decodeByteArray(bArr);
            this.p = decodeByteArray;
            if (n0(0, decodeByteArray) != -1289277392) {
                kg8.K("BlobCache", "cannot read header magic", null);
                return false;
            } else if (n0(24, decodeByteArray) != this.k) {
                kg8.K("BlobCache", "version mismatch", null);
                return false;
            } else {
                this.f = n0(4, decodeByteArray);
                this.g = n0(8, decodeByteArray);
                this.h = n0(12, decodeByteArray);
                this.i = n0(16, decodeByteArray);
                this.j = n0(20, decodeByteArray);
                if (a(28, decodeByteArray) != n0(28, decodeByteArray)) {
                    kg8.K("BlobCache", "header checksum does not match", null);
                    return false;
                }
                int i = this.f;
                if (i <= 0) {
                    kg8.K("BlobCache", "invalid max entries", null);
                    return false;
                }
                int i2 = this.g;
                if (i2 <= 0) {
                    kg8.K("BlobCache", "invalid max bytes", null);
                    return false;
                }
                int i3 = this.h;
                if (i3 == 0 || i3 == 1) {
                    int i4 = this.i;
                    if (i4 >= 0 && i4 <= i) {
                        int i5 = this.j;
                        if (i5 >= 4 && i5 <= i2) {
                            if (randomAccessFile3.length() != ((long) ((this.f * 12 * 2) + 32))) {
                                kg8.K("BlobCache", "invalid index file length", null);
                                return false;
                            }
                            byte[] bArr2 = new byte[4];
                            if (randomAccessFile2.read(bArr2) != 4) {
                                kg8.K("BlobCache", "cannot read data file magic", null);
                                return false;
                            } else if (n0(0, bArr2) != -1121680112) {
                                kg8.K("BlobCache", "invalid data file magic", null);
                                return false;
                            } else if (randomAccessFile.read(bArr2) != 4) {
                                kg8.K("BlobCache", "cannot read data file magic", null);
                                return false;
                            } else if (n0(0, bArr2) != -1121680112) {
                                kg8.K("BlobCache", "invalid data file magic", null);
                                return false;
                            } else {
                                FileChannel channel = randomAccessFile3.getChannel();
                                this.d = channel;
                                MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_WRITE, 0, randomAccessFile3.length());
                                this.e = map;
                                map.order(ByteOrder.LITTLE_ENDIAN);
                                t0();
                                return true;
                            }
                        }
                        kg8.K("BlobCache", "invalid active bytes", null);
                        return false;
                    }
                    kg8.K("BlobCache", "invalid active entries", null);
                    return false;
                }
                kg8.K("BlobCache", "invalid active region", null);
                return false;
            }
        } catch (IOException e) {
            kg8.o("BlobCache", "loadIndex failed.", e);
            return false;
        }
    }

    public final void t0() {
        RandomAccessFile randomAccessFile;
        int i = this.h;
        RandomAccessFile randomAccessFile2 = this.b;
        RandomAccessFile randomAccessFile3 = this.c;
        if (i == 0) {
            randomAccessFile = randomAccessFile2;
        } else {
            randomAccessFile = randomAccessFile3;
        }
        this.l = randomAccessFile;
        if (i != 1) {
            randomAccessFile2 = randomAccessFile3;
        }
        this.m = randomAccessFile2;
        randomAccessFile.setLength((long) this.j);
        this.l.seek((long) this.j);
        this.n = 32;
        this.o = 32;
        if (this.h == 0) {
            this.o = (this.f * 12) + 32;
        } else {
            this.n = (this.f * 12) + 32;
        }
    }
}
