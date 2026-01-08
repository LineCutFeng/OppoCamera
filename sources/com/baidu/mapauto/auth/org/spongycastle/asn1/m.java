package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.baidu.mapauto.auth.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.commons.io.FilenameUtils;

/* loaded from: classes.dex */
public final class m extends r {
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    /* renamed from: a  reason: collision with root package name */
    public final String f826a;
    public byte[] b;

    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public final int f827a;
        public final byte[] b;

        public a(byte[] bArr) {
            this.f827a = com.baidu.mapauto.auth.org.spongycastle.util.a.b(bArr);
            this.b = bArr;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                return com.baidu.mapauto.auth.org.spongycastle.util.a.a(this.b, ((a) obj).b);
            }
            return false;
        }

        public final int hashCode() {
            return this.f827a;
        }
    }

    public m(byte[] bArr) {
        int i;
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = true;
        BigInteger bigInteger = null;
        int i2 = 0;
        long j = 0;
        while (i2 != bArr.length) {
            int i3 = bArr[i2] & 255;
            if (j <= 72057594037927808L) {
                i = i2;
                long j2 = j + ((long) (i3 & 127));
                if ((i3 & 128) == 0) {
                    if (z) {
                        if (j2 < 40) {
                            stringBuffer.append('0');
                        } else if (j2 < 80) {
                            stringBuffer.append('1');
                            j2 -= 40;
                        } else {
                            stringBuffer.append('2');
                            j2 -= 80;
                        }
                        z = false;
                    }
                    stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                    stringBuffer.append(j2);
                    j = 0;
                    i2 = i + 1;
                } else {
                    j = j2 << 7;
                    i2 = i + 1;
                }
            } else {
                i = i2;
                BigInteger or = (bigInteger == null ? BigInteger.valueOf(j) : bigInteger).or(BigInteger.valueOf((long) (i3 & 127)));
                if ((i3 & 128) == 0) {
                    if (z) {
                        stringBuffer.append('2');
                        or = or.subtract(BigInteger.valueOf(80));
                        z = false;
                    }
                    stringBuffer.append(FilenameUtils.EXTENSION_SEPARATOR);
                    stringBuffer.append(or);
                    bigInteger = null;
                    j = 0;
                    i2 = i + 1;
                } else {
                    bigInteger = or.shiftLeft(7);
                    i2 = i + 1;
                }
            }
        }
        this.f826a = stringBuffer.toString();
        this.b = com.baidu.mapauto.auth.org.spongycastle.util.a.a(bArr);
    }

    public static void a(ByteArrayOutputStream byteArrayOutputStream, BigInteger bigInteger) {
        int bitLength = (bigInteger.bitLength() + 6) / 7;
        if (bitLength == 0) {
            byteArrayOutputStream.write(0);
            return;
        }
        byte[] bArr = new byte[bitLength];
        int i = bitLength - 1;
        for (int i2 = i; i2 >= 0; i2--) {
            bArr[i2] = (byte) ((bigInteger.intValue() & 127) | 128);
            bigInteger = bigInteger.shiftRight(7);
        }
        bArr[i] = (byte) (bArr[i] & Byte.MAX_VALUE);
        byteArrayOutputStream.write(bArr, 0, bitLength);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final int e() {
        int length = i().length;
        return u1.a(length) + 1 + length;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean f() {
        return false;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r, com.baidu.mapauto.auth.org.spongycastle.asn1.l
    public final int hashCode() {
        return this.f826a.hashCode();
    }

    public final synchronized byte[] i() {
        String str;
        int i;
        int i2;
        String str2;
        int i3;
        boolean z;
        String str3;
        if (this.b == null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            String str4 = this.f826a;
            int indexOf = str4.indexOf(46, 0);
            if (indexOf == -1) {
                str = str4.substring(0);
                i = -1;
            } else {
                str = str4.substring(0, indexOf);
                i = indexOf + 1;
            }
            int parseInt = Integer.parseInt(str) * 40;
            if (i == -1) {
                i2 = i;
                str2 = null;
            } else {
                int indexOf2 = str4.indexOf(46, i);
                if (indexOf2 == -1) {
                    str2 = str4.substring(i);
                    i2 = -1;
                } else {
                    str2 = str4.substring(i, indexOf2);
                    i2 = indexOf2 + 1;
                }
            }
            int i4 = 18;
            if (str2.length() <= 18) {
                i3 = i2;
                long parseLong = Long.parseLong(str2) + ((long) parseInt);
                byte[] bArr = new byte[9];
                bArr[8] = (byte) (((int) parseLong) & 127);
                int i5 = 8;
                while (parseLong >= 128) {
                    parseLong >>= 7;
                    i5--;
                    bArr[i5] = (byte) ((((int) parseLong) & 127) | 128);
                }
                byteArrayOutputStream.write(bArr, i5, 9 - i5);
            } else {
                i3 = i2;
                a(byteArrayOutputStream, new BigInteger(str2).add(BigInteger.valueOf((long) parseInt)));
            }
            int i6 = i3;
            while (true) {
                if (i6 != -1) {
                    z = true;
                } else {
                    z = false;
                }
                if (!z) {
                    break;
                }
                if (i6 == -1) {
                    str3 = null;
                } else {
                    int indexOf3 = str4.indexOf(46, i6);
                    if (indexOf3 == -1) {
                        str3 = str4.substring(i6);
                        i6 = -1;
                    } else {
                        String substring = str4.substring(i6, indexOf3);
                        i6 = indexOf3 + 1;
                        str3 = substring;
                    }
                }
                if (str3.length() <= i4) {
                    long parseLong2 = Long.parseLong(str3);
                    byte[] bArr2 = new byte[9];
                    bArr2[8] = (byte) (((int) parseLong2) & 127);
                    int i7 = 8;
                    while (parseLong2 >= 128) {
                        parseLong2 >>= 7;
                        i7--;
                        bArr2[i7] = (byte) ((((int) parseLong2) & 127) | 128);
                    }
                    byteArrayOutputStream.write(bArr2, i7, 9 - i7);
                } else {
                    a(byteArrayOutputStream, new BigInteger(str3));
                }
                i4 = 18;
            }
            this.b = byteArrayOutputStream.toByteArray();
        }
        return this.b;
    }

    public final String toString() {
        return this.f826a;
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final boolean a(r rVar) {
        if (rVar == this) {
            return true;
        }
        if (!(rVar instanceof m)) {
            return false;
        }
        return this.f826a.equals(((m) rVar).f826a);
    }

    @Override // com.baidu.mapauto.auth.org.spongycastle.asn1.r
    public final void a(p pVar) {
        byte[] i = i();
        pVar.a(6);
        pVar.b(i.length);
        pVar.f831a.write(i);
    }

    public static m a(d dVar) {
        if (dVar == null || (dVar instanceof m)) {
            return (m) dVar;
        }
        if (dVar.c() instanceof m) {
            return (m) dVar.c();
        }
        if (dVar instanceof byte[]) {
            try {
                return (m) r.a((byte[]) dVar);
            } catch (IOException e) {
                StringBuilder a2 = b.a("failed to construct object identifier from byte[]: ");
                a2.append(e.getMessage());
                throw new IllegalArgumentException(a2.toString());
            }
        } else {
            StringBuilder a3 = b.a("illegal object in getInstance: ");
            a3.append(dVar.getClass().getName());
            throw new IllegalArgumentException(a3.toString());
        }
    }
}
