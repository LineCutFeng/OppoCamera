package com.baidu.mshield.x0.d;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.NetworkInfo;
import android.text.TextUtils;
import android.util.Base64;
import com.baidu.mshield.b.e.c;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.rp.Report;
import com.baidu.mshield.x0.EngineImpl;
import com.baidu.mshield.x6.f.k;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.LineNumberReader;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CommonUtil.java */
/* loaded from: classes.dex */
public class d {

    /* renamed from: a  reason: collision with root package name */
    public static String f995a = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final String[] b = {"L3N5c3RlbS94YmluL3N1", "L3N5c3RlbS9iaW4vc3U", "L3N5c3RlbS94YmluLy5zdQ==", "L3N5c3RlbS9iaW4vLnN1", "L3N5c3RlbS9iaW4vLnN1dg==", "L3N5c3RlbS94YmluLy5zdXY=", "L3N5c3RlbS94YmluL2Jkc3U=", "L3N5c3RlbS9iaW4vYmRzdQ==", "L3N5c3RlbS94YmluL2F1", "L3N5c3RlbS9iaW4vYXU=", "L3N5c3RlbS94YmluL2t1LnN1ZA==", "L3N5c3RlbS9iaW4va3Uuc3Vk", "L3N5c3RlbS9iaW4vLnJncw==", "L3N5c3RlbS94YmluLy5yZ3M=", "L3NiaW4vc3U="};
    public static boolean c = false;

    /* compiled from: CommonUtil.java */
    /* loaded from: classes.dex */
    public static class a extends com.baidu.mshield.x0.d.h.b {
        public final /* synthetic */ Context b;

        public a(Context context) {
            this.b = context;
        }

        @Override // com.baidu.mshield.x0.d.h.b
        public void a() {
            boolean unused = d.c = true;
            d.p(this.b);
            boolean unused2 = d.c = false;
        }
    }

    /* compiled from: CommonUtil.java */
    /* loaded from: classes.dex */
    public static class b implements com.baidu.mshield.x0.e.b {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ Context f996a;

        public b(Context context) {
            this.f996a = context;
        }

        @Override // com.baidu.mshield.x0.e.b
        public boolean a() {
            return true;
        }

        @Override // com.baidu.mshield.x0.e.b
        public void a(String str) {
            try {
                if (str.contains("mshield")) {
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("0", "mshield");
                    jSONObject.put("1", str.replaceAll("\t", Constants.DataMigration.SPLIT_TAG).replaceAll("\n", Constants.DataMigration.SPLIT_TAG));
                    jSONArray.put(jSONObject);
                    d.a(this.f996a, new c(), jSONArray, "1003138");
                }
            } catch (Throwable th) {
                d.a(th);
            }
        }
    }

    public static void b(Context context, JSONArray jSONArray, String str) {
        try {
            c cVar = new c();
            String str2 = EngineImpl.KEY_CUID;
            cVar.c = 0;
            String str3 = com.baidu.mshield.x0.a.f987a;
            if (jSONArray != null && jSONArray.length() != 0) {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("0", Long.toString(System.currentTimeMillis()));
                jSONObject2.put("1", cVar.f994a);
                jSONObject2.put("2", cVar.b);
                jSONObject2.put("3", String.valueOf(c(context)));
                jSONObject2.put("4", cVar.c);
                jSONObject2.put(TrackHelper.VALUE_SOURCE_QQ_0, cVar.d);
                jSONObject2.put(TrackHelper.VALUE_SOURCE_QQ_1, cVar.e);
                jSONObject2.put("7", cVar.f);
                jSONObject2.put("8", com.baidu.mshield.x0.a.d);
                jSONObject2.put(TrackHelper.VALUE_SOURCE_DD, EngineImpl.sLoadVersion);
                jSONObject2.put(TrackHelper.VALUE_SOURCE_WHATSAPP, str);
                jSONObject.put("Common_section", jSONObject2);
                jSONObject.put("Module_section", jSONArray);
                b(context, jSONObject.toString());
            }
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String c(Context context) {
        try {
            String str = EngineImpl.sAppkey;
            if (str != null) {
                return str;
            }
            return "";
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static byte[] d() {
        char[] cArr = new char[16];
        try {
            char[] charArray = f995a.toCharArray();
            for (int i = 0; i < 16; i++) {
                int nextInt = new Random().nextInt(62);
                if (nextInt >= 0 && nextInt < charArray.length) {
                    cArr[i] = charArray[nextInt];
                }
            }
        } catch (Throwable th) {
            a(th);
        }
        return new String(cArr).getBytes();
    }

    public static String e() {
        String str;
        LineNumberReader lineNumberReader;
        Throwable th;
        try {
            str = "";
            InputStreamReader inputStreamReader = null;
            try {
                InputStreamReader inputStreamReader2 = new InputStreamReader(Runtime.getRuntime().exec("getprop ro.build.version.security_patch").getInputStream());
                try {
                    LineNumberReader lineNumberReader2 = new LineNumberReader(inputStreamReader2);
                    String str2 = str;
                    while (str2 != null) {
                        try {
                            str2 = lineNumberReader2.readLine();
                            if (str2 != null) {
                                str = str2.trim();
                                break;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            inputStreamReader = inputStreamReader2;
                            lineNumberReader = lineNumberReader2;
                            try {
                                a(th);
                                if (inputStreamReader != null) {
                                    try {
                                        inputStreamReader.close();
                                    } catch (Throwable th3) {
                                        a(th3);
                                    }
                                }
                                if (lineNumberReader != null) {
                                    lineNumberReader.close();
                                }
                                return str;
                            } catch (Throwable th4) {
                                if (inputStreamReader != null) {
                                    try {
                                        inputStreamReader.close();
                                    } catch (Throwable th5) {
                                        a(th5);
                                    }
                                }
                                if (lineNumberReader != null) {
                                    try {
                                        lineNumberReader.close();
                                    } catch (IOException e) {
                                        a(e);
                                    }
                                }
                                throw th4;
                            }
                        }
                    }
                    try {
                        inputStreamReader2.close();
                    } catch (Throwable th6) {
                        a(th6);
                    }
                    lineNumberReader2.close();
                } catch (Throwable th7) {
                    th = th7;
                    lineNumberReader = null;
                    inputStreamReader = inputStreamReader2;
                }
            } catch (Throwable th8) {
                th = th8;
                lineNumberReader = null;
            }
        } catch (IOException e2) {
            a(e2);
        }
        return str;
    }

    public static int f(Context context) {
        try {
            return c.a(context, context.getPackageName(), 0).versionCode;
        } catch (Throwable th) {
            a(th);
            return 0;
        }
    }

    public static JSONObject g(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            int i = 0;
            int i2 = 0;
            for (String str : b) {
                if (new File(new String(Base64.decode(str, 0))).exists()) {
                    jSONObject.put(Integer.toString(i2), "1");
                } else {
                    jSONObject.put(Integer.toString(i2), "0");
                }
                i2++;
            }
            File file = new File(new String(Base64.decode("L3NiaW5fb3JpZw==", 0)));
            if (file.exists() && file.isDirectory()) {
                jSONObject.put(Integer.toString(i2), "0");
                String[] list = file.list();
                int length = list.length;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    String str2 = list[i];
                    com.baidu.mshield.b.c.a.b(str2 + " exits!!");
                    if (str2.startsWith("su")) {
                        jSONObject.put(Integer.toString(i2), "1");
                        break;
                    }
                    i++;
                }
            } else {
                jSONObject.put(Integer.toString(i2), "0");
            }
        } catch (Throwable th) {
            a(th);
        }
        return jSONObject;
    }

    public static String h(Context context) {
        try {
            File file = new File(context.getFilesDir(), com.baidu.mshield.x0.a.f987a);
            if (!file.exists()) {
                file.mkdirs();
            }
            return file.getAbsolutePath();
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String i(Context context) {
        try {
            return com.baidu.xclient.gdid.a.c(context);
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String j(Context context) {
        try {
            return Long.toString(c.a(context, context.getPackageName(), 0).firstInstallTime);
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String k(Context context) {
        return "4.2.6";
    }

    public static String l(Context context) {
        try {
            return new String(com.baidu.mshield.b.f.d.a(Base64.decode(com.baidu.mshield.x0.a.b, 0), com.baidu.mshield.b.f.a.a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void m(Context context) {
        com.baidu.mshield.x0.e.a.a().a(new b(context));
    }

    public static boolean n(Context context) {
        try {
            if (!k.a(context, new String[]{"android.permission.ACCESS_NETWORK_STATE"})) {
                return true;
            }
            NetworkInfo a2 = com.baidu.mshield.b.e.b.a(context);
            if (a2 == null) {
                return false;
            }
            return a2.isConnected();
        } catch (Throwable th) {
            a(th);
            return false;
        }
    }

    public static boolean o(Context context) {
        try {
            if (com.baidu.mshield.b.e.a.b(context, "adb_enabled") > 0) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            a(th);
            return false;
        }
    }

    public static void p(Context context) {
        try {
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
            List<com.baidu.mshield.x0.l.b> e = aVar.e();
            if (e != null) {
                com.baidu.mshield.b.c.a.b("re_con==" + e.size());
                for (com.baidu.mshield.x0.l.b bVar : e) {
                    if (a(context, aVar.a(), bVar.b)) {
                        a(context, bVar);
                    }
                }
            }
        } catch (Throwable th) {
            a(th);
        }
    }

    public static void q(Context context) {
        String str;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        com.baidu.mshield.b.c.a.b("setAliveDate begin");
        int i = 0;
        try {
            PackageInfo a2 = c.a(context, context.getPackageName(), 16384);
            int i2 = a2.applicationInfo.flags;
            if ((i2 & 1) == 1 || (i2 & 128) == 128) {
                i = 1;
            }
            try {
                e.a(new File(a2.applicationInfo.sourceDir));
            } catch (Throwable unused) {
                try {
                    jSONObject2.put("0", "0");
                    jSONObject2.put(TrackHelper.VALUE_SOURCE_IS_IM, Integer.toString(i));
                    jSONObject2.put("14", j(context));
                    jSONObject2.put("16", e());
                    jSONObject2.put("17", "");
                    jSONObject2.put("18", e(context));
                    jSONObject2.put("19", f(context));
                    jSONObject2.put("990", com.baidu.xclient.gdid.a.d(context));
                    jSONObject2.put("989", k(context));
                    jSONObject2.put("993", e.a(context));
                    jSONObject2.put("995", g.b(context));
                    if (a(context, "plc31", true)) {
                        jSONObject2.put("997", i(context));
                    }
                    jSONObject2.put("998", e.b(context));
                    if (TextUtils.isEmpty(com.baidu.mshield.utility.c.j(context))) {
                        str = com.baidu.mshield.utility.c.i(context);
                    } else {
                        str = com.baidu.mshield.utility.c.j(context);
                    }
                    jSONObject2.put("999", str);
                    jSONObject2.put("981", new com.baidu.mshield.x0.l.c(context).a());
                    jSONObject.put("0", new JSONObject().put("1001003", jSONObject2));
                    com.baidu.mshield.b.c.a.b("setAliveDate begin to report" + jSONObject.toString());
                    c(context, jSONObject.toString());
                } catch (Throwable th) {
                    a(th);
                }
            }
        } catch (Throwable th2) {
            a(th2);
        }
    }

    public static String a(long j, String str) {
        if (j >= 0) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return new SimpleDateFormat(str).format(new Date(j));
                }
            } catch (Throwable th) {
                a(th);
            }
        }
        return "";
    }

    public static void c(Context context, String str) {
        try {
            Report.getInstance(context).w(str);
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String f() {
        try {
            return new String(com.baidu.mshield.b.f.d.a(Base64.decode(f.b, 2), com.baidu.mshield.b.f.a.a(16)));
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String c() {
        try {
            return UUID.randomUUID().toString();
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static String d(Context context) {
        try {
            String str = EngineImpl.sSecKey;
            if (str != null) {
                return str;
            }
            return "";
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static void a(Throwable th) {
        com.baidu.mshield.b.c.a.a(th);
    }

    public static void a(Context context, String str, String str2, String str3, String str4, String str5) {
        try {
            Report.getInstance(context).i(str, str2, str3, str4, str5);
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String a(String str, String str2, long j) {
        try {
            return e.a(str + j + str2);
        } catch (Throwable th) {
            a(th);
            return null;
        }
    }

    public static boolean a(Context context, String str, boolean z) {
        try {
            String c2 = new com.baidu.mshield.x0.l.a(context).c(str);
            if (!TextUtils.isEmpty(c2)) {
                return new JSONObject(c2).optInt("1") == 1;
            }
        } catch (Throwable th) {
            a(th);
        }
        return z;
    }

    public static String e(Context context) {
        return com.baidu.mshield.b.a.d.a(context);
    }

    public static boolean a(Context context, String str, boolean z, com.baidu.mshield.x0.l.a aVar) {
        if (aVar == null) {
            try {
                aVar = new com.baidu.mshield.x0.l.a(context);
            } catch (Throwable th) {
                a(th);
            }
        }
        String c2 = aVar.c(str);
        if (!TextUtils.isEmpty(c2)) {
            return new JSONObject(c2).optInt("1") == 1;
        }
        return z;
    }

    public static void b(Context context, String str) {
        try {
            Report.getInstance(context).sr(str);
        } catch (Throwable th) {
            a(th);
        }
    }

    public static void a(Context context, String str, c cVar, com.baidu.mshield.x0.l.a aVar) {
        if (cVar != null) {
            if (aVar == null) {
                try {
                    aVar = new com.baidu.mshield.x0.l.a(context);
                } catch (Throwable th) {
                    a(th);
                    return;
                }
            }
            String c2 = aVar.c(str);
            if (!TextUtils.isEmpty(c2)) {
                JSONObject jSONObject = new JSONObject(c2);
                cVar.e = jSONObject.optInt("2");
                cVar.d = jSONObject.optInt("3");
                cVar.f = jSONObject.optInt("4");
            }
        }
    }

    public static void b(Context context) {
        try {
            synchronized (d.class) {
                if (!c) {
                    com.baidu.mshield.x0.d.h.d.b().a(new a(context));
                }
            }
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String b() {
        try {
            Calendar instance = Calendar.getInstance();
            int i = instance.get(1);
            int i2 = instance.get(2);
            int i3 = instance.get(5);
            return i + "" + i2 + "" + i3;
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    public static void a(Context context, JSONArray jSONArray, String str) {
        try {
            c cVar = new c();
            String str2 = EngineImpl.KEY_CUID;
            cVar.c = 0;
            String str3 = com.baidu.mshield.x0.a.f987a;
            a(context, cVar, jSONArray, str, true);
        } catch (Throwable th) {
            a(th);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:27:0x0095 A[Catch: all -> 0x010e, TRY_ENTER, TryCatch #4 {all -> 0x0124, blocks: (B:3:0x000b, B:15:0x0042, B:17:0x0046, B:19:0x0059, B:21:0x0077, B:23:0x007e, B:25:0x0085, B:49:0x0112, B:27:0x0095, B:29:0x00a2, B:31:0x00a9, B:33:0x00b2, B:34:0x00c8, B:37:0x00d2, B:39:0x00db, B:41:0x00e4, B:43:0x00ed, B:45:0x00fe, B:46:0x0103, B:47:0x0107), top: B:57:0x000b }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.json.JSONObject b(android.content.Context r11, com.baidu.mshield.x0.l.b r12, java.lang.String r13) {
        /*
        // Method dump skipped, instructions count: 297
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x0.d.d.b(android.content.Context, com.baidu.mshield.x0.l.b, java.lang.String):org.json.JSONObject");
    }

    public static void a(Context context, c cVar, JSONArray jSONArray, String str) {
        a(context, cVar, jSONArray, str, true);
    }

    public static void a(Context context, c cVar, JSONArray jSONArray, String str, boolean z) {
        if (jSONArray != null && jSONArray.length() != 0 && cVar != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    JSONObject jSONObject3 = jSONArray.getJSONObject(i);
                    jSONObject3.put("991", i(context));
                    jSONObject3.put("995", g.b(context));
                    jSONObject3.put("998", e.b(context));
                    jSONObject3.put("989", k(context));
                }
                jSONObject2.put("0", Long.toString(System.currentTimeMillis()));
                jSONObject2.put("1", cVar.f994a);
                jSONObject2.put("2", cVar.b);
                jSONObject2.put("3", String.valueOf(c(context)));
                jSONObject2.put("4", cVar.c);
                jSONObject2.put(TrackHelper.VALUE_SOURCE_QQ_0, cVar.d);
                jSONObject2.put(TrackHelper.VALUE_SOURCE_QQ_1, cVar.e);
                jSONObject2.put("7", cVar.f);
                jSONObject2.put("8", com.baidu.mshield.x0.a.d);
                jSONObject2.put(TrackHelper.VALUE_SOURCE_DD, EngineImpl.sLoadVersion);
                jSONObject2.put(TrackHelper.VALUE_SOURCE_WHATSAPP, str);
                jSONObject.put("Common_section", jSONObject2);
                jSONObject.put("Module_section", jSONArray);
                a(context, jSONObject.toString());
            } catch (Throwable th) {
                a(th);
            }
        }
    }

    public static int a(Context context, String str) {
        try {
            Report.getInstance(context).s(str);
            return 0;
        } catch (Throwable th) {
            a(th);
            return 0;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x009f  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.json.JSONObject a(android.content.Context r12, java.lang.String r13, org.json.JSONArray r14) {
        /*
            java.lang.String r0 = ""
            java.lang.String r1 = " "
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            long r3 = java.lang.System.currentTimeMillis()     // Catch: all -> 0x00b7
            java.lang.String r5 = c(r12)     // Catch: all -> 0x00b7
            java.lang.String r6 = com.baidu.mshield.x0.a.d     // Catch: all -> 0x00b7
            java.lang.String r7 = com.baidu.mshield.x0.EngineImpl.sLoadVersion     // Catch: all -> 0x00b7
            r8 = 0
            java.lang.String r9 = r12.getPackageName()     // Catch: all -> 0x0033
            android.content.pm.PackageInfo r9 = com.baidu.mshield.b.e.c.a(r12, r9, r8)     // Catch: all -> 0x0033
            java.lang.String r9 = r9.versionName     // Catch: all -> 0x0033
            android.content.pm.ApplicationInfo r10 = r12.getApplicationInfo()     // Catch: all -> 0x0031
            android.content.pm.PackageManager r11 = r12.getPackageManager()     // Catch: all -> 0x0031
            java.lang.CharSequence r10 = r10.loadLabel(r11)     // Catch: all -> 0x0031
            java.lang.String r0 = r10.toString()     // Catch: all -> 0x0031
            goto L_0x0038
        L_0x0031:
            r10 = move-exception
            goto L_0x0035
        L_0x0033:
            r10 = move-exception
            r9 = r0
        L_0x0035:
            a(r10)     // Catch: all -> 0x00b7
        L_0x0038:
            java.lang.String r10 = "1"
            r2.put(r10, r0)     // Catch: all -> 0x00b7
            java.lang.String r0 = "2"
            com.baidu.mshield.x0.EngineImpl r10 = com.baidu.mshield.x0.EngineImpl.getInstance(r12)     // Catch: all -> 0x00b7
            java.lang.String r11 = "p"
            java.lang.String r10 = r10.getPropertyByType(r11)     // Catch: all -> 0x00b7
            r2.put(r0, r10)     // Catch: all -> 0x00b7
            java.lang.String r0 = "3"
            r2.put(r0, r9)     // Catch: all -> 0x00b7
            java.lang.String r0 = "4"
            java.lang.String r9 = com.baidu.mshield.utility.c.b(r12)     // Catch: all -> 0x00b7
            r2.put(r0, r9)     // Catch: all -> 0x00b7
            java.lang.String r0 = "5"
            r2.put(r0, r13)     // Catch: all -> 0x00b7
            java.lang.String r13 = "6"
            r2.put(r13, r3)     // Catch: all -> 0x00b7
            java.lang.String r13 = "7"
            r2.put(r13, r1)     // Catch: all -> 0x00b7
            java.lang.String r13 = "8"
            r2.put(r13, r5)     // Catch: all -> 0x00b7
            java.lang.String r13 = "9"
            r2.put(r13, r6)     // Catch: all -> 0x00b7
            java.lang.String r13 = "10"
            r2.put(r13, r7)     // Catch: all -> 0x00b7
            java.lang.String r13 = "11"
            r2.put(r13, r1)     // Catch: all -> 0x00b7
            java.lang.String r13 = "12"
            r2.put(r13, r1)     // Catch: all -> 0x00b7
            java.lang.String r13 = "13"
            r2.put(r13, r1)     // Catch: all -> 0x00b7
            java.lang.String r13 = "14"
            com.baidu.mshield.x0.EngineImpl r0 = com.baidu.mshield.x0.EngineImpl.getInstance(r12)     // Catch: all -> 0x00b7
            java.lang.String r1 = "ws"
            java.lang.String r0 = r0.getPropertyByType(r1)     // Catch: all -> 0x00b7
            r2.put(r13, r0)     // Catch: all -> 0x00b7
            java.lang.String r13 = "plc31"
            boolean r13 = a(r12, r13, r8)     // Catch: all -> 0x00b7
            if (r13 == 0) goto L_0x00a8
            java.lang.String r13 = "997"
            java.lang.String r0 = i(r12)     // Catch: all -> 0x00b7
            r2.put(r13, r0)     // Catch: all -> 0x00b7
        L_0x00a8:
            java.lang.String r13 = "989"
            java.lang.String r12 = k(r12)     // Catch: all -> 0x00b7
            r2.put(r13, r12)     // Catch: all -> 0x00b7
            java.lang.String r12 = "module_section"
            r2.put(r12, r14)     // Catch: all -> 0x00b7
            goto L_0x00bb
        L_0x00b7:
            r12 = move-exception
            a(r12)
        L_0x00bb:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x0.d.d.a(android.content.Context, java.lang.String, org.json.JSONArray):org.json.JSONObject");
    }

    public static String b(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return Base64.encodeToString(com.baidu.mshield.b.f.d.b(str.getBytes(), com.baidu.mshield.b.f.a.a(16)), 0);
        } catch (Throwable th) {
            a(th);
            return "";
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:50:0x0106 A[Catch: all -> 0x01c4, TryCatch #3 {all -> 0x01c4, blocks: (B:17:0x004c, B:18:0x004f, B:20:0x0056, B:22:0x006a, B:24:0x0073, B:26:0x0086, B:28:0x008f, B:30:0x0096, B:32:0x00a2, B:34:0x00ab, B:36:0x00c8, B:38:0x00d1, B:40:0x00da, B:42:0x00e3, B:44:0x00ec, B:46:0x00f5, B:48:0x00fe, B:50:0x0106, B:51:0x010e, B:77:0x01a6, B:80:0x01ae, B:81:0x01b7, B:53:0x0119, B:55:0x0126, B:57:0x0134, B:58:0x014a, B:61:0x0154, B:63:0x015d, B:65:0x016e, B:66:0x0173, B:67:0x0177, B:69:0x017e, B:71:0x0187, B:73:0x0190, B:75:0x0199), top: B:90:0x004c }] */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0119 A[Catch: all -> 0x01a2, TRY_ENTER, TryCatch #3 {all -> 0x01c4, blocks: (B:17:0x004c, B:18:0x004f, B:20:0x0056, B:22:0x006a, B:24:0x0073, B:26:0x0086, B:28:0x008f, B:30:0x0096, B:32:0x00a2, B:34:0x00ab, B:36:0x00c8, B:38:0x00d1, B:40:0x00da, B:42:0x00e3, B:44:0x00ec, B:46:0x00f5, B:48:0x00fe, B:50:0x0106, B:51:0x010e, B:77:0x01a6, B:80:0x01ae, B:81:0x01b7, B:53:0x0119, B:55:0x0126, B:57:0x0134, B:58:0x014a, B:61:0x0154, B:63:0x015d, B:65:0x016e, B:66:0x0173, B:67:0x0177, B:69:0x017e, B:71:0x0187, B:73:0x0190, B:75:0x0199), top: B:90:0x004c }] */
    /* JADX WARNING: Removed duplicated region for block: B:80:0x01ae A[Catch: all -> 0x01c4, TRY_ENTER, TryCatch #3 {all -> 0x01c4, blocks: (B:17:0x004c, B:18:0x004f, B:20:0x0056, B:22:0x006a, B:24:0x0073, B:26:0x0086, B:28:0x008f, B:30:0x0096, B:32:0x00a2, B:34:0x00ab, B:36:0x00c8, B:38:0x00d1, B:40:0x00da, B:42:0x00e3, B:44:0x00ec, B:46:0x00f5, B:48:0x00fe, B:50:0x0106, B:51:0x010e, B:77:0x01a6, B:80:0x01ae, B:81:0x01b7, B:53:0x0119, B:55:0x0126, B:57:0x0134, B:58:0x014a, B:61:0x0154, B:63:0x015d, B:65:0x016e, B:66:0x0173, B:67:0x0177, B:69:0x017e, B:71:0x0187, B:73:0x0190, B:75:0x0199), top: B:90:0x004c }] */
    /* JADX WARNING: Removed duplicated region for block: B:81:0x01b7 A[Catch: all -> 0x01c4, TRY_LEAVE, TryCatch #3 {all -> 0x01c4, blocks: (B:17:0x004c, B:18:0x004f, B:20:0x0056, B:22:0x006a, B:24:0x0073, B:26:0x0086, B:28:0x008f, B:30:0x0096, B:32:0x00a2, B:34:0x00ab, B:36:0x00c8, B:38:0x00d1, B:40:0x00da, B:42:0x00e3, B:44:0x00ec, B:46:0x00f5, B:48:0x00fe, B:50:0x0106, B:51:0x010e, B:77:0x01a6, B:80:0x01ae, B:81:0x01b7, B:53:0x0119, B:55:0x0126, B:57:0x0134, B:58:0x014a, B:61:0x0154, B:63:0x015d, B:65:0x016e, B:66:0x0173, B:67:0x0177, B:69:0x017e, B:71:0x0187, B:73:0x0190, B:75:0x0199), top: B:90:0x004c }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.json.JSONArray a(android.content.Context r12, com.baidu.mshield.x0.l.b r13, java.lang.String r14) {
        /*
        // Method dump skipped, instructions count: 466
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.x0.d.d.a(android.content.Context, com.baidu.mshield.x0.l.b, java.lang.String):org.json.JSONArray");
    }

    public static boolean a(Context context, String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return false;
            }
            if (str2.equals(context.getPackageName()) || str2.equals(com.baidu.mshield.x0.a.f987a)) {
                return true;
            }
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            try {
                JSONArray jSONArray = new JSONArray(str);
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (str2.equals(jSONArray.get(i))) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable unused) {
                return false;
            }
        } catch (Throwable th) {
            a(th);
            return false;
        }
    }

    public static void a(Context context, com.baidu.mshield.x0.l.b bVar) {
        try {
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
            String d = aVar.d(bVar.d);
            String b2 = b();
            if (!d.equals(b2)) {
                String a2 = aVar.a(bVar.d);
                if (!new com.baidu.mshield.x0.i.c(context, null).a(a(context, bVar, a2).toString())) {
                    b(context, bVar, a2);
                }
                aVar.c(bVar.d, b2);
            }
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return new String(com.baidu.mshield.b.f.d.a(Base64.decode(str, 0), com.baidu.mshield.b.f.a.a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static String a(Context context, com.baidu.mshield.x0.l.a aVar, String str, String str2) {
        if (aVar == null) {
            try {
                aVar = new com.baidu.mshield.x0.l.a(context);
            } catch (Throwable th) {
                a(th);
            }
        }
        String c2 = aVar.c(str);
        if (!TextUtils.isEmpty(c2)) {
            JSONObject jSONObject = new JSONObject(c2).getJSONObject(TrackHelper.VALUE_SOURCE_QQ_0);
            if (jSONObject.has(str2)) {
                return jSONObject.optString(str2, "");
            }
        }
        return "";
    }

    public static String a() {
        String property = System.getProperty("http.proxyHost");
        return TextUtils.isEmpty(property) ? "" : property;
    }

    public static JSONArray a(JSONArray jSONArray, int i) {
        JSONArray jSONArray2 = new JSONArray();
        try {
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                if (i2 != i) {
                    jSONArray2.put(jSONArray.get(i2));
                }
            }
        } catch (Throwable th) {
            a(th);
        }
        return jSONArray2;
    }
}
