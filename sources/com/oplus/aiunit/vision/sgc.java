package com.oplus.aiunit.vision;

import com.google.common.base.Ascii;
import java.util.Random;
import okhttp3.internal.connection.RealConnection;
import okio.internal.Buffer;

/* compiled from: MathLib.java */
/* loaded from: classes4.dex */
public final class sgc {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f9919a = {0, 1, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8, 8};
    public static final int[] b = {1, 5, 25, 125, 625, 3125, 15625, 78125, 390625, 1953125, 9765625, 48828125, 244140625, 1220703125};

    static {
        new Random();
    }

    public static int a(long j) {
        long j2 = j - ((j >>> 1) & 6148914691236517205L);
        long j3 = (j2 & 3689348814741910323L) + ((j2 >>> 2) & 3689348814741910323L);
        long j4 = 1085102592571150095L & (j3 + (j3 >>> 4));
        long j5 = j4 + (j4 >>> 8);
        long j6 = j5 + (j5 >>> 16);
        return ((int) (j6 + (j6 >>> 32))) & 127;
    }

    public static int b(long j) {
        int i = (int) (j >> 32);
        byte[] bArr = f9919a;
        if (i > 0) {
            if (i < 65536) {
                if (i < 256) {
                    return bArr[i] + 32;
                }
                return bArr[i >>> 8] + 40;
            } else if (i < 16777216) {
                return bArr[i >>> 16] + 48;
            } else {
                return bArr[i >>> 24] + 56;
            }
        } else if (i < 0) {
            return b(-(j + 1));
        } else {
            int i2 = (int) j;
            if (i2 < 0) {
                return 32;
            }
            if (i2 < 65536) {
                if (i2 < 256) {
                    return bArr[i2];
                }
                return bArr[i2 >>> 8] + 8;
            } else if (i2 < 16777216) {
                return bArr[i2 >>> 16] + Ascii.DLE;
            } else {
                return bArr[i2 >>> 24] + Ascii.CAN;
            }
        }
    }

    public static int c(int i) {
        if (i >= 0) {
            if (i >= 100000) {
                if (i >= 10000000) {
                    if (i >= 1000000000) {
                        return 10;
                    }
                    if (i >= 100000000) {
                        return 9;
                    }
                    return 8;
                } else if (i >= 1000000) {
                    return 7;
                } else {
                    return 6;
                }
            } else if (i >= 100) {
                if (i >= 10000) {
                    return 5;
                }
                if (i >= 1000) {
                    return 4;
                }
                return 3;
            } else if (i >= 10) {
                return 2;
            } else {
                return 1;
            }
        } else if (i == Integer.MIN_VALUE) {
            return 10;
        } else {
            return c(-i);
        }
    }

    public static int d(long j) {
        if (j >= 0) {
            if (j <= 2147483647L) {
                return c((int) j);
            }
            if (j >= 100000000000000L) {
                if (j >= 10000000000000000L) {
                    if (j >= 1000000000000000000L) {
                        return 19;
                    }
                    if (j >= 100000000000000000L) {
                        return 18;
                    }
                    return 17;
                } else if (j >= 1000000000000000L) {
                    return 16;
                } else {
                    return 15;
                }
            } else if (j >= 100000000000L) {
                if (j >= 10000000000000L) {
                    return 14;
                }
                if (j >= 1000000000000L) {
                    return 13;
                }
                return 12;
            } else if (j >= RealConnection.IDLE_CONNECTION_HEALTHY_NS) {
                return 11;
            } else {
                return 10;
            }
        } else if (j == Long.MIN_VALUE) {
            return 19;
        } else {
            return d(-j);
        }
    }

    public static int e(double d) {
        if (d > 0.0d) {
            int doubleToLongBits = ((int) (Double.doubleToLongBits(d) >> 52)) & 2047;
            if (doubleToLongBits == 2047) {
                throw new ArithmeticException("Infinity or NaN");
            } else if (doubleToLongBits == 0) {
                return e(d * 1.8014398509481984E16d) - 54;
            } else {
                return doubleToLongBits - 1023;
            }
        } else {
            throw new ArithmeticException("Negative number or zero");
        }
    }

    public static double f(int i, long j) {
        long j2;
        long j3;
        int i2;
        int i3 = i;
        long j4 = j;
        long j5 = 0;
        int i4 = (j4 > 0 ? 1 : (j4 == 0 ? 0 : -1));
        if (i4 == 0) {
            return 0.0d;
        }
        int i5 = 1;
        if (j4 == Long.MIN_VALUE) {
            return f(i3 + 1, Buffer.OVERFLOW_ZONE);
        }
        if (i4 < 0) {
            return -f(i3, -j4);
        }
        int[] iArr = b;
        int i6 = 0;
        if (i3 >= 0) {
            if (i3 > 308) {
                return Double.POSITIVE_INFINITY;
            }
            long j6 = j4 & 4294967295L;
            long j7 = j4 >>> 32;
            long j8 = 0;
            while (i3 != 0) {
                if (i3 >= iArr.length) {
                    i2 = iArr.length - i5;
                } else {
                    i2 = i3;
                }
                int i7 = iArr[i2];
                if (((int) j5) != 0) {
                    j5 *= (long) i7;
                }
                if (((int) j8) != 0) {
                    j8 *= (long) i7;
                }
                long j9 = (long) i7;
                long j10 = j8 + (j5 >>> 32);
                j5 &= 4294967295L;
                long j11 = (j6 * j9) + (j10 >>> 32);
                j8 = j10 & 4294967295L;
                j7 = (j7 * j9) + (j11 >>> 32);
                j6 = j11 & 4294967295L;
                i6 += i2;
                i3 -= i2;
                long j12 = j7 >>> 32;
                if (j12 != 0) {
                    i6 += 32;
                    j5 = j8;
                    j8 = j6;
                    j6 = j7 & 4294967295L;
                    j7 = j12;
                }
                i5 = 1;
            }
            int b2 = 31 - b(j7);
            int i8 = i6 - b2;
            if (b2 < 0) {
                j3 = j7 << 31;
                j2 = j6 >>> 1;
            } else {
                j3 = ((j7 << 32) | j6) << b2;
                j2 = j8 >>> (32 - b2);
            }
            return g(i8, j3 | j2);
        } else if (i3 < -344) {
            return 0.0d;
        } else {
            long j13 = 0;
            while (true) {
                int b3 = 63 - b(j4);
                long j14 = (j4 << b3) | (j13 >>> (63 - b3));
                long j15 = (j13 << b3) & Long.MAX_VALUE;
                int i9 = i6 - b3;
                if (i3 == 0) {
                    return g(i9, j14);
                }
                int i10 = -i3;
                if (i10 >= iArr.length) {
                    i10 = iArr.length - 1;
                }
                long j16 = j14 >>> 32;
                long j17 = (long) iArr[i10];
                long j18 = j16 / j17;
                long j19 = (j14 & 4294967295L) | ((j16 - (j18 * j17)) << 32);
                long j20 = j19 / j17;
                long j21 = ((j19 - (j20 * j17)) << 31) | (j15 >>> 32);
                long j22 = j21 / j17;
                j13 = (j22 << 32) | ((((j21 - (j22 * j17)) << 32) | (j15 & 4294967295L)) / j17);
                i3 += i10;
                i6 = i9 - i10;
                j4 = j20 | (j18 << 32);
            }
        }
    }

    public static double g(int i, long j) {
        long j2;
        int i2 = (j > 0 ? 1 : (j == 0 ? 0 : -1));
        if (i2 == 0) {
            return 0.0d;
        }
        if (j == Long.MIN_VALUE) {
            return g(i + 1, -4611686018427387904L);
        }
        if (i2 < 0) {
            return -g(i, -j);
        }
        int b2 = b(j) - 53;
        long j3 = ((long) i) + 1075 + ((long) b2);
        if (j3 >= 2047) {
            return Double.POSITIVE_INFINITY;
        }
        if (j3 > 0) {
            if (b2 > 0) {
                j2 = (j >> b2) + ((j >> (b2 - 1)) & 1);
            } else {
                j2 = j << (-b2);
            }
            if ((j2 >> 52) != 1) {
                j3++;
                if (j3 >= 2047) {
                    return Double.POSITIVE_INFINITY;
                }
            }
            return Double.longBitsToDouble((4503599627370495L & j2) | (j3 << 52));
        } else if (j3 <= -54) {
            return 0.0d;
        } else {
            return g(i + 54, j) / 1.8014398509481984E16d;
        }
    }

    public static long h(double d, int i) {
        boolean z;
        int i2;
        long j;
        long j2;
        int i3;
        int i4;
        long doubleToLongBits = Double.doubleToLongBits(d);
        long j3 = 0;
        int i5 = 1;
        if ((doubleToLongBits >> 63) != 0) {
            z = true;
        } else {
            z = false;
        }
        int i6 = ((int) (doubleToLongBits >> 52)) & 2047;
        long j4 = doubleToLongBits & 4503599627370495L;
        if (i6 == 2047) {
            throw new ArithmeticException("Cannot convert to long (Infinity or NaN)");
        } else if (i6 != 0) {
            long j5 = j4 | 4503599627370496L;
            int i7 = (i6 - 1023) - 52;
            int[] iArr = b;
            if (i >= 0) {
                long j6 = j5 & 4294967295L;
                long j7 = j5 >>> 32;
                long j8 = 0;
                int i8 = i;
                while (i8 != 0) {
                    if (i8 >= iArr.length) {
                        i4 = iArr.length - i5;
                    } else {
                        i4 = i8;
                    }
                    int i9 = iArr[i4];
                    if (((int) j8) != 0) {
                        j8 *= (long) i9;
                    }
                    if (((int) j3) != 0) {
                        j3 *= (long) i9;
                    }
                    long j9 = (long) i9;
                    long j10 = j3 + (j8 >>> 32);
                    j8 &= 4294967295L;
                    long j11 = (j6 * j9) + (j10 >>> 32);
                    j3 = j10 & 4294967295L;
                    j7 = (j7 * j9) + (j11 >>> 32);
                    long j12 = j11 & 4294967295L;
                    i7 += i4;
                    i8 -= i4;
                    long j13 = j7 >>> 32;
                    if (j13 != 0) {
                        i7 += 32;
                        j6 = j7 & 4294967295L;
                        j8 = j3;
                        j3 = j12;
                        j7 = j13;
                    } else {
                        j6 = j12;
                    }
                    i5 = 1;
                }
                int b2 = 31 - b(j7);
                i2 = i7 - b2;
                if (b2 < 0) {
                    j = (j7 << 31) | (j6 >>> 1);
                } else {
                    j = (((j7 << 32) | j6) << b2) | (j3 >>> (32 - b2));
                }
            } else {
                int i10 = i;
                int i11 = i7;
                long j14 = j5;
                long j15 = 0;
                while (true) {
                    int b3 = 63 - b(j14);
                    j2 = (j14 << b3) | (j15 >>> (63 - b3));
                    long j16 = (j15 << b3) & Long.MAX_VALUE;
                    i3 = i11 - b3;
                    if (i10 == 0) {
                        break;
                    }
                    int i12 = -i10;
                    if (i12 >= iArr.length) {
                        i12 = iArr.length - 1;
                    }
                    long j17 = j2 >>> 32;
                    long j18 = (long) iArr[i12];
                    long j19 = j17 / j18;
                    long j20 = (j2 & 4294967295L) | ((j17 - (j19 * j18)) << 32);
                    long j21 = j20 / j18;
                    long j22 = (j19 << 32) | j21;
                    long j23 = ((j20 - (j21 * j18)) << 31) | (j16 >>> 32);
                    long j24 = j23 / j18;
                    j15 = (((j16 & 4294967295L) | ((j23 - (j24 * j18)) << 32)) / j18) | (j24 << 32);
                    i10 += i12;
                    i11 = i3 - i12;
                    j14 = j22;
                    z = z;
                }
                j = j2;
                i2 = i3;
            }
            if (i2 > 0) {
                throw new ArithmeticException("Overflow");
            } else if (i2 < -63) {
                return 0;
            } else {
                long j25 = (j >> (-i2)) + ((j >> (-(i2 + 1))) & 1);
                if (z) {
                    return -j25;
                }
                return j25;
            }
        } else if (j4 == 0) {
            return 0;
        } else {
            return h(1.0E16d * d, i - 16);
        }
    }
}
