package com.baidu.mshield.x0.g;

import android.content.Context;
import android.os.Debug;
import android.text.TextUtils;
import com.baidu.mshield.b.f.e;
import com.baidu.mshield.x0.d.d;
import com.baidu.mshield.x0.h.b;
import com.baidu.mshield.x6.EngineImpl;
import com.oplus.backup.sdk.common.utils.Constants;
import com.oplus.stdmpp.pixelatesdk.util.TrackHelper;
import com.oplus.tblplayer.monitor.sdk.SysPerformanceCollector;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: EnvironmentDetector.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static int f1005a = -1;
    public static int b = -1;
    public static String c = "";
    public static long d = -1;
    public static long e;
    public static Map<Integer, Boolean> f = new HashMap(100);

    public static String a(Context context, String str, int i, String str2) {
        synchronized (a.class) {
            com.baidu.mshield.b.c.a.b("accountId: " + str + " eventId: " + i);
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
            ArrayList arrayList = new ArrayList();
            String a2 = d.a(context, aVar, "plc104", "7");
            if (!TextUtils.isEmpty(a2)) {
                JSONArray jSONArray = new JSONArray(a2);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    arrayList.add(jSONArray.getString(i2));
                }
            }
            if (d == -1) {
                d = (long) aVar.f();
            }
            if (e == 0) {
                e = aVar.i();
            }
            if (!arrayList.contains(String.valueOf(i))) {
                return "";
            }
            if (f.get(Integer.valueOf(i)) != null || f.size() > 100) {
                if (System.currentTimeMillis() - e < d * 1000) {
                    return "";
                }
            } else {
                f.put(Integer.valueOf(i), Boolean.TRUE);
            }
            new com.baidu.mshield.x0.h.a().a(context, 2, 0, 0);
            EngineImpl.getInstance(context).bdsd(4, false);
            aVar.b(System.currentTimeMillis());
            e = System.currentTimeMillis();
            return "";
        }
    }

    public static boolean b(Context context, JSONObject jSONObject) {
        String str;
        try {
            boolean a2 = d.a(context, "plc16", true);
            com.baidu.mshield.b.c.a.b("getSafetyFactor status key : KEY_POLICY_APP_DEBUG  status : " + a2);
            if (!a2) {
                return false;
            }
            long currentTimeMillis = System.currentTimeMillis();
            String str2 = (String) com.baidu.xclient.gdid.a.a(18, d.h(context), (Object) null, (Object) null);
            com.baidu.mshield.b.c.a.b("jni debug result=" + str2 + ", time cost=" + (System.currentTimeMillis() - currentTimeMillis));
            StringBuilder sb = new StringBuilder("Debug.isDebuggerConnected()=");
            sb.append(Debug.isDebuggerConnected());
            com.baidu.mshield.b.c.a.b(sb.toString());
            if (!TextUtils.isEmpty(str2)) {
                str2.startsWith("1");
            }
            if (TextUtils.isEmpty(str2)) {
                str = SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
            } else {
                str = e.a(str2);
            }
            com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
            String b2 = aVar.b("n_l_c_n_k_i_d");
            aVar.a("n_l_c_n_k_i_d", str);
            com.baidu.mshield.b.c.a.b("report debug : 2 compare: " + b2 + " : " + str + ":-" + str2);
            if (TextUtils.isEmpty(str2)) {
                str2 = "";
            }
            jSONObject.put("2", str2);
            if (str == null) {
                return false;
            }
            if (!str.equalsIgnoreCase(b2)) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }

    public static boolean c(Context context, JSONObject jSONObject) {
        try {
            boolean a2 = d.a(context, "plc20", true);
            com.baidu.mshield.b.c.a.b("getSafetyFactor status key : KEY_POLICY_USB_DEBUG  status : " + a2);
            if (a2) {
                b = d.o(context) ? 1 : 0;
                com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
                String b2 = aVar.b("n_l_c_n_k_d_m");
                String valueOf = String.valueOf(b);
                aVar.a("n_l_c_n_k_d_m", valueOf);
                com.baidu.mshield.b.c.a.b("report debug : 7 compare: " + b2 + " : " + valueOf);
                jSONObject.put("7", valueOf);
                StringBuilder sb = new StringBuilder("getSafetyFactor isDebugMode finish Time:");
                sb.append(b);
                com.baidu.mshield.b.c.a.b(sb.toString());
                if (!valueOf.equalsIgnoreCase(b2)) {
                    return true;
                }
                return false;
            }
            b = -1;
            return false;
        } catch (Throwable th) {
            while (true) {
                d.a(th);
                return false;
            }
        }
    }

    public static void d(Context context, JSONObject jSONObject) {
        try {
            if (d.a(context, "plc36", true)) {
                jSONObject.put("30", String.valueOf(b.e(context)));
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static void e(Context context, JSONObject jSONObject) {
        String str;
        try {
            int i = 1;
            if (d.a(context, "plc03", true)) {
                com.baidu.mshield.b.c.a.b("injectStatus is true");
                com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
                long currentTimeMillis = System.currentTimeMillis();
                String str2 = (String) com.baidu.xclient.gdid.a.a(19, context.getPackageName(), d.h(context), Integer.valueOf(aVar.g()));
                com.baidu.mshield.b.c.a.b("jni inject result=" + str2 + " , time cost=" + (System.currentTimeMillis() - currentTimeMillis));
                if (!TextUtils.isEmpty(str2)) {
                    if (!str2.startsWith("1")) {
                        if (str2.startsWith("-1")) {
                            i = -1;
                        } else {
                            i = 0;
                        }
                    }
                    f1005a = i;
                    com.baidu.mshield.b.c.a.b("injectRet is not empty, isjnject: " + f1005a);
                }
                if (TextUtils.isEmpty(str2)) {
                    str = "";
                } else {
                    str = str2;
                }
                jSONObject.put("1", str);
                com.baidu.mshield.b.c.a.b("getSafetyFactor isInject finish Time: " + str2);
                return;
            }
            f1005a = -1;
        } catch (Throwable th) {
            com.baidu.mshield.b.c.a.b("load jni lib fail: " + th);
            d.a(th);
        }
    }

    public static void f(Context context, JSONObject jSONObject) {
        try {
            if (d.a(context, "plc84", true)) {
                jSONObject.put("71", b.b(context));
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static void g(Context context, JSONObject jSONObject) {
        try {
            if (d.a(context, "plc71", false)) {
                jSONObject.put("59", a(b.d(context)));
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static boolean h(Context context, JSONObject jSONObject) {
        String str;
        try {
            boolean a2 = d.a(context, "plc18", true);
            com.baidu.mshield.b.c.a.b("getSafetyFactor status key : KEY_POLICY_PROXY  status : " + a2);
            if (a2) {
                c = d.a();
                com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
                String b2 = aVar.b("n_l_c_n_k_p_p");
                if (TextUtils.isEmpty(c)) {
                    str = SysPerformanceCollector.APP_CPU_INFO_SEPARATOR;
                } else {
                    str = e.a(c);
                }
                aVar.a("n_l_c_n_k_p_p", str);
                com.baidu.mshield.b.c.a.b("report debug : 10 compare: " + b2 + " : " + str);
                jSONObject.put(TrackHelper.VALUE_SOURCE_WHATSAPP, c);
                if (str != null && !str.equalsIgnoreCase(b2)) {
                    return true;
                }
            } else {
                c = "";
            }
            com.baidu.mshield.b.c.a.b("getSafetyFactor proxyIp finish Time:" + c);
            return false;
        } catch (Throwable th) {
            d.a(th);
            return false;
        }
    }

    public static boolean i(Context context, JSONObject jSONObject) {
        String[] strArr;
        try {
            boolean a2 = d.a(context, "plc15", true);
            com.baidu.mshield.b.c.a.b("getSafetyFactor status key : KEY_POLICY_SAFE_SCAN_COMMON status : " + a2);
            if (a2) {
                JSONObject g = d.g(context);
                com.baidu.mshield.x0.l.a aVar = new com.baidu.mshield.x0.l.a(context);
                String b2 = aVar.b("n_l_c_n_k_i_r");
                StringBuilder sb = new StringBuilder();
                int i = 0;
                while (true) {
                    strArr = d.b;
                    if (i >= strArr.length) {
                        break;
                    }
                    sb.append(g.opt(Integer.toString(i)));
                    i++;
                }
                sb.append(g.opt(Integer.toString(strArr.length)));
                sb.toString().contains("1");
                String a3 = e.a(sb.toString());
                aVar.a("n_l_c_n_k_i_r", a3);
                com.baidu.mshield.b.c.a.b("report debug : " + TrackHelper.VALUE_SOURCE_MESSENGER_1 + " compare: " + b2 + " : " + a3);
                jSONObject.put(TrackHelper.VALUE_SOURCE_MESSENGER_1, g);
                if (a3 != null) {
                    if (!a3.equalsIgnoreCase(b2)) {
                        return true;
                    }
                }
            }
        } catch (Throwable th) {
            d.a(th);
        }
        return false;
    }

    public static void j(Context context, JSONObject jSONObject) {
        try {
            boolean a2 = d.a(context, "plc83", true);
            com.baidu.mshield.b.c.a.b("new roo=" + a2);
            if (a2) {
                jSONObject.put("69", "");
                long currentTimeMillis = System.currentTimeMillis();
                String str = (String) com.baidu.xclient.gdid.a.a(20, (Object) null, (Object) null, (Object) null);
                com.baidu.mshield.b.c.a.b("jni root result=" + str + " , time cost=" + (System.currentTimeMillis() - currentTimeMillis));
                if (!TextUtils.isEmpty(str)) {
                    jSONObject.put("69", str);
                }
            }
        } catch (Throwable th) {
            d.a(th);
        }
    }

    public static void a(Context context, JSONObject jSONObject) {
        e(context, jSONObject);
        b(context, jSONObject);
        c(context, jSONObject);
        i(context, jSONObject);
        d(context, jSONObject);
        f(context, jSONObject);
        g(context, jSONObject);
        h(context, jSONObject);
        j(context, jSONObject);
    }

    public static String a(List<String> list) {
        if (list == null) {
            return "";
        }
        try {
            if (list.size() <= 0) {
                return "";
            }
            StringBuffer stringBuffer = new StringBuffer();
            for (String str : list) {
                stringBuffer.append(str);
                stringBuffer.append(Constants.DataMigration.SPLIT_TAG);
            }
            return stringBuffer.substring(0, stringBuffer.length() - 1);
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }
}
