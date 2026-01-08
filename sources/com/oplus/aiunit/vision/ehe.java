package com.oplus.aiunit.vision;

import java.nio.charset.Charset;
import java.text.SimpleDateFormat;
import java.util.Arrays;

/* compiled from: OplusExifTag.java */
/* loaded from: classes9.dex */
public final class ehe {
    public static final int[] i;

    /* renamed from: a  reason: collision with root package name */
    public final short f3691a;
    public final short b;
    public boolean c;
    public int d;
    public int e;
    public Object f = null;
    public int g;
    public static final Charset h = Charset.forName("US-ASCII");
    public static final Long j = 3L;

    static {
        int[] iArr = new int[11];
        i = iArr;
        iArr[1] = 1;
        iArr[2] = 1;
        iArr[3] = 2;
        iArr[4] = 4;
        iArr[5] = 8;
        iArr[7] = 1;
        iArr[9] = 4;
        iArr[10] = 8;
        new SimpleDateFormat("yyyy:MM:dd HH:mm:ss");
    }

    public ehe(short s, short s2, int i2, int i3, boolean z) {
        this.f3691a = s;
        this.b = s2;
        this.d = i2;
        this.c = z;
        this.e = i3;
    }

    public static String b(short s) {
        switch (s) {
            case 1:
                return "UNSIGNED_BYTE";
            case 2:
                return "ASCII";
            case 3:
                return "UNSIGNED_SHORT";
            case 4:
                return "UNSIGNED_LONG";
            case 5:
                return "UNSIGNED_RATIONAL";
            case 6:
            case 8:
            default:
                return "";
            case 7:
                return "UNDEFINED";
            case 9:
                return "LONG";
            case 10:
                return "RATIONAL";
        }
    }

    public static boolean h(int i2) {
        if (i2 == 0 || i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
            return true;
        }
        return false;
    }

    public final boolean a(int i2) {
        if (!this.c || this.d == i2) {
            return false;
        }
        return true;
    }

    public final void c(byte[] bArr) {
        int length = bArr.length;
        short s = this.b;
        if (s == 7 || s == 1) {
            Object obj = this.f;
            int i2 = this.d;
            if (length > i2) {
                length = i2;
            }
            System.arraycopy(obj, 0, bArr, 0, length);
            return;
        }
        throw new IllegalArgumentException("Cannot get BYTE value from ".concat(b(s)));
    }

    public final int d() {
        return this.d * i[this.b];
    }

    public final she e(int i2) {
        short s = this.b;
        if (s == 10 || s == 5) {
            return ((she[]) this.f)[i2];
        }
        throw new IllegalArgumentException("Cannot get RATIONAL value from ".concat(b(s)));
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ehe)) {
            return false;
        }
        ehe ehe = (ehe) obj;
        if (ehe.f3691a != this.f3691a || ehe.d != this.d || ehe.b != this.b) {
            return false;
        }
        Object obj2 = this.f;
        if (obj2 != null) {
            Object obj3 = ehe.f;
            if (obj3 == null) {
                return false;
            }
            if (obj2 instanceof long[]) {
                if (!(obj3 instanceof long[])) {
                    return false;
                }
                return Arrays.equals((long[]) obj2, (long[]) obj3);
            } else if (obj2 instanceof she[]) {
                if (!(obj3 instanceof she[])) {
                    return false;
                }
                return Arrays.equals((she[]) obj2, (she[]) obj3);
            } else if (!(obj2 instanceof byte[])) {
                return obj2.equals(obj3);
            } else {
                if (!(obj3 instanceof byte[])) {
                    return false;
                }
                return Arrays.equals((byte[]) obj2, (byte[]) obj3);
            }
        } else if (ehe.f == null) {
            return true;
        } else {
            return false;
        }
    }

    public final String f() {
        Object obj = this.f;
        if (obj == null) {
            return null;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof byte[]) {
            return new String((byte[]) obj, h);
        }
        return null;
    }

    public final long g(int i2) {
        Object obj = this.f;
        if (obj instanceof long[]) {
            return ((long[]) obj)[i2];
        }
        if (obj instanceof byte[]) {
            return (long) ((byte[]) obj)[i2];
        }
        throw new IllegalArgumentException("Cannot get integer value from ".concat(b(this.b)));
    }

    public final int hashCode() {
        return toString().hashCode();
    }

    public final boolean i(int i2) {
        return l(new int[]{i2});
    }

    public final boolean j(String str) {
        short s = this.b;
        if (s != 2 && s != 7) {
            return false;
        }
        byte[] bytes = str.getBytes(h);
        if (bytes.length > 0) {
            if (!(bytes[bytes.length - 1] == 0 || s == 7)) {
                bytes = Arrays.copyOf(bytes, bytes.length + 1);
            }
        } else if (s == 2 && this.d == 1) {
            bytes = new byte[]{0};
        }
        int length = bytes.length;
        if (a(length)) {
            return false;
        }
        this.d = length;
        this.f = bytes;
        return true;
    }

    public final boolean k(byte[] bArr) {
        int length = bArr.length;
        if (a(length)) {
            return false;
        }
        short s = this.b;
        if (s != 1 && s != 7) {
            return false;
        }
        byte[] bArr2 = new byte[length];
        this.f = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, length);
        this.d = length;
        return true;
    }

    public final boolean l(int[] iArr) {
        boolean z;
        boolean z2;
        if (a(iArr.length)) {
            return false;
        }
        short s = this.b;
        if (!(s == 3 || s == 9 || s == 4)) {
            return false;
        }
        if (s == 3) {
            for (int i2 : iArr) {
                if (i2 > 65535 || i2 < 0) {
                    z2 = true;
                    break;
                }
            }
            z2 = false;
            if (z2) {
                return false;
            }
        }
        if (s == 4) {
            int length = iArr.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z = false;
                    break;
                } else if (iArr[i3] < 0) {
                    z = true;
                    break;
                } else {
                    i3++;
                }
            }
            if (z) {
                return false;
            }
        }
        long[] jArr = new long[iArr.length];
        for (int i4 = 0; i4 < iArr.length; i4++) {
            jArr[i4] = (long) iArr[i4];
        }
        this.f = jArr;
        this.d = iArr.length;
        return true;
    }

    public final boolean m(long[] jArr) {
        boolean z;
        if (a(jArr.length) || this.b != 4) {
            return false;
        }
        for (long j2 : jArr) {
            if (j2 < 0 || j2 > 4294967295L) {
                z = true;
                break;
            }
        }
        z = false;
        if (z) {
            return false;
        }
        this.f = jArr;
        this.d = jArr.length;
        return true;
    }

    public final boolean n(she[] sheArr) {
        boolean z;
        boolean z2;
        if (a(sheArr.length)) {
            return false;
        }
        short s = this.b;
        if (!(s == 5 || s == 10)) {
            return false;
        }
        if (s == 5) {
            for (she she : sheArr) {
                long j2 = she.f9930a;
                if (j2 >= 0) {
                    long j3 = she.b;
                    if (j3 >= 0 && j2 <= 4294967295L && j3 <= 4294967295L) {
                    }
                }
                z2 = true;
                break;
            }
            z2 = false;
            if (z2) {
                return false;
            }
        }
        if (s == 10) {
            for (she she2 : sheArr) {
                long j4 = she2.f9930a;
                if (j4 >= -2147483648L) {
                    long j5 = she2.b;
                    if (j5 >= -2147483648L && j4 <= 2147483647L && j5 <= 2147483647L) {
                    }
                }
                z = true;
                break;
            }
            z = false;
            if (z) {
                return false;
            }
        }
        this.f = sheArr;
        this.d = sheArr.length;
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("tag id: %04X\n", Short.valueOf(this.f3691a)));
        sb.append("ifd id: ");
        sb.append(this.e);
        sb.append("\ntype: ");
        short s = this.b;
        sb.append(b(s));
        sb.append("\ncount: ");
        sb.append(this.d);
        sb.append("\noffset: ");
        sb.append(this.g);
        sb.append("\nvalue: ");
        Object obj = this.f;
        String str = "";
        if (obj != null) {
            if (obj instanceof byte[]) {
                str = s == 2 ? new String((byte[]) obj, h) : Arrays.toString((byte[]) obj);
            } else if (obj instanceof long[]) {
                long[] jArr = (long[]) obj;
                str = jArr.length == 1 ? String.valueOf(jArr[0]) : Arrays.toString(jArr);
            } else if (obj instanceof Object[]) {
                Object[] objArr = (Object[]) obj;
                if (objArr.length == 1) {
                    Object obj2 = objArr[0];
                    if (obj2 != null) {
                        str = obj2.toString();
                    }
                } else {
                    str = Arrays.toString(objArr);
                }
            } else {
                str = obj.toString();
            }
        }
        return vdo.a(sb, str, "\n");
    }
}
