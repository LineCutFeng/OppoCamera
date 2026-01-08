package com.oplus.aiunit.vision;

import com.google.common.base.Ascii;
import com.heytap.nearx.protobuff.wire.FieldEncoding;
import java.io.EOFException;
import java.io.IOException;
import java.net.ProtocolException;
import okio.BufferedSource;

/* loaded from: classes6.dex */
public final class p7i {

    /* renamed from: a  reason: collision with root package name */
    public final BufferedSource f8372a;
    public int d;
    public FieldEncoding h;
    public long b = 0;
    public long c = Long.MAX_VALUE;
    public int e = 2;
    public int f = -1;
    public long g = -1;

    public p7i(BufferedSource bufferedSource) {
        this.f8372a = bufferedSource;
    }

    public final void a(int i) {
        if (this.e != i) {
            long j = this.b;
            long j2 = this.c;
            if (j > j2) {
                throw new IOException("Expected to end at " + this.c + " but was " + this.b);
            } else if (j == j2) {
                this.c = this.g;
                this.g = -1;
            } else {
                this.e = 7;
                return;
            }
        }
        this.e = 6;
    }

    public final long b() {
        if (this.e == 2) {
            long j = this.c - this.b;
            this.f8372a.require(j);
            this.e = 6;
            this.b = this.c;
            this.c = this.g;
            this.g = -1;
            return j;
        }
        throw new ProtocolException("Expected LENGTH_DELIMITED but was " + this.e);
    }

    public final long c() {
        if (this.e == 2) {
            int i = this.d + 1;
            this.d = i;
            if (i <= 65) {
                long j = this.g;
                this.g = -1;
                this.e = 6;
                return j;
            }
            throw new IOException("Wire recursion limit exceeded");
        }
        throw new IllegalStateException("Unexpected call to beginMessage()");
    }

    public final void d(long j) {
        if (this.e == 6) {
            int i = this.d - 1;
            this.d = i;
            if (i < 0 || this.g != -1) {
                throw new IllegalStateException("No corresponding call to beginMessage()");
            } else if (this.b == this.c || i == 0) {
                this.c = j;
            } else {
                throw new IOException("Expected to end at " + this.c + " but was " + this.b);
            }
        } else {
            throw new IllegalStateException("Unexpected call to endMessage()");
        }
    }

    public final int e() {
        int i;
        this.b++;
        BufferedSource bufferedSource = this.f8372a;
        byte readByte = bufferedSource.readByte();
        if (readByte >= 0) {
            return readByte;
        }
        int i2 = readByte & Byte.MAX_VALUE;
        this.b++;
        byte readByte2 = bufferedSource.readByte();
        if (readByte2 >= 0) {
            i = readByte2 << 7;
        } else {
            i2 |= (readByte2 & Byte.MAX_VALUE) << 7;
            this.b++;
            byte readByte3 = bufferedSource.readByte();
            if (readByte3 >= 0) {
                i = readByte3 << Ascii.SO;
            } else {
                i2 |= (readByte3 & Byte.MAX_VALUE) << 14;
                this.b++;
                byte readByte4 = bufferedSource.readByte();
                if (readByte4 >= 0) {
                    i = readByte4 << Ascii.NAK;
                } else {
                    int i3 = i2 | ((readByte4 & Byte.MAX_VALUE) << 21);
                    this.b++;
                    byte readByte5 = bufferedSource.readByte();
                    int i4 = i3 | (readByte5 << Ascii.FS);
                    if (readByte5 >= 0) {
                        return i4;
                    }
                    for (int i5 = 0; i5 < 5; i5++) {
                        this.b++;
                        if (bufferedSource.readByte() >= 0) {
                            return i4;
                        }
                    }
                    throw new ProtocolException("Malformed VARINT");
                }
            }
        }
        return i | i2;
    }

    public final int f() {
        int i = this.e;
        if (i == 7) {
            this.e = 2;
            return this.f;
        } else if (i == 6) {
            while (this.b < this.c && !this.f8372a.exhausted()) {
                int e = e();
                if (e != 0) {
                    int i2 = e >> 3;
                    this.f = i2;
                    int i3 = e & 7;
                    if (i3 == 0) {
                        this.h = FieldEncoding.VARINT;
                        this.e = 0;
                        return i2;
                    } else if (i3 == 1) {
                        this.h = FieldEncoding.FIXED64;
                        this.e = 1;
                        return i2;
                    } else if (i3 == 2) {
                        this.h = FieldEncoding.LENGTH_DELIMITED;
                        this.e = 2;
                        int e2 = e();
                        if (e2 < 0) {
                            throw new ProtocolException(bic.a("Negative length: ", e2));
                        } else if (this.g == -1) {
                            long j = this.c;
                            this.g = j;
                            long j2 = this.b + ((long) e2);
                            this.c = j2;
                            if (j2 <= j) {
                                return this.f;
                            }
                            throw new EOFException();
                        } else {
                            throw new IllegalStateException();
                        }
                    } else if (i3 == 3) {
                        k(i2);
                    } else if (i3 == 4) {
                        throw new ProtocolException("Unexpected end group");
                    } else if (i3 == 5) {
                        this.h = FieldEncoding.FIXED32;
                        this.e = 5;
                        return i2;
                    } else {
                        throw new ProtocolException(bic.a("Unexpected field encoding: ", i3));
                    }
                } else {
                    throw new ProtocolException("Unexpected tag 0");
                }
            }
            return -1;
        } else {
            throw new IllegalStateException("Unexpected call to nextTag()");
        }
    }

    public final int g() {
        int i = this.e;
        if (i == 5 || i == 2) {
            BufferedSource bufferedSource = this.f8372a;
            bufferedSource.require(4);
            this.b += 4;
            int readIntLe = bufferedSource.readIntLe();
            a(5);
            return readIntLe;
        }
        throw new ProtocolException("Expected FIXED32 or LENGTH_DELIMITED but was " + this.e);
    }

    public final long h() {
        int i = this.e;
        if (i == 1 || i == 2) {
            BufferedSource bufferedSource = this.f8372a;
            bufferedSource.require(8);
            this.b += 8;
            long readLongLe = bufferedSource.readLongLe();
            a(1);
            return readLongLe;
        }
        throw new ProtocolException("Expected FIXED64 or LENGTH_DELIMITED but was " + this.e);
    }

    public final int i() {
        int i = this.e;
        if (i == 0 || i == 2) {
            int e = e();
            a(0);
            return e;
        }
        throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.e);
    }

    public final long j() {
        int i = this.e;
        if (i == 0 || i == 2) {
            long j = 0;
            for (int i2 = 0; i2 < 64; i2 += 7) {
                this.b++;
                byte readByte = this.f8372a.readByte();
                j |= ((long) (readByte & Byte.MAX_VALUE)) << i2;
                if ((readByte & 128) == 0) {
                    a(0);
                    return j;
                }
            }
            throw new ProtocolException("WireInput encountered a malformed varint");
        }
        throw new ProtocolException("Expected VARINT or LENGTH_DELIMITED but was " + this.e);
    }

    public final void k(int i) {
        while (this.b < this.c) {
            BufferedSource bufferedSource = this.f8372a;
            if (bufferedSource.exhausted()) {
                break;
            }
            int e = e();
            if (e != 0) {
                int i2 = e >> 3;
                int i3 = e & 7;
                if (i3 == 0) {
                    this.e = 0;
                    j();
                } else if (i3 == 1) {
                    this.e = 1;
                    h();
                } else if (i3 == 2) {
                    long e2 = (long) e();
                    this.b += e2;
                    bufferedSource.skip(e2);
                } else if (i3 == 3) {
                    k(i2);
                } else if (i3 != 4) {
                    if (i3 == 5) {
                        this.e = 5;
                        g();
                    } else {
                        throw new ProtocolException(bic.a("Unexpected field encoding: ", i3));
                    }
                } else if (i2 != i) {
                    throw new ProtocolException("Unexpected end group");
                } else {
                    return;
                }
            } else {
                throw new ProtocolException("Unexpected tag 0");
            }
        }
        throw new EOFException();
    }
}
