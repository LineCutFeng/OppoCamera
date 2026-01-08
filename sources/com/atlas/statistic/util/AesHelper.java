package com.atlas.statistic.util;

import android.text.TextUtils;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: AesHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u000e\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u0015B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bH\u0002J \u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0002J \u0010\f\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0007J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0004H\u0007J \u0010\u000f\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0002J \u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0002J \u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0007J \u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\bH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/atlas/statistic/util/AesHelper;", "", "()V", "AES_ALGORITHM", "", "AES_ENCRYPT_MODE", "aesDecryptByBytesWithByBuffer", "encryptBytes", "", "aesDecryptByBytesWithPassKey", "decryptKey", "iv", "aesDecryptWithPassKey", "encryptStr", "aesDecryptWithPassKeyByBuffer", "aesEncryptToBytesWithPassKey", "content", "encryptKey", "aesEncryptToBytesWithPassKeyByBuffer", "aesEncryptWithPassKey", "aesEncryptWithPassKeyByBuffer", "SecretKeyNullPointException", "KeKePay_Statistic_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class AesHelper {
    private static final String AES_ALGORITHM = "AES";
    private static final String AES_ENCRYPT_MODE = "AES/CTR/Nopadding";
    public static final AesHelper INSTANCE = new AesHelper();

    /* compiled from: AesHelper.kt */
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0007\b\u0016¢\u0006\u0002\u0010\u0003B\u000f\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/atlas/statistic/util/AesHelper$SecretKeyNullPointException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "()V", "message", "", "(Ljava/lang/String;)V", "KeKePay_Statistic_release"}, k = 1, mv = {1, 1, 16})
    /* loaded from: classes.dex */
    public static final class SecretKeyNullPointException extends RuntimeException {
        public SecretKeyNullPointException() {
        }

        /* JADX INFO: 'super' call moved to the top of the method (can break code semantics) */
        public SecretKeyNullPointException(String str) {
            super(str);
            Intrinsics.checkParameterIsNotNull(str, "message");
        }
    }

    private AesHelper() {
    }

    private final String aesDecryptByBytesWithByBuffer(byte[] bArr) {
        boolean z;
        if (bArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        ByteBuffer wrap = ByteBuffer.wrap(bArr);
        Intrinsics.checkExpressionValueIsNotNull(wrap, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        byte[] bArr2 = new byte[wrap.getInt()];
        wrap.get(bArr2);
        byte[] bArr3 = new byte[wrap.getInt()];
        wrap.get(bArr3);
        byte[] bArr4 = new byte[wrap.remaining()];
        wrap.get(bArr4);
        Cipher instance = Cipher.getInstance(AES_ENCRYPT_MODE);
        instance.init(2, new SecretKeySpec(bArr3, AES_ALGORITHM), new IvParameterSpec(bArr2));
        byte[] doFinal = instance.doFinal(bArr4);
        DigestHelper digestHelper = DigestHelper.INSTANCE;
        Intrinsics.checkExpressionValueIsNotNull(doFinal, "decryptBytes");
        return digestHelper.convertByteArrayToString(doFinal);
    }

    private final String aesDecryptByBytesWithPassKey(byte[] bArr, String str, byte[] bArr2) {
        boolean z;
        if (bArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return "";
        }
        if (!TextUtils.isEmpty(str)) {
            Cipher instance = Cipher.getInstance(AES_ENCRYPT_MODE);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr2);
            Charset charset = Charsets.UTF_8;
            if (str != null) {
                byte[] bytes = str.getBytes(charset);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                instance.init(2, new SecretKeySpec(bytes, AES_ALGORITHM), ivParameterSpec);
                byte[] doFinal = instance.doFinal(bArr);
                Intrinsics.checkExpressionValueIsNotNull(doFinal, "decryptBytes");
                return new String(doFinal, charset);
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        throw new SecretKeyNullPointException("Secret Key is null");
    }

    @JvmStatic
    public static final String aesDecryptWithPassKey(String str, String str2, byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(str, "encryptStr");
        Intrinsics.checkParameterIsNotNull(str2, "decryptKey");
        Intrinsics.checkParameterIsNotNull(bArr, "iv");
        return INSTANCE.aesDecryptByBytesWithPassKey(DigestHelper.base64Decode$default(str, 0, 2, null), str2, bArr);
    }

    @JvmStatic
    public static final String aesDecryptWithPassKeyByBuffer(String str) {
        Intrinsics.checkParameterIsNotNull(str, "encryptStr");
        return INSTANCE.aesDecryptByBytesWithByBuffer(DigestHelper.base64Decode$default(DigestHelper.xorContent$default(str, 0, 2, null), 0, 2, null));
    }

    private final byte[] aesEncryptToBytesWithPassKey(String str, String str2, byte[] bArr) {
        boolean z;
        boolean z2 = false;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new byte[0];
        }
        if (str2.length() == 0) {
            z2 = true;
        }
        if (!z2) {
            Cipher instance = Cipher.getInstance(AES_ENCRYPT_MODE);
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
            Charset charset = Charsets.UTF_8;
            if (str2 != null) {
                byte[] bytes = str2.getBytes(charset);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                instance.init(1, new SecretKeySpec(bytes, AES_ALGORITHM), ivParameterSpec);
                if (str != null) {
                    byte[] bytes2 = str.getBytes(charset);
                    Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
                    byte[] doFinal = instance.doFinal(bytes2);
                    Intrinsics.checkExpressionValueIsNotNull(doFinal, "cipher.doFinal(content.toByteArray())");
                    return doFinal;
                }
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        throw new SecretKeyNullPointException("Secret Key is null");
    }

    private final byte[] aesEncryptToBytesWithPassKeyByBuffer(String str, String str2, byte[] bArr) {
        boolean z;
        boolean z2 = false;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return new byte[0];
        }
        if (str2.length() == 0) {
            z2 = true;
        }
        if (!z2) {
            Charset charset = Charsets.UTF_8;
            if (str2 != null) {
                byte[] bytes = str2.getBytes(charset);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                SecretKeySpec secretKeySpec = new SecretKeySpec(bytes, AES_ALGORITHM);
                IvParameterSpec ivParameterSpec = new IvParameterSpec(bArr);
                Cipher instance = Cipher.getInstance(AES_ENCRYPT_MODE);
                instance.init(1, secretKeySpec, ivParameterSpec);
                if (str != null) {
                    byte[] bytes2 = str.getBytes(charset);
                    Intrinsics.checkExpressionValueIsNotNull(bytes2, "(this as java.lang.String).getBytes(charset)");
                    byte[] doFinal = instance.doFinal(bytes2);
                    ByteBuffer allocate = ByteBuffer.allocate(bArr.length + 4 + 4 + bytes.length + doFinal.length);
                    allocate.putInt(bArr.length);
                    allocate.put(bArr);
                    allocate.putInt(bytes.length);
                    allocate.put(bytes);
                    allocate.put(doFinal);
                    byte[] array = allocate.array();
                    Intrinsics.checkExpressionValueIsNotNull(array, "buffer.array()");
                    return array;
                }
                throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        throw new SecretKeyNullPointException("Secret Key is null");
    }

    @JvmStatic
    public static final String aesEncryptWithPassKey(String str, String str2, byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(str, "content");
        Intrinsics.checkParameterIsNotNull(str2, "encryptKey");
        Intrinsics.checkParameterIsNotNull(bArr, "iv");
        return DigestHelper.base64Encode$default(INSTANCE.aesEncryptToBytesWithPassKey(str, str2, bArr), 0, 2, null);
    }

    @JvmStatic
    public static final String aesEncryptWithPassKeyByBuffer(String str, String str2, byte[] bArr) {
        Intrinsics.checkParameterIsNotNull(str, "content");
        Intrinsics.checkParameterIsNotNull(str2, "encryptKey");
        Intrinsics.checkParameterIsNotNull(bArr, "iv");
        return DigestHelper.xorContent$default(DigestHelper.base64Encode$default(INSTANCE.aesEncryptToBytesWithPassKeyByBuffer(str, str2, bArr), 0, 2, null), 0, 2, null);
    }
}
