package com.oplus.aiunit.vision;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Process;
import android.text.TextUtils;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.nearx.cloudconfig.AreaHostServiceKt;
import com.heytap.nearx.cloudconfig.DynamicAreaHost;
import com.oplus.log.Logger;
import com.oplus.log.log.AndroidLog;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.List;

/* compiled from: AppUtil.java */
/* loaded from: classes.dex */
public final class kco {
    public static volatile String b = "";
    public static int c = -1;
    public static String d = "";
    public static Context e;
    public static String f;

    /* renamed from: a  reason: collision with root package name */
    public static final Object f6263a = new Object();
    public static final AndroidLog g = new AndroidLog();

    public static String a(String str, String str2) {
        Class<?> cls;
        Object obj = null;
        try {
            cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
        } catch (Throwable unused) {
            cls = null;
        }
        Class[] clsArr = {String.class, String.class};
        Object[] objArr = {str, str2};
        if (cls != null && !TextUtils.isEmpty("get")) {
            try {
                Method a2 = yfo.a(cls, "get", clsArr);
                if (a2 != null) {
                    a2.setAccessible(true);
                    obj = a2.invoke(null, objArr);
                }
            } catch (Throwable unused2) {
            }
        }
        return (String) obj;
    }

    public static String b(Context context) {
        if (TextUtils.isEmpty(d) && context != null) {
            try {
                d = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
            } catch (Exception e2) {
                if (Logger.isDebug()) {
                    e2.printStackTrace();
                }
            }
        }
        return d;
    }

    public static String c() {
        double d2;
        if (f == null) {
            String c2 = zdo.c();
            if (TextUtils.isEmpty(c2) || !c2.trim().equalsIgnoreCase(jfo.f)) {
                String a2 = zdo.a();
                boolean isEmpty = a2.isEmpty();
                AndroidLog androidLog = g;
                if (!isEmpty) {
                    String replace = a2.replace("V", "");
                    int indexOf = replace.indexOf(".");
                    if (indexOf == -1) {
                        d2 = Double.parseDouble(replace);
                    } else {
                        d2 = Double.parseDouble(replace.substring(0, indexOf + 2));
                    }
                    androidLog.d("AppUtil", "deviceVersion为：" + d2);
                } else {
                    androidLog.e("AppUtil", "getDeviceOsVersion error.");
                    d2 = 0.0d;
                }
                if (d2 >= 11.3d) {
                    String a3 = a(DynamicAreaHost.USER_OPLUS_REGION, "");
                    f = a3;
                    if (!a3.isEmpty()) {
                        androidLog.e("AppUtil", "====reloadRegionValue 【" + f + "】 is form persist.sys.oplus.region");
                    }
                } else {
                    f = a("persist.sys." + jfo.c + ".region", "");
                    androidLog.e("AppUtil", "====reloadRegionValue 【" + f + "】 is form persist.sys.oppo.region");
                }
                if ("oc".equalsIgnoreCase(f)) {
                    PackageManager packageManager = e.getPackageManager();
                    if (!packageManager.hasSystemFeature(jfo.c + ".version.exp")) {
                        f = "CN";
                    }
                }
            } else {
                String a4 = a(DynamicAreaHost.USER_OPLUS_REGION, "");
                f = a4;
                if (a4.isEmpty()) {
                    String a5 = a("persist.sys.oem.region", "CN");
                    f = a5;
                    if ("OverSeas".equalsIgnoreCase(a5)) {
                        String country = e.getResources().getConfiguration().locale.getCountry();
                        if ("CN".equalsIgnoreCase(country)) {
                            f = AreaHostServiceKt.OC;
                        } else {
                            f = country;
                        }
                    }
                }
            }
        }
        return f;
    }

    public static String d(Context context) {
        Iterator<ActivityManager.RunningAppProcessInfo> it;
        if (b != null) {
            return b;
        }
        synchronized (f6263a) {
            if (b != null) {
                return b;
            }
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            String str = null;
            if (runningAppProcesses == null || runningAppProcesses.isEmpty()) {
                it = null;
            } else {
                it = runningAppProcesses.iterator();
            }
            if (it != null) {
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next != null && next.pid == Process.myPid()) {
                        str = next.processName;
                        break;
                    }
                }
            }
            b = str;
            return str;
        }
    }

    public static boolean e() {
        return "in".equalsIgnoreCase(c());
    }

    public static boolean f() {
        return !"cn".equalsIgnoreCase(c());
    }
}
