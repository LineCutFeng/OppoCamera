package com.oplus.aiunit.vision;

import android.security.keystore.KeyGenParameterSpec;
import java.security.KeyStore;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LabelGraphSecurityUtil.kt */
/* loaded from: classes9.dex */
public final class rib {
    public static SecretKey a() {
        Object obj;
        SecretKey secretKey;
        SecretKey secretKey2 = null;
        try {
            Result.Companion companion = Result.Companion;
            KeyStore instance = KeyStore.getInstance("AndroidKeyStore");
            instance.load(null);
            KeyStore.Entry entry = instance.getEntry("label_graph_key", null);
            if (entry instanceof KeyStore.SecretKeyEntry) {
                kg8.e("LabelGraphSecurityUtil", "[obtainKeyFromKeyStore] get old secretKey", null);
                secretKey = ((KeyStore.SecretKeyEntry) entry).getSecretKey();
            } else {
                kg8.e("LabelGraphSecurityUtil", "[obtainKeyFromKeyStore] create new secretKey", null);
                KeyGenerator instance2 = KeyGenerator.getInstance("AES", "AndroidKeyStore");
                Intrinsics.checkNotNullExpressionValue(instance2, "getInstance(...)");
                KeyGenParameterSpec build = new KeyGenParameterSpec.Builder("label_graph_key", 3).setBlockModes("CBC").setEncryptionPaddings("PKCS7Padding").build();
                Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                instance2.init(build);
                secretKey = instance2.generateKey();
            }
            if (secretKey == null) {
                kg8.o("LabelGraphSecurityUtil", "[obtainKeyFromKeyStore] key is null!", null);
            }
            obj = Result.m99constructorimpl(secretKey);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 != null) {
            kg8.o("LabelGraphSecurityUtil", "[obtainKeyFromKeyStore] error:", r1);
        }
        if (!Result.m105isFailureimpl(obj)) {
            secretKey2 = obj;
        }
        return secretKey2;
    }
}
