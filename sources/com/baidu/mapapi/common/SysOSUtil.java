package com.baidu.mapapi.common;

import android.text.TextUtils;
import com.baidu.mapsdkplatform.comapi.util.f;

/* loaded from: classes.dex */
public class SysOSUtil {
    public static String getAuthToken() {
        return f.a();
    }

    public static float getDensity() {
        return f.y;
    }

    public static int getDensityDpi() {
        return f.d();
    }

    public static String getDeviceID() {
        String c = f.c();
        if (TextUtils.isEmpty(c)) {
            return c;
        }
        return c.substring(0, c.indexOf("|"));
    }

    public static String getModuleFileName() {
        return f.e();
    }

    public static String getNetType() {
        return f.f();
    }

    public static String getPhoneType() {
        return f.l();
    }

    public static int getScreenSizeX() {
        return f.m();
    }

    public static int getScreenSizeY() {
        return f.n();
    }

    public static void updateCuid() {
        f.c();
    }
}
