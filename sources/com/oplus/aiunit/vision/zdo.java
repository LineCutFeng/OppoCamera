package com.oplus.aiunit.vision;

import android.text.TextUtils;
import android.util.Log;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.vision.gdo;
import com.oplus.log.Logger;
import java.lang.reflect.Method;

/* compiled from: DeviceUtil.java */
/* loaded from: classes.dex */
public final class zdo {

    /* renamed from: a  reason: collision with root package name */
    public static String f12960a = "";
    public static String b = null;
    public static int c = -1;

    public static String a() {
        String str;
        String str2;
        String str3;
        String str4 = jfo.b;
        if (TextUtils.isEmpty(b)) {
            str = c();
        } else {
            str = b;
        }
        if (!str4.equalsIgnoreCase(str)) {
            String str5 = jfo.d;
            if (TextUtils.isEmpty(b)) {
                str2 = c();
            } else {
                str2 = b;
            }
            if (!str5.equalsIgnoreCase(str2)) {
                String str6 = jfo.e;
                if (TextUtils.isEmpty(b)) {
                    str3 = c();
                } else {
                    str3 = b;
                }
                if (str6.equalsIgnoreCase(str3)) {
                    return gdo.a();
                }
                return "UNKNOWN";
            }
        }
        if (TextUtils.isEmpty(f12960a)) {
            try {
                Class<?> cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
                Method method = cls.getMethod("get", String.class, String.class);
                String str7 = (String) method.invoke(cls, "ro.build.version.oplusrom", "0");
                f12960a = str7;
                if (str7.isEmpty() || f12960a.equals("0")) {
                    f12960a = (String) method.invoke(cls, "ro.build.version." + jfo.c + "rom", "0");
                }
            } catch (Exception e) {
                if (Logger.isDebug()) {
                    e.printStackTrace();
                }
            }
        }
        Log.d("NearX-HLog_DeviceUtil", "==== getDeviceOSVersion【" + f12960a + "】");
        return f12960a;
    }

    public static String b() {
        String str;
        int i;
        Class<?> cls;
        String str2;
        String str3;
        String str4 = jfo.b;
        if (TextUtils.isEmpty(b)) {
            str = c();
        } else {
            str = b;
        }
        int i2 = 0;
        if (!str4.equalsIgnoreCase(str)) {
            String str5 = jfo.d;
            if (TextUtils.isEmpty(b)) {
                str2 = c();
            } else {
                str2 = b;
            }
            if (!str5.equalsIgnoreCase(str2)) {
                String str6 = jfo.e;
                if (TextUtils.isEmpty(b)) {
                    str3 = c();
                } else {
                    str3 = b;
                }
                if (str6.equalsIgnoreCase(str3)) {
                    Log.v("BrandPBuild", " getOSVERSION " + gdo.a.f4543a);
                    for (int i3 = 13; i3 >= 0; i3--) {
                        StringBuilder a2 = be8.a(" VERSIONS[ ", i3, "]");
                        String[] strArr = gdo.f4542a;
                        a2.append(strArr[i3]);
                        Log.v("BrandPBuild", a2.toString());
                        String str7 = gdo.a.f4543a;
                        if (!TextUtils.isEmpty(str7) && !TextUtils.isEmpty(strArr[i3])) {
                            if (!str7.startsWith(strArr[i3])) {
                                if (!str7.startsWith(jfo.h + strArr[i3])) {
                                    if (str7.startsWith(jfo.i + strArr[i3])) {
                                    }
                                }
                            }
                            i2 = i3 + 1;
                            break;
                        }
                    }
                } else {
                    i2 = -1;
                }
                return String.valueOf(i2);
            }
        }
        int i4 = c;
        if (i4 >= 0) {
            i2 = i4;
        } else {
            try {
                String str8 = "get" + jfo.g + "VERSION";
                Object obj = null;
                try {
                    cls = Class.forName("com.oplus.os.OplusBuild");
                } catch (Throwable unused) {
                    cls = null;
                }
                if (cls != null && !TextUtils.isEmpty(str8)) {
                    try {
                        Method a3 = yfo.a(cls, str8, null);
                        if (a3 != null) {
                            a3.setAccessible(true);
                            obj = a3.invoke(null, null);
                        }
                    } catch (Throwable unused2) {
                    }
                }
                i2 = ((Integer) obj).intValue();
            } catch (Exception e) {
                if (Logger.isDebug()) {
                    e.printStackTrace();
                }
            }
            if (i2 == 0) {
                try {
                    String a4 = a();
                    if (a4.startsWith("V1.4")) {
                        i = 3;
                    } else if (a4.startsWith("V2.0")) {
                        i = 4;
                    } else if (a4.startsWith("V2.1")) {
                        i = 5;
                    }
                    i2 = i;
                } catch (Exception e2) {
                    if (Logger.isDebug()) {
                        e2.printStackTrace();
                    }
                }
            }
            c = i2;
        }
        return String.valueOf(i2);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0051, code lost:
        if (com.oplus.aiunit.vision.jfo.d.equalsIgnoreCase(r2) != false) goto L_0x0092;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0082, code lost:
        if (r3.hasSystemFeature("com." + com.oplus.aiunit.vision.jfo.f + ".mobilephone") != false) goto L_0x0092;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x008f, code lost:
        r2 = null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String c() {
        /*
            java.lang.String r0 = "com."
            java.lang.String r1 = com.oplus.aiunit.vision.zdo.b
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 != 0) goto L_0x000d
            java.lang.String r0 = com.oplus.aiunit.vision.zdo.b
            return r0
        L_0x000d:
            java.lang.String r1 = android.os.Build.BRAND
            java.lang.String r2 = com.oplus.aiunit.vision.jfo.b
            boolean r2 = r2.equalsIgnoreCase(r1)
            if (r2 == 0) goto L_0x0054
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            java.lang.String r2 = ""
            java.lang.String r3 = "android.os.SystemProperties"
            java.lang.Class r3 = java.lang.Class.forName(r3)     // Catch: Exception -> 0x0041
            java.lang.String r4 = "get"
            r5 = 2
            java.lang.Class[] r6 = new java.lang.Class[r5]     // Catch: Exception -> 0x0041
            r7 = 0
            r6[r7] = r0     // Catch: Exception -> 0x0041
            r8 = 1
            r6[r8] = r0     // Catch: Exception -> 0x0041
            java.lang.reflect.Method r0 = r3.getMethod(r4, r6)     // Catch: Exception -> 0x0041
            java.lang.Object[] r4 = new java.lang.Object[r5]     // Catch: Exception -> 0x0041
            java.lang.String r5 = "ro.product.brand.sub"
            r4[r7] = r5     // Catch: Exception -> 0x0041
            r4[r8] = r2     // Catch: Exception -> 0x0041
            java.lang.Object r0 = r0.invoke(r3, r4)     // Catch: Exception -> 0x0041
            java.lang.String r0 = (java.lang.String) r0     // Catch: Exception -> 0x0041
            r2 = r0
            goto L_0x004b
        L_0x0041:
            r0 = move-exception
            boolean r3 = com.oplus.log.Logger.isDebug()
            if (r3 == 0) goto L_0x004b
            r0.printStackTrace()
        L_0x004b:
            java.lang.String r0 = com.oplus.aiunit.vision.jfo.d
            boolean r0 = r0.equalsIgnoreCase(r2)
            if (r0 == 0) goto L_0x0091
            goto L_0x0092
        L_0x0054:
            java.lang.String r2 = com.oplus.aiunit.vision.jfo.d
            boolean r2 = r2.equalsIgnoreCase(r1)
            if (r2 != 0) goto L_0x0091
            java.lang.String r2 = com.oplus.aiunit.vision.jfo.e
            boolean r3 = r2.equalsIgnoreCase(r1)
            if (r3 == 0) goto L_0x0065
            goto L_0x0091
        L_0x0065:
            android.content.Context r3 = com.oplus.aiunit.vision.kco.e     // Catch: all -> 0x0085
            android.content.pm.PackageManager r3 = r3.getPackageManager()     // Catch: all -> 0x0085
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: all -> 0x0085
            r4.<init>(r0)     // Catch: all -> 0x0085
            java.lang.String r0 = com.oplus.aiunit.vision.jfo.f     // Catch: all -> 0x0085
            r4.append(r0)     // Catch: all -> 0x0085
            java.lang.String r0 = ".mobilephone"
            r4.append(r0)     // Catch: all -> 0x0085
            java.lang.String r0 = r4.toString()     // Catch: all -> 0x0085
            boolean r0 = r3.hasSystemFeature(r0)     // Catch: all -> 0x0085
            if (r0 == 0) goto L_0x008f
            goto L_0x0092
        L_0x0085:
            r0 = move-exception
            boolean r2 = com.oplus.log.Logger.isDebug()
            if (r2 == 0) goto L_0x008f
            r0.printStackTrace()
        L_0x008f:
            r2 = 0
            goto L_0x0092
        L_0x0091:
            r2 = r1
        L_0x0092:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L_0x0099
            goto L_0x009a
        L_0x0099:
            r1 = r2
        L_0x009a:
            com.oplus.aiunit.vision.zdo.b = r1
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.zdo.c():java.lang.String");
    }
}
