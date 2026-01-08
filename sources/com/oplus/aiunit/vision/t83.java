package com.oplus.aiunit.vision;

import android.support.v4.media.session.PlaybackStateCompat;
import com.allawn.cryptography.util.cbor.AdditionalInformationEnum;
import com.allawn.cryptography.util.cbor.CborException;
import com.allawn.cryptography.util.cbor.CborOtherEnum;
import com.allawn.cryptography.util.cbor.CborSimpleValueEnum;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Set;

/* compiled from: CborEncoder.java */
/* loaded from: classes.dex */
public final class t83 {

    /* renamed from: a  reason: collision with root package name */
    public final OutputStream f10245a;

    /* compiled from: CborEncoder.java */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f10246a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[CborOtherEnum.values().length];
            b = iArr;
            try {
                iArr[CborOtherEnum.BREAK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[CborOtherEnum.SIMPLE_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[CborOtherEnum.RESERVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[CborOtherEnum.IEEE_754_HALF_PRECISION_FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[CborOtherEnum.IEEE_754_SINGLE_PRECISION_FLOAT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[CborOtherEnum.IEEE_754_DOUBLE_PRECISION_FLOAT.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[CborOtherEnum.SIMPLE_VALUE_FOLLOWING_BYTE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            int[] iArr2 = new int[CborSimpleValueEnum.values().length];
            f10246a = iArr2;
            try {
                iArr2[CborSimpleValueEnum.FALSE.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f10246a[CborSimpleValueEnum.NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f10246a[CborSimpleValueEnum.TRUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f10246a[CborSimpleValueEnum.UNDEFINED.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f10246a[CborSimpleValueEnum.UNASSIGNED.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f10246a[CborSimpleValueEnum.RESERVED.ordinal()] = 6;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public t83(ByteArrayOutputStream byteArrayOutputStream) {
        this.f10245a = byteArrayOutputStream;
    }

    public final void a(z83 z83) {
        boolean z;
        if (z83 == null) {
            z83 = new c93(CborSimpleValueEnum.NULL);
        }
        long j = z83.b;
        if (j != -1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            d(6, new d93(j).c);
        }
        if (z83 instanceof p83) {
            p83 p83 = (p83) z83;
            ArrayList<z83> arrayList = p83.c;
            if (p83.d) {
                f(AdditionalInformationEnum.INDEFINITE.getValue() | 128);
            } else {
                d(4, (long) arrayList.size());
            }
            Iterator<z83> it = arrayList.iterator();
            while (it.hasNext()) {
                a(it.next());
            }
            if (p83.d) {
                b(new a93(CborOtherEnum.BREAK));
            }
        } else if (z83 instanceof q83) {
            byte[] bArr = ((q83) z83).c;
            if (bArr == null) {
                b(new c93(CborSimpleValueEnum.NULL));
                return;
            }
            d(2, (long) bArr.length);
            g(bArr);
        } else if (z83 instanceof x83) {
            x83 x83 = (x83) z83;
            Set<z83> keySet = x83.c.keySet();
            if (x83.d) {
                f(AdditionalInformationEnum.INDEFINITE.getValue() | 160);
            } else {
                d(5, (long) keySet.size());
            }
            if (!keySet.isEmpty()) {
                if (x83.d) {
                    c(x83);
                    b(new a93(CborOtherEnum.BREAK));
                    return;
                }
                c(x83);
            }
        } else if (z83 instanceof a93) {
            b((a93) z83);
        } else if (z83 instanceof y83) {
            e(BigInteger.valueOf(-1).subtract(((y83) z83).c).abs(), 1);
        } else if (z83 instanceof f93) {
            String str = ((f93) z83).c;
            if (str == null) {
                b(new c93(CborSimpleValueEnum.NULL));
                return;
            }
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            d(3, (long) bytes.length);
            g(bytes);
        } else if (z83 instanceof g93) {
            e(((g93) z83).c, 0);
        } else if (z83 instanceof d93) {
            d(6, ((d93) z83).c);
        } else {
            throw new CborException("Can't encode \"" + z83 + "\" of type " + z83.getClass());
        }
    }

    public final void b(a93 a93) {
        int i;
        int[] iArr = a.b;
        CborOtherEnum cborOtherEnum = a93.c;
        switch (iArr[cborOtherEnum.ordinal()]) {
            case 1:
                f(255);
                return;
            case 2:
                c93 c93 = (c93) a93;
                int[] iArr2 = a.f10246a;
                CborSimpleValueEnum cborSimpleValueEnum = c93.d;
                switch (iArr2[cborSimpleValueEnum.ordinal()]) {
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                        f(cborSimpleValueEnum.getValue() | 224);
                        return;
                    case 5:
                        f(c93.e | 224);
                        return;
                    case 6:
                        return;
                    default:
                        StringBuilder sb = new StringBuilder("Encode invalid simple type: ");
                        sb.append(cborSimpleValueEnum);
                        throw new CborException(sb.toString());
                }
            case 3:
                throw new CborException("Reserved special type");
            case 4:
                if (a93 instanceof u83) {
                    int floatToIntBits = Float.floatToIntBits(((u83) a93).d);
                    int i2 = (floatToIntBits >>> 16) & 32768;
                    int i3 = (floatToIntBits + 4096) & Integer.MAX_VALUE;
                    if (i3 >= 1199570944) {
                        if ((Integer.MAX_VALUE & floatToIntBits) >= 1199570944) {
                            i2 |= 31744;
                            if (i3 >= 2139095040) {
                                i = (floatToIntBits & 8388607) >>> 13;
                                i2 |= i;
                            }
                        } else {
                            i2 |= 31743;
                        }
                        g(-7, (byte) ((i2 >> 8) & 255), (byte) ((i2 >> 0) & 255));
                        return;
                    }
                    if (i3 >= 947912704) {
                        i = (i3 - 939524096) >>> 13;
                    } else {
                        if (i3 >= 855638016) {
                            int i4 = (floatToIntBits & Integer.MAX_VALUE) >>> 23;
                            i = (((floatToIntBits & 8388607) | 8388608) + (8388608 >>> (i4 - 102))) >>> (126 - i4);
                        }
                        g(-7, (byte) ((i2 >> 8) & 255), (byte) ((i2 >> 0) & 255));
                        return;
                    }
                    i2 |= i;
                    g(-7, (byte) ((i2 >> 8) & 255), (byte) ((i2 >> 0) & 255));
                    return;
                }
                throw new CborException("Wrong data item type");
            case 5:
                if (a93 instanceof b93) {
                    int floatToRawIntBits = Float.floatToRawIntBits(((b93) a93).d);
                    g(-6, (byte) ((floatToRawIntBits >> 24) & 255), (byte) ((floatToRawIntBits >> 16) & 255), (byte) ((floatToRawIntBits >> 8) & 255), (byte) ((floatToRawIntBits >> 0) & 255));
                    return;
                }
                throw new CborException("Wrong data item type");
            case 6:
                if (a93 instanceof s83) {
                    long doubleToRawLongBits = Double.doubleToRawLongBits(((s83) a93).d);
                    g(-5, (byte) ((int) ((doubleToRawLongBits >> 56) & 255)), (byte) ((int) ((doubleToRawLongBits >> 48) & 255)), (byte) ((int) ((doubleToRawLongBits >> 40) & 255)), (byte) ((int) ((doubleToRawLongBits >> 32) & 255)), (byte) ((int) ((doubleToRawLongBits >> 24) & 255)), (byte) ((int) ((doubleToRawLongBits >> 16) & 255)), (byte) ((int) ((doubleToRawLongBits >> 8) & 255)), (byte) ((int) ((doubleToRawLongBits >> 0) & 255)));
                    return;
                }
                throw new CborException("Wrong data item type");
            case 7:
                if (a93 instanceof c93) {
                    g(-8, (byte) ((c93) a93).e);
                    return;
                }
                throw new CborException("Wrong data item type");
            default:
                StringBuilder sb2 = new StringBuilder("Encode invalid other type: ");
                sb2.append(cborOtherEnum);
                throw new CborException(sb2.toString());
        }
    }

    public final void c(x83 x83) {
        LinkedHashMap<z83, z83> linkedHashMap = x83.c;
        for (z83 z83 : linkedHashMap.keySet()) {
            a(z83);
            a(linkedHashMap.get(z83));
        }
    }

    public final void d(int i, long j) {
        e(BigInteger.valueOf(j), i);
    }

    public final void e(BigInteger bigInteger, int i) {
        int i2 = i << 5;
        if (bigInteger.compareTo(BigInteger.valueOf(24)) < 0) {
            f(bigInteger.intValue() | i2);
        } else if (bigInteger.compareTo(BigInteger.valueOf(256)) < 0) {
            g((byte) (AdditionalInformationEnum.ONE_BYTE.getValue() | i2), (byte) bigInteger.intValue());
        } else if (bigInteger.compareTo(BigInteger.valueOf(PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH)) < 0) {
            int value = AdditionalInformationEnum.TWO_BYTES.getValue() | i2;
            long longValue = bigInteger.longValue();
            g((byte) value, (byte) ((int) (longValue >> 8)), (byte) ((int) (longValue & 255)));
        } else if (bigInteger.compareTo(BigInteger.valueOf(4294967296L)) < 0) {
            int value2 = AdditionalInformationEnum.FOUR_BYTES.getValue() | i2;
            long longValue2 = bigInteger.longValue();
            g((byte) value2, (byte) ((int) ((longValue2 >> 24) & 255)), (byte) ((int) ((longValue2 >> 16) & 255)), (byte) ((int) ((longValue2 >> 8) & 255)), (byte) ((int) (longValue2 & 255)));
        } else if (bigInteger.compareTo(new BigInteger("18446744073709551616")) < 0) {
            int value3 = AdditionalInformationEnum.EIGHT_BYTES.getValue() | i2;
            BigInteger valueOf = BigInteger.valueOf(255);
            g((byte) value3, bigInteger.shiftRight(56).and(valueOf).byteValue(), bigInteger.shiftRight(48).and(valueOf).byteValue(), bigInteger.shiftRight(40).and(valueOf).byteValue(), bigInteger.shiftRight(32).and(valueOf).byteValue(), bigInteger.shiftRight(24).and(valueOf).byteValue(), bigInteger.shiftRight(16).and(valueOf).byteValue(), bigInteger.shiftRight(8).and(valueOf).byteValue(), bigInteger.and(valueOf).byteValue());
        } else {
            if (i == 1) {
                d(6, new d93(3).c);
            } else {
                d(6, new d93(2).c);
            }
            byte[] bArr = new q83(bigInteger.toByteArray()).c;
            if (bArr == null) {
                b(new c93(CborSimpleValueEnum.NULL));
                return;
            }
            d(2, (long) bArr.length);
            g(bArr);
        }
    }

    public final void f(int i) {
        try {
            this.f10245a.write(i);
        } catch (IOException e) {
            throw new CborException(e);
        }
    }

    public final void g(byte... bArr) {
        try {
            this.f10245a.write(bArr);
        } catch (IOException e) {
            throw new CborException(e);
        }
    }
}
