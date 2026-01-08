package com.baidu.mshield.x6.f;

import android.content.Context;
import android.nfc.NfcManager;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.MH;
import com.baidu.mshield.b.f.a;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x6.EngineImpl;
import com.baidu.mshield.x6.b.b;
import com.baidu.mshield.x6.b.c;
import com.baidu.mshield.x6.e.h;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.platform.usercenter.network.header.UCHeaderHelperV2;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.net.UnknownHostException;
import java.util.Calendar;
import org.json.JSONObject;

/* compiled from: CommonUtil.java */
/* loaded from: classes.dex */
public class f {
    public static String a() {
        String str = EngineImpl.sAppkey;
        return str != null ? str : "";
    }

    public static String b() {
        String str = EngineImpl.sSecKey;
        return str != null ? str : "";
    }

    public static String c() {
        try {
            Calendar instance = Calendar.getInstance();
            int i = instance.get(1);
            int i2 = instance.get(2);
            int i3 = instance.get(5);
            return i + "" + i2 + "" + i3;
        } catch (Throwable th) {
            b(th);
            return "";
        }
    }

    public static String d(Context context) {
        try {
            if (a(context, false)) {
                return new b(context).g();
            }
            return l.e;
        } catch (Throwable th) {
            b(th);
            return "";
        }
    }

    public static String e(Context context) {
        try {
            return MH.getVersion(context);
        } catch (Throwable th) {
            b(th);
            return "";
        }
    }

    public static String f(Context context) {
        try {
            return new String(h.a(Base64.decode(g.b, 0), a.a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String g(Context context) {
        String str = "";
        try {
            c cVar = new c(context);
            str = cVar.b();
            if (TextUtils.isEmpty(str)) {
                com.baidu.mshield.b.c.a.a("cloud token is empty");
                str = cVar.e();
            }
            com.baidu.mshield.b.c.a.a("getUserHoldToken : " + str);
        } catch (Throwable th) {
            b(th);
        }
        return str;
    }

    public static void h(Context context) {
        try {
            b.c(context);
            b bVar = new b(context);
            long currentTimeMillis = System.currentTimeMillis();
            long o = ((long) bVar.o()) * 60000;
            long K = bVar.K();
            if (!bVar.n() || currentTimeMillis - K > o) {
                h.a(context).a(3);
            }
            if (!bVar.f()) {
                j(context);
                bVar.d(true);
            }
            h.a(context).a(1, false);
            if (!bVar.a()) {
                h.a(context).a();
            }
        } catch (Throwable th) {
            b(th);
        }
    }

    public static void i(Context context) {
        try {
            String a2 = l.a(context);
            b bVar = new b(context);
            if (!TextUtils.isEmpty(a2)) {
                JSONObject jSONObject = new JSONObject(a2);
                String optString = jSONObject.optString("sig");
                if (!TextUtils.isEmpty(optString)) {
                    String a3 = e.a(optString);
                    l.c = a3;
                    bVar.h(a3);
                    String str = new String(com.baidu.mshield.b.a.c.b(Base64.decode(optString.getBytes(), 0)), UCHeaderHelperV2.UTF_8);
                    com.baidu.mshield.b.c.a.a("requestSigPolicy ungzSig : ".concat(str));
                    l.f1029a = str;
                } else {
                    com.baidu.mshield.b.c.a.a("sig sdata is empty ");
                }
                JSONObject optJSONObject = jSONObject.optJSONObject("sgs");
                if (optJSONObject != null) {
                    String optString2 = optJSONObject.optString("3", "");
                    l.b = optString2;
                    com.baidu.mshield.b.c.a.a("requestSgsPolicy : " + optString2);
                }
                JSONObject optJSONObject2 = jSONObject.optJSONObject("drf");
                if (optJSONObject2 != null) {
                    l.d = optJSONObject2.toString();
                    com.baidu.mshield.b.c.a.a("requestSigPolicy ungzDrf : ".concat(new String(com.baidu.mshield.b.a.c.b(Base64.decode(optJSONObject2.optString("1").getBytes(), 0)), UCHeaderHelperV2.UTF_8)));
                    bVar.g(optJSONObject2.optString("2"));
                } else {
                    l.d = "";
                }
                bVar.a(System.currentTimeMillis(), true);
                JSONObject optJSONObject3 = jSONObject.optJSONObject("rmf");
                if (optJSONObject3 != null) {
                    if (a(context, false)) {
                        bVar.v(optJSONObject3.toString());
                        l.e = "";
                    } else {
                        l.e = optJSONObject3.toString();
                        bVar.p();
                    }
                    com.baidu.mshield.b.c.a.a("requestSigPolicy ungzRmf : ".concat(new String(com.baidu.mshield.b.a.c.b(Base64.decode(optJSONObject3.optString("1").getBytes(), 0)), UCHeaderHelperV2.UTF_8)));
                    return;
                }
                l.e = "";
                return;
            }
            bVar.a(System.currentTimeMillis(), false);
        } catch (Throwable th) {
            b(th);
        }
    }

    public static void j(Context context) {
        try {
            String a2 = com.baidu.mshield.x6.c.a.a(context);
            String b = com.baidu.mshield.x6.c.a.b(context);
            b bVar = new b(context);
            if (!TextUtils.isEmpty(a2)) {
                bVar.o(e.a(a2));
            }
            if (!TextUtils.isEmpty(b)) {
                bVar.n(e.a(b));
            }
        } catch (Throwable th) {
            b(th);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0078 A[Catch: all -> 0x00df, TRY_ENTER, TryCatch #2 {all -> 0x00df, blocks: (B:8:0x002b, B:9:0x002f, B:11:0x0036, B:13:0x004a, B:15:0x0062, B:18:0x0078, B:19:0x007f, B:21:0x0089, B:22:0x0094, B:24:0x0097, B:25:0x00a0, B:26:0x00a6, B:28:0x00b7, B:31:0x00c9, B:33:0x00d2), top: B:41:0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x007f A[Catch: all -> 0x00df, TryCatch #2 {all -> 0x00df, blocks: (B:8:0x002b, B:9:0x002f, B:11:0x0036, B:13:0x004a, B:15:0x0062, B:18:0x0078, B:19:0x007f, B:21:0x0089, B:22:0x0094, B:24:0x0097, B:25:0x00a0, B:26:0x00a6, B:28:0x00b7, B:31:0x00c9, B:33:0x00d2), top: B:41:0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x00c7  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.json.JSONObject a(android.content.Context r8, org.json.JSONObject r9, java.lang.String r10, java.lang.String r11, boolean r12) {
        /*
            org.json.JSONObject r12 = new org.json.JSONObject
            r12.<init>()
            long r0 = java.lang.System.currentTimeMillis()
            java.lang.String r2 = ""
            r3 = 0
            java.lang.String r4 = r8.getPackageName()     // Catch: all -> 0x0029
            android.content.pm.PackageInfo r4 = com.baidu.mshield.b.e.c.a(r8, r4, r3)     // Catch: all -> 0x0029
            java.lang.String r4 = r4.versionName     // Catch: all -> 0x0029
            android.content.pm.ApplicationInfo r5 = r8.getApplicationInfo()     // Catch: all -> 0x0027
            android.content.pm.PackageManager r6 = r8.getPackageManager()     // Catch: all -> 0x0027
            java.lang.CharSequence r5 = r5.loadLabel(r6)     // Catch: all -> 0x0027
            java.lang.String r5 = r5.toString()     // Catch: all -> 0x0027
            goto L_0x002f
        L_0x0027:
            r5 = move-exception
            goto L_0x002b
        L_0x0029:
            r5 = move-exception
            r4 = r2
        L_0x002b:
            b(r5)     // Catch: all -> 0x00df
            r5 = r2
        L_0x002f:
            java.lang.String r6 = "1"
            r12.put(r6, r5)     // Catch: all -> 0x00df
            java.lang.String r5 = "2"
            com.baidu.mshield.x6.EngineImpl r6 = com.baidu.mshield.x6.EngineImpl.getInstance(r8)     // Catch: all -> 0x00df
            java.lang.String r7 = "p"
            java.lang.String r6 = r6.getPropertyByType(r7)     // Catch: all -> 0x00df
            r12.put(r5, r6)     // Catch: all -> 0x00df
            java.lang.String r5 = "3"
            r12.put(r5, r4)     // Catch: all -> 0x00df
            java.lang.String r4 = "4"
            java.lang.String r5 = com.baidu.mshield.utility.c.b(r8)     // Catch: all -> 0x00df
            r12.put(r4, r5)     // Catch: all -> 0x00df
            java.lang.String r4 = "5"
            r12.put(r4, r10)     // Catch: all -> 0x00df
            java.lang.String r10 = "6"
            r12.put(r10, r0)     // Catch: all -> 0x00df
            java.lang.String r10 = "7"
            r12.put(r10, r2)     // Catch: all -> 0x00df
            java.lang.String r10 = "8"
            java.lang.String r0 = a()     // Catch: all -> 0x00df
            r12.put(r10, r0)     // Catch: all -> 0x00df
            java.lang.String r10 = com.baidu.mshield.x6.EngineImpl.sLoadVersion     // Catch: all -> 0x00df
            boolean r0 = android.text.TextUtils.isEmpty(r10)     // Catch: all -> 0x00df
            java.lang.String r1 = "0"
            r4 = 1
            java.lang.String r5 = "10"
            java.lang.String r6 = "9"
            if (r0 == 0) goto L_0x007f
            r12.put(r6, r11)     // Catch: all -> 0x00df
            r12.put(r5, r1)     // Catch: all -> 0x00df
            goto L_0x00a6
        L_0x007f:
            java.lang.String r0 = "/"
            java.lang.String[] r10 = r10.split(r0)     // Catch: all -> 0x00df
            int r0 = r10.length     // Catch: all -> 0x00df
            r7 = 2
            if (r0 != r7) goto L_0x0094
            r11 = r10[r3]     // Catch: all -> 0x00df
            r12.put(r6, r11)     // Catch: all -> 0x00df
            r10 = r10[r4]     // Catch: all -> 0x00df
            r12.put(r5, r10)     // Catch: all -> 0x00df
            goto L_0x00a6
        L_0x0094:
            int r0 = r10.length     // Catch: all -> 0x00df
            if (r0 != r4) goto L_0x00a0
            r12.put(r6, r11)     // Catch: all -> 0x00df
            r10 = r10[r3]     // Catch: all -> 0x00df
            r12.put(r5, r10)     // Catch: all -> 0x00df
            goto L_0x00a6
        L_0x00a0:
            r12.put(r6, r11)     // Catch: all -> 0x00df
            r12.put(r5, r1)     // Catch: all -> 0x00df
        L_0x00a6:
            java.lang.String r10 = "11"
            r12.put(r10, r2)     // Catch: all -> 0x00df
            java.lang.String r10 = "12"
            r12.put(r10, r2)     // Catch: all -> 0x00df
            java.lang.String r10 = "13"
            r12.put(r10, r4)     // Catch: all -> 0x00df
            java.lang.String r10 = "14"
            com.baidu.mshield.x6.EngineImpl r11 = com.baidu.mshield.x6.EngineImpl.getInstance(r8)     // Catch: all -> 0x00df
            java.lang.String r0 = "ws"
            java.lang.String r11 = r11.getPropertyByType(r0)     // Catch: all -> 0x00df
            r12.put(r10, r11)     // Catch: all -> 0x00df
            if (r9 == 0) goto L_0x00e3
            java.lang.String r10 = "989"
            java.lang.String r8 = e(r8)     // Catch: all -> 0x00df
            r9.put(r10, r8)     // Catch: all -> 0x00df
            java.lang.String r8 = "module_section"
            org.json.JSONArray r10 = new org.json.JSONArray     // Catch: all -> 0x00df
            r10.<init>()     // Catch: all -> 0x00df
            org.json.JSONArray r9 = r10.put(r9)     // Catch: all -> 0x00df
            r12.put(r8, r9)     // Catch: all -> 0x00df
            goto L_0x00e3
        L_0x00df:
            r8 = move-exception
            b(r8)
        L_0x00e3:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x6.f.f.a(android.content.Context, org.json.JSONObject, java.lang.String, java.lang.String, boolean):org.json.JSONObject");
    }

    public static void b(Throwable th) {
        com.baidu.mshield.b.c.a.a(th);
    }

    public static String b(Context context) {
        if (!TextUtils.isEmpty(l.d)) {
            return l.d;
        }
        i(context);
        return l.d;
    }

    public static String e() {
        return l.b;
    }

    public static String d() {
        return l.c;
    }

    public static String b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return Base64.encodeToString(a.b(str.getBytes(), a.a()), 0);
        } catch (Throwable th) {
            b(th);
            return "";
        }
    }

    public static int c(String str) {
        int i = -1;
        if (str == null || str == "") {
            com.baidu.mshield.b.c.a.a("illegalArithmetic expr is empty : " + str);
            return -1;
        }
        try {
            char[] charArray = str.trim().toCharArray();
            int i2 = 0;
            while (i2 < charArray.length - 1) {
                if (i2 == 0) {
                    i = Character.getNumericValue(charArray[i2]);
                } else {
                    char c = charArray[i2];
                    i2++;
                    int numericValue = Character.getNumericValue(charArray[i2]);
                    if (c == '%') {
                        i %= numericValue;
                    } else if (c != '&') {
                        if (c != '*') {
                            if (c == '+') {
                                i += numericValue;
                            } else if (c == '-') {
                                i -= numericValue;
                            } else if (c == '/') {
                                i /= numericValue;
                            } else if (c == '^') {
                                i ^= numericValue;
                            } else if (c != 'x') {
                                i = c != '|' ? numericValue : i | numericValue;
                            }
                        }
                        i *= numericValue;
                    } else {
                        i &= numericValue;
                    }
                }
                i2++;
            }
            com.baidu.mshield.b.c.a.a("illegalArithmetic expr：" + str + "，res：" + i);
        } catch (Throwable th) {
            b(th);
        }
        return i;
    }

    public static String c(Context context) {
        try {
        } catch (Throwable th) {
            b(th);
        }
        if (!TextUtils.isEmpty(l.f1029a)) {
            return l.f1029a;
        }
        i(context);
        return l.f1029a;
    }

    public static JSONObject a(Context context, JSONObject jSONObject, String str, boolean z) {
        return a(context, jSONObject, str, "mshield_x6", z);
    }

    public static String a(String str, String str2, long j) {
        return e.a(str + j + str2);
    }

    public static boolean a(Context context, String str, boolean z) {
        try {
            String a2 = new com.baidu.mshield.x6.b.a(context).a(str);
            if (!TextUtils.isEmpty(a2)) {
                return new JSONObject(a2).optInt("1") == 1;
            }
        } catch (Throwable th) {
            b(th);
        }
        return z;
    }

    public static String a(Throwable th) {
        if (th == null) {
            return "";
        }
        for (Throwable th2 = th; th2 != null; th2 = th2.getCause()) {
            try {
                if (th2 instanceof UnknownHostException) {
                    return "";
                }
            } catch (Throwable th3) {
                b(th3);
                return "";
            }
        }
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        th.printStackTrace(printWriter);
        String stringWriter2 = stringWriter.toString();
        printWriter.close();
        return stringWriter2.replaceAll("\t", Constants.DataMigration.SPLIT_TAG).replaceAll("\n", Constants.DataMigration.SPLIT_TAG);
    }

    public static boolean a(Context context) {
        try {
            if (((NfcManager) context.getSystemService("nfc")).getDefaultAdapter() != null) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            b(th);
            return false;
        }
    }

    public static boolean a(Context context, boolean z) {
        try {
            String a2 = a(context, "plc104");
            if (!TextUtils.isEmpty(a2)) {
                JSONObject jSONObject = new JSONObject(a2).getJSONObject(TrackHelper.VALUE_SOURCE_QQ_0);
                if (jSONObject.has("34")) {
                    return jSONObject.optInt("34") == 1;
                }
            }
        } catch (Throwable th) {
            b(th);
        }
        return z;
    }

    public static String a(Context context, String str) {
        try {
            return new com.baidu.mshield.x6.b.a(context).a(str);
        } catch (Throwable th) {
            b(th);
            return "";
        }
    }

    public static String a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return new String(a.a(Base64.decode(str, 0), a.a()));
        } catch (Throwable th) {
            b(th);
            return "";
        }
    }
}
