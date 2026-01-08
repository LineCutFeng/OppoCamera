package com.baidu.sec.privacy.f;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.oplus.tbl.exoplayer2.extractor.ts.TsExtractor;
import com.videoeditor.requestconverter.utils.UriUtils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigInteger;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.IntBuffer;
import java.security.GeneralSecurityException;
import kotlin.io.encoding.Base64;
import okio.Utf8;

/* compiled from: CUIDV3Util.java */
/* loaded from: classes.dex */
public class b {
    public static final byte[] c;

    /* renamed from: a  reason: collision with root package name */
    public static final int[] f1212a = a(new byte[]{101, 120, 112, 97, 110, 100, 32, 51, 50, 45, 98, 121, 116, 101, 32, 107});
    public static final byte[] b = {34, 120, 93, Ascii.FS, 86, 125, 58, -72, 104, -79, 40, 125, 82, -26, -85, 124, -100, -25, Ascii.EM, 17, 88, -127, -116, -8, 0, 33, 70, -4, -1, -110, -69, -85, 5, 81, -70, -27, -98, -7, 42, 124, -74, 47, -120, 124, Ascii.DC4, -14, 74, -107, -69, 116, -101, -8, -89, -71, 99, -124, 9, 55, 107, -18, -114, 5, -79, 58, SignedBytes.MAX_POWER_OF_TWO, -110, -51, 78, -29, 69, -51, Utf8.REPLACEMENT_BYTE, -77, -73, 106, 43, 10, -95, -98, -112, -50, -87, -98, -91, -61, -39, 57, -75, -31, -85, 80, 89, 42, -25, 45, -119, -18, -90, -56, -101, -23, 59, -91, -52, 124, 83, Base64.padSymbol, -20, 119, -105, -74, 102, -27, 86, 17, -15, -110, 75, -59, 123, -24, 42, 117, 48, Ascii.VT, Ascii.VT, -127, 9, Ascii.FF, -57, 93, -92, -30, -47, -4, 109, -67, 101, 38, -91, -73, -75, -25, 66, -41, -43, -28, -84, -50, 33, -65, 10, -94, 5, -49, -36, SignedBytes.MAX_POWER_OF_TWO, -101, 87, -12, 78, 35, -44, 94, -53, -28, 115, 107, 117, -81, -6, 51, 86, 40, -108, -80, 110, -71, -30, -9, 49, -49, 100, 50, -41, Ascii.DC4, -97, 32, -34, -14, 60, -25, 53, -97, 35, -37, -122, -122, -80, 41, 54, 0, -9, -111, 55, 90, 17, 41, 82, -49, -73, 51, 9, 56, 92, 97, -126, 85, 4, -114, -48, 109, -57, 96, -31, -102, -71, -87, -76, -77, -52, 58, 107, 66, -103, 35, 5, 47, -112, 39, -58, 101, 77, -21, 4, -59, 41, -3, 35, -36, 44, 109, 40, -111, 115, Ascii.ETB};
    public static final byte[] d = {0, -113, 121, 53, -39, -71, -86, -23, -65, -85, -19, -120, 122, -49, 73, 81, -74, -13, 46, -59, -98, 59, -81, 55, Ascii.CAN, -24, -22, -60, -106, Ascii.US, 62, -3, 54, 6, -25, 67, 81, -87, -60, Ascii.CAN, 51, 57, -72, 9, -25, -62, -82, Ascii.FS, 83, -101, -89, 71, 91, -123, -48, 17, -83, -72, -76, 121, -121, 117, 73, -124, 105, 92, -84, Ascii.SO, -113, Ascii.DC4, -77, 54, 8, 40, -94, 47, -6, 39, 17, 10, Base64.padSymbol, 98, -87, -109, 69, 52, 9, -96, -2, 105, 108, 70, 88, -8, 75, -35, 32, -127, -100, 55, 9, -96, Ascii.DLE, 87, -79, -107, -83, -51, 0, 35, Base64.padSymbol, -70, 84, -124, -74, 41, Ascii.US, -99, 100, -114, -8, -125, 68, -122, 119, -105, -100, -20, 4, -76, 52, -90, -84, 46, 117, -23, -104, 93, -30, Base64.padSymbol, -80, 41, 47, -63, 17, -116, -97, -6, -99, -127, -127, -25, 51, -115, -73, -110, -73, 48, -41, -71, -29, 73, 89, 47, 104, 9, -104, 114, Ascii.NAK, 57, Ascii.NAK, -22, Base64.padSymbol, 107, -117, 70, 83, -58, 51, 69, -113, Byte.MIN_VALUE, 59, 50, -92, -62, -32, -14, 114, -112, 37, 110, 78, Utf8.REPLACEMENT_BYTE, -118, 59, 8, 56, -95, -60, 80, -28, -31, -116, Ascii.SUB, 41, -93, 125, -33, 94, -95, 67, -34, 75, 102, -1, 4, -112, 62, -43, -49, Ascii.SYN, 35, -31, 88, -44, -121, -58, 8, -23, Byte.MAX_VALUE, 33, Ascii.FS, -40, Ascii.GS, -54, 35, -53, 110, 56, 7, 101, -8, 34, -29, 66, -66, 72, 76, 5, 118, 57, 57, 96, Ascii.FS, -42, 103};

    static {
        byte[] bArr = new byte[TsExtractor.TS_STREAM_TYPE_AC3];
        // fill-array-data instruction
        bArr[0] = 0;
        bArr[1] = -70;
        bArr[2] = 42;
        bArr[3] = -20;
        bArr[4] = -46;
        bArr[5] = -12;
        bArr[6] = -1;
        bArr[7] = -114;
        bArr[8] = 74;
        bArr[9] = -47;
        bArr[10] = 126;
        bArr[11] = -90;
        bArr[12] = 23;
        bArr[13] = -7;
        bArr[14] = -79;
        bArr[15] = -117;
        bArr[16] = -90;
        bArr[17] = 82;
        bArr[18] = 94;
        bArr[19] = 22;
        bArr[20] = -56;
        bArr[21] = 34;
        bArr[22] = -71;
        bArr[23] = -22;
        bArr[24] = 52;
        bArr[25] = 103;
        bArr[26] = -86;
        bArr[27] = -90;
        bArr[28] = -58;
        bArr[29] = -3;
        bArr[30] = 60;
        bArr[31] = -16;
        bArr[32] = 92;
        bArr[33] = 55;
        bArr[34] = 73;
        bArr[35] = -24;
        bArr[36] = 47;
        bArr[37] = -125;
        bArr[38] = 16;
        bArr[39] = 17;
        bArr[40] = -96;
        bArr[41] = -42;
        bArr[42] = 96;
        bArr[43] = 93;
        bArr[44] = 61;
        bArr[45] = -90;
        bArr[46] = 43;
        bArr[47] = -72;
        bArr[48] = -47;
        bArr[49] = 68;
        bArr[50] = 59;
        bArr[51] = -106;
        bArr[52] = -59;
        bArr[53] = 67;
        bArr[54] = 103;
        bArr[55] = 34;
        bArr[56] = 69;
        bArr[57] = -88;
        bArr[58] = -92;
        bArr[59] = -19;
        bArr[60] = -15;
        bArr[61] = -112;
        bArr[62] = 58;
        bArr[63] = 17;
        bArr[64] = 94;
        bArr[65] = 38;
        bArr[66] = -48;
        bArr[67] = 35;
        bArr[68] = -62;
        bArr[69] = 23;
        bArr[70] = -56;
        bArr[71] = -65;
        bArr[72] = -2;
        bArr[73] = 43;
        bArr[74] = 65;
        bArr[75] = -119;
        bArr[76] = -50;
        bArr[77] = -59;
        bArr[78] = -90;
        bArr[79] = -119;
        bArr[80] = 17;
        bArr[81] = -66;
        bArr[82] = -99;
        bArr[83] = 90;
        bArr[84] = -71;
        bArr[85] = -111;
        bArr[86] = -64;
        bArr[87] = 10;
        bArr[88] = -30;
        bArr[89] = -64;
        bArr[90] = 70;
        bArr[91] = 52;
        bArr[92] = 97;
        bArr[93] = 33;
        bArr[94] = 114;
        bArr[95] = -15;
        bArr[96] = 63;
        bArr[97] = 71;
        bArr[98] = -54;
        bArr[99] = -54;
        bArr[100] = -76;
        bArr[101] = -6;
        bArr[102] = 79;
        bArr[103] = -53;
        bArr[104] = 24;
        bArr[105] = 79;
        bArr[106] = -81;
        bArr[107] = 24;
        bArr[108] = -48;
        bArr[109] = 1;
        bArr[110] = 23;
        bArr[111] = -63;
        bArr[112] = 89;
        bArr[113] = -86;
        bArr[114] = -83;
        bArr[115] = -121;
        bArr[116] = -1;
        bArr[117] = 42;
        bArr[118] = Byte.MAX_VALUE;
        bArr[119] = -46;
        bArr[120] = 93;
        bArr[121] = 3;
        bArr[122] = 77;
        bArr[123] = -39;
        bArr[124] = -81;
        bArr[125] = 123;
        bArr[126] = 114;
        bArr[127] = 20;
        bArr[128] = 89;
        c = bArr;
    }

    public static int a(int i, int i2) {
        return (i >>> (-i2)) | (i << i2);
    }

    @SuppressLint({"NewApi"})
    public static String b(Context context) {
        try {
            Uri parse = Uri.parse(UriUtils.CONTENT_PREFIX + context.getPackageName() + ".helios.ipc.default");
            IBinder binder = context.getContentResolver().call(parse, "_method_get_bridge", "", new Bundle()).getBinder("bridge_binder");
            Parcel obtain = Parcel.obtain();
            Parcel obtain2 = Parcel.obtain();
            obtain.writeInterfaceToken("com.baidu.helios.bridge.multiprocess.IMultiProcessBridge");
            obtain.writeString("aid");
            binder.transact(1, obtain, obtain2, 0);
            obtain2.readException();
            if (obtain2.readInt() != 0) {
                return ((Bundle) Bundle.CREATOR.createFromParcel(obtain2)).getString("id");
            }
        } catch (Throwable th) {
            c.a(th);
        }
        return "";
    }

    public static String a(Context context) {
        Throwable th;
        ByteArrayOutputStream byteArrayOutputStream;
        FileInputStream fileInputStream = null;
        try {
            File a2 = com.baidu.sec.privacy.b.b.a(context).a(context.getFilesDir().getParent() + "/.helios/ids/aid/aid.dat");
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                FileInputStream fileInputStream2 = new FileInputStream(a2);
                try {
                    byte[] bArr = new byte[32];
                    while (true) {
                        int read = fileInputStream2.read(bArr);
                        if (read <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, read);
                    }
                    String str = new String(a(ByteBuffer.wrap(byteArrayOutputStream.toByteArray())), "UTF-8");
                    try {
                        fileInputStream2.close();
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        c.a(th2);
                    }
                    return str;
                } catch (Throwable th3) {
                    th = th3;
                    fileInputStream = fileInputStream2;
                    try {
                        c.a(th);
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th4) {
                                c.a(th4);
                                return "";
                            }
                        }
                        if (byteArrayOutputStream == null) {
                            return "";
                        }
                        byteArrayOutputStream.close();
                        return "";
                    } catch (Throwable th5) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (Throwable th6) {
                                c.a(th6);
                                throw th5;
                            }
                        }
                        if (byteArrayOutputStream != null) {
                            byteArrayOutputStream.close();
                        }
                        throw th5;
                    }
                }
            } catch (Throwable th7) {
                th = th7;
            }
        } catch (Throwable th8) {
            th = th8;
            byteArrayOutputStream = null;
        }
    }

    public static byte[] a(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() >= 12) {
            byte[] bArr = new byte[12];
            byteBuffer.get(bArr);
            ByteBuffer allocate = ByteBuffer.allocate(byteBuffer.remaining());
            a(bArr, a(), allocate, byteBuffer);
            return allocate.array();
        }
        throw new GeneralSecurityException("data too short");
    }

    public static void a(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i) {
        if (i < 0 || byteBuffer2.remaining() < i || byteBuffer3.remaining() < i || byteBuffer.remaining() < i) {
            throw new IllegalArgumentException("That combination of buffers, offsets and length to xor result in out-of-bond accesses.");
        }
        for (int i2 = 0; i2 < i; i2++) {
            byteBuffer.put((byte) (byteBuffer2.get() ^ byteBuffer3.get()));
        }
    }

    public static void a(byte[] bArr, byte[] bArr2, ByteBuffer byteBuffer, ByteBuffer byteBuffer2) {
        int remaining = byteBuffer2.remaining();
        int i = (remaining / 64) + 1;
        for (int i2 = 0; i2 < i; i2++) {
            ByteBuffer a2 = a(bArr, bArr2, i2 + 32);
            if (i2 == i - 1) {
                a(byteBuffer, byteBuffer2, a2, remaining % 64);
            } else {
                a(byteBuffer, byteBuffer2, a2, 64);
            }
        }
    }

    public static ByteBuffer a(byte[] bArr, byte[] bArr2, int i) {
        int[] a2 = a(a(bArr), a(bArr2), i);
        int[] iArr = (int[]) a2.clone();
        a(iArr);
        for (int i2 = 0; i2 < a2.length; i2++) {
            a2[i2] = a2[i2] + iArr[i2];
        }
        ByteBuffer order = ByteBuffer.allocate(64).order(ByteOrder.LITTLE_ENDIAN);
        order.asIntBuffer().put(a2, 0, 16);
        return order;
    }

    public static void a(int[] iArr) {
        for (int i = 0; i < 10; i++) {
            a(iArr, 0, 4, 8, 12);
            a(iArr, 1, 5, 9, 13);
            a(iArr, 2, 6, 10, 14);
            a(iArr, 3, 7, 11, 15);
            a(iArr, 0, 5, 10, 15);
            a(iArr, 1, 6, 11, 12);
            a(iArr, 2, 7, 8, 13);
            a(iArr, 3, 4, 9, 14);
        }
    }

    public static void a(int[] iArr, int i, int i2, int i3, int i4) {
        int i5 = iArr[i] + iArr[i2];
        iArr[i] = i5;
        int a2 = a(i5 ^ iArr[i4], 16);
        iArr[i4] = a2;
        int i6 = iArr[i3] + a2;
        iArr[i3] = i6;
        int a3 = a(iArr[i2] ^ i6, 12);
        iArr[i2] = a3;
        int i7 = iArr[i] + a3;
        iArr[i] = i7;
        int a4 = a(iArr[i4] ^ i7, 8);
        iArr[i4] = a4;
        int i8 = iArr[i3] + a4;
        iArr[i3] = i8;
        iArr[i2] = a(iArr[i2] ^ i8, 7);
    }

    public static byte[] a() {
        return new BigInteger(b).modPow(new BigInteger(c), new BigInteger(d)).toByteArray();
    }

    public static int[] a(int[] iArr, int[] iArr2, int i) {
        if (iArr.length == 3) {
            int[] iArr3 = new int[16];
            a(iArr3, iArr2);
            iArr3[12] = i;
            System.arraycopy(iArr, 0, iArr3, 13, iArr.length);
            return iArr3;
        }
        throw new IllegalArgumentException(String.format("need 96-bit param, but got a %d-bit param", Integer.valueOf(iArr.length * 32)));
    }

    public static int[] a(byte[] bArr) {
        IntBuffer asIntBuffer = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer();
        int[] iArr = new int[asIntBuffer.remaining()];
        asIntBuffer.get(iArr);
        return iArr;
    }

    public static void a(int[] iArr, int[] iArr2) {
        int[] iArr3 = f1212a;
        System.arraycopy(iArr3, 0, iArr, 0, iArr3.length);
        System.arraycopy(iArr2, 0, iArr, iArr3.length, 8);
    }
}
