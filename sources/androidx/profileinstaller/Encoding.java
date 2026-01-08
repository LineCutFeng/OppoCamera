package androidx.profileinstaller;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.oplus.aiunit.vision.bic;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;

/* access modifiers changed from: package-private */
@RequiresApi(19)
/* loaded from: classes.dex */
public class Encoding {
    static final int SIZEOF_BYTE = 8;
    static final int UINT_16_SIZE = 2;
    static final int UINT_32_SIZE = 4;
    static final int UINT_8_SIZE = 1;

    private Encoding() {
    }

    public static int bitsToBytes(int i) {
        return (((i + 8) - 1) & -8) / 8;
    }

    /* JADX INFO: finally extract failed */
    public static byte[] compress(@NonNull byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            deflaterOutputStream.write(bArr);
            deflaterOutputStream.close();
            deflater.end();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            deflater.end();
            throw th;
        }
    }

    @NonNull
    public static RuntimeException error(@Nullable String str) {
        return new IllegalStateException(str);
    }

    @NonNull
    public static byte[] read(@NonNull InputStream inputStream, int i) {
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = inputStream.read(bArr, i2, i - i2);
            if (read >= 0) {
                i2 += read;
            } else {
                throw error(bic.a("Not enough bytes to read: ", i));
            }
        }
        return bArr;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0059, code lost:
        if (r0.finished() == false) goto L_0x005f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x005e, code lost:
        return r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0065, code lost:
        throw error("Inflater did not finish");
     */
    @androidx.annotation.NonNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] readCompressed(@androidx.annotation.NonNull java.io.InputStream r8, int r9, int r10) {
        /*
            java.util.zip.Inflater r0 = new java.util.zip.Inflater
            r0.<init>()
            byte[] r1 = new byte[r10]     // Catch: all -> 0x0084
            r2 = 2048(0x800, float:2.87E-42)
            byte[] r2 = new byte[r2]     // Catch: all -> 0x0084
            r3 = 0
            r4 = r3
            r5 = r4
        L_0x000e:
            boolean r6 = r0.finished()     // Catch: all -> 0x0084
            if (r6 != 0) goto L_0x0053
            boolean r6 = r0.needsDictionary()     // Catch: all -> 0x0084
            if (r6 != 0) goto L_0x0053
            if (r4 >= r9) goto L_0x0053
            int r6 = r8.read(r2)     // Catch: all -> 0x0084
            if (r6 < 0) goto L_0x0038
            r0.setInput(r2, r3, r6)     // Catch: all -> 0x0084
            int r7 = r10 - r5
            int r7 = r0.inflate(r1, r5, r7)     // Catch: DataFormatException -> 0x002e, all -> 0x0084
            int r5 = r5 + r7
            int r4 = r4 + r6
            goto L_0x000e
        L_0x002e:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()     // Catch: all -> 0x0084
            java.lang.RuntimeException r8 = error(r8)     // Catch: all -> 0x0084
            throw r8     // Catch: all -> 0x0084
        L_0x0038:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: all -> 0x0084
            r8.<init>()     // Catch: all -> 0x0084
            java.lang.String r10 = "Invalid zip data. Stream ended after $totalBytesRead bytes. Expected "
            r8.append(r10)     // Catch: all -> 0x0084
            r8.append(r9)     // Catch: all -> 0x0084
            java.lang.String r9 = " bytes"
            r8.append(r9)     // Catch: all -> 0x0084
            java.lang.String r8 = r8.toString()     // Catch: all -> 0x0084
            java.lang.RuntimeException r8 = error(r8)     // Catch: all -> 0x0084
            throw r8     // Catch: all -> 0x0084
        L_0x0053:
            if (r4 != r9) goto L_0x0066
            boolean r8 = r0.finished()     // Catch: all -> 0x0084
            if (r8 == 0) goto L_0x005f
            r0.end()
            return r1
        L_0x005f:
            java.lang.String r8 = "Inflater did not finish"
            java.lang.RuntimeException r8 = error(r8)     // Catch: all -> 0x0084
            throw r8     // Catch: all -> 0x0084
        L_0x0066:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: all -> 0x0084
            r8.<init>()     // Catch: all -> 0x0084
            java.lang.String r10 = "Didn't read enough bytes during decompression. expected="
            r8.append(r10)     // Catch: all -> 0x0084
            r8.append(r9)     // Catch: all -> 0x0084
            java.lang.String r9 = " actual="
            r8.append(r9)     // Catch: all -> 0x0084
            r8.append(r4)     // Catch: all -> 0x0084
            java.lang.String r8 = r8.toString()     // Catch: all -> 0x0084
            java.lang.RuntimeException r8 = error(r8)     // Catch: all -> 0x0084
            throw r8     // Catch: all -> 0x0084
        L_0x0084:
            r8 = move-exception
            r0.end()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.profileinstaller.Encoding.readCompressed(java.io.InputStream, int, int):byte[]");
    }

    @NonNull
    public static String readString(InputStream inputStream, int i) {
        return new String(read(inputStream, i), StandardCharsets.UTF_8);
    }

    public static long readUInt(@NonNull InputStream inputStream, int i) {
        byte[] read = read(inputStream, i);
        long j = 0;
        for (int i2 = 0; i2 < i; i2++) {
            j += ((long) (read[i2] & 255)) << (i2 * 8);
        }
        return j;
    }

    public static int readUInt16(@NonNull InputStream inputStream) {
        return (int) readUInt(inputStream, 2);
    }

    public static long readUInt32(@NonNull InputStream inputStream) {
        return readUInt(inputStream, 4);
    }

    public static int readUInt8(@NonNull InputStream inputStream) {
        return (int) readUInt(inputStream, 1);
    }

    public static int utf8Length(@NonNull String str) {
        return str.getBytes(StandardCharsets.UTF_8).length;
    }

    public static void writeAll(@NonNull InputStream inputStream, @NonNull OutputStream outputStream) {
        byte[] bArr = new byte[512];
        while (true) {
            int read = inputStream.read(bArr);
            if (read > 0) {
                outputStream.write(bArr, 0, read);
            } else {
                return;
            }
        }
    }

    public static void writeCompressed(@NonNull OutputStream outputStream, byte[] bArr) {
        writeUInt32(outputStream, (long) bArr.length);
        byte[] compress = compress(bArr);
        writeUInt32(outputStream, (long) compress.length);
        outputStream.write(compress);
    }

    public static void writeString(@NonNull OutputStream outputStream, @NonNull String str) {
        outputStream.write(str.getBytes(StandardCharsets.UTF_8));
    }

    public static void writeUInt(@NonNull OutputStream outputStream, long j, int i) {
        byte[] bArr = new byte[i];
        for (int i2 = 0; i2 < i; i2++) {
            bArr[i2] = (byte) ((int) ((j >> (i2 * 8)) & 255));
        }
        outputStream.write(bArr);
    }

    public static void writeUInt16(@NonNull OutputStream outputStream, int i) {
        writeUInt(outputStream, (long) i, 2);
    }

    public static void writeUInt32(@NonNull OutputStream outputStream, long j) {
        writeUInt(outputStream, j, 4);
    }

    public static void writeUInt8(@NonNull OutputStream outputStream, int i) {
        writeUInt(outputStream, (long) i, 1);
    }
}
