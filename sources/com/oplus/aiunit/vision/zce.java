package com.oplus.aiunit.vision;

import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: OpenIdHelper.kt */
/* loaded from: classes6.dex */
public final class zce {

    /* renamed from: a  reason: collision with root package name */
    public static String f12936a;
    public static String b;
    public static final Object c = new Object();

    public static String a(SharedPreferences sharedPreferences, j0c j0c) {
        boolean z;
        SharedPreferences.Editor edit;
        SharedPreferences.Editor putString;
        String str;
        boolean z2;
        Intrinsics.checkNotNullParameter(j0c, "logger");
        if (TextUtils.isEmpty(f12936a)) {
            String str2 = null;
            if (sharedPreferences != null) {
                str2 = sharedPreferences.getString("pref_net_okhttp_v2_clientId", null);
            }
            if (TextUtils.isEmpty(str2)) {
                String format = new SimpleDateFormat("yyMMddHHmmssSSS", Locale.US).format(new Date());
                Intrinsics.checkNotNullExpressionValue(format, "SimpleDateFormat(\"yyMMdd…Locale.US).format(Date())");
                if (format != null) {
                    String substring = format.substring(0, 6);
                    Intrinsics.checkNotNullExpressionValue(substring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    StringBuilder sb = new StringBuilder();
                    sb.append(substring);
                    String valueOf = String.valueOf(Math.abs(UUID.randomUUID().toString().hashCode()));
                    if (valueOf.length() < 9) {
                        while (valueOf.length() < 9) {
                            valueOf = valueOf.concat("0");
                        }
                    }
                    String substring2 = valueOf.substring(0, 9);
                    Intrinsics.checkNotNullExpressionValue(substring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    sb.append(substring2);
                    String sb2 = sb.toString();
                    if (sb2.length() < 15) {
                        String concat = sb2.concat("123456789012345");
                        if (concat != null) {
                            sb2 = concat.substring(0, 15);
                            Intrinsics.checkNotNullExpressionValue(sb2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                        }
                    }
                    String str3 = "";
                    if (sb2 == null) {
                        z = true;
                    } else {
                        z = str3.equals(sb2.trim());
                    }
                    if (!z) {
                        byte[] bytes = sb2.getBytes();
                        for (int i = 0; i < bytes.length; i++) {
                            byte b2 = bytes[i];
                            if ((b2 < 48 || b2 > 57) && ((b2 < 97 || b2 > 122) && (b2 < 65 || b2 > 90))) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            if (!z2) {
                                bytes[i] = 48;
                            }
                        }
                        String str4 = Build.MODEL + new String(bytes);
                        try {
                            MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                            instance.update(str4.getBytes());
                            byte[] digest = instance.digest();
                            StringBuilder sb3 = new StringBuilder();
                            for (byte b3 : digest) {
                                int i2 = b3;
                                if (b3 < 0) {
                                    i2 = b3 + 256;
                                }
                                if (i2 < 16) {
                                    sb3.append("0");
                                }
                                sb3.append(Integer.toHexString(i2 == 1 ? 1 : 0));
                            }
                            str = sb3.toString();
                        } catch (NoSuchAlgorithmException unused) {
                            str = str3;
                        }
                        if (!TextUtils.isEmpty(str)) {
                            str = str.substring(8, 24);
                        }
                        if (!TextUtils.isEmpty(str)) {
                            str3 = str;
                        }
                        StringBuilder a2 = yxh.a("G0", str3, ",");
                        byte[] bytes2 = str3.getBytes();
                        int length = bytes2.length;
                        int i3 = 0;
                        byte b4 = 255;
                        byte b5 = 255;
                        while (i3 < length) {
                            int i4 = (b5 ^ bytes2[0 + i3]) & 255;
                            int i5 = b4 ^ bn2.f2436a[i4];
                            byte b6 = bn2.b[i4];
                            i3++;
                            b5 = i5 == 1 ? 1 : 0;
                            b4 = b6;
                        }
                        a2.append((((b4 & 255) << 8) | (b5 & 255)) & 65535);
                        sb2 = a2.toString();
                    }
                    Intrinsics.checkNotNullExpressionValue(sb2, "idIOUtil.replaceNonHexChar(clientIdTemp)");
                    String str5 = StringsKt__StringsJVMKt.replace$default(sb2, ",", substring, false, 4, (Object) null);
                    int length2 = str5.length();
                    if (length2 < 29) {
                        StringBuilder sb4 = new StringBuilder(str5);
                        while (length2 < 29) {
                            sb4.append("0");
                            length2 = sb4.length();
                        }
                        str2 = sb4.toString();
                        Intrinsics.checkNotNullExpressionValue(str2, "sb.toString()");
                    } else {
                        str2 = str5.substring(0, 29);
                        Intrinsics.checkNotNullExpressionValue(str2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    }
                    j0c.b(j0c, "OpenIdHelper", lda.b("自动生成ClientId：", str2), null, 12);
                    if (!(sharedPreferences == null || (edit = sharedPreferences.edit()) == null || (putString = edit.putString("pref_net_okhttp_v2_clientId", str2)) == null)) {
                        putString.apply();
                    }
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type java.lang.String");
                }
            }
            f12936a = str2;
        }
        return f12936a;
    }
}
