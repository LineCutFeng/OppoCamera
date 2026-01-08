package com.baidu.lbsapi.auth;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.baidu.a.a.a.a.a;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.oplus.aiunit.vision.lda;
import com.oplus.gallery.openabilitypage.GalleryOpenProvider;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class LBSAuthManager {
    public static final int CODE_AUTHENTICATE_SUCC;
    public static final int CODE_AUTHENTICATING;
    public static final int CODE_INNER_ERROR;
    public static final int CODE_KEY_NOT_EXIST;
    public static final int CODE_NETWORK_FAILED;
    public static final int CODE_NETWORK_INVALID;
    public static final int CODE_UNAUTHENTICATE;
    public static final String VERSION;

    /* renamed from: a */
    private static Context f546a;
    private static String b;
    private static int c;
    private static String d;
    private static String e;
    private static p h;
    private static int i;
    private static LBSAuthManager k;
    private byte[] m;
    private static Hashtable j = new Hashtable();
    private static String n = "";
    private static String o = "";
    private static String p = "";
    private static boolean q = false;
    private static String r = null;
    private e f = null;
    private g g = null;
    private boolean l = false;
    private final Handler s = new l(this, Looper.getMainLooper());

    private LBSAuthManager(Context context) {
        f546a = context;
        p pVar = h;
        if (pVar != null && !pVar.isAlive()) {
            h = null;
        }
        b.b("BaiduApiAuth SDK Version:1.0.34");
        h();
    }

    private int a(String str) {
        int i2 = -1;
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.has("status")) {
                jSONObject.put("status", -1);
            }
            i2 = jSONObject.getInt("status");
            if (jSONObject.has("current") && i2 == 0) {
                long j2 = jSONObject.getLong("current");
                long currentTimeMillis = System.currentTimeMillis();
                if (((double) (currentTimeMillis - j2)) / 3600000.0d < 24.0d) {
                    if (this.l) {
                        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
                        if (!simpleDateFormat.format(Long.valueOf(currentTimeMillis)).equals(simpleDateFormat.format(Long.valueOf(j2)))) {
                        }
                    }
                }
                i2 = 601;
            }
            if (jSONObject.has("current") && i2 == 602) {
                if (((double) ((System.currentTimeMillis() - jSONObject.getLong("current")) / 1000)) > 180.0d) {
                    return 601;
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        return i2;
    }

    public static LBSAuthManager getInstance(Context context) {
        if (k == null) {
            synchronized (LBSAuthManager.class) {
                if (k == null) {
                    k = new LBSAuthManager(context);
                }
            }
        } else if (context != null) {
            f546a = context;
        } else if (b.f547a) {
            b.c("input context is null");
            new RuntimeException("here").printStackTrace();
        }
        return k;
    }

    private void h() {
        synchronized (LBSAuthManager.class) {
            if (h == null) {
                p pVar = new p("auth");
                h = pVar;
                pVar.start();
                while (h.f560a == null) {
                    try {
                        b.a("wait for create auth thread.");
                        Thread.sleep(3);
                    } catch (InterruptedException e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    public int authenticate(boolean z, String str, Hashtable hashtable, LBSAuthManagerListener lBSAuthManagerListener) {
        synchronized (LBSAuthManager.class) {
            boolean z2 = false;
            if (hashtable != null) {
                String str2 = (String) hashtable.get("zero_auth");
                if (str2 != null && Integer.valueOf(str2).intValue() == 1) {
                    z2 = true;
                }
            }
            this.l = z2;
            String str3 = System.currentTimeMillis() + "";
            if (lBSAuthManagerListener != null) {
                j.put(str3, lBSAuthManagerListener);
            }
            String a2 = a(f546a, str3);
            if (a2 != null && !a2.equals("")) {
                i++;
                b.a(" mAuthCounter  ++ = " + i);
                String c2 = c(str);
                b.a("getAuthMessage from cache:" + c2);
                int a3 = a(c2);
                if (a3 == 601) {
                    try {
                        b(str, new JSONObject().put("status", 602).toString());
                    } catch (JSONException e2) {
                        e2.printStackTrace();
                    }
                }
                h();
                p pVar = h;
                if (!(pVar == null || pVar.f560a == null)) {
                    b.a("mThreadLooper.mHandler = " + h.f560a);
                    h.f560a.post(new m(this, a3, z, str, str3, hashtable));
                    return a3;
                }
                return -1;
            }
            return 101;
        }
    }

    public String decodeAESMessage(String str) {
        byte[] bArr;
        if (str != null && str.length() > 0 && (bArr = this.m) != null && bArr.length > 0) {
            try {
                byte[] a2 = c.a(str.getBytes(StandardCharsets.UTF_8));
                byte[] bArr2 = this.m;
                return new String(a.a(bArr2, bArr2, a2), StandardCharsets.UTF_8);
            } catch (Exception e2) {
                Log.e("LBSAuthManager", "decodeAESMessage", e2);
            }
        }
        return null;
    }

    public String getCUID() {
        String a2;
        if (!TextUtils.isEmpty(r)) {
            return r;
        }
        String str = "";
        if (f546a == null) {
            return str;
        }
        try {
            b.a("mIsPrivacyMode " + q);
            if (!TextUtils.isEmpty(o)) {
                a2 = o;
            } else {
                a2 = a(f546a);
            }
            a.a(a2);
            str = a.a(f546a);
            r = str;
            b.a("getCUID: " + str);
            return str;
        } catch (Exception e2) {
            e2.printStackTrace();
            return str;
        }
    }

    public String getKey() {
        Context context = f546a;
        if (context == null) {
            return "";
        }
        try {
            return getPublicKey(context);
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public String getMCode() {
        Context context = f546a;
        if (context == null) {
            return "";
        }
        return d.a(context);
    }

    public boolean getPrivacyMode() {
        return q;
    }

    public String getPublicKey(Context context) {
        if (!TextUtils.isEmpty(n)) {
            return n;
        }
        return context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData.getString("com.baidu.lbsapi.API_KEY");
    }

    public void setAndroidId(String str) {
        if (f546a != null && !TextUtils.isEmpty(str)) {
            o = str;
        }
    }

    public void setHttpProxyUsernameAndPassword(String str, String str2) {
        d = str;
        e = str2;
    }

    public void setKey(String str) {
        if (f546a != null && !TextUtils.isEmpty(str)) {
            n = str;
        }
    }

    public void setPackageName(String str) {
        p = str;
    }

    public void setPrivacyMode(boolean z) {
        Context context = f546a;
        if (context != null) {
            SharedPreferences sharedPreferences = context.getSharedPreferences("Map_Privacy", 0);
            SharedPreferences.Editor edit = sharedPreferences.edit();
            if (z) {
                edit.putBoolean("privacyMode", z);
                edit.apply();
                q = z;
                return;
            }
            q = sharedPreferences.getBoolean("privacyMode", false);
        }
    }

    public void setProxy(String str, int i2) {
        b = str;
        c = i2;
    }

    private String a(int i2) {
        String str;
        FileInputStream fileInputStream;
        Throwable th;
        byte[] bArr;
        int i3;
        try {
            str = null;
            try {
                fileInputStream = new FileInputStream(SysPerformanceCollector.APP_CPU_INFO_ROOT_PATH + i2 + "/cmdline");
                try {
                    bArr = new byte[256];
                    i3 = 0;
                    while (true) {
                        int read = fileInputStream.read();
                        if (read <= 0 || i3 >= 256) {
                            break;
                        }
                        i3++;
                        bArr[i3] = (byte) read;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        if (fileInputStream != null) {
                            fileInputStream.close();
                        }
                        return str;
                    } catch (Throwable th3) {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                th = th4;
                fileInputStream = null;
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        if (i3 > 0) {
            String str2 = new String(bArr, 0, i3, "UTF-8");
            try {
                fileInputStream.close();
            } catch (IOException e4) {
                e4.printStackTrace();
            }
            return str2;
        }
        fileInputStream.close();
        return str;
    }

    private String b(Context context) {
        return Application.getProcessName();
    }

    private String c(String str) {
        if (TextUtils.isEmpty(str)) {
            str = "status";
        }
        Context context = f546a;
        return context.getSharedPreferences("authStatus_" + b(f546a), 0).getString(str, "{\"status\":601}");
    }

    private String a(Context context) {
        if (context == null) {
            return "";
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("Map_Privacy", 0);
        if (sharedPreferences.contains("random_uuid")) {
            String string = sharedPreferences.getString("random_uuid", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
        }
        String uuid = UUID.randomUUID().toString();
        SharedPreferences.Editor edit = sharedPreferences.edit();
        edit.putString("random_uuid", uuid);
        edit.apply();
        return uuid;
    }

    private String b(String str) {
        try {
            JSONObject jSONObject = new JSONObject(c(str));
            return !jSONObject.has("extend") ? "" : jSONObject.getString("extend");
        } catch (JSONException unused) {
            return "";
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0044, code lost:
        if (r5.equals(r0) != false) goto L_0x0046;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String a(android.content.Context r5, java.lang.String r6) {
        /*
            r4 = this;
            java.lang.String r4 = "无法在AndroidManifest.xml中获取com.baidu.android.lbs.API_KEY的值"
            java.lang.String r0 = ""
            java.lang.String r1 = com.baidu.lbsapi.auth.LBSAuthManager.n
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x0010
            java.lang.String r4 = com.baidu.lbsapi.auth.LBSAuthManager.n
            return r4
        L_0x0010:
            java.lang.String r1 = r5.getPackageName()
            r2 = 101(0x65, float:1.42E-43)
            android.content.pm.PackageManager r5 = r5.getPackageManager()     // Catch: NameNotFoundException -> 0x005a
            r3 = 128(0x80, float:1.8E-43)
            android.content.pm.ApplicationInfo r5 = r5.getApplicationInfo(r1, r3)     // Catch: NameNotFoundException -> 0x005a
            android.os.Bundle r5 = r5.metaData     // Catch: NameNotFoundException -> 0x005a
            if (r5 != 0) goto L_0x0038
            java.util.Hashtable r5 = com.baidu.lbsapi.auth.LBSAuthManager.j     // Catch: NameNotFoundException -> 0x005a
            java.lang.Object r5 = r5.get(r6)     // Catch: NameNotFoundException -> 0x005a
            com.baidu.lbsapi.auth.LBSAuthManagerListener r5 = (com.baidu.lbsapi.auth.LBSAuthManagerListener) r5     // Catch: NameNotFoundException -> 0x005a
            if (r5 == 0) goto L_0x006b
            java.lang.String r1 = "AndroidManifest.xml的application中没有meta-data标签"
            java.lang.String r1 = com.baidu.lbsapi.auth.ErrorMessage.a(r2, r1)     // Catch: NameNotFoundException -> 0x005a
            r5.onAuthResult(r2, r1)     // Catch: NameNotFoundException -> 0x005a
            goto L_0x006b
        L_0x0038:
            java.lang.String r1 = "com.baidu.lbsapi.API_KEY"
            java.lang.String r5 = r5.getString(r1)     // Catch: NameNotFoundException -> 0x005a
            if (r5 == 0) goto L_0x0046
            boolean r0 = r5.equals(r0)     // Catch: NameNotFoundException -> 0x0059
            if (r0 == 0) goto L_0x0057
        L_0x0046:
            java.util.Hashtable r0 = com.baidu.lbsapi.auth.LBSAuthManager.j     // Catch: NameNotFoundException -> 0x0059
            java.lang.Object r0 = r0.get(r6)     // Catch: NameNotFoundException -> 0x0059
            com.baidu.lbsapi.auth.LBSAuthManagerListener r0 = (com.baidu.lbsapi.auth.LBSAuthManagerListener) r0     // Catch: NameNotFoundException -> 0x0059
            if (r0 == 0) goto L_0x0057
            java.lang.String r1 = com.baidu.lbsapi.auth.ErrorMessage.a(r2, r4)     // Catch: NameNotFoundException -> 0x0059
            r0.onAuthResult(r2, r1)     // Catch: NameNotFoundException -> 0x0059
        L_0x0057:
            r0 = r5
            goto L_0x006b
        L_0x0059:
            r0 = r5
        L_0x005a:
            java.util.Hashtable r5 = com.baidu.lbsapi.auth.LBSAuthManager.j
            java.lang.Object r5 = r5.get(r6)
            com.baidu.lbsapi.auth.LBSAuthManagerListener r5 = (com.baidu.lbsapi.auth.LBSAuthManagerListener) r5
            if (r5 == 0) goto L_0x006b
            java.lang.String r4 = com.baidu.lbsapi.auth.ErrorMessage.a(r2, r4)
            r5.onAuthResult(r2, r4)
        L_0x006b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.lbsapi.auth.LBSAuthManager.a(android.content.Context, java.lang.String):java.lang.String");
    }

    private void b(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "status";
        }
        Context context = f546a;
        context.getSharedPreferences("authStatus_" + b(f546a), 0).edit().putString(str, str2).apply();
    }

    private void b(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0) {
            if (jSONObject.has("ck")) {
                jSONObject.remove("ck");
            }
            if (jSONObject.has("en")) {
                jSONObject.remove("en");
            }
        }
    }

    public void a(String str, String str2, String str3) {
        p pVar;
        synchronized (LBSAuthManager.class) {
            if (str2 == null) {
                str2 = c(str);
            }
            Message obtainMessage = this.s.obtainMessage();
            int i2 = -1;
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (!jSONObject.has("status")) {
                    jSONObject.put("status", -1);
                }
                if (!jSONObject.has("current")) {
                    jSONObject.put("current", System.currentTimeMillis());
                }
                b(str, jSONObject.toString());
                if (jSONObject.has("current")) {
                    jSONObject.remove("current");
                }
                i2 = jSONObject.getInt("status");
                obtainMessage.what = i2;
                if (i2 == 0) {
                    a(jSONObject);
                }
                obtainMessage.obj = jSONObject;
                Bundle bundle = new Bundle();
                bundle.putString("listenerKey", str3);
                obtainMessage.setData(bundle);
                this.s.sendMessage(obtainMessage);
            } catch (JSONException e2) {
                e2.printStackTrace();
                obtainMessage.what = i2;
                obtainMessage.obj = new JSONObject();
                Bundle bundle2 = new Bundle();
                bundle2.putString("listenerKey", str3);
                obtainMessage.setData(bundle2);
                this.s.sendMessage(obtainMessage);
            }
            p pVar2 = h;
            if (pVar2 != null) {
                pVar2.c();
            }
            i--;
            b.a("httpRequest called mAuthCounter-- = " + i);
            if (i == 0 && (pVar = h) != null) {
                pVar.a();
                h = null;
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:20:0x0019 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.String] */
    private void a(HashMap hashMap, String str, String str2) {
        if (hashMap != 0 && hashMap.size() > 0 && str != null && str.length() > 0 && str2 != null && str2.length() > 0) {
            try {
                String a2 = q.a(str2);
                if (a2 == null || a2.length() <= 0) {
                    hashMap.put(str, str2);
                } else {
                    hashMap.put(str, a2);
                }
            } catch (Exception e2) {
                while (true) {
                    hashMap.put(str, str2);
                    hashMap = "LBSAuthManager";
                    str = "encodeAuthParam";
                    Log.e(hashMap, str, e2);
                    return;
                }
            }
        }
    }

    private void a(JSONObject jSONObject) {
        if (jSONObject != null && jSONObject.length() > 0 && jSONObject.has("en")) {
            if (jSONObject.optInt("en", 0) != 0) {
                a(jSONObject, "ak");
                a(jSONObject, "ck");
                a(jSONObject, "sk");
                a(jSONObject, "uid");
                b(jSONObject);
            } else if (jSONObject.optString("ck").length() > 0) {
                this.m = c.a(jSONObject.optString("ck").getBytes(StandardCharsets.UTF_8));
            }
        }
    }

    private void a(JSONObject jSONObject, String str) {
        if (jSONObject != null && jSONObject.length() > 0 && str != null && str.length() > 0 && jSONObject.has(str)) {
            try {
                byte[] b2 = q.b(jSONObject.optString(str));
                if (b2 != null && b2.length > 0) {
                    jSONObject.put(str, new String(b2, StandardCharsets.UTF_8));
                    if ("ck".equals(str)) {
                        this.m = b2;
                        return;
                    }
                    return;
                }
                jSONObject.put(str, "");
                jSONObject.put("decode_status", -1);
            } catch (Exception e2) {
                Log.e("LBSAuthManager", " decodeAuthResult ", e2);
            }
        }
    }

    public void a(boolean z, String str, Hashtable hashtable, String str2, String str3, int i2, String str4, String str5) {
        String str6;
        String a2 = a(f546a, str2);
        if (!(a2 == null || a2.equals(""))) {
            HashMap hashMap = new HashMap();
            q.a();
            hashMap.put("pk", q.b() != null ? q.b() : "");
            hashMap.put(MapBundleKey.MapObjKey.OBJ_URL, "https://api.map.baidu.com/sdkcs/verify");
            b.a("url:https://api.map.baidu.com/sdkcs/verify");
            hashMap.put("output", "json");
            a(hashMap, "ak", a2);
            b.a("ak:" + ((String) hashMap.get("ak")));
            a(hashMap, "mcode", d.a(f546a));
            hashMap.put(TypedValues.TransitionType.S_FROM, "lbs_yunsdk");
            if (hashtable != null && hashtable.size() > 0) {
                for (Map.Entry entry : hashtable.entrySet()) {
                    String str7 = (String) entry.getKey();
                    String str8 = (String) entry.getValue();
                    if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                        hashMap.put(str7, str8);
                    }
                }
            }
            String cuid = !TextUtils.isEmpty(o) ? getCUID() : r;
            b.a("cuid:" + r);
            if (!TextUtils.isEmpty(cuid)) {
                hashMap.put("cuid", cuid);
            } else {
                hashMap.put("cuid", "");
            }
            hashMap.put("pcn", f546a.getPackageName());
            hashMap.put("version", VERSION);
            hashMap.put("macaddr", "");
            try {
                str6 = d.a();
            } catch (Exception unused) {
                str6 = "";
            }
            if (!TextUtils.isEmpty(str6)) {
                hashMap.put("language", str6);
            } else {
                hashMap.put("language", "");
            }
            if (z) {
                hashMap.put(GalleryOpenProvider.FORCE_QUERY, z ? "1" : "0");
            }
            if (str == null) {
                hashMap.put("from_service", "");
            } else {
                hashMap.put("from_service", str);
            }
            String b2 = b(str);
            if (!TextUtils.isEmpty(b2)) {
                hashMap.put("extend", b2);
            }
            e eVar = new e(f546a);
            this.f = eVar;
            eVar.a(hashMap, str3, i2, str4, str5, new n(this, str, str2));
        }
    }

    public void a(boolean z, String str, Hashtable hashtable, String[] strArr, String str2, String str3, int i2, String str4, String str5) {
        String str6;
        String a2 = a(f546a, str2);
        if (!(a2 == null || a2.equals(""))) {
            HashMap hashMap = new HashMap();
            q.a();
            hashMap.put("pk", q.b() != null ? q.b() : "");
            hashMap.put(MapBundleKey.MapObjKey.OBJ_URL, "https://api.map.baidu.com/sdkcs/verify");
            hashMap.put("output", "json");
            a(hashMap, "ak", a2);
            hashMap.put(TypedValues.TransitionType.S_FROM, "lbs_yunsdk");
            if (hashtable != null && hashtable.size() > 0) {
                for (Map.Entry entry : hashtable.entrySet()) {
                    String str7 = (String) entry.getKey();
                    String str8 = (String) entry.getValue();
                    if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(str8)) {
                        hashMap.put(str7, str8);
                    }
                }
            }
            String cuid = !TextUtils.isEmpty(o) ? getCUID() : r;
            b.a(lda.b("sendAuthRequests : cuid: ", cuid));
            if (!TextUtils.isEmpty(cuid)) {
                hashMap.put("cuid", cuid);
            } else {
                hashMap.put("cuid", "");
            }
            hashMap.put("pcn", f546a.getPackageName());
            hashMap.put("version", VERSION);
            hashMap.put("macaddr", "");
            try {
                str6 = d.a();
            } catch (Exception unused) {
                str6 = "";
            }
            if (!TextUtils.isEmpty(str6)) {
                hashMap.put("language", str6);
            } else {
                hashMap.put("language", "");
            }
            if (z) {
                hashMap.put(GalleryOpenProvider.FORCE_QUERY, z ? "1" : "0");
            }
            if (str == null) {
                hashMap.put("from_service", "");
            } else {
                hashMap.put("from_service", str);
            }
            String b2 = b(str);
            if (!TextUtils.isEmpty(b2)) {
                hashMap.put("extend", b2);
            }
            String[] strArr2 = new String[strArr.length];
            for (int i3 = 0; i3 < strArr.length; i3++) {
                String a3 = q.a(strArr[i3]);
                if (a3 == null || a3.length() <= 0) {
                    strArr2[i3] = strArr[i3];
                } else {
                    strArr2[i3] = a3;
                }
            }
            g gVar = new g(f546a);
            this.g = gVar;
            gVar.a(hashMap, strArr2, str3, i2, str4, str5, new o(this, str, str2));
        }
    }

    public boolean a(String str, String str2) {
        String str3;
        JSONObject jSONObject;
        String a2 = a(f546a, str2);
        try {
            jSONObject = new JSONObject(c(str));
        } catch (JSONException e2) {
            e2.printStackTrace();
            str3 = "";
        }
        if (!jSONObject.has("ak")) {
            return true;
        }
        if (jSONObject.has("en") && jSONObject.getInt("en") == 1) {
            a(jSONObject, "ak");
        }
        str3 = jSONObject.getString("ak");
        return (a2 == null || str3 == null || a2.equals(str3)) ? false : true;
    }
}
