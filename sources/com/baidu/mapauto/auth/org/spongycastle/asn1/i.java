package com.baidu.mapauto.auth.org.spongycastle.asn1;

import com.oplus.aiunit.vision.bic;
import com.oplus.aiunit.vision.onb;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes.dex */
public final class i extends FilterInputStream {

    /* renamed from: a  reason: collision with root package name */
    public final int f820a;
    public final boolean b;
    public final byte[][] c;

    public i(int i, InputStream inputStream) {
        this(inputStream, i, false);
    }

    public static int a(int i, InputStream inputStream) {
        int read = inputStream.read();
        if (read < 0) {
            throw new EOFException("EOF found when length expected");
        } else if (read == 128) {
            return -1;
        } else {
            if (read <= 127) {
                return read;
            }
            int i2 = read & 127;
            if (i2 <= 4) {
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    int read2 = inputStream.read();
                    if (read2 >= 0) {
                        i3 = (i3 << 8) + read2;
                    } else {
                        throw new EOFException("EOF found reading length");
                    }
                }
                if (i3 < 0) {
                    throw new IOException("corrupted stream - negative length found");
                } else if (i3 < i) {
                    return i3;
                } else {
                    throw new IOException("corrupted stream - out of bounds length found");
                }
            } else {
                throw new IOException(bic.a("DER length more than 4 bytes: ", i2));
            }
        }
    }

    public static int b(int i, InputStream inputStream) {
        int i2 = i & 31;
        if (i2 != 31) {
            return i2;
        }
        int read = inputStream.read();
        if ((read & 127) != 0) {
            int i3 = 0;
            while (read >= 0 && (read & 128) != 0) {
                i3 = ((read & 127) | i3) << 7;
                read = inputStream.read();
            }
            if (read >= 0) {
                return (read & 127) | i3;
            }
            throw new EOFException("EOF found inside tag value.");
        }
        throw new IOException("corrupted stream - invalid high tag number found");
    }

    public i(InputStream inputStream, int i, boolean z) {
        super(inputStream);
        this.f820a = i;
        this.b = z;
        this.c = new byte[11];
    }

    public i(byte[] bArr) {
        this(bArr.length, new ByteArrayInputStream(bArr));
    }

    public i(byte[] bArr, int i) {
        this(new ByteArrayInputStream(bArr), bArr.length, true);
    }

    /* JADX WARNING: Removed duplicated region for block: B:40:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x009d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.baidu.mapauto.auth.org.spongycastle.asn1.r a(int r7, com.baidu.mapauto.auth.org.spongycastle.asn1.o1 r8, byte[][] r9) {
        /*
        // Method dump skipped, instructions count: 546
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mapauto.auth.org.spongycastle.asn1.i.a(int, com.baidu.mapauto.auth.org.spongycastle.asn1.o1, byte[][]):com.baidu.mapauto.auth.org.spongycastle.asn1.r");
    }

    public static e a(o1 o1Var) {
        i iVar = new i(o1Var, u1.a(o1Var), false);
        e eVar = new e();
        while (true) {
            r a2 = iVar.a();
            if (a2 == null) {
                return eVar;
            }
            eVar.f811a.addElement(a2);
        }
    }

    public final r a(int i, int i2, int i3) {
        boolean z = (i & 32) != 0;
        o1 o1Var = new o1(i3, this);
        if ((i & 64) != 0) {
            return new k0(z, i2, o1Var.c());
        }
        if ((i & 128) != 0) {
            return new v(u1.a(o1Var), o1Var).a(z, i2);
        }
        if (!z) {
            return a(i2, o1Var, this.c);
        }
        if (i2 == 4) {
            e a2 = a(o1Var);
            int size = a2.f811a.size();
            n[] nVarArr = new n[size];
            for (int i4 = 0; i4 != size; i4++) {
                nVarArr[i4] = (n) a2.a(i4);
            }
            return new b0(nVarArr);
        } else if (i2 == 8) {
            return new n0(a(o1Var));
        } else {
            if (i2 != 16) {
                if (i2 == 17) {
                    e a3 = a(o1Var);
                    z0 z0Var = p0.f832a;
                    return a3.f811a.size() < 1 ? p0.b : new m1(a3);
                }
                throw new IOException(onb.a("unknown tag ", i2, " encountered"));
            } else if (this.b) {
                return new s1(o1Var.c());
            } else {
                e a4 = a(o1Var);
                return a4.f811a.size() < 1 ? p0.f832a : new l1(a4);
            }
        }
    }

    public final r a() {
        int read = read();
        if (read > 0) {
            int b = b(read, this);
            boolean z = (read & 32) != 0;
            int a2 = a(this.f820a, this);
            if (a2 >= 0) {
                try {
                    return a(read, b, a2);
                } catch (IllegalArgumentException e) {
                    throw new g("corrupted stream detected", e);
                }
            } else if (z) {
                v vVar = new v(this.f820a, new q1(this.f820a, this));
                if ((read & 64) != 0) {
                    return new y(b, vVar.b());
                }
                if ((read & 128) != 0) {
                    return vVar.a(true, b);
                }
                if (b == 4) {
                    j0 j0Var = new j0(vVar);
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr = new byte[4096];
                    while (true) {
                        int read2 = j0Var.read(bArr, 0, 4096);
                        if (read2 < 0) {
                            return new b0(byteArrayOutputStream.toByteArray());
                        }
                        byteArrayOutputStream.write(bArr, 0, read2);
                    }
                } else if (b == 8) {
                    try {
                        return new n0(vVar.b());
                    } catch (IllegalArgumentException e2) {
                        throw new g(e2.getMessage(), e2);
                    }
                } else if (b == 16) {
                    return new d0(vVar.b());
                } else {
                    if (b == 17) {
                        return new f0(vVar.b());
                    }
                    throw new IOException("unknown BER object encountered");
                }
            } else {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
        } else if (read != 0) {
            return null;
        } else {
            throw new IOException("unexpected end-of-contents marker");
        }
    }
}
