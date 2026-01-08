package com.oplus.aiunit.vision;

/* compiled from: AcDeviceInfoUtil.java */
/* loaded from: classes6.dex */
public final class ar {

    /* renamed from: a  reason: collision with root package name */
    public static int f2037a;
    public static int b;
    public static String c;
    public static String d;
    public static String e;
    public static String f;
    public static int g;
    public static String h;
    public static String i;
    public static String j;
    public static String k;
    public static String l;
    public static String m;

    public static boolean a(String str) {
        try {
            return ((Boolean) gq1.q(gq1.r("com.oplus.content.OplusFeatureConfigManager", "getInstance", null, null), new Class[]{String.class}, new Object[]{str})).booleanValue();
        } catch (Exception e2) {
            jr.b(e2, new StringBuilder("getOplusFeature error:"), "AcDeviceInfoUtil");
            return false;
        }
    }

    public static int b() {
        int i2;
        int i3 = g;
        if (i3 > 0) {
            return i3;
        }
        try {
            i2 = ((Integer) gq1.r("com.oplus.os.OplusBuild", "getOplusOSVERSION", new Class[0], null)).intValue();
        } catch (Exception e2) {
            jr.b(e2, new StringBuilder("getOplusOsRomVersionCode error1:"), "AcDeviceInfoUtil");
            i2 = 0;
        }
        if (i2 <= 0) {
            try {
                i2 = ((Integer) gq1.r(tt0.c("kge&kgdgz&g{&KgdgzJ}adl"), tt0.c("om|KgdgzG[^MZ[AGF"), new Class[0], null)).intValue();
            } catch (Exception e3) {
                jr.b(e3, new StringBuilder("getOplusOsRomVersionCode error2:"), "AcDeviceInfoUtil");
            }
        }
        g = i2;
        return i2;
    }
}
