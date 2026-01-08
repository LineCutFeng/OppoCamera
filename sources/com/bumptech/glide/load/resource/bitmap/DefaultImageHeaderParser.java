package com.bumptech.glide.load.resource.bitmap;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.view.InputDeviceCompat;
import com.bumptech.glide.load.ImageHeaderParser;
import com.oplus.aiunit.vision.bl2;
import com.oplus.aiunit.vision.im5;
import com.oplus.aiunit.vision.k61;
import com.oplus.aiunit.vision.v61;
import com.oplus.aiunit.vision.zr2;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;

/* loaded from: classes5.dex */
public final class DefaultImageHeaderParser implements ImageHeaderParser {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f1259a = "Exif\u0000\u0000".getBytes(Charset.forName("UTF-8"));
    public static final int[] b = {0, 1, 1, 2, 4, 8, 1, 1, 2, 4, 8, 4, 8};

    /* loaded from: classes5.dex */
    public interface Reader {

        /* loaded from: classes5.dex */
        public static final class EndOfFileException extends IOException {
            private static final long serialVersionUID = 1;

            public EndOfFileException() {
                super("Unexpectedly reached end of a file");
            }
        }

        int a(int i, byte[] bArr);

        int b();

        short c();

        long skip(long j);
    }

    /* loaded from: classes5.dex */
    public static final class a implements Reader {

        /* renamed from: a  reason: collision with root package name */
        public final ByteBuffer f1260a;

        public a(ByteBuffer byteBuffer) {
            this.f1260a = byteBuffer;
            byteBuffer.order(ByteOrder.BIG_ENDIAN);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final int a(int i, byte[] bArr) {
            ByteBuffer byteBuffer = this.f1260a;
            int min = Math.min(i, byteBuffer.remaining());
            if (min == 0) {
                return -1;
            }
            byteBuffer.get(bArr, 0, min);
            return min;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final int b() {
            return c() | (c() << 8);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final short c() {
            ByteBuffer byteBuffer = this.f1260a;
            if (byteBuffer.remaining() >= 1) {
                return (short) (byteBuffer.get() & 255);
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final long skip(long j) {
            ByteBuffer byteBuffer = this.f1260a;
            int min = (int) Math.min((long) byteBuffer.remaining(), j);
            byteBuffer.position(byteBuffer.position() + min);
            return (long) min;
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final ByteBuffer f1261a;

        public b(byte[] bArr, int i) {
            this.f1261a = (ByteBuffer) ByteBuffer.wrap(bArr).order(ByteOrder.BIG_ENDIAN).limit(i);
        }

        public final short a(int i) {
            boolean z;
            ByteBuffer byteBuffer = this.f1261a;
            if (byteBuffer.remaining() - i >= 2) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return byteBuffer.getShort(i);
            }
            return -1;
        }
    }

    /* loaded from: classes5.dex */
    public static final class c implements Reader {

        /* renamed from: a  reason: collision with root package name */
        public final InputStream f1262a;

        public c(InputStream inputStream) {
            this.f1262a = inputStream;
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final int a(int i, byte[] bArr) {
            int i2 = 0;
            int i3 = 0;
            while (i2 < i && (i3 = this.f1262a.read(bArr, i2, i - i2)) != -1) {
                i2 += i3;
            }
            if (i2 != 0 || i3 != -1) {
                return i2;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final int b() {
            return c() | (c() << 8);
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final short c() {
            int read = this.f1262a.read();
            if (read != -1) {
                return (short) read;
            }
            throw new Reader.EndOfFileException();
        }

        @Override // com.bumptech.glide.load.resource.bitmap.DefaultImageHeaderParser.Reader
        public final long skip(long j) {
            if (j < 0) {
                return 0;
            }
            long j2 = j;
            while (j2 > 0) {
                InputStream inputStream = this.f1262a;
                long skip = inputStream.skip(j2);
                if (skip > 0) {
                    j2 -= skip;
                } else if (inputStream.read() == -1) {
                    break;
                } else {
                    j2--;
                }
            }
            return j - j2;
        }
    }

    public static int e(Reader reader, k61 k61) {
        boolean z;
        try {
            int b2 = reader.b();
            if ((b2 & 65496) == 65496 || b2 == 19789 || b2 == 18761) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Parser doesn't handle magic number: " + b2);
                }
                return -1;
            }
            int g = g(reader);
            if (g == -1) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Failed to parse exif segment length, or exif segment not found");
                }
                return -1;
            }
            byte[] bArr = (byte[]) k61.e(g, byte[].class);
            int h = h(reader, bArr, g);
            k61.put(bArr);
            return h;
        } catch (Reader.EndOfFileException unused) {
            return -1;
        }
    }

    @NonNull
    public static ImageHeaderParser.ImageType f(Reader reader) {
        boolean z;
        try {
            int b2 = reader.b();
            if (b2 == 65496) {
                return ImageHeaderParser.ImageType.JPEG;
            }
            int c2 = (b2 << 8) | reader.c();
            if (c2 == 4671814) {
                return ImageHeaderParser.ImageType.GIF;
            }
            int c3 = (c2 << 8) | reader.c();
            if (c3 == -1991225785) {
                reader.skip(21);
                try {
                    if (reader.c() >= 3) {
                        return ImageHeaderParser.ImageType.PNG_A;
                    }
                    return ImageHeaderParser.ImageType.PNG;
                } catch (Reader.EndOfFileException unused) {
                    return ImageHeaderParser.ImageType.PNG;
                }
            } else if (c3 == 1380533830) {
                reader.skip(4);
                if (((reader.b() << 16) | reader.b()) != 1464156752) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int b3 = (reader.b() << 16) | reader.b();
                if ((b3 & InputDeviceCompat.SOURCE_ANY) != 1448097792) {
                    return ImageHeaderParser.ImageType.UNKNOWN;
                }
                int i = b3 & 255;
                if (i == 88) {
                    reader.skip(4);
                    short c4 = reader.c();
                    if ((c4 & 2) != 0) {
                        return ImageHeaderParser.ImageType.ANIMATED_WEBP;
                    }
                    if ((c4 & 16) != 0) {
                        return ImageHeaderParser.ImageType.WEBP_A;
                    }
                    return ImageHeaderParser.ImageType.WEBP;
                } else if (i != 76) {
                    return ImageHeaderParser.ImageType.WEBP;
                } else {
                    reader.skip(4);
                    if ((reader.c() & 8) != 0) {
                        return ImageHeaderParser.ImageType.WEBP_A;
                    }
                    return ImageHeaderParser.ImageType.WEBP;
                }
            } else if (((reader.b() << 16) | reader.b()) != 1718909296) {
                return ImageHeaderParser.ImageType.UNKNOWN;
            } else {
                int b4 = (reader.b() << 16) | reader.b();
                if (b4 == 1635150195) {
                    return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                }
                int i2 = 0;
                if (b4 == 1635150182) {
                    z = true;
                } else {
                    z = false;
                }
                reader.skip(4);
                int i3 = c3 - 16;
                if (i3 % 4 == 0) {
                    while (i2 < 5 && i3 > 0) {
                        int b5 = (reader.b() << 16) | reader.b();
                        if (b5 == 1635150195) {
                            return ImageHeaderParser.ImageType.ANIMATED_AVIF;
                        }
                        if (b5 == 1635150182) {
                            z = true;
                        }
                        i2++;
                        i3 -= 4;
                    }
                }
                if (z) {
                    return ImageHeaderParser.ImageType.AVIF;
                }
                return ImageHeaderParser.ImageType.UNKNOWN;
            }
        } catch (Reader.EndOfFileException unused2) {
            return ImageHeaderParser.ImageType.UNKNOWN;
        }
    }

    public static int g(Reader reader) {
        short c2;
        int b2;
        long j;
        long skip;
        do {
            short c3 = reader.c();
            if (c3 != 255) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    zr2.c("Unknown segmentId=", c3, "DfltImageHeaderParser");
                }
                return -1;
            }
            c2 = reader.c();
            if (c2 == 218) {
                return -1;
            }
            if (c2 == 217) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    Log.d("DfltImageHeaderParser", "Found MARKER_EOI in exif segment");
                }
                return -1;
            }
            b2 = reader.b() - 2;
            if (c2 == 225) {
                return b2;
            }
            j = (long) b2;
            skip = reader.skip(j);
        } while (skip == j);
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            v61.c(bl2.a("Unable to skip enough data, type: ", c2, ", wanted to skip: ", b2, ", but actually skipped: "), skip, "DfltImageHeaderParser");
        }
        return -1;
    }

    public static int h(Reader reader, byte[] bArr, int i) {
        boolean z;
        ByteOrder byteOrder;
        boolean z2;
        int i2;
        int i3;
        int a2 = reader.a(i, bArr);
        if (a2 != i) {
            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                Log.d("DfltImageHeaderParser", "Unable to read exif segment data, length: " + i + ", actually read: " + a2);
            }
            return -1;
        }
        short s = 1;
        byte[] bArr2 = f1259a;
        if (bArr == null || i <= bArr2.length) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            int i4 = 0;
            while (true) {
                if (i4 >= bArr2.length) {
                    break;
                } else if (bArr[i4] != bArr2[i4]) {
                    z = false;
                    break;
                } else {
                    i4++;
                }
            }
        }
        if (z) {
            b bVar = new b(bArr, i);
            short a3 = bVar.a(6);
            if (a3 == 18761) {
                byteOrder = ByteOrder.LITTLE_ENDIAN;
            } else if (a3 != 19789) {
                if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                    zr2.c("Unknown endianness = ", a3, "DfltImageHeaderParser");
                }
                byteOrder = ByteOrder.BIG_ENDIAN;
            } else {
                byteOrder = ByteOrder.BIG_ENDIAN;
            }
            ByteBuffer byteBuffer = bVar.f1261a;
            byteBuffer.order(byteOrder);
            if (byteBuffer.remaining() - 10 >= 4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z2) {
                i2 = byteBuffer.getInt(10);
            } else {
                i2 = -1;
            }
            int i5 = i2 + 6;
            short a4 = bVar.a(i5);
            int i6 = 0;
            while (i6 < a4) {
                int i7 = (i6 * 12) + i5 + 2;
                short a5 = bVar.a(i7);
                if (a5 == 274) {
                    short a6 = bVar.a(i7 + 2);
                    if (a6 >= s && a6 <= 12) {
                        int i8 = i7 + 4;
                        if (byteBuffer.remaining() - i8 < 4) {
                            s = 0;
                        }
                        if (s != 0) {
                            i3 = byteBuffer.getInt(i8);
                        } else {
                            i3 = -1;
                        }
                        if (i3 >= 0) {
                            if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                StringBuilder a7 = bl2.a("Got tagIndex=", i6, " tagType=", a5, " formatCode=");
                                a7.append((int) a6);
                                a7.append(" componentCount=");
                                a7.append(i3);
                                Log.d("DfltImageHeaderParser", a7.toString());
                            }
                            int i9 = i3 + b[a6];
                            if (i9 <= 4) {
                                int i10 = i7 + 8;
                                if (i10 < 0 || i10 > byteBuffer.remaining()) {
                                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        Log.d("DfltImageHeaderParser", "Illegal tagValueOffset=" + i10 + " tagType=" + ((int) a5));
                                    }
                                } else if (i9 >= 0 && i9 + i10 <= byteBuffer.remaining()) {
                                    return bVar.a(i10);
                                } else {
                                    if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                        zr2.c("Illegal number of bytes for TI tag data tagType=", a5, "DfltImageHeaderParser");
                                    }
                                }
                            } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                                zr2.c("Got byte count > 4, not orientation, continuing, formatCode=", a6, "DfltImageHeaderParser");
                            }
                        } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                            Log.d("DfltImageHeaderParser", "Negative tiff component count");
                        }
                    } else if (Log.isLoggable("DfltImageHeaderParser", 3)) {
                        zr2.c("Got invalid format code = ", a6, "DfltImageHeaderParser");
                    }
                }
                i6++;
                s = 1;
            }
            return -1;
        }
        if (Log.isLoggable("DfltImageHeaderParser", 3)) {
            Log.d("DfltImageHeaderParser", "Missing jpeg exif preamble");
        }
        return -1;
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    public final ImageHeaderParser.ImageType a(@NonNull InputStream inputStream) {
        im5.b(inputStream);
        return f(new c(inputStream));
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final int b(@NonNull InputStream inputStream, @NonNull k61 k61) {
        im5.b(inputStream);
        c cVar = new c(inputStream);
        im5.b(k61);
        return e(cVar, k61);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    public final int c(@NonNull ByteBuffer byteBuffer, @NonNull k61 k61) {
        im5.b(byteBuffer);
        a aVar = new a(byteBuffer);
        im5.b(k61);
        return e(aVar, k61);
    }

    @Override // com.bumptech.glide.load.ImageHeaderParser
    @NonNull
    public final ImageHeaderParser.ImageType d(@NonNull ByteBuffer byteBuffer) {
        im5.b(byteBuffer);
        return f(new a(byteBuffer));
    }
}
