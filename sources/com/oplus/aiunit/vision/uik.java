package com.oplus.aiunit.vision;

import android.security.keystore.KeyGenParameterSpec;
import java.security.Key;
import java.security.KeyStore;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SharedSecurityUtils.kt */
/* loaded from: classes11.dex */
public final class uik {
    @JvmStatic
    public static final Key a() {
        Object obj;
        SecretKey secretKey;
        Key key = null;
        try {
            Result.Companion companion = Result.Companion;
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load(null);
            if (instance.containsAlias("shared_album_phone")) {
                KeyStore.Entry entry = instance.getEntry("shared_album_phone", null);
                Intrinsics.checkNotNull(entry, "null cannot be cast to non-null type java.security.KeyStore.SecretKeyEntry");
                secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
            } else {
                KeyGenerator instance2 = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                Intrinsics.checkNotNullExpressionValue(instance2, "getInstance(...)");
                instance2.init(new KeyGenParameterSpec.Builder("shared_album_phone", 3).setKeySize(256).setBlockModes("CTR").setEncryptionPaddings("NoPadding").build());
                secretKey = instance2.generateKey();
            }
            if (secretKey == null) {
                kg8.o("SharedSecurityUtils", "obtainKeyFromKeyStore key is null!", null);
            }
            obj = Result.m99constructorimpl(secretKey);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            kg8.o("SharedSecurityUtils", "obtainKeyFromKeyStore error:", r2);
        }
        if (!Result.m105isFailureimpl(obj)) {
            key = obj;
        }
        return key;
    }
}
