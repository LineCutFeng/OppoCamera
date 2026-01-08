package com.atlas.statistic.util;

import android.util.Base64;
import com.atlas.statistic.StatisticLog;
import com.oplus.aiunit.slowmotion.constants.RequestParamConstant;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: DigestHelper.kt */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\n\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007J\u001a\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\bH\u0007J\u000e\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u0004J\u0018\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\u0010\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u001a\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\bH\u0007¨\u0006\u0012"}, d2 = {"Lcom/atlas/statistic/util/DigestHelper;", "", "()V", "base64Decode", "", "input", "", RequestParamConstant.PARAM_KEY_FLAG, "", "base64Encode", "convertByteArrayToString", "byteArray", "hashString", "type", "md5", "xorContent", "content", "key", "KeKePay_Statistic_release"}, k = 1, mv = {1, 1, 16})
/* loaded from: classes.dex */
public final class DigestHelper {
    public static final DigestHelper INSTANCE = new DigestHelper();

    private DigestHelper() {
    }

    @JvmStatic
    @JvmOverloads
    public static final byte[] base64Decode(String str) {
        return base64Decode$default(str, 0, 2, null);
    }

    public static /* synthetic */ byte[] base64Decode$default(String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        return base64Decode(str, i);
    }

    @JvmStatic
    @JvmOverloads
    public static final String base64Encode(byte[] bArr) {
        return base64Encode$default(bArr, 0, 2, null);
    }

    public static /* synthetic */ String base64Encode$default(byte[] bArr, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 2;
        }
        return base64Encode(bArr, i);
    }

    private final String hashString(String str, String str2) {
        try {
            MessageDigest instance = MessageDigest.getInstance(str);
            Charset charset = Charsets.UTF_8;
            if (str2 != null) {
                byte[] bytes = str2.getBytes(charset);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                byte[] digest = instance.digest(bytes);
                Intrinsics.checkExpressionValueIsNotNull(digest, "bytes");
                return ArraysKt___ArraysKt.joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) DigestHelper$hashString$1.INSTANCE, 30, (Object) null);
            }
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        } catch (Exception e) {
            StatisticLog.ERROR(e.getMessage());
            return "";
        }
    }

    @JvmStatic
    public static final String md5(String str) {
        Intrinsics.checkParameterIsNotNull(str, "input");
        return INSTANCE.hashString(MessageDigestAlgorithms.MD5, str);
    }

    @JvmStatic
    @JvmOverloads
    public static final String xorContent(String str) {
        return xorContent$default(str, 0, 2, null);
    }

    public static /* synthetic */ String xorContent$default(String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8;
        }
        return xorContent(str, i);
    }

    /* JADX INFO: finally extract failed */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.StringBuilder */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, java.lang.String] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String convertByteArrayToString(byte[] r5) {
        /*
            r4 = this;
            java.lang.String r4 = "byteArray"
            kotlin.jvm.internal.Intrinsics.checkParameterIsNotNull(r5, r4)
            java.io.ByteArrayInputStream r4 = new java.io.ByteArrayInputStream
            r4.<init>(r5)
            java.io.InputStreamReader r5 = new java.io.InputStreamReader
            r5.<init>(r4)
            java.io.BufferedReader r0 = new java.io.BufferedReader
            r0.<init>(r5)
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch: all -> 0x003e
            r2.<init>()     // Catch: all -> 0x003e
        L_0x001e:
            java.lang.String r3 = r0.readLine()     // Catch: all -> 0x003e
            r2.element = r3     // Catch: all -> 0x003e
            if (r3 == 0) goto L_0x002a
            r1.append(r3)     // Catch: all -> 0x003e
            goto L_0x001e
        L_0x002a:
            r4.close()
            r5.close()
            r0.close()
            java.lang.String r4 = r1.toString()
            java.lang.String r5 = "sb.toString()"
            kotlin.jvm.internal.Intrinsics.checkExpressionValueIsNotNull(r4, r5)
            return r4
        L_0x003e:
            r1 = move-exception
            r4.close()
            r5.close()
            r0.close()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.atlas.statistic.util.DigestHelper.convertByteArrayToString(byte[]):java.lang.String");
    }

    @JvmStatic
    @JvmOverloads
    public static final byte[] base64Decode(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, "input");
        byte[] decode = Base64.decode(str, i);
        Intrinsics.checkExpressionValueIsNotNull(decode, "Base64.decode(input, flag)");
        return decode;
    }

    @JvmStatic
    @JvmOverloads
    public static final String base64Encode(byte[] bArr, int i) {
        Intrinsics.checkParameterIsNotNull(bArr, "input");
        String encodeToString = Base64.encodeToString(bArr, i);
        Intrinsics.checkExpressionValueIsNotNull(encodeToString, "Base64.encodeToString(input, flag)");
        return encodeToString;
    }

    @JvmStatic
    @JvmOverloads
    public static final String xorContent(String str, int i) {
        Intrinsics.checkParameterIsNotNull(str, "content");
        byte b = (byte) i;
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        int length = bytes.length;
        int i2 = 0;
        int i3 = 0;
        while (i2 < length) {
            bytes[i3] = (byte) (bytes[i2] ^ b);
            i2++;
            i3++;
        }
        return INSTANCE.convertByteArrayToString(bytes);
    }
}
