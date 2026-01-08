package com.oplus.aiunit.vision;

import android.content.Context;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: SharedSecurityUtils.kt */
/* loaded from: classes11.dex */
public final class vik {

    /* renamed from: a  reason: collision with root package name */
    public static final byte[] f11282a;
    public static final byte[] b;

    static {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            KeyGenerator instance = KeyGenerator.getInstance("AES");
            instance.init(128);
            obj = Result.m99constructorimpl(instance.generateKey().getEncoded());
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r1 = Result.m102exceptionOrNullimpl(obj);
        if (r1 == null) {
            if (Result.m105isFailureimpl(obj)) {
                obj = null;
            }
            f11282a = (byte[]) obj;
            Charset defaultCharset = Charset.defaultCharset();
            Intrinsics.checkNotNullExpressionValue(defaultCharset, "defaultCharset(...)");
            byte[] bytes = "1234567812345678".getBytes(defaultCharset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            b = bytes;
            return;
        }
        throw new IOException(r1);
    }

    @JvmStatic
    public static final String a(String str) {
        Object obj;
        Cipher instance;
        byte[] iv;
        Intrinsics.checkNotNullParameter(str, "data");
        Intrinsics.checkNotNullParameter("shared_album_phone", "keyAlias");
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        Intrinsics.checkNotNullParameter(bytes, "data");
        Intrinsics.checkNotNullParameter("shared_album_phone", "keyAlias");
        Intrinsics.checkNotNullParameter(bytes, "data");
        Intrinsics.checkNotNullParameter("shared_album_phone", "keyAlias");
        try {
            Result.Companion companion = Result.Companion;
            instance = Cipher.getInstance("AES/CTR/NoPadding");
            instance.init(1, uik.a());
            iv = instance.getIV();
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        if (iv != null) {
            Intrinsics.checkNotNull(iv);
            if (iv.length == 16) {
                byte[] doFinal = instance.doFinal(bytes);
                Intrinsics.checkNotNullExpressionValue(doFinal, "doFinal(...)");
                byte[] copyOf = Arrays.copyOf(iv, doFinal.length + 16);
                Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
                System.arraycopy(doFinal, 0, copyOf, 16, doFinal.length);
                obj = Result.m99constructorimpl(copyOf);
                Throwable r0 = Result.m102exceptionOrNullimpl(obj);
                if (r0 != null) {
                    kg8.o("SharedSecurityUtils", "encryptWithKeyStore error:", r0);
                }
                if (Result.m105isFailureimpl(obj)) {
                    obj = null;
                }
                byte[] bArr = (byte[]) obj;
                if (bArr != null) {
                    return qpj.a(bArr);
                }
                return null;
            }
            throw new IllegalStateException("Not except iv len " + iv.length);
        }
        throw new IllegalStateException("Empty iv found.");
    }

    @JvmStatic
    public static final void b(Context context, byte[] bArr) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (bArr != null) {
            String a2 = qpj.a(bArr);
            Intrinsics.checkNotNullExpressionValue(a2, "binToHex(...)");
            if (a2.length() == 188) {
                kg8.e("SharedSecurityUtils", "updatePublicKey= sucess", null);
                r8j.l(context, tr3.f10479a, "key_tab_http_public_key", a2);
                return;
            }
            kg8.e("SharedSecurityUtils", "updatePublicKey= false", null);
        }
    }
}
