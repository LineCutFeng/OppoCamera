package com.baidu.mshield.utility;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.webkit.ProxyConfig;
import com.baidu.mshield.b.f.a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;

/* compiled from: DeviceId.java */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a  reason: collision with root package name */
    public static String f982a;

    public static String a(String str) {
        try {
            String str2 = new String(a.a(Base64.decode(str, 10), a.a(16)), "UTF-8");
            if (!TextUtils.isEmpty(str2)) {
                return str2;
            }
            return "";
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return "";
        }
    }

    public static synchronized String b(Context context) {
        synchronized (c.class) {
            try {
                if (!TextUtils.isEmpty(f982a)) {
                    return f982a;
                }
                String a2 = a(context, false);
                if (!TextUtils.isEmpty(a2)) {
                    f982a = a2;
                    return a2;
                }
                com.baidu.mshield.sharedpreferences.a a3 = com.baidu.mshield.sharedpreferences.a.a(context);
                String q = a3.q();
                if (!TextUtils.isEmpty(q)) {
                    String a4 = a(q);
                    if (!TextUtils.isEmpty(a4)) {
                        f982a = a4;
                        return a4;
                    }
                }
                String n = a3.n();
                if (!TextUtils.isEmpty(n)) {
                    a3.i(new String(Base64.encode(a.b(n.getBytes("UTF-8"), a.a(16)), 10), "UTF-8"));
                    f982a = n;
                    return n;
                }
                String c = c(context);
                String e = e(context);
                if (TextUtils.isEmpty(e)) {
                    e = "0";
                }
                String str = c + "|" + new StringBuffer(e).reverse().toString();
                String str2 = new String(Base64.encode(a.b(str.getBytes("UTF-8"), a.a(16)), 10), "UTF-8");
                String n2 = a3.n();
                if (TextUtils.isEmpty(n2)) {
                    a3.h(str);
                    a3.i(str2);
                    f982a = str;
                    return str;
                }
                f982a = n2;
                return n2;
            } catch (Throwable th) {
                com.baidu.mshield.b.c.a.a(th);
                return "";
            }
        }
    }

    public static String c(Context context) {
        String str;
        Throwable th;
        String str2 = "";
        try {
            str = e(context);
            try {
                str2 = a(context);
            } catch (Throwable th2) {
                th = th2;
                com.baidu.mshield.b.c.a.a(th);
                String uuid = UUID.randomUUID().toString();
                return a((str + str2 + uuid).getBytes(), true);
            }
        } catch (Throwable th3) {
            th = th3;
            str = str2;
        }
        String uuid = UUID.randomUUID().toString();
        return a((str + str2 + uuid).getBytes(), true);
    }

    public static String d(Context context) {
        try {
            try {
                if (TextUtils.isEmpty(com.baidu.sec.privacy.e.a.a(context).c("bd_setting_i", true))) {
                    e(context);
                }
                TextUtils.isEmpty(e(context));
                return "";
            } catch (Throwable th) {
                com.baidu.mshield.b.c.a.a(th);
                return "";
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @SuppressLint({"MissingPermission"})
    public static String e(Context context) {
        return "";
    }

    public static String f(Context context) {
        return "";
    }

    public static String g(Context context) {
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            defaultDisplay.getMetrics(displayMetrics);
            if (displayMetrics.widthPixels < displayMetrics.heightPixels) {
                return displayMetrics.widthPixels + ProxyConfig.MATCH_ALL_SCHEMES + displayMetrics.heightPixels;
            }
            return displayMetrics.heightPixels + ProxyConfig.MATCH_ALL_SCHEMES + displayMetrics.widthPixels;
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return "";
        }
    }

    public static String h(Context context) {
        try {
            String f = com.baidu.mshield.sharedpreferences.a.a(context).f();
            if (!TextUtils.isEmpty(f)) {
                return f;
            }
            return "";
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.a(th);
            return "";
        }
    }

    public static String i(Context context) {
        try {
            if (TextUtils.isEmpty(com.baidu.mshield.b.e.a.d(context, "bd_setting_i"))) {
                e(context);
            }
            TextUtils.isEmpty(e(context));
        } catch (Throwable unused) {
        }
        return "";
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0035 A[Catch: all -> 0x0086, TryCatch #1 {all -> 0x0086, blocks: (B:3:0x0004, B:12:0x0022, B:13:0x0025, B:15:0x0035, B:18:0x0057, B:21:0x0063), top: B:26:0x0004 }] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0056 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0057 A[Catch: all -> 0x0086, TRY_LEAVE, TryCatch #1 {all -> 0x0086, blocks: (B:3:0x0004, B:12:0x0022, B:13:0x0025, B:15:0x0035, B:18:0x0057, B:21:0x0063), top: B:26:0x0004 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String j(android.content.Context r7) {
        /*
            java.lang.String r0 = "com.baidu"
            java.lang.String r1 = ""
            java.lang.String r2 = a(r7)     // Catch: all -> 0x0086
            r3 = 1
            com.baidu.sec.privacy.e.a r4 = com.baidu.sec.privacy.e.a.a(r7)     // Catch: all -> 0x0020
            java.lang.String r5 = "bd_setting_i"
            java.lang.String r4 = r4.c(r5, r3)     // Catch: all -> 0x0020
            boolean r5 = android.text.TextUtils.isEmpty(r4)     // Catch: all -> 0x001e
            if (r5 == 0) goto L_0x0025
            java.lang.String r4 = e(r7)     // Catch: all -> 0x001e
            goto L_0x0025
        L_0x001e:
            r5 = move-exception
            goto L_0x0022
        L_0x0020:
            r5 = move-exception
            r4 = r1
        L_0x0022:
            com.baidu.mshield.b.c.a.a(r5)     // Catch: all -> 0x0086
        L_0x0025:
            com.baidu.sec.privacy.e.a r5 = com.baidu.sec.privacy.e.a.a(r7)     // Catch: all -> 0x0086
            java.lang.String r6 = "com.baidu.deviceid"
            java.lang.String r5 = r5.c(r6, r3)     // Catch: all -> 0x0086
            boolean r6 = android.text.TextUtils.isEmpty(r5)     // Catch: all -> 0x0086
            if (r6 == 0) goto L_0x0054
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: all -> 0x0086
            r5.<init>(r0)     // Catch: all -> 0x0086
            r5.append(r4)     // Catch: all -> 0x0086
            r5.append(r2)     // Catch: all -> 0x0086
            java.lang.String r0 = r5.toString()     // Catch: all -> 0x0086
            byte[] r0 = r0.getBytes()     // Catch: all -> 0x0086
            java.lang.String r0 = a(r0, r3)     // Catch: all -> 0x0086
            com.baidu.sec.privacy.e.a r2 = com.baidu.sec.privacy.e.a.a(r7)     // Catch: all -> 0x0086
            java.lang.String r5 = r2.c(r0, r3)     // Catch: all -> 0x0086
        L_0x0054:
            if (r5 != 0) goto L_0x0057
            return r1
        L_0x0057:
            java.lang.String r7 = e(r7)     // Catch: all -> 0x0086
            boolean r0 = android.text.TextUtils.isEmpty(r7)     // Catch: all -> 0x0086
            if (r0 == 0) goto L_0x0063
            java.lang.String r7 = "0"
        L_0x0063:
            java.lang.StringBuffer r0 = new java.lang.StringBuffer     // Catch: all -> 0x0086
            r0.<init>(r7)     // Catch: all -> 0x0086
            java.lang.StringBuffer r7 = r0.reverse()     // Catch: all -> 0x0086
            java.lang.String r7 = r7.toString()     // Catch: all -> 0x0086
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: all -> 0x0086
            r0.<init>()     // Catch: all -> 0x0086
            r0.append(r5)     // Catch: all -> 0x0086
            java.lang.String r2 = "|"
            r0.append(r2)     // Catch: all -> 0x0086
            r0.append(r7)     // Catch: all -> 0x0086
            java.lang.String r7 = r0.toString()     // Catch: all -> 0x0086
            return r7
        L_0x0086:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.utility.c.j(android.content.Context):java.lang.String");
    }

    public static String a(Context context) {
        return com.baidu.mshield.core.a.a("arid");
    }

    public static String a(byte[] bArr, boolean z) {
        try {
            MessageDigest instance = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
            instance.reset();
            instance.update(bArr);
            return a(instance.digest(), "", z);
        } catch (NoSuchAlgorithmException e) {
            com.baidu.mshield.b.c.a.a(e);
            return null;
        }
    }

    public static String a(byte[] bArr, String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bArr) {
            String hexString = Integer.toHexString(b & 255);
            if (z) {
                hexString = hexString.toUpperCase();
            }
            if (hexString.length() == 1) {
                sb.append("0");
            }
            sb.append(hexString);
            sb.append(str);
        }
        return sb.toString();
    }

    public static String a() {
        return Build.DISPLAY;
    }

    public static String a(Context context, boolean z) {
        try {
            Bundle a2 = g.a(context, "getRemoteZid", null, z, null, false);
            if (a2 == null) {
                return "";
            }
            String string = a2.getString("_zid");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            return "";
        } catch (Throwable th) {
            a.a(th);
            return "";
        }
    }
}
