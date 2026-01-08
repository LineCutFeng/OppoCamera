package com.andes.crypto.engine;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.Mac;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

@Keep
/* loaded from: classes.dex */
public final class EngineTransCipher extends InputStream {
    public static final String TAG = "EngineTransCipher";
    private Cipher mCipher;
    private final ByteArrayInputStream mCipherMaterialInputStream;
    private final int mCipherMaterialLength;
    private final int mCipherMode;
    private final boolean mHmac;
    private final InputStream mInputStream;
    private final byte[] mIv;
    private final byte[] mKey;
    private byte[] mResult;
    private Mac mMac = null;
    private int mStart = 0;

    public EngineTransCipher(int i, @NonNull byte[] bArr, @NonNull byte[] bArr2, @NonNull byte[] bArr3, InputStream inputStream, boolean z) {
        if (i == 1 || i == 2) {
            this.mCipherMaterialLength = bArr.length;
            this.mCipherMode = i;
            this.mKey = bArr2;
            this.mIv = bArr3;
            this.mHmac = z;
            this.mInputStream = inputStream;
            init();
            this.mCipherMaterialInputStream = new ByteArrayInputStream(bArr);
            return;
        }
        throw new UnsupportedOperationException("cipherMode must be Cipher.ENCRYPT_MODE or Cipher.DECRYPT_MODE");
    }

    private byte[] decrypt(@NonNull byte[] bArr, int i, int i2) {
        Mac mac = this.mMac;
        if (mac != null) {
            mac.update(bArr, i, i2);
        }
        return this.mCipher.update(bArr, i, i2);
    }

    private byte[] encrypt(@NonNull byte[] bArr, int i, int i2) {
        byte[] update = this.mCipher.update(bArr, i, i2);
        Mac mac = this.mMac;
        if (mac != null) {
            mac.update(update);
        }
        return update;
    }

    private void init() {
        this.mStart = 0;
        this.mResult = null;
        SecretKeySpec secretKeySpec = new SecretKeySpec(this.mKey, "AES");
        if (this.mHmac) {
            Mac instance = Mac.getInstance("HmacSHA256");
            this.mMac = instance;
            instance.init(secretKeySpec);
        }
        Cipher instance2 = Cipher.getInstance("AES/CTR/NoPadding");
        this.mCipher = instance2;
        instance2.init(this.mCipherMode, secretKeySpec, new IvParameterSpec(this.mIv));
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InputStream inputStream = this.mInputStream;
        if (inputStream != null) {
            inputStream.close();
        }
    }

    public byte[] getCipherMaterial() {
        byte[] bArr = new byte[this.mCipherMaterialLength];
        if (this.mCipherMaterialInputStream.read(bArr) == -1) {
            return null;
        }
        return bArr;
    }

    public byte[] getHashMac() {
        Mac mac = this.mMac;
        if (mac == null) {
            return null;
        }
        return mac.doFinal();
    }

    @Override // java.io.InputStream
    public int read() {
        ByteArrayInputStream byteArrayInputStream;
        int read;
        if (this.mCipherMode == 1 && (byteArrayInputStream = this.mCipherMaterialInputStream) != null && byteArrayInputStream.available() > 0 && (read = this.mCipherMaterialInputStream.read()) != -1) {
            return read;
        }
        byte[] bArr = this.mResult;
        if (bArr == null || this.mStart >= bArr.length) {
            byte[] bArr2 = new byte[512];
            int read2 = this.mInputStream.read(bArr2);
            if (read2 == -1) {
                return -1;
            }
            this.mStart = 0;
            if (this.mCipherMode == 1) {
                this.mResult = encrypt(bArr2, 0, read2);
            } else {
                this.mResult = decrypt(bArr2, 0, read2);
            }
        }
        byte[] bArr3 = this.mResult;
        int i = this.mStart;
        this.mStart = i + 1;
        return bArr3[i] & 255;
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        InputStream inputStream = this.mInputStream;
        if (inputStream != null) {
            inputStream.reset();
        }
        ByteArrayInputStream byteArrayInputStream = this.mCipherMaterialInputStream;
        if (byteArrayInputStream != null) {
            byteArrayInputStream.reset();
        }
        try {
            init();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean verify(@NonNull byte[] bArr) {
        Mac mac = this.mMac;
        if (mac == null) {
            return false;
        }
        return Arrays.equals(mac.doFinal(), bArr);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        byte[] bArr2;
        int read;
        if (this.mCipherMode == 1 && this.mCipherMaterialInputStream.available() > 0 && (read = this.mCipherMaterialInputStream.read(bArr)) != -1) {
            return read;
        }
        int read2 = this.mInputStream.read(bArr);
        if (read2 == -1) {
            return -1;
        }
        if (this.mCipherMode == 1) {
            bArr2 = encrypt(bArr, 0, read2);
        } else {
            bArr2 = decrypt(bArr, 0, read2);
        }
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        return read2;
    }
}
