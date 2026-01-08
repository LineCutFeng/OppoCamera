package com.andes.crypto.engine;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.oplus.aiunit.vision.e65;
import com.oplus.aiunit.vision.x6o;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

@Keep
/* loaded from: classes.dex */
public class EngineFileCipher extends InputStream {
    private byte[] dataReserved;
    private byte[] lastBlockReserved;
    private final int mBlockSize;
    private final ByteArrayInputStream mCipherMaterialInputStream;
    private final int mCipherMaterialLength;
    private final int mCipherMode;
    private final x6o mCipherXTS;
    private final InputStream mDataInputStream;
    private InputStream mFinalInputStream;
    private final byte[] mKey;
    private int sectorNum = 0;

    public EngineFileCipher(int i, @NonNull byte[] bArr, @NonNull byte[] bArr2, InputStream inputStream, int i2) {
        if (bArr2.length != 32) {
            throw new IllegalArgumentException("file cipher param key length(must 32 or 64 bytes) error.");
        } else if (i2 == 0 || i2 % 16 != 0) {
            throw new IllegalArgumentException("the blockSize is not an integer multiple of 16!");
        } else if (i == 1 || i == 2) {
            this.mCipherMaterialLength = bArr.length;
            this.mCipherMaterialInputStream = new ByteArrayInputStream(bArr);
            this.mKey = bArr2;
            this.mBlockSize = i2;
            this.mCipherMode = i;
            this.mCipherXTS = new x6o(bArr2);
            this.mDataInputStream = inputStream;
        } else {
            throw new UnsupportedOperationException("cipherMode must be Cipher.ENCRYPT_MODE or Cipher.DECRYPT_MODE");
        }
    }

    private int decrypt(byte[] bArr, byte[] bArr2) {
        byte[] prepareBlockSizeData = prepareBlockSizeData(bArr);
        int i = 0;
        if (!(prepareBlockSizeData == null || prepareBlockSizeData.length == 0)) {
            byte[] bArr3 = this.lastBlockReserved;
            if (bArr3 != null && bArr3.length > 0) {
                try {
                    this.mCipherXTS.a((long) this.sectorNum, bArr3, bArr2);
                    this.sectorNum++;
                    i = this.mBlockSize;
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            this.lastBlockReserved = prepareBlockSizeData;
        }
        return i;
    }

    private byte[] decryptCTR(byte[] bArr) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.mKey, "AES");
        try {
            Cipher instance = Cipher.getInstance("AES/CTR/NoPadding");
            instance.init(2, secretKeySpec, new IvParameterSpec(Arrays.copyOf(this.mKey, instance.getBlockSize())));
            return instance.doFinal(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private int encrypt(byte[] bArr, byte[] bArr2) {
        byte[] prepareBlockSizeData = prepareBlockSizeData(bArr);
        int i = 0;
        if (!(prepareBlockSizeData == null || prepareBlockSizeData.length == 0)) {
            byte[] bArr3 = new byte[prepareBlockSizeData.length];
            try {
                this.mCipherXTS.b((long) this.sectorNum, prepareBlockSizeData, bArr3);
                this.sectorNum++;
                byte[] bArr4 = this.lastBlockReserved;
                if (bArr4 != null) {
                    System.arraycopy(bArr4, 0, bArr2, 0, bArr4.length);
                    i = this.mBlockSize;
                }
                this.lastBlockReserved = bArr3;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return i;
    }

    private byte[] encryptCTR(byte[] bArr) {
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.mKey, "AES");
        try {
            Cipher instance = Cipher.getInstance("AES/CTR/NoPadding");
            instance.init(1, secretKeySpec, new IvParameterSpec(Arrays.copyOf(this.mKey, instance.getBlockSize())));
            return instance.doFinal(bArr);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private byte[] finalDecryptFile() {
        Exception e;
        byte[] bArr;
        byte[] f;
        byte[] bArr2;
        byte[] bArr3 = this.dataReserved;
        if (bArr3 == null) {
            return new byte[0];
        }
        int length = bArr3.length;
        byte[] bArr4 = this.lastBlockReserved;
        if (bArr4 == null) {
            return decryptCTR(bArr3);
        }
        if (bArr3.length == 0) {
            byte[] bArr5 = new byte[bArr4.length];
            try {
                this.mCipherXTS.a((long) this.sectorNum, bArr4, bArr5);
                return bArr5;
            } catch (Exception e2) {
                e2.printStackTrace();
                return bArr5;
            }
        } else {
            int length2 = bArr4.length;
            byte[] bArr6 = new byte[length2];
            try {
                this.mCipherXTS.a((long) (this.sectorNum + 1), bArr4, bArr6);
                byte[] bArr7 = this.dataReserved;
                f = e65.f(bArr7, Arrays.copyOfRange(bArr6, bArr7.length, length2));
                this.dataReserved = f;
                bArr2 = new byte[f.length];
            } catch (Exception e3) {
                e = e3;
                bArr = null;
            }
            try {
                this.mCipherXTS.a((long) this.sectorNum, f, bArr2);
                return e65.f(bArr2, Arrays.copyOf(bArr6, length));
            } catch (Exception e4) {
                e = e4;
                bArr = bArr2;
                e.printStackTrace();
                return bArr;
            }
        }
    }

    private byte[] finalEncryptFile() {
        byte[] bArr = this.dataReserved;
        if (bArr == null) {
            return new byte[0];
        }
        int length = bArr.length;
        byte[] bArr2 = this.lastBlockReserved;
        if (bArr2 == null) {
            return encryptCTR(bArr);
        }
        if (bArr.length == 0) {
            return bArr2;
        }
        byte[] f = e65.f(bArr, Arrays.copyOfRange(bArr2, length, bArr2.length));
        this.dataReserved = f;
        byte[] bArr3 = new byte[f.length];
        try {
            this.mCipherXTS.b((long) this.sectorNum, f, bArr3);
            this.sectorNum++;
            return e65.f(bArr3, Arrays.copyOf(this.lastBlockReserved, length));
        } catch (Exception e) {
            e.printStackTrace();
            return bArr3;
        }
    }

    private byte[] prepareBlockSizeData(byte[] bArr) {
        if (bArr.length > this.mBlockSize) {
            return null;
        }
        byte[] bArr2 = this.dataReserved;
        if (bArr2 == null || bArr2.length == 0) {
            this.dataReserved = bArr;
        } else {
            this.dataReserved = e65.f(bArr2, bArr);
        }
        byte[] bArr3 = this.dataReserved;
        int length = bArr3.length;
        int i = this.mBlockSize;
        if (length < i) {
            return null;
        }
        byte[] copyOf = Arrays.copyOf(bArr3, i);
        byte[] bArr4 = this.dataReserved;
        this.dataReserved = Arrays.copyOfRange(bArr4, this.mBlockSize, bArr4.length);
        return copyOf;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream inputStream = this.mDataInputStream;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public void decryptBlock(@NonNull byte[] bArr, int i, @NonNull byte[] bArr2) {
        if (i >= 0) {
            int length = bArr.length;
            if (bArr2.length >= length) {
                int i2 = this.mBlockSize;
                if (length == i2) {
                    try {
                        this.mCipherXTS.a((long) i, bArr, bArr2);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (length < i2) {
                    byte[] decryptCTR = decryptCTR(bArr);
                    if (decryptCTR != null) {
                        System.arraycopy(decryptCTR, 0, bArr2, 0, decryptCTR.length);
                    }
                } else {
                    int i3 = 0;
                    while (i3 < length) {
                        int i4 = this.mBlockSize;
                        int i5 = i3 + i4;
                        if (i5 <= length) {
                            try {
                                byte[] bArr3 = new byte[i4];
                                this.mCipherXTS.a((long) i, Arrays.copyOfRange(bArr, i3, i5), bArr3);
                                System.arraycopy(bArr3, 0, bArr2, i3, i4);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        } else {
                            int i6 = length - i3;
                            int i7 = i4 - i6;
                            int i8 = i3 - i4;
                            byte[] bArr4 = new byte[i4];
                            try {
                                this.mCipherXTS.a((long) i, Arrays.copyOfRange(bArr, i8, i3), bArr4);
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            byte[] f = e65.f(Arrays.copyOfRange(bArr, i3, length), Arrays.copyOfRange(bArr4, i4 - i7, i4));
                            int i9 = this.mBlockSize;
                            byte[] bArr5 = new byte[i9];
                            try {
                                this.mCipherXTS.a((long) (i - 1), f, bArr5);
                            } catch (Exception e4) {
                                e4.printStackTrace();
                            }
                            System.arraycopy(bArr5, 0, bArr2, i8, i9);
                            byte[] copyOfRange = Arrays.copyOfRange(bArr4, 0, i6);
                            System.arraycopy(copyOfRange, 0, bArr2, i3, copyOfRange.length);
                        }
                        i3 += this.mBlockSize;
                        i++;
                    }
                }
            } else {
                throw new IllegalArgumentException("file cipher block mode plaintext length is little than ciphertext error.");
            }
        } else {
            throw new IllegalArgumentException("file cipher block mode sector number error.");
        }
    }

    public void encryptBlock(@NonNull byte[] bArr, int i, @NonNull byte[] bArr2) {
        if (i >= 0) {
            int length = bArr.length;
            if (bArr2.length >= length) {
                int i2 = this.mBlockSize;
                if (length == i2) {
                    try {
                        this.mCipherXTS.b((long) i, bArr, bArr2);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else if (length < i2) {
                    byte[] encryptCTR = encryptCTR(bArr);
                    if (encryptCTR != null) {
                        System.arraycopy(encryptCTR, 0, bArr2, 0, encryptCTR.length);
                    }
                } else {
                    int i3 = 0;
                    while (i3 < bArr.length) {
                        int i4 = this.mBlockSize;
                        int i5 = i3 + i4;
                        if (i5 <= length) {
                            try {
                                byte[] bArr3 = new byte[i4];
                                this.mCipherXTS.b((long) i, Arrays.copyOfRange(bArr, i3, i5), bArr3);
                                System.arraycopy(bArr3, 0, bArr2, i3, i4);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        } else {
                            int i6 = length - i3;
                            byte[] f = e65.f(Arrays.copyOfRange(bArr, i3, length), Arrays.copyOfRange(bArr2, i3 - (i4 - i6), i3));
                            int i7 = this.mBlockSize;
                            byte[] bArr4 = new byte[i7];
                            try {
                                this.mCipherXTS.b((long) i, f, bArr4);
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                            int i8 = i3 - this.mBlockSize;
                            System.arraycopy(bArr2, i8, bArr2, i3, i6);
                            System.arraycopy(bArr4, 0, bArr2, i8, i7);
                        }
                        i3 += this.mBlockSize;
                        i++;
                    }
                }
            } else {
                throw new IllegalArgumentException("file cipher block mode plaintext length is little than ciphertext error.");
            }
        } else {
            throw new IllegalArgumentException("file cipher block mode sector number error.");
        }
    }

    public byte[] getCipherMaterial() {
        byte[] bArr = new byte[this.mCipherMaterialLength];
        if (this.mCipherMaterialInputStream.read(bArr) == -1) {
            return null;
        }
        return bArr;
    }

    @Override // java.io.InputStream
    public int read() {
        return 0;
    }

    @Override // java.io.InputStream
    public int read(@NonNull byte[] bArr) {
        int read;
        if (bArr.length < this.mBlockSize) {
            throw new IllegalArgumentException("b.length must larger than blockSize");
        } else if (this.mDataInputStream == null) {
            throw new IllegalArgumentException("mDataInputStream must not be null");
        } else if (this.mCipherMode == 1 && this.mCipherMaterialInputStream.available() > 0 && (read = this.mCipherMaterialInputStream.read(bArr)) != -1) {
            return read;
        } else {
            InputStream inputStream = this.mFinalInputStream;
            if (inputStream != null) {
                return inputStream.read(bArr);
            }
            byte[] bArr2 = new byte[this.mBlockSize];
            int read2 = this.mDataInputStream.read(bArr2);
            if (read2 != -1) {
                int i = this.mCipherMode;
                if (i == 1) {
                    return encrypt(Arrays.copyOf(bArr2, read2), bArr);
                }
                if (i != 2) {
                    return 0;
                }
                return decrypt(Arrays.copyOf(bArr2, read2), bArr);
            }
            int i2 = this.mCipherMode;
            if (i2 == 1) {
                byte[] finalEncryptFile = finalEncryptFile();
                if (finalEncryptFile != null) {
                    this.mFinalInputStream = new ByteArrayInputStream(finalEncryptFile);
                }
            } else if (i2 != 2) {
                return 0;
            } else {
                byte[] finalDecryptFile = finalDecryptFile();
                if (finalDecryptFile != null) {
                    this.mFinalInputStream = new ByteArrayInputStream(finalDecryptFile);
                }
            }
            return this.mFinalInputStream.read(bArr);
        }
    }
}
