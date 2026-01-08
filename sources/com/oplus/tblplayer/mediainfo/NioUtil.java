package com.oplus.tblplayer.mediainfo;

import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.nio.charset.StandardCharsets;

/* loaded from: classes10.dex */
public class NioUtil {
    private NioUtil() {
    }

    public static void closeQuietly(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static ByteBuffer fetchFromChannel(ReadableByteChannel readableByteChannel, int i) {
        ByteBuffer allocate = ByteBuffer.allocate(i);
        readFromChannel(readableByteChannel, allocate);
        allocate.flip();
        return allocate;
    }

    public static ByteBuffer from(ByteBuffer byteBuffer, int i) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        duplicate.position(duplicate.position() + i);
        return duplicate;
    }

    public static byte[] getBytes(String str) {
        if (str == null) {
            return null;
        }
        return str.getBytes(StandardCharsets.ISO_8859_1);
    }

    public static ByteBuffer read(ByteBuffer byteBuffer, int i) {
        ByteBuffer duplicate = byteBuffer.duplicate();
        int position = byteBuffer.position() + i;
        duplicate.limit(position);
        byteBuffer.position(position);
        return duplicate;
    }

    public static int readFromChannel(ReadableByteChannel readableByteChannel, ByteBuffer byteBuffer) {
        int position = byteBuffer.position();
        while (readableByteChannel.read(byteBuffer) != -1 && byteBuffer.hasRemaining()) {
        }
        return byteBuffer.position() - position;
    }

    public static String readString(ByteBuffer byteBuffer, int i) {
        return stringFromBytes(toArray(read(byteBuffer, i)));
    }

    public static int skip(ByteBuffer byteBuffer, int i) {
        int min = Math.min(byteBuffer.remaining(), i);
        byteBuffer.position(byteBuffer.position() + min);
        return min;
    }

    public static String stringFromBytes(byte[] bArr) {
        return new String(bArr, StandardCharsets.ISO_8859_1);
    }

    public static int sundaySearchStrByStr(byte[] bArr, byte[] bArr2) {
        int i;
        int i2 = 0;
        int i3 = 0;
        while (i2 < bArr2.length && i3 < bArr.length) {
            if (bArr2[i2] != bArr[i3]) {
                int length = (bArr2.length - i2) + i3;
                if (length >= bArr.length) {
                    break;
                }
                int i4 = 0;
                while (true) {
                    if (i4 >= bArr2.length) {
                        i4 = -1;
                        break;
                    } else if (bArr[length] == bArr2[i4]) {
                        break;
                    } else {
                        i4++;
                    }
                }
                if (i4 != -1) {
                    i = length - i4;
                } else {
                    i = length + 1;
                }
                i2 = 0;
                i3 = i;
            } else {
                i2++;
                if (i2 == bArr2.length) {
                    return i3;
                }
                i3++;
            }
            if (i3 >= bArr.length) {
                break;
            }
        }
        return -1;
    }

    public static byte[] toArray(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        byteBuffer.duplicate().get(bArr);
        return bArr;
    }

    public static long unsignedInt(int i) {
        return ((long) i) & 4294967295L;
    }

    public static ByteArrayChannelWrapper wrapByteArrayChannel(ByteArrayInputStream byteArrayInputStream) {
        return new ByteArrayChannelWrapper(byteArrayInputStream);
    }

    public static FileChannelWrapper wrapFileChannel(FileInputStream fileInputStream) {
        return new FileChannelWrapper(fileInputStream.getChannel());
    }

    public static FileChannelWrapper wrapFileChannel(RandomAccessFile randomAccessFile) {
        return new FileChannelWrapper(randomAccessFile.getChannel());
    }
}
