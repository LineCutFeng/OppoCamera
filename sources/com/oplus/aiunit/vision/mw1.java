package com.oplus.aiunit.vision;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.oplus.gallery.foundation.fileaccess.extension.FileExtendedContainerExt;
import java.io.BufferedOutputStream;
import java.io.FileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BaseSuperTextImageCodec.java */
/* loaded from: classes9.dex */
public abstract class mw1 implements ona {

    /* renamed from: a  reason: collision with root package name */
    public final byte[] f7351a;
    public final String b;

    public mw1(String str, byte[] bArr) {
        this.f7351a = null;
        this.b = str;
        this.f7351a = bArr;
    }

    public final float[] b(RandomAccessFile randomAccessFile, int i, int i2, int i3) {
        if (i < 0 || i2 <= 0) {
            gf2.a(bl2.a("decodeCorrectVertex, offset = ", i, ", length = ", i2, ", version = "), i3, m(), null);
            return null;
        }
        try {
            kg8.e("BaseSuperTextImageCodec", "CorrectVertexCodec decode RandomAccessFile, offset = " + Integer.toHexString(i) + ", length = " + i2, null);
            byte[] bArr = new byte[i2];
            randomAccessFile.seek((long) i);
            if (randomAccessFile.read(bArr) < i2) {
                kg8.K("BaseSuperTextImageCodec", "decode,there may be a problem with the number of bytes read correctVertexByteBuffer.", null);
            }
            int i4 = i2 / 4;
            float[] fArr = new float[i4];
            int i5 = 0;
            for (int i6 = 0; i6 < i4; i6++) {
                long[] jArr = xw4.f12297a;
                fArr[i6] = Float.intBitsToFloat((bArr[i5 + 3] & 255) | 0 | ((bArr[i5 + 2] & 255) << 8) | ((bArr[i5 + 1] & 255) << 16) | ((bArr[i5] & 255) << 24));
                i5 += 4;
            }
            return fArr;
        } catch (Exception e) {
            kg8.o("BaseSuperTextImageCodec", "decode(RandomAccessFile buffer, int offset, int length)", e);
            return new float[0];
        }
    }

    public final int c(RandomAccessFile randomAccessFile, int i, int i2, int i3) {
        Integer num;
        if (i < 0 || i2 <= 0) {
            gf2.a(bl2.a("decodeEffectType, offset = ", i, ", length = ", i2, ", version = "), i3, m(), null);
            return 0;
        }
        try {
            kg8.e("BaseSuperTextImageCodec", "EffectTypeCodec decode , offset = " + Integer.toHexString(i) + ", length = " + i2, null);
            byte[] bArr = new byte[i2];
            randomAccessFile.seek((long) i);
            if (randomAccessFile.read(bArr) < i2) {
                kg8.K("BaseSuperTextImageCodec", "decode,there may be a problem with the number of bytes read effectTypeByteBuffer.", null);
            }
            num = Integer.valueOf(xw4.b(bArr));
        } catch (Exception e) {
            kg8.o("BaseSuperTextImageCodec", "decode RandomAccessFile ", e);
            num = 0;
        }
        return num.intValue();
    }

    @Nullable
    public final Bitmap d(@Nullable zil zil) {
        String str = this.b;
        if (!TextUtils.isEmpty(str)) {
            return e(zil, str);
        }
        kg8.o(m(), "decodeFileImpl bitmap is null", null);
        return null;
    }

    public final Bitmap e(zil zil, String str) {
        Throwable th;
        FileInputStream fileInputStream;
        Exception e;
        FileInputStream fileInputStream2 = null;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                try {
                    cjl cjl = zil.c;
                    zil.d = FileExtendedContainerExt.getOriginDataLength(zt4.f13129a, str, -1);
                    h(zil, str);
                    if (!zil.f13017a && cjl.f2823a == null) {
                        Bitmap decodeStream = BitmapFactory.decodeStream(fileInputStream, null, zil);
                        cjl.f2823a = decodeStream;
                        yfa.a(fileInputStream);
                        return decodeStream;
                    }
                    yfa.a(fileInputStream);
                    return null;
                } catch (Exception e2) {
                    e = e2;
                    kg8.o(m(), "decodeFileImpl", e);
                    yfa.a(fileInputStream);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream2 = fileInputStream;
                yfa.a(fileInputStream2);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            fileInputStream = null;
        } catch (Throwable th3) {
            th = th3;
            yfa.a(fileInputStream2);
            throw th;
        }
    }

    public final Bitmap f(RandomAccessFile randomAccessFile, int i, int i2, int i3) {
        if (i < 0 || i2 <= 0) {
            gf2.a(bl2.a("decodeOriginImage, offset = ", i, ", length = ", i2, ", version = "), i3, m(), null);
            return null;
        }
        try {
            kg8.e("BaseSuperTextImageCodec", "originImageCodec decode , offset = " + Integer.toHexString(i) + ", length = " + i2, null);
            byte[] bArr = new byte[i2];
            randomAccessFile.seek((long) i);
            if (randomAccessFile.read(bArr) < i2) {
                kg8.K("BaseSuperTextImageCodec", "decode,there may be a problem with the number of bytes read originImageByteBuffer.", null);
            }
            return BitmapFactory.decodeByteArray(bArr, 0, i2);
        } catch (Exception e) {
            kg8.o("BaseSuperTextImageCodec", "decode", e);
            return null;
        }
    }

    public final void g(RandomAccessFile randomAccessFile, zil zil) {
        int i;
        try {
            int i2 = zil.d;
            boolean a2 = xw4.a(t0d.a(randomAccessFile, i2), l());
            cjl cjl = zil.c;
            cjl.b = a2;
            if (!a2) {
                kg8.e(m(), "decodeSuperTextImage hasMagicNumber is false so return ", null);
                return;
            }
            try {
                randomAccessFile.seek(0);
                randomAccessFile.seek((long) (i2 - 4));
                i = randomAccessFile.readInt();
            } catch (Exception e) {
                kg8.o(m(), "getSotOffset RandomAccessFile", e);
                i = 0;
            }
            cjl.f = i;
            cjl.g = o(randomAccessFile, i2);
            randomAccessFile.seek(0);
            randomAccessFile.seek((long) (i2 - 4));
            int readInt = i2 - randomAccessFile.readInt();
            bjl[] bjlArr = cjl.g;
            if (bjlArr != null) {
                for (bjl bjl : bjlArr) {
                    byte[] bArr = bjl.f2398a;
                    int i3 = bjl.b;
                    int i4 = bjl.c;
                    int i5 = bjl.d;
                    if (xw4.a(bArr, cjl.l)) {
                        float[] b = b(randomAccessFile, i3 + readInt, i4, i5);
                        if (b != null) {
                            Intrinsics.checkNotNullParameter(b, "<set-?>");
                            cjl.c = b;
                        }
                    } else if (xw4.a(bArr, cjl.m)) {
                        cjl.e = c(randomAccessFile, i3 + readInt, i4, i5);
                    } else if (xw4.a(bArr, cjl.n) && !zil.f13017a) {
                        cjl.d = f(randomAccessFile, i3 + readInt, i4, i5);
                    }
                }
            }
        } catch (Exception e2) {
            kg8.o(m(), "decodeSuperTextImage RandomAccessFile", e2);
        }
    }

    public final void h(zil zil, String str) {
        Throwable th;
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        Exception e;
        try {
            randomAccessFile2 = null;
            try {
                randomAccessFile = new RandomAccessFile(str, "r");
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile = randomAccessFile2;
        }
        try {
            g(randomAccessFile, zil);
            yfa.a(randomAccessFile);
        } catch (Exception e3) {
            e = e3;
            randomAccessFile2 = randomAccessFile;
            kg8.o(m(), "decodeSuperTextImageRandomAccessFile", e);
            yfa.a(randomAccessFile2);
        } catch (Throwable th3) {
            th = th3;
            yfa.a(randomAccessFile);
            throw th;
        }
    }

    public final boolean i(@Nullable FileDescriptor fileDescriptor, @Nullable zil zil) {
        BufferedOutputStream bufferedOutputStream;
        Throwable th;
        IOException e;
        String str = this.b;
        BufferedOutputStream bufferedOutputStream2 = null;
        if (TextUtils.isEmpty(str)) {
            kg8.o(m(), "encodeFileImpl filePath is null so return false", null);
        } else {
            try {
                tt7 tt7 = new tt7(str);
                try {
                    byte[] j = j(zil, fileDescriptor, tt7);
                    if (j == null) {
                        kg8.o(m(), "encodeFileImpl data is null, return false", null);
                    } else {
                        if (tt7.e()) {
                            tt7.d();
                        }
                        bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(tt7.b));
                        try {
                            bufferedOutputStream.write(j);
                            bufferedOutputStream.flush();
                            yfa.a(bufferedOutputStream);
                            return true;
                        } catch (IOException e2) {
                            e = e2;
                            bufferedOutputStream2 = bufferedOutputStream;
                            kg8.o(m(), "encodeFileImpl: ", e);
                            yfa.a(bufferedOutputStream2);
                            return false;
                        } catch (Throwable th2) {
                            th = th2;
                            yfa.a(bufferedOutputStream);
                            throw th;
                        }
                    }
                } catch (IOException e3) {
                    e = e3;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedOutputStream = null;
            }
        }
        return false;
    }

    /* JADX WARNING: Removed duplicated region for block: B:113:0x01fd  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x02a0  */
    /* JADX WARNING: Removed duplicated region for block: B:138:0x02ac  */
    /* JADX WARNING: Removed duplicated region for block: B:171:0x01f0 A[SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final byte[] j(com.oplus.aiunit.vision.zil r24, java.io.FileDescriptor r25, com.oplus.aiunit.vision.tt7 r26) {
        /*
        // Method dump skipped, instructions count: 732
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.mw1.j(com.oplus.aiunit.vision.zil, java.io.FileDescriptor, com.oplus.aiunit.vision.tt7):byte[]");
    }

    @Nullable
    public final bjl[] k(RandomAccessFile randomAccessFile, int i, int i2) {
        int i3;
        if (i2 <= 0 || (i3 = i2 * 14) >= i) {
            return null;
        }
        bjl[] bjlArr = new bjl[i2];
        byte[] bArr = new byte[i3];
        if (randomAccessFile.read(bArr) < i3) {
            kg8.K(m(), "getDataBlockInfos,there may be a problem with the number of bytes read by block Info.", null);
        }
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        for (int i4 = 0; i4 < i2; i4++) {
            byte[] bArr2 = new byte[2];
            wrap.get(bArr2);
            bjl bjl = new bjl(bArr2, wrap.getInt(), wrap.getInt(), wrap.getInt());
            String m = m();
            StringBuilder a2 = be8.a("getDataBlockInfos, index = ", i4, ", mTag = ");
            tb.b(bjl.f2398a, a2, ", mOffset = ");
            a2.append(bjl.b);
            a2.append(", mLength = ");
            d3c.a(a2, bjl.c, m, null);
            bjlArr[i4] = bjl;
        }
        return bjlArr;
    }

    public abstract byte[] l();

    public abstract String m();

    public final boolean n() {
        return xw4.a(this.f7351a, l());
    }

    public final bjl[] o(RandomAccessFile randomAccessFile, int i) {
        Exception e;
        try {
            randomAccessFile.seek(0);
            byte[] bArr = new byte[4];
            byte[] bArr2 = new byte[2];
            byte[] bArr3 = new byte[2];
            int i2 = (i - 4) - 4;
            randomAccessFile.seek((long) i2);
            if (randomAccessFile.read(bArr, 0, 4) < 4) {
                kg8.K(m(), "readSuperTextDataBlockInfo,there may be a problem with the number of bytes read magicNumber.", null);
            }
            int readInt = i - randomAccessFile.readInt();
            String m = m();
            kg8.e(m, "readSuperTextDataBlockInfo, magicNumber = " + Integer.toHexString(xw4.b(bArr)) + ", originDataLength = " + i + ", sotOffset = " + Integer.toHexString(readInt), null);
            if (!xw4.a(bArr, l()) && readInt >= 0 && readInt < i) {
                return null;
            }
            randomAccessFile.seek((long) readInt);
            if (randomAccessFile.read(bArr2, 0, 2) < 2) {
                kg8.K(m(), "readSuperTextDataBlockInfo,there may be a problem with the number of bytes read by block Info.", null);
            }
            String m2 = m();
            kg8.e(m2, "readSuperTextDataBlockInfo, sot = " + Integer.toHexString((bArr2[1] & 255) | ((bArr2[0] & 255) << 8)), null);
            if (!xw4.a(bArr2, cjl.j)) {
                return null;
            }
            int readInt2 = randomAccessFile.readInt();
            String m3 = m();
            kg8.e(m3, "readSuperTextDataBlockInfo, blockInfoCount = " + readInt2, null);
            try {
                bjl[] k = k(randomAccessFile, i2, readInt2);
                if (k == null) {
                    kg8.o(m(), "readSuperTextDataBlockInfo, blockInfos is null", null);
                    return null;
                }
                if (randomAccessFile.read(bArr3) < 2) {
                    kg8.K(m(), "readSuperTextDataBlockInfo,there may be a problem with the number of bytes read eot.", null);
                }
                String m4 = m();
                kg8.e(m4, "readSuperTextDataBlockInfo, eot = " + Integer.toHexString((bArr3[1] & 255) | ((bArr3[0] & 255) << 8)), null);
                if (xw4.a(bArr3, cjl.k)) {
                    return k;
                }
                kg8.o(m(), "readSuperTextDataBlockInfo end error.", null);
                return null;
            } catch (Exception e2) {
                e = e2;
                kg8.o(m(), "readSuperTextDataBlockInfo", e);
                return null;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
