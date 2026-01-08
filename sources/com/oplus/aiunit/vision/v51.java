package com.oplus.aiunit.vision;

import java.util.Base64;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Regex;

/* compiled from: AppsAESUtil.kt */
@SourceDebugExtension({"SMAP\nAppsAESUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppsAESUtil.kt\ncom/oplus/gallery/foundation/security/AppsAESUtil\n+ 2 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,141:1\n37#2,2:142\n*S KotlinDebug\n*F\n+ 1 AppsAESUtil.kt\ncom/oplus/gallery/foundation/security/AppsAESUtil\n*L\n107#1:142,2\n*E\n"})
/* loaded from: classes9.dex */
public final class v51 {
    @JvmStatic
    public static final String a(String str, byte[] bArr) {
        Intrinsics.checkNotNullParameter(str, "data");
        Intrinsics.checkNotNullParameter(bArr, "key");
        try {
            String[] strArr = (String[]) new Regex("%IV1%").split(str, 0).toArray(new String[0]);
            byte[] decode = Base64.getDecoder().decode(strArr[0]);
            byte[] decode2 = Base64.getDecoder().decode(strArr[1]);
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher instance = Cipher.getInstance("AES/CTR/NoPadding");
            instance.init(2, secretKeySpec, new IvParameterSpec(decode2));
            byte[] doFinal = instance.doFinal(decode);
            Intrinsics.checkNotNull(doFinal);
            return new String(doFinal, Charsets.UTF_8);
        } catch (Exception e) {
            kg8.e("AppsAESUtil", "decryptAsString " + e, null);
            return null;
        }
    }

    @JvmStatic
    public static final byte[] b(SecretKey secretKey, byte[] bArr, int i) {
        Object obj;
        byte[] bArr2;
        Intrinsics.checkNotNullParameter(secretKey, "key");
        Intrinsics.checkNotNullParameter(bArr, "bytes");
        Intrinsics.checkNotNullParameter("AES/CFB/NoPadding", "algorithm");
        long currentTimeMillis = System.currentTimeMillis();
        byte[] bArr3 = null;
        try {
            Result.Companion companion = Result.Companion;
            Cipher instance = Cipher.getInstance("AES/CFB/NoPadding");
            if (instance != null) {
                Intrinsics.checkNotNull(instance);
                instance.init(1, secretKey, new IvParameterSpec(new byte[i]));
                bArr2 = instance.doFinal(bArr);
            } else {
                bArr2 = null;
            }
            obj = Result.m99constructorimpl(bArr2);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r6 = Result.m102exceptionOrNullimpl(obj);
        if (r6 != null) {
            kg8.K("AppsAESUtil", "encrypt fail}", r6);
        }
        if (!Result.m105isFailureimpl(obj)) {
            bArr3 = obj;
        }
        byte[] bArr4 = bArr3;
        n4c.a(currentTimeMillis, new StringBuilder("encrypt, time to encrypt:"), "AppsAESUtil");
        return bArr4;
    }

    @JvmStatic
    public static final String c(String str, String str2, byte[] bArr) {
        Object obj;
        Intrinsics.checkNotNullParameter(str, "data");
        Intrinsics.checkNotNullParameter(bArr, "key");
        Intrinsics.checkNotNullParameter(str2, "algorithm");
        try {
            Result.Companion companion = Result.Companion;
            SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "AES");
            Cipher instance = Cipher.getInstance(str2);
            instance.init(1, secretKeySpec);
            byte[] iv = instance.getIV();
            Intrinsics.checkNotNullExpressionValue(iv, "getIV(...)");
            String encodeToString = Base64.getEncoder().encodeToString(iv);
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            byte[] doFinal = instance.doFinal(bytes);
            Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
            String encodeToString2 = Base64.getEncoder().encodeToString(doFinal);
            obj = Result.m99constructorimpl(encodeToString2 + "%IV1%" + encodeToString);
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r3 = Result.m102exceptionOrNullimpl(obj);
        if (r3 != null) {
            kk.c("encryptAsString ", r3, "AppsAESUtil", r3);
        }
        if (Result.m105isFailureimpl(obj)) {
            obj = null;
        }
        return (String) obj;
    }

    @JvmStatic
    public static final SecretKey d(int i) {
        KeyGenerator instance = KeyGenerator.getInstance("AES");
        instance.init(i);
        SecretKey generateKey = instance.generateKey();
        Intrinsics.checkNotNullExpressionValue(generateKey, "generateKey(...)");
        return generateKey;
    }
}
