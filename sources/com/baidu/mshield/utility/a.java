package com.baidu.mshield.utility;

import android.annotation.SuppressLint;
import android.app.AlarmManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ProviderInfo;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.util.Base64;
import androidx.core.app.NotificationCompat;
import com.baidu.mshield.MyProvider;
import com.baidu.mshield.ac.F;
import com.baidu.mshield.b.e.b;
import com.baidu.mshield.rp.Report;
import com.oplus.aiunit.vision.wdo;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: CommonMethods.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static String f980a = null;
    public static String b = null;
    public static String c = "";
    public static String d = "";
    public static int e = -1;

    public static void a(Throwable th) {
        com.baidu.mshield.b.c.a.a(th);
    }

    public static JSONObject b(Context context) {
        JSONObject jSONObject = new JSONObject();
        try {
            String a2 = com.baidu.xclient.gdid.a.a(context);
            String str = "";
            if (a2 == null) {
                a2 = str;
            }
            jSONObject.put("0", a2);
            String b2 = com.baidu.xclient.gdid.a.b(context);
            if (b2 == null) {
                b2 = str;
            }
            jSONObject.put("1", b2);
            String e2 = com.baidu.xclient.gdid.a.e(context);
            if (e2 == null) {
                e2 = str;
            }
            jSONObject.put("2", e2);
            String str2 = Build.HOST;
            if (str2 == null) {
                str2 = str;
            }
            jSONObject.put("3", str2);
            String a3 = c.a();
            if (a3 == null) {
                a3 = str;
            }
            jSONObject.put("4", a3);
            String h = com.baidu.xclient.gdid.a.h(context);
            if (h == null) {
                h = str;
            }
            jSONObject.put(TrackHelper.VALUE_SOURCE_QQ_0, h);
            String str3 = Build.VERSION.CODENAME;
            if (str3 == null) {
                str3 = str;
            }
            jSONObject.put(TrackHelper.VALUE_SOURCE_QQ_1, str3);
            String str4 = Build.VERSION.INCREMENTAL;
            if (str4 == null) {
                str4 = str;
            }
            jSONObject.put("7", str4);
            jSONObject.put("8", c.b(context));
            String g = com.baidu.xclient.gdid.a.g(context);
            if (g == null) {
                g = str;
            }
            jSONObject.put(TrackHelper.VALUE_SOURCE_DD, g);
            String a4 = com.baidu.mshield.core.a.a("mod");
            if (a4 == null) {
                a4 = str;
            }
            jSONObject.put(TrackHelper.VALUE_SOURCE_WHATSAPP, a4);
            jSONObject.put(TrackHelper.VALUE_SOURCE_MESSENGER_0, c.g(context));
            String a5 = com.baidu.mshield.core.a.a("arv");
            if (a5 != null) {
                str = a5;
            }
            jSONObject.put(TrackHelper.VALUE_SOURCE_MESSENGER_1, str);
            jSONObject.put(TrackHelper.VALUE_SOURCE_MESSENGER_2, c.h(context));
            jSONObject.put("20", com.baidu.mshield.core.a.a("arl"));
        } catch (Throwable th) {
            a(th);
        }
        return jSONObject;
    }

    public static String[] c(Context context) {
        if (!TextUtils.isEmpty(f980a) && !TextUtils.isEmpty(b)) {
            return new String[]{f980a, b};
        }
        String K = com.baidu.mshield.sharedpreferences.a.a(context).K();
        if (TextUtils.isEmpty(K)) {
            return new String[0];
        }
        String[] split = K.split("-");
        if (split == null || split.length != 2) {
            return new String[2];
        }
        f980a = split[0];
        b = split[1];
        return split;
    }

    @SuppressLint({"MissingPermission"})
    public static int d(Context context) {
        NetworkInfo networkInfo;
        try {
            networkInfo = b.a(context);
        } catch (Throwable th) {
            a(th);
            networkInfo = null;
        }
        if (networkInfo == null) {
            return 0;
        }
        if (1 == networkInfo.getType()) {
            return 2;
        }
        networkInfo.getType();
        return 1;
    }

    public static String e(Context context) {
        try {
        } catch (Throwable th) {
            a(th);
        }
        if (TextUtils.isEmpty(d) && e != 1) {
            ProviderInfo resolveContentProvider = context.getPackageManager().resolveContentProvider(context.getPackageName() + ".mshield.ac.provider", 0);
            if (!(resolveContentProvider == null || resolveContentProvider.multiprocess)) {
                d = resolveContentProvider.processName;
            }
            e = 1;
            return d;
        }
        return d;
    }

    public static String f(Context context) {
        try {
            StringBuilder sb = new StringBuilder("host=");
            String str = f.f984a;
            sb.append(str);
            com.baidu.mshield.b.c.a.b(sb.toString());
            return new String(F.getInstance().ad(Base64.decode(str, 0), com.baidu.mshield.b.f.a.a(16)));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void g(Context context) {
        com.baidu.mshield.sharedpreferences.a a2 = com.baidu.mshield.sharedpreferences.a.a(context);
        if (System.currentTimeMillis() - a2.b() > TextUtil.ONE_DAY) {
            HashMap hashMap = new HashMap();
            hashMap.put("0", Integer.valueOf(a2.l() + 1));
            a2.a(0);
            a2.k();
            a(context, "1067119", hashMap);
            return;
        }
        a2.a(a2.l() + 1);
    }

    public static int h(Context context) {
        int a2;
        try {
            if (MyProvider.a() || TextUtils.isEmpty(e(context)) || (a2 = a(context)) == 1) {
                return 1;
            }
            if (a2 == 2) {
                return 0;
            }
            return MyProvider.a() ? 1 : 0;
        } catch (Throwable th) {
            a(th);
            return -1;
        }
    }

    public static String[] i(Context context) {
        String str = f980a;
        String str2 = b;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                String K = com.baidu.mshield.sharedpreferences.a.a(context).K();
                if (!TextUtils.isEmpty(K)) {
                    String[] split = K.split("-");
                    if (split.length == 2) {
                        com.baidu.mshield.b.c.a.b("get key key select by  from Info");
                        return split;
                    }
                }
            }
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                String a2 = com.baidu.mshield.sharedpreferences.a.a(context).a();
                if (!TextUtils.isEmpty(a2)) {
                    String[] split2 = a2.split("-");
                    if (split2.length == 2) {
                        com.baidu.mshield.b.c.a.b("get key key select by  in mark");
                        return split2;
                    }
                }
            }
            if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                com.baidu.mshield.b.c.a.b("get key key select by by default");
                str = "985050001";
                str2 = "83162820e470e3b72501f0683504560e";
            }
            return new String[]{str, str2};
        }
        com.baidu.mshield.b.c.a.b("get key key select by in memory!");
        return new String[]{str, str2};
    }

    public static void a(String str, String str2) {
        f980a = str;
        b = str2;
    }

    public static void a(Context context, String str, Map<String, Object> map) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("0", System.currentTimeMillis());
                jSONObject2.put("1", "");
                jSONObject2.put("2", "");
                String[] i = i(context);
                jSONObject2.put("3", (i == null || i.length != 2 || TextUtils.isEmpty(i[0]) || TextUtils.isEmpty(i[1])) ? "985050001" : i[0]);
                jSONObject2.put("4", 0);
                jSONObject2.put(TrackHelper.VALUE_SOURCE_QQ_0, 0);
                jSONObject2.put(TrackHelper.VALUE_SOURCE_QQ_1, 1);
                jSONObject2.put("7", 0);
                jSONObject2.put("8", "mshield");
                jSONObject2.put(TrackHelper.VALUE_SOURCE_DD, "4.2.6");
                jSONObject2.put(TrackHelper.VALUE_SOURCE_WHATSAPP, str);
                jSONObject.put("Common_section", jSONObject2);
                if (map == null || map.size() <= 0) {
                    jSONObject.put("Module_section", new JSONObject());
                } else {
                    jSONObject.put("Module_section", new JSONObject(map));
                }
                Report instance = Report.getInstance(context);
                String jSONObject3 = jSONObject.toString();
                com.baidu.mshield.b.c.a.b("sendEventUDC:" + jSONObject3);
                instance.s(jSONObject3);
            } catch (Throwable th) {
                a(th);
            }
        }
    }

    public static void b(Context context, String str) {
        try {
            JSONObject optJSONObject = new JSONObject(str).optJSONObject("Common_section");
            long optLong = optJSONObject.optLong("0");
            String optString = optJSONObject.optString(TrackHelper.VALUE_SOURCE_WHATSAPP);
            int optInt = optJSONObject.optInt(TrackHelper.VALUE_SOURCE_QQ_0);
            int optInt2 = optJSONObject.optInt(TrackHelper.VALUE_SOURCE_QQ_1);
            int optInt3 = optJSONObject.optInt("7");
            int optInt4 = optJSONObject.optInt(TrackHelper.VALUE_SOURCE_MESSENGER_0);
            String optString2 = optJSONObject.optString(TrackHelper.VALUE_SOURCE_MESSENGER_1, "");
            if (optInt2 == 0) {
                optInt2 = 1;
            }
            com.baidu.mshield.rp.d.a aVar = new com.baidu.mshield.rp.d.a();
            aVar.d = str;
            aVar.b = optString;
            aVar.g = optInt;
            aVar.c = 3;
            aVar.e = optLong;
            aVar.f = optInt2;
            aVar.h = optInt3;
            aVar.i = optInt4;
            aVar.j = optString2;
            b.a(context).a(aVar);
        } catch (Throwable th) {
            a(th);
        }
    }

    public static void a(Context context, byte[] bArr) {
        try {
            String[] i = i(context);
            if (i.length == 2) {
                if (!(TextUtils.isEmpty(i[0]) || TextUtils.isEmpty(i[1]) || !"200080".equals(i[0]) || !context.getPackageName().equals("com.baidu.BaiduMap") || bArr == null)) {
                    for (int i2 = 0; i2 < bArr.length; i2++) {
                        bArr[i2] = (byte) (bArr[i2] ^ 246);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static JSONObject a(Context context, com.baidu.mshield.rp.b.a aVar, String str, boolean z) {
        return a(context, aVar.f970a, aVar.c, z ? aVar.d : aVar.e, str);
    }

    public static void a(Context context, String str, String str2, String str3, String str4, String str5) {
        b.a(context).a(false);
        b.a(context).e();
        com.baidu.mshield.rp.b.a aVar = new com.baidu.mshield.rp.b.a();
        aVar.f970a = str;
        aVar.b = str2;
        aVar.c = str3;
        aVar.d = str4;
        aVar.e = str5;
        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str5)) {
            com.baidu.mshield.sharedpreferences.a a2 = com.baidu.mshield.sharedpreferences.a.a(context);
            List<com.baidu.mshield.rp.b.a> p = a2.p();
            if (p == null) {
                a2.a(aVar);
            } else if (!p.contains(aVar)) {
                a2.a(aVar);
            } else {
                a2.a(p, aVar);
                b.a(context).b();
                return;
            }
            if (!a2.e(aVar.e)) {
                b.a(context).a(aVar);
            }
            b.a(context).b();
            b.a(context).d();
        }
    }

    public static void a(Context context, String str) {
        String str2 = "";
        com.baidu.mshield.sharedpreferences.a a2 = com.baidu.mshield.sharedpreferences.a.a(context);
        try {
            JSONObject jSONObject = new JSONObject(str);
            try {
                JSONObject optJSONObject = jSONObject.optJSONObject("0");
                if (optJSONObject != null) {
                    String str3 = str2;
                    while (optJSONObject.keys().hasNext()) {
                        str3 = String.valueOf(optJSONObject.keys().next());
                        if (!TextUtils.isEmpty(str3)) {
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        a2.a(str3, optJSONObject.optString(str3));
                    }
                }
            } catch (Throwable th) {
                a(th);
            }
            try {
                JSONObject optJSONObject2 = jSONObject.optJSONObject("1");
                if (optJSONObject2 != null) {
                    while (optJSONObject2.keys().hasNext()) {
                        str2 = String.valueOf(optJSONObject2.keys().next());
                        if (!TextUtils.isEmpty(str2)) {
                            break;
                        }
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        a2.b(str2, optJSONObject2.optString(str2));
                    }
                }
            } catch (Throwable th2) {
                a(th2);
            }
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray("2");
                if (optJSONArray != null) {
                    com.baidu.mshield.b.c.a.b("setAliveData rp= " + optJSONArray.toString());
                    a2.f(optJSONArray.toString());
                }
            } catch (Throwable th3) {
                a(th3);
            }
        } catch (Throwable th4) {
            a(th4);
        }
    }

    public static String a() {
        Calendar instance = Calendar.getInstance();
        int i = instance.get(1);
        int i2 = instance.get(2);
        int i3 = instance.get(5);
        return i + "" + i2 + "" + i3;
    }

    public static JSONObject a(Context context, String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("0", System.currentTimeMillis());
            jSONObject2.put("1", "0");
            jSONObject2.put("2", "0");
            String[] i = i(context);
            if (i.length == 2) {
                jSONObject2.put("3", i[0]);
            } else {
                jSONObject2.put("3", "985050001");
            }
            jSONObject2.put("4", 0);
            jSONObject2.put(TrackHelper.VALUE_SOURCE_QQ_0, 0);
            jSONObject2.put(TrackHelper.VALUE_SOURCE_QQ_1, 1);
            jSONObject2.put("7", 0);
            jSONObject2.put("8", str);
            jSONObject2.put(TrackHelper.VALUE_SOURCE_DD, str2);
            jSONObject2.put(TrackHelper.VALUE_SOURCE_WHATSAPP, str3);
            JSONObject jSONObject3 = new JSONObject();
            if (!TextUtils.isEmpty(str4)) {
                jSONObject3 = new JSONObject(str4);
            }
            jSONObject.put("Common_section", jSONObject2);
            jSONObject.put("Module_section", jSONObject3);
        } catch (Throwable th) {
            a(th);
        }
        return jSONObject;
    }

    public static void a(Context context, long j) {
        try {
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            new Intent("com.b.r.p").setPackage(context.getPackageName());
            PendingIntent broadcast = PendingIntent.getBroadcast(context, 101, new Intent("com.b.r.p"), 201326592);
            alarmManager.cancel(broadcast);
            alarmManager.set(0, System.currentTimeMillis() + j, broadcast);
        } catch (Throwable th) {
            a(th);
        }
    }

    public static String a(byte[] bArr) {
        String str = "";
        for (byte b2 : bArr) {
            String hexString = Integer.toHexString(b2 & 255);
            if (hexString.length() == 1) {
                hexString = "0".concat(hexString);
            }
            StringBuilder a2 = wdo.a(str);
            a2.append(hexString.toUpperCase());
            str = a2.toString();
        }
        return str;
    }

    /* JADX WARNING: Removed duplicated region for block: B:54:0x0157 A[Catch: all -> 0x0168, TRY_ENTER, TryCatch #3 {all -> 0x0168, blocks: (B:20:0x0080, B:21:0x0087, B:23:0x008c, B:25:0x009a, B:27:0x00bf, B:29:0x00c8, B:31:0x00d7, B:33:0x00e3, B:35:0x00ec, B:37:0x00f5, B:43:0x0115, B:45:0x011c, B:47:0x0125, B:49:0x012e, B:51:0x0137, B:54:0x0157, B:55:0x015b), top: B:66:0x0080 }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x015b A[Catch: all -> 0x0168, TRY_LEAVE, TryCatch #3 {all -> 0x0168, blocks: (B:20:0x0080, B:21:0x0087, B:23:0x008c, B:25:0x009a, B:27:0x00bf, B:29:0x00c8, B:31:0x00d7, B:33:0x00e3, B:35:0x00ec, B:37:0x00f5, B:43:0x0115, B:45:0x011c, B:47:0x0125, B:49:0x012e, B:51:0x0137, B:54:0x0157, B:55:0x015b), top: B:66:0x0080 }] */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x0106 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static org.json.JSONObject a(android.content.Context r18, org.json.JSONObject r19) {
        /*
        // Method dump skipped, instructions count: 365
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.mshield.utility.a.a(android.content.Context, org.json.JSONObject):org.json.JSONObject");
    }

    public static int a(Context context) {
        try {
            String e2 = e(context);
            if (TextUtils.isEmpty(c)) {
                c = a(Process.myPid());
            }
            if (TextUtils.isEmpty(c)) {
                return 0;
            }
            return !TextUtils.isEmpty(e2) ? e2.equals(c) ? 1 : 2 : context.getPackageName().equals(c) ? 3 : 4;
        } catch (Throwable th) {
            a(th);
            return 0;
        }
    }

    public static String a(int i) {
        Throwable th;
        String processName;
        String str = null;
        try {
            processName = Application.getProcessName();
            try {
            } catch (Throwable th2) {
                th = th2;
                str = processName;
                a(th);
                return str;
            }
        } catch (Throwable th3) {
            th = th3;
        }
        if (!TextUtils.isEmpty(processName)) {
            com.baidu.mshield.b.c.a.b("getProcessName return by P+:" + processName);
            return processName.trim();
        }
        Method declaredMethod = Class.forName("android.app.ActivityThread", false, Application.class.getClassLoader()).getDeclaredMethod("currentProcessName", new Class[0]);
        declaredMethod.setAccessible(true);
        Object invoke = declaredMethod.invoke(null, new Object[0]);
        if (invoke instanceof String) {
            processName = (String) invoke;
        }
        if (!TextUtils.isEmpty(processName)) {
            com.baidu.mshield.b.c.a.b("getProcessName return by reflect:" + processName);
            return processName.trim();
        }
        str = a(String.format("/proc/%d/cmdline", Integer.valueOf(i)));
        if (!TextUtils.isEmpty(str)) {
            com.baidu.mshield.b.c.a.b("getProcessName return by cmdline:" + str);
            return str.trim();
        }
        return str;
    }

    public static String a(String str) {
        Throwable th;
        FileInputStream fileInputStream;
        try {
            fileInputStream = new FileInputStream(str);
            try {
                String a2 = a(fileInputStream);
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    a(th2);
                }
                return a2;
            } catch (Throwable th3) {
                th = th3;
                try {
                    a(th);
                    return null;
                } finally {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th4) {
                            a(th4);
                        }
                    }
                }
            }
        } catch (Throwable th5) {
            th = th5;
            fileInputStream = null;
        }
    }

    public static String a(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        while (true) {
            String readLine = bufferedReader.readLine();
            if (readLine == null) {
                return sb.toString();
            }
            if (!z) {
                sb.append('\n');
            } else {
                z = false;
            }
            sb.append(readLine);
        }
    }
}
