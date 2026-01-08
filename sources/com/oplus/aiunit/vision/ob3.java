package com.oplus.aiunit.vision;

import com.allawn.cryptography.EncryptException;
import com.allawn.cryptography.entity.CryptoParameters;
import com.allawn.cryptography.exception.InvalidArgumentException;
import com.allawn.cryptography.noiseprotocol.entity.NoiseCipherEnum;
import com.allawn.cryptography.noiseprotocol.entity.NonceModeEnum;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.util.Arrays;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: CipherState.java */
/* loaded from: classes.dex */
public final class ob3 {
    public final NoiseCipherEnum c;
    public final int d;
    public final int e;
    public NonceModeEnum f;
    public byte[] b = null;

    /* renamed from: a  reason: collision with root package name */
    public int f7965a = 0;

    public ob3(NoiseCipherEnum noiseCipherEnum, NonceModeEnum nonceModeEnum) {
        this.c = noiseCipherEnum;
        this.e = noiseCipherEnum.getKeyLen();
        this.d = noiseCipherEnum.getIvLen();
        this.f = nonceModeEnum;
    }

    public static void b(byte[] bArr, int i, byte[] bArr2, int i2, byte[] bArr3) {
        if (i < 0 || i > bArr2.length || i2 < 0 || i2 > bArr3.length) {
            throw new IllegalArgumentException();
        }
        byte[] bytes = "".getBytes(StandardCharsets.UTF_8);
        byte[] d = jz9.d(bArr, bytes, "Noise Key".getBytes(StandardCharsets.UTF_8), i);
        byte[] d2 = jz9.d(bArr, bytes, "Noise IV".getBytes(StandardCharsets.UTF_8), i2);
        System.arraycopy(d, 0, bArr2, 0, i);
        System.arraycopy(d2, 0, bArr3, 0, i2);
    }

    public final byte[] a(byte[] bArr, nb3 nb3) {
        byte[] bArr2;
        SecretKeySpec secretKeySpec;
        try {
            byte[] bArr3 = nb3.d;
            if (bArr3 != null) {
                NonceModeEnum nonceModeEnum = this.f;
                NonceModeEnum nonceModeEnum2 = NonceModeEnum.TIME_XOR_IV;
                int i = this.d;
                if (nonceModeEnum == nonceModeEnum2) {
                    int i2 = this.e;
                    byte[] bArr4 = new byte[i2];
                    byte[] bArr5 = new byte[i];
                    b(this.b, i2, bArr4, i, bArr5);
                    secretKeySpec = tr4.d(bArr4);
                    long j = nb3.c;
                    if (j != -1) {
                        byte[] bArr6 = new byte[8];
                        xkd.j(j, bArr6);
                        bArr2 = xkd.a(bArr5, bArr6);
                    } else {
                        throw new InvalidArgumentException("The timestamp is not found");
                    }
                } else {
                    secretKeySpec = tr4.d(this.b);
                    if (this.f == NonceModeEnum.RANDOM_IV) {
                        bArr2 = nb3.b;
                        if (bArr2 == null) {
                            throw new InvalidArgumentException("The random iv is not found");
                        }
                    } else {
                        byte[] bArr7 = new byte[i];
                        Arrays.fill(bArr7, (byte) 0);
                        if (this.f == NonceModeEnum.EXPLICIT_NONCE) {
                            int i3 = nb3.f7516a;
                            if (i3 != -1) {
                                xkd.h(i3, i - 4, bArr7);
                            } else {
                                throw new InvalidArgumentException("The explicit nonce is not found");
                            }
                        } else {
                            xkd.h(this.f7965a, i - 4, bArr7);
                        }
                        bArr2 = bArr7;
                    }
                }
                this.f7965a++;
                CryptoParameters.b bVar = new CryptoParameters.b();
                bVar.c = this.c.getAlgorithm();
                bVar.b = secretKeySpec;
                bVar.d = bArr2;
                bVar.e = bArr;
                bVar.f476a = bArr3;
                return kw.a(bVar.a());
            }
            throw new InvalidArgumentException("The cipher text is not found");
        } catch (EncryptException | InvalidArgumentException e) {
            throw new EncryptException(e);
        }
    }

    public final nb3 c(byte[] bArr, byte[] bArr2) {
        SecretKeySpec secretKeySpec;
        int i = this.d;
        try {
            nb3 nb3 = new nb3();
            byte[] bArr3 = new byte[i];
            if (this.f == NonceModeEnum.TIME_XOR_IV) {
                int i2 = this.e;
                byte[] bArr4 = new byte[i2];
                b(this.b, i2, bArr4, i, bArr3);
                secretKeySpec = tr4.d(bArr4);
                long currentTimeMillis = System.currentTimeMillis();
                nb3.c = currentTimeMillis;
                byte[] bArr5 = new byte[8];
                xkd.j(currentTimeMillis, bArr5);
                bArr3 = xkd.a(bArr3, bArr5);
            } else {
                SecretKeySpec d = tr4.d(this.b);
                if (this.f == NonceModeEnum.RANDOM_IV) {
                    new SecureRandom().nextBytes(bArr3);
                    nb3.b = bArr3;
                } else {
                    Arrays.fill(bArr3, (byte) 0);
                    xkd.h(this.f7965a, i - 4, bArr3);
                    if (this.f == NonceModeEnum.EXPLICIT_NONCE) {
                        nb3.f7516a = this.f7965a;
                    }
                }
                secretKeySpec = d;
            }
            CryptoParameters.b bVar = new CryptoParameters.b();
            bVar.c = this.c.getAlgorithm();
            bVar.b = secretKeySpec;
            bVar.d = bArr3;
            bVar.e = bArr;
            bVar.f476a = bArr2;
            nb3.d = (byte[]) kw.b(bVar.a()).f7102a;
            this.f7965a++;
            return nb3;
        } catch (EncryptException | InvalidArgumentException e) {
            throw new EncryptException(e);
        }
    }
}
