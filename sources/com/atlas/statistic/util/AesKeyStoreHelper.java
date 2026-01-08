package com.atlas.statistic.util;

import android.security.keystore.KeyGenParameterSpec;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.oplus.tbluniformeditor.plugins.pool.export.inst.Constants;
import java.nio.ByteBuffer;
import java.security.Key;
import java.security.KeyStore;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: AesKeyStoreHelper.kt */
@RequiresApi(23)
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004J\u0010\u0010\f\u001a\u00020\u00042\b\b\u0001\u0010\r\u001a\u00020\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/atlas/statistic/util/AesKeyStoreHelper;", "", "()V", "ANDROID_KEY_STORE", "", "DEFAULT_AUTH_TAG_LEN", "", "TAG", "alias", "transformation", "decryptBufferData", "encryptStr", "encryptBufferData", "content", "getKey", "Ljavax/crypto/SecretKey;", "KeKePay_Statistic_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class AesKeyStoreHelper {
    private static final String ANDROID_KEY_STORE = "AndroidKeyStore";
    private static final int DEFAULT_AUTH_TAG_LEN = 128;
    public static final AesKeyStoreHelper INSTANCE = new AesKeyStoreHelper();
    private static final String TAG = "AesKeyStoreHelper";
    private static final String alias = "PAY_KEYSTORE_CACHE";
    private static final String transformation = "AES/GCM/NoPadding";

    private AesKeyStoreHelper() {
    }

    private final SecretKey getKey() {
        KeyStore instance = KeyStore.getInstance(ANDROID_KEY_STORE);
        instance.load(null);
        Key key = instance.getKey(alias, null);
        if (key != null) {
            return (SecretKey) key;
        }
        KeyGenerator instance2 = KeyGenerator.getInstance("AES", ANDROID_KEY_STORE);
        instance2.init(new KeyGenParameterSpec.Builder(alias, 3).setBlockModes("GCM").setEncryptionPaddings("NoPadding").build());
        SecretKey generateKey = instance2.generateKey();
        Intrinsics.checkExpressionValueIsNotNull(generateKey, "keyGenerator.generateKey()");
        return generateKey;
    }

    public final String decryptBufferData(String str) {
        Intrinsics.checkParameterIsNotNull(str, "encryptStr");
        byte[] base64Decode$default = DigestHelper.base64Decode$default(DigestHelper.xorContent$default(str, 0, 2, null), 0, 2, null);
        Cipher instance = Cipher.getInstance(transformation);
        SecretKey key = getKey();
        ByteBuffer wrap = ByteBuffer.wrap(base64Decode$default);
        Intrinsics.checkExpressionValueIsNotNull(wrap, Constants.GLOBAL_VALUE_SOURCE_DATA_TYPE_BUFFER);
        byte[] bArr = new byte[wrap.getInt()];
        wrap.get(bArr);
        byte[] bArr2 = new byte[wrap.remaining()];
        wrap.get(bArr2);
        instance.init(2, key, new GCMParameterSpec(128, bArr));
        byte[] doFinal = instance.doFinal(bArr2);
        DigestHelper digestHelper = DigestHelper.INSTANCE;
        Intrinsics.checkExpressionValueIsNotNull(doFinal, "decryptText");
        return digestHelper.convertByteArrayToString(doFinal);
    }

    public final String encryptBufferData(@NonNull String str) {
        Intrinsics.checkParameterIsNotNull(str, "content");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        Cipher instance = Cipher.getInstance(transformation);
        instance.init(1, getKey());
        Intrinsics.checkExpressionValueIsNotNull(instance, "cipher");
        byte[] iv = instance.getIV();
        byte[] doFinal = instance.doFinal(bytes);
        ByteBuffer allocate = ByteBuffer.allocate(iv.length + 4 + doFinal.length);
        allocate.putInt(iv.length);
        allocate.put(iv);
        allocate.put(doFinal);
        byte[] array = allocate.array();
        Intrinsics.checkExpressionValueIsNotNull(array, "buffer.array()");
        return DigestHelper.xorContent$default(DigestHelper.base64Encode$default(array, 0, 2, null), 0, 2, null);
    }
}
