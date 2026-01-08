package com.baidu.bbalbscesium.k.a;

import com.oplus.aiunit.vision.cic;
import com.oplus.aiunit.vision.if3;
import com.oplus.aiunit.vision.nx9;
import com.oplus.aiunit.vision.onb;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Locale;
import javax.crypto.BadPaddingException;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.ShortBufferException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.RC2ParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes.dex */
public final class e {
    private static final int k = 0;
    private static final int l = 1;
    private static final int m = 2;
    private static final int n = 3;
    private static final int o = 4;
    private static final int p = 5;
    private static final int q = 6;

    /* renamed from: a  reason: collision with root package name */
    private byte[] f525a;
    private int b;
    private int c;
    private int f;
    private i g;
    private f h;
    private int d = 0;
    private int e = 0;
    private int i = 1;
    private boolean j = false;

    public e(b bVar, int i) {
        this.f525a = null;
        this.g = null;
        this.h = null;
        this.b = i;
        this.c = i;
        this.f = i;
        this.f525a = new byte[i * 2];
        this.h = new d(bVar);
        this.g = new h(this.b);
    }

    public int a(int i) {
        int i2 = this.d + i;
        i iVar = this.g;
        if (iVar == null || this.j) {
            return i2;
        }
        int i3 = this.c;
        int i4 = this.b;
        if (i3 == i4) {
            return i2 + iVar.a(i2);
        }
        int i5 = this.f;
        return i2 < i5 ? i5 : (i2 + i4) - ((i2 - i5) % i4);
    }

    public int b(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4;
        int i5;
        int i6;
        int i7 = i;
        int i8 = this.d;
        int i9 = (i8 + i2) - this.e;
        if (this.g != null && this.j) {
            i9 -= this.b;
        }
        int i10 = i9 > 0 ? i9 - (i9 % this.c) : 0;
        if (bArr2 == null || bArr2.length - i3 < i10) {
            throw new ShortBufferException(onb.a("Output buffer must be (at least) ", i10, " bytes long"));
        }
        if (i10 != 0) {
            byte[] bArr3 = new byte[i10];
            int i11 = i10 - i8;
            if (i11 < 0) {
                i6 = 0;
                i5 = i10;
            } else {
                i5 = i8;
                i6 = i11;
            }
            if (i8 != 0) {
                System.arraycopy(this.f525a, 0, bArr3, 0, i5);
            }
            if (i6 > 0) {
                System.arraycopy(bArr, i, bArr3, i5, i6);
            }
            if (this.j) {
                this.h.a(bArr3, 0, i10, bArr2, i3);
            } else {
                this.h.c(bArr3, 0, i10, bArr2, i3);
            }
            int i12 = this.c;
            int i13 = this.b;
            if (i12 != i13) {
                int i14 = this.f;
                if (i10 < i14) {
                    this.f = i14 - i10;
                } else {
                    this.f = i13 - ((i10 - i14) % i13);
                }
            }
            i4 = i2 - i6;
            i7 += i6;
            int i15 = this.d - i5;
            this.d = i15;
            if (i15 > 0) {
                byte[] bArr4 = this.f525a;
                System.arraycopy(bArr4, i5, bArr4, 0, i15);
            }
        } else {
            i4 = i2;
        }
        if (i4 > 0) {
            System.arraycopy(bArr, i7, this.f525a, this.d, i4);
        }
        this.d += i4;
        return i10;
    }

    public int a(byte[] bArr, int i, int i2, byte[] bArr2, int i3) {
        int i4;
        int i5;
        byte[] bArr3;
        int i6;
        i iVar;
        int i7 = this.d + i2;
        int i8 = this.c;
        int i9 = this.b;
        if (i8 != i9) {
            int i10 = this.f;
            i4 = i7 < i10 ? i10 - i7 : i9 - ((i7 - i10) % i9);
        } else {
            i iVar2 = this.g;
            i4 = iVar2 != null ? iVar2.a(i7) : 0;
        }
        if (i4 <= 0 || i4 == this.b || this.g == null || !this.j) {
            boolean z = this.j;
            int i11 = (z || this.g == null) ? i7 : i7 + i4;
            if (bArr2 != null) {
                int length = bArr2.length - i3;
                if (((!z || this.g == null) && length < i11) || (z && length < i11 - this.b)) {
                    throw new ShortBufferException(nx9.a("Output buffer too short: ", length, " bytes given, ", i11, " bytes needed"));
                }
                int i12 = this.d;
                if (i12 != 0 || (!z && this.g != null)) {
                    byte[] bArr4 = new byte[i11];
                    if (i12 != 0) {
                        System.arraycopy(this.f525a, 0, bArr4, 0, i12);
                    }
                    if (i2 != 0) {
                        System.arraycopy(bArr, i, bArr4, this.d, i2);
                    }
                    if (!this.j && (iVar = this.g) != null) {
                        iVar.b(bArr4, i7, i4);
                    }
                    bArr3 = bArr4;
                    i5 = 0;
                } else {
                    bArr3 = bArr;
                    i5 = i;
                }
                if (this.j) {
                    if (length < i11) {
                        this.h.g();
                    }
                    byte[] bArr5 = new byte[i7];
                    i6 = a(bArr3, i5, bArr5, 0, i7);
                    i iVar3 = this.g;
                    if (iVar3 != null && (i6 = iVar3.a(bArr5, 0, i6)) < 0) {
                        throw new BadPaddingException("Given final block not properly padded");
                    } else if (bArr2.length - i3 >= i6) {
                        for (int i13 = 0; i13 < i6; i13++) {
                            bArr2[i3 + i13] = bArr5[i13];
                        }
                    } else {
                        this.h.f();
                        throw new ShortBufferException("Output buffer too short: " + (bArr2.length - i3) + " bytes given, " + i6 + " bytes needed");
                    }
                } else {
                    i6 = a(bArr3, i5, bArr2, i3, i11);
                }
                this.d = 0;
                this.f = this.b;
                if (this.i != 0) {
                    this.h.e();
                }
                return i6;
            }
            throw new ShortBufferException("Output buffer is null");
        }
        throw new IllegalBlockSizeException(cic.a(new StringBuilder("Input length must be multiple of "), this.b, " when decrypting with padded cipher"));
    }

    public byte[] b(Key key) {
        try {
            byte[] encoded = key.getEncoded();
            if (encoded != null && encoded.length != 0) {
                return a(encoded, 0, encoded.length);
            }
            throw new InvalidKeyException("Cannot get an encoding of the key to be wrapped");
        } catch (BadPaddingException unused) {
            return null;
        }
    }

    public byte[] b(byte[] bArr, int i, int i2) {
        try {
            int a2 = a(i2);
            byte[] bArr2 = new byte[a2];
            int b = b(bArr, i, i2, bArr2, 0);
            if (b == a2) {
                return bArr2;
            }
            byte[] bArr3 = new byte[b];
            try {
                System.arraycopy(bArr2, 0, bArr3, 0, b);
            } catch (ShortBufferException unused) {
            }
            return bArr3;
        } catch (ShortBufferException unused2) {
            return null;
        }
    }

    private int a(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        if (bArr == null || i3 == 0) {
            return 0;
        }
        int i4 = this.i;
        if (i4 == 2 || i4 == 3 || i3 % this.c == 0 || i4 == 6) {
            if (this.j) {
                this.h.b(bArr, i, i3, bArr2, i2);
            } else {
                this.h.d(bArr, i, i3, bArr2, i2);
            }
            return i3;
        } else if (this.g != null) {
            throw new IllegalBlockSizeException(cic.a(new StringBuilder("Input length (with padding) not multiple of "), this.c, " bytes"));
        } else {
            throw new IllegalBlockSizeException(cic.a(new StringBuilder("Input length not multiple of "), this.c, " bytes"));
        }
    }

    public Key a(byte[] bArr, String str) {
        try {
            return new SecretKeySpec(a(bArr, 0, bArr.length), str);
        } catch (BadPaddingException unused) {
            throw new InvalidKeyException("The wrapped key is not padded correctly");
        } catch (IllegalBlockSizeException unused2) {
            throw new InvalidKeyException("The wrapped key does not have the correct length");
        }
    }

    public void a(int i, Key key, AlgorithmParameterSpec algorithmParameterSpec, SecureRandom secureRandom) {
        byte[] bArr;
        this.j = i == 2 || i == 4;
        byte[] a2 = a(key);
        if (algorithmParameterSpec == null) {
            bArr = null;
        } else if (algorithmParameterSpec instanceof IvParameterSpec) {
            bArr = ((IvParameterSpec) algorithmParameterSpec).getIV();
            if (bArr == null || bArr.length != this.b) {
                throw new InvalidAlgorithmParameterException(cic.a(new StringBuilder("Wrong IV length: must be "), this.b, " bytes long"));
            }
        } else if (algorithmParameterSpec instanceof RC2ParameterSpec) {
            bArr = ((RC2ParameterSpec) algorithmParameterSpec).getIV();
            if (!(bArr == null || bArr.length == this.b)) {
                throw new InvalidAlgorithmParameterException(cic.a(new StringBuilder("Wrong IV length: must be "), this.b, " bytes long"));
            }
        } else {
            throw new InvalidAlgorithmParameterException("Wrong parameter type: IV expected");
        }
        a(i, a2, bArr, secureRandom);
    }

    public void a(int i, byte[] bArr, byte[] bArr2, SecureRandom secureRandom) {
        boolean z = i == 2 || i == 4;
        this.j = z;
        if (this.i == 0) {
            if (bArr2 != null) {
                throw new InvalidAlgorithmParameterException("ECB mode cannot use IV");
            }
        } else if (bArr2 == null) {
            if (!z) {
                if (secureRandom == null) {
                    secureRandom = c.b;
                }
                bArr2 = new byte[this.b];
                secureRandom.nextBytes(bArr2);
            } else {
                throw new InvalidAlgorithmParameterException("Parameters missing");
            }
        }
        this.d = 0;
        this.f = this.b;
        this.h.a(this.j, "", bArr, bArr2);
    }

    public void a(String str) {
        if (str != null) {
            String upperCase = str.toUpperCase(Locale.ENGLISH);
            b b = this.h.b();
            if (upperCase.equals("CBC")) {
                this.i = 1;
                this.h = new d(b);
                return;
            }
            throw new NoSuchAlgorithmException(if3.a("Cipher mode: ", str, " not found"));
        }
        throw new NoSuchAlgorithmException("null mode");
    }

    public static byte[] a(Key key) {
        if (key == null) {
            throw new InvalidKeyException("No key given");
        } else if ("RAW".equalsIgnoreCase(key.getFormat())) {
            byte[] encoded = key.getEncoded();
            if (encoded != null) {
                return encoded;
            }
            throw new InvalidKeyException("RAW key bytes missing");
        } else {
            throw new InvalidKeyException("Wrong format: RAW bytes needed");
        }
    }

    public byte[] a(byte[] bArr, int i, int i2) {
        try {
            int a2 = a(i2);
            byte[] bArr2 = new byte[a2];
            int a3 = a(bArr, i, i2, bArr2, 0);
            if (a3 >= a2) {
                return bArr2;
            }
            byte[] bArr3 = new byte[a3];
            if (a3 != 0) {
                try {
                    System.arraycopy(bArr2, 0, bArr3, 0, a3);
                } catch (ShortBufferException unused) {
                }
            }
            return bArr3;
        } catch (ShortBufferException unused2) {
            return null;
        }
    }
}
