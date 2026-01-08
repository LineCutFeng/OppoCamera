package com.oplus.aiunit.vision;

import com.allawn.cryptography.util.cbor.AdditionalInformationEnum;
import com.allawn.cryptography.util.cbor.CborException;
import com.allawn.cryptography.util.cbor.CborOtherEnum;
import com.allawn.cryptography.util.cbor.CborSimpleValueEnum;
import com.oplus.tbl.exoplayer2.analytics.AnalyticsListener;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import kotlin.UShort;

/* compiled from: CborDecoder.java */
/* loaded from: classes.dex */
public final class r83 {

    /* renamed from: a  reason: collision with root package name */
    public final InputStream f9319a;
    public int b = -1;

    /* compiled from: CborDecoder.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f9320a;

        static {
            int[] iArr = new int[AdditionalInformationEnum.values().length];
            f9320a = iArr;
            try {
                iArr[AdditionalInformationEnum.DIRECT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9320a[AdditionalInformationEnum.ONE_BYTE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9320a[AdditionalInformationEnum.TWO_BYTES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9320a[AdditionalInformationEnum.FOUR_BYTES.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9320a[AdditionalInformationEnum.EIGHT_BYTES.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f9320a[AdditionalInformationEnum.INDEFINITE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9320a[AdditionalInformationEnum.RESERVED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public r83(ByteArrayInputStream byteArrayInputStream) {
        this.f9319a = byteArrayInputStream;
    }

    public final p83 a(int i, long j) {
        long longValue = g(i).longValue();
        p83 p83 = new p83(j);
        int i2 = (longValue > -1 ? 1 : (longValue == -1 ? 0 : -1));
        ArrayList<z83> arrayList = p83.c;
        if (i2 == 0) {
            p83.d = true;
            while (true) {
                z83 d = d();
                if (d == null) {
                    throw new CborException("Unexpected end of stream");
                } else if (new a93(CborOtherEnum.BREAK).equals(d)) {
                    break;
                } else {
                    arrayList.add(d);
                }
            }
        } else {
            for (long j2 = 0; j2 < longValue; j2++) {
                z83 d2 = d();
                if (d2 != null) {
                    arrayList.add(d2);
                } else {
                    throw new CborException("Unexpected end of stream");
                }
            }
        }
        return p83;
    }

    public final q83 b(int i, long j) {
        long longValue = g(i).longValue();
        if (longValue != -1) {
            return new q83(h(longValue), j);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            z83 d = d();
            if (d == null) {
                throw new CborException("Unexpected end of stream");
            } else if (new a93(CborOtherEnum.BREAK).equals(d)) {
                return new q83(byteArrayOutputStream.toByteArray(), j);
            } else {
                int i2 = d.f12880a;
                if (i2 == 2) {
                    byte[] bArr = ((q83) d).c;
                    if (bArr != null) {
                        byteArrayOutputStream.write(bArr, 0, bArr.length);
                    }
                } else {
                    throw new CborException(bic.a("Unexpected major type ", i2));
                }
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:16:0x004b, code lost:
        throw new com.allawn.cryptography.util.cbor.CborException("Unexpected end of stream");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.oplus.aiunit.vision.x83 c(int r9, long r10) {
        /*
            r8 = this;
            java.math.BigInteger r9 = r8.g(r9)
            long r0 = r9.longValue()
            com.oplus.aiunit.vision.x83 r9 = new com.oplus.aiunit.vision.x83
            r9.<init>(r10)
            r10 = -1
            int r10 = (r0 > r10 ? 1 : (r0 == r10 ? 0 : -1))
            java.util.LinkedHashMap<com.oplus.aiunit.vision.z83, com.oplus.aiunit.vision.z83> r11 = r9.c
            java.lang.String r2 = "Duplicate key found in map"
            java.lang.String r3 = "Unexpected end of stream"
            if (r10 != 0) goto L_0x004c
            r10 = 1
            r9.d = r10
        L_0x001c:
            com.oplus.aiunit.vision.z83 r10 = r8.d()
            com.oplus.aiunit.vision.a93 r0 = new com.oplus.aiunit.vision.a93
            com.allawn.cryptography.util.cbor.CborOtherEnum r1 = com.allawn.cryptography.util.cbor.CborOtherEnum.BREAK
            r0.<init>(r1)
            boolean r0 = r0.equals(r10)
            if (r0 == 0) goto L_0x002e
            goto L_0x0077
        L_0x002e:
            com.oplus.aiunit.vision.z83 r0 = r8.d()
            if (r10 == 0) goto L_0x0046
            if (r0 == 0) goto L_0x0046
            boolean r1 = r11.containsKey(r10)
            if (r1 != 0) goto L_0x0040
            r11.put(r10, r0)
            goto L_0x001c
        L_0x0040:
            com.allawn.cryptography.util.cbor.CborException r8 = new com.allawn.cryptography.util.cbor.CborException
            r8.<init>(r2)
            throw r8
        L_0x0046:
            com.allawn.cryptography.util.cbor.CborException r8 = new com.allawn.cryptography.util.cbor.CborException
            r8.<init>(r3)
            throw r8
        L_0x004c:
            r4 = 0
        L_0x004e:
            int r10 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r10 >= 0) goto L_0x0077
            com.oplus.aiunit.vision.z83 r10 = r8.d()
            com.oplus.aiunit.vision.z83 r6 = r8.d()
            if (r10 == 0) goto L_0x0071
            if (r6 == 0) goto L_0x0071
            boolean r7 = r11.containsKey(r10)
            if (r7 != 0) goto L_0x006b
            r11.put(r10, r6)
            r6 = 1
            long r4 = r4 + r6
            goto L_0x004e
        L_0x006b:
            com.allawn.cryptography.util.cbor.CborException r8 = new com.allawn.cryptography.util.cbor.CborException
            r8.<init>(r2)
            throw r8
        L_0x0071:
            com.allawn.cryptography.util.cbor.CborException r8 = new com.allawn.cryptography.util.cbor.CborException
            r8.<init>(r3)
            throw r8
        L_0x0077:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r83.c(int, long):com.oplus.aiunit.vision.x83");
    }

    public final z83 d() {
        int i = this.b;
        char c = 65535;
        this.b = -1;
        try {
            int read = this.f9319a.read();
            if (read == -1) {
                return null;
            }
            boolean z = false;
            switch (read >> 5) {
                case 0:
                    c = 0;
                    break;
                case 1:
                    c = 1;
                    break;
                case 2:
                    c = 2;
                    break;
                case 3:
                    c = 3;
                    break;
                case 4:
                    c = 4;
                    break;
                case 5:
                    c = 5;
                    break;
                case 6:
                    c = 6;
                    break;
                case 7:
                    c = 7;
                    break;
            }
            if (c == 0) {
                return new g93(g(read), i);
            }
            if (c == 1) {
                return new y83(BigInteger.valueOf(-1).subtract(g(read)), (long) i);
            } else if (c == 2) {
                return b(read, (long) i);
            } else {
                if (c == 3) {
                    return f(read, (long) i);
                }
                if (c == 4) {
                    return a(read, (long) i);
                }
                if (c == 5) {
                    return c(read, (long) i);
                }
                if (c == 6) {
                    long longValue = g(read).longValue();
                    if (longValue >= -1 && longValue <= 2147483647L) {
                        z = true;
                    }
                    if (z) {
                        this.b = (int) longValue;
                    }
                    return d();
                } else if (c == 7) {
                    return e(read, (long) i);
                } else {
                    throw new CborException("Not implemented major type " + read);
                }
            }
        } catch (IOException e) {
            throw new CborException(e);
        }
    }

    public final a93 e(int i, long j) {
        float f;
        int i2;
        int i3;
        CborOtherEnum type = CborOtherEnum.getType(i);
        if (type == CborOtherEnum.SIMPLE_VALUE) {
            CborSimpleValueEnum type2 = CborSimpleValueEnum.getType(i);
            CborSimpleValueEnum cborSimpleValueEnum = CborSimpleValueEnum.FALSE;
            if (type2 == cborSimpleValueEnum) {
                return new c93(cborSimpleValueEnum, j);
            }
            CborSimpleValueEnum cborSimpleValueEnum2 = CborSimpleValueEnum.TRUE;
            if (type2 == cborSimpleValueEnum2) {
                return new c93(cborSimpleValueEnum2, j);
            }
            CborSimpleValueEnum cborSimpleValueEnum3 = CborSimpleValueEnum.NULL;
            if (type2 == cborSimpleValueEnum3) {
                return new c93(cborSimpleValueEnum3, j);
            }
            CborSimpleValueEnum cborSimpleValueEnum4 = CborSimpleValueEnum.UNDEFINED;
            if (type2 == cborSimpleValueEnum4) {
                return new c93(cborSimpleValueEnum4, j);
            }
            if (type2 == CborSimpleValueEnum.UNASSIGNED) {
                c93 c93 = new c93(i & 31);
                c93.a(j);
                return c93;
            }
            throw new CborException("Not implemented");
        } else if (type == CborOtherEnum.SIMPLE_VALUE_FOLLOWING_BYTE) {
            try {
                int read = this.f9319a.read();
                if (read != -1) {
                    return new c93(read);
                }
                throw new IOException("Unexpected end of stream");
            } catch (IOException e) {
                throw new CborException(e);
            }
        } else {
            int i4 = 0;
            if (type == CborOtherEnum.IEEE_754_HALF_PRECISION_FLOAT) {
                byte[] h = h(2);
                int i5 = ((short) (((short) (h[1] & 255)) | ((short) ((h[0] & 255) << 8)))) & UShort.MAX_VALUE;
                int i6 = 32768 & i5;
                int i7 = (i5 >>> 10) & 31;
                int i8 = i5 & AnalyticsListener.EVENT_DROPPED_VIDEO_FRAMES;
                if (i7 != 0) {
                    int i9 = i8 << 13;
                    if (i7 == 31) {
                        i3 = 255;
                    } else {
                        i3 = (i7 - 15) + 127;
                    }
                    i2 = i9;
                    i4 = i3;
                } else if (i8 != 0) {
                    f = Float.intBitsToFloat(i8 + 1056964608) - Float.intBitsToFloat(1056964608);
                    if (i6 != 0) {
                        f = -f;
                    }
                    return new u83(f, j);
                } else {
                    i2 = 0;
                }
                f = Float.intBitsToFloat(i2 | (i6 << 16) | (i4 << 23));
                return new u83(f, j);
            } else if (type == CborOtherEnum.IEEE_754_SINGLE_PRECISION_FLOAT) {
                byte[] h2 = h(4);
                return new b93(Float.intBitsToFloat((h2[3] & 255) | (((((((h2[0] & 255) | 0) << 8) | (h2[1] & 255)) << 8) | (h2[2] & 255)) << 8)), j);
            } else if (type == CborOtherEnum.IEEE_754_DOUBLE_PRECISION_FLOAT) {
                byte[] h3 = h(8);
                return new s83(Double.longBitsToDouble(((long) (h3[7] & 255)) | ((((((((((((((long) (h3[1] & 255)) | ((((long) (h3[0] & 255)) | 0) << 8)) << 8) | ((long) (h3[2] & 255))) << 8) | ((long) (h3[3] & 255))) << 8) | ((long) (h3[4] & 255))) << 8) | ((long) (h3[5] & 255))) << 8) | ((long) (h3[6] & 255))) << 8)), j);
            } else {
                CborOtherEnum cborOtherEnum = CborOtherEnum.BREAK;
                if (type == cborOtherEnum) {
                    return new a93(cborOtherEnum, j);
                }
                throw new CborException("Not implemented");
            }
        }
    }

    public final f93 f(int i, long j) {
        long longValue = g(i).longValue();
        if (longValue != -1) {
            return new f93(new String(h(longValue), StandardCharsets.UTF_8), j);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            z83 d = d();
            if (d == null) {
                throw new CborException("Unexpected end of stream");
            } else if (new a93(CborOtherEnum.BREAK).equals(d)) {
                return new f93(new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8), j);
            } else {
                int i2 = d.f12880a;
                if (i2 == 3) {
                    byte[] bytes = ((f93) d).c.getBytes(StandardCharsets.UTF_8);
                    byteArrayOutputStream.write(bytes, 0, bytes.length);
                } else {
                    throw new CborException(bic.a("Unexpected major type ", i2));
                }
            }
        }
    }

    public final BigInteger g(int i) {
        switch (a.f9320a[AdditionalInformationEnum.getAdditionalInfo(i).ordinal()]) {
            case 1:
                return BigInteger.valueOf((long) (i & 31));
            case 2:
                try {
                    int read = this.f9319a.read();
                    if (read != -1) {
                        return BigInteger.valueOf((long) read);
                    }
                    throw new IOException("Unexpected end of stream");
                } catch (IOException e) {
                    throw new CborException(e);
                }
            case 3:
                byte[] h = h(2);
                return BigInteger.valueOf(((long) (h[1] & 255)) | ((long) ((h[0] & 255) << 8)) | 0);
            case 4:
                byte[] h2 = h(4);
                return BigInteger.valueOf(((long) (h2[3] & 255)) | (((long) (h2[0] & 255)) << 24) | 0 | (((long) (h2[1] & 255)) << 16) | (((long) (h2[2] & 255)) << 8));
            case 5:
                BigInteger bigInteger = BigInteger.ZERO;
                byte[] h3 = h(8);
                return bigInteger.or(BigInteger.valueOf((long) (h3[0] & 255)).shiftLeft(56)).or(BigInteger.valueOf((long) (h3[1] & 255)).shiftLeft(48)).or(BigInteger.valueOf((long) (h3[2] & 255)).shiftLeft(40)).or(BigInteger.valueOf((long) (h3[3] & 255)).shiftLeft(32)).or(BigInteger.valueOf((long) (h3[4] & 255)).shiftLeft(24)).or(BigInteger.valueOf((long) (h3[5] & 255)).shiftLeft(16)).or(BigInteger.valueOf((long) (h3[6] & 255)).shiftLeft(8)).or(BigInteger.valueOf((long) (h3[7] & 255)));
            case 6:
                return BigInteger.valueOf(-1);
            default:
                throw new CborException("Reserved additional information");
        }
    }

    public final byte[] h(long j) {
        if (j <= 2147483647L) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            int i = (int) j;
            byte[] bArr = new byte[Math.min(i, 4096)];
            while (i > 0) {
                try {
                    int read = this.f9319a.read(bArr, 0, Math.min(i, 4096));
                    if (read != -1) {
                        byteArrayOutputStream.write(bArr, 0, read);
                        i -= read;
                    } else {
                        throw new IOException("Unexpected end of stream");
                    }
                } catch (IOException e) {
                    throw new CborException(e);
                }
            }
            return byteArrayOutputStream.toByteArray();
        }
        throw new CborException("Decoding fixed size items is limited to Integer.MAX_VALUE");
    }
}
