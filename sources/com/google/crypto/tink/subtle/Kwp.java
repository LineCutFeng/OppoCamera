package com.google.crypto.tink.subtle;

import com.google.crypto.tink.KeyWrap;
import com.oplus.aiunit.vision.nl;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes6.dex */
public class Kwp implements KeyWrap {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    static final int MAX_WRAP_KEY_SIZE = 4096;
    static final int MIN_WRAP_KEY_SIZE = 16;
    static final byte[] PREFIX = {-90, 89, 89, -90};
    static final int ROUNDS = 6;
    private final SecretKey aesKey;

    public Kwp(byte[] bArr) {
        if (bArr.length == 16 || bArr.length == 32) {
            this.aesKey = new SecretKeySpec(bArr, "AES");
            return;
        }
        throw new GeneralSecurityException("Unsupported key length");
    }

    private byte[] computeW(byte[] bArr, byte[] bArr2) {
        if (bArr2.length <= 8 || bArr2.length > 2147483631 || bArr.length != 8) {
            throw new GeneralSecurityException("computeW called with invalid parameters");
        }
        int wrappingSize = wrappingSize(bArr2.length);
        byte[] bArr3 = new byte[wrappingSize];
        System.arraycopy(bArr, 0, bArr3, 0, bArr.length);
        System.arraycopy(bArr2, 0, bArr3, 8, bArr2.length);
        int i = (wrappingSize / 8) - 1;
        Cipher instance = EngineFactory.CIPHER.getInstance("AES/ECB/NoPadding");
        instance.init(1, this.aesKey);
        byte[] bArr4 = new byte[16];
        System.arraycopy(bArr3, 0, bArr4, 0, 8);
        for (int i2 = 0; i2 < 6; i2++) {
            int i3 = 0;
            while (i3 < i) {
                int i4 = i3 + 1;
                int i5 = i4 * 8;
                System.arraycopy(bArr3, i5, bArr4, 8, 8);
                instance.doFinal(bArr4, 0, 16, bArr4);
                int a2 = nl.a(i2, i, i3, 1);
                for (int i6 = 0; i6 < 4; i6++) {
                    int i7 = 7 - i6;
                    bArr4[i7] = (byte) (bArr4[i7] ^ ((byte) (a2 & 255)));
                    a2 >>>= 8;
                }
                System.arraycopy(bArr4, 8, bArr3, i5, 8);
                i3 = i4;
            }
        }
        System.arraycopy(bArr4, 0, bArr3, 0, 8);
        return bArr3;
    }

    private byte[] invertW(byte[] bArr) {
        if (bArr.length < 24 || bArr.length % 8 != 0) {
            throw new GeneralSecurityException("Incorrect data size");
        }
        byte[] copyOf = Arrays.copyOf(bArr, bArr.length);
        int length = (copyOf.length / 8) - 1;
        Cipher instance = EngineFactory.CIPHER.getInstance("AES/ECB/NoPadding");
        instance.init(2, this.aesKey);
        byte[] bArr2 = new byte[16];
        System.arraycopy(copyOf, 0, bArr2, 0, 8);
        for (int i = 5; i >= 0; i--) {
            for (int i2 = length - 1; i2 >= 0; i2--) {
                int i3 = (i2 + 1) * 8;
                System.arraycopy(copyOf, i3, bArr2, 8, 8);
                int a2 = nl.a(i, length, i2, 1);
                for (int i4 = 0; i4 < 4; i4++) {
                    int i5 = 7 - i4;
                    bArr2[i5] = (byte) (bArr2[i5] ^ ((byte) (a2 & 255)));
                    a2 >>>= 8;
                }
                instance.doFinal(bArr2, 0, 16, bArr2);
                System.arraycopy(bArr2, 8, copyOf, i3, 8);
            }
        }
        System.arraycopy(bArr2, 0, copyOf, 0, 8);
        return copyOf;
    }

    private int wrappingSize(int i) {
        return (7 - ((i + 7) % 8)) + i + 8;
    }

    @Override // com.google.crypto.tink.KeyWrap
    public byte[] unwrap(byte[] bArr) {
        int i;
        if (bArr.length < wrappingSize(16)) {
            throw new GeneralSecurityException("Wrapped key size is too small");
        } else if (bArr.length > wrappingSize(4096)) {
            throw new GeneralSecurityException("Wrapped key size is too large");
        } else if (bArr.length % 8 == 0) {
            byte[] invertW = invertW(bArr);
            boolean z = true;
            boolean z2 = false;
            int i2 = 0;
            while (true) {
                if (i2 >= 4) {
                    break;
                }
                if (PREFIX[i2] != invertW[i2]) {
                    z = false;
                }
                i2++;
            }
            int i3 = 0;
            for (i = 4; i < 8; i++) {
                i3 = (i3 << 8) + (invertW[i] & 255);
            }
            if (wrappingSize(i3) == invertW.length) {
                for (int i4 = i3 + 8; i4 < invertW.length; i4++) {
                    if (invertW[i4] != 0) {
                        z = false;
                    }
                }
                z2 = z;
            }
            if (z2) {
                return Arrays.copyOfRange(invertW, 8, i3 + 8);
            }
            throw new BadPaddingException("Invalid padding");
        } else {
            throw new GeneralSecurityException("Wrapped key size must be a multiple of 8 bytes");
        }
    }

    @Override // com.google.crypto.tink.KeyWrap
    public byte[] wrap(byte[] bArr) {
        if (bArr.length < 16) {
            throw new GeneralSecurityException("Key size of key to wrap too small");
        } else if (bArr.length <= 4096) {
            byte[] bArr2 = new byte[8];
            byte[] bArr3 = PREFIX;
            System.arraycopy(bArr3, 0, bArr2, 0, bArr3.length);
            for (int i = 0; i < 4; i++) {
                bArr2[i + 4] = (byte) ((bArr.length >> ((3 - i) * 8)) & 255);
            }
            return computeW(bArr2, bArr);
        } else {
            throw new GeneralSecurityException("Key size of key to wrap too large");
        }
    }
}
