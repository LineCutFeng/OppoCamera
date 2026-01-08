package com.baidu.mapapi.common;

import android.content.Context;
import com.baidu.mapsdkplatform.comapi.util.e;
import com.baidu.platform.comapi.bmsdk.BmLocated;
import com.oplus.aiunit.vision.eq;
import com.oplus.aiunit.vision.fu;
import java.io.File;

/* loaded from: classes.dex */
public class EnvironmentUtilities {

    /* renamed from: a  reason: collision with root package name */
    static String f591a;
    static String b;
    static String c;
    static int d;
    static int e;
    static int f;
    static int g;
    private static e h;

    public static String getAppCachePath() {
        return b;
    }

    public static String getAppSDCardPath() {
        String a2 = eq.a(f591a, "/BaiduMapSDKNew");
        if (a2.length() != 0) {
            File file = new File(a2);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return a2;
    }

    public static String getAppSecondCachePath() {
        return c;
    }

    public static int getDomTmpStgMax() {
        return e;
    }

    public static int getItsTmpStgMax() {
        return f;
    }

    public static int getMapTmpStgMax() {
        return d;
    }

    public static String getSDCardPath() {
        return f591a;
    }

    public static int getSsgTmpStgMax() {
        return g;
    }

    public static void initAppDirectory(Context context) {
        if (h == null) {
            e b2 = e.b();
            h = b2;
            b2.b(context);
        }
        String str = f591a;
        if (str != null && str.length() > 0) {
            StringBuilder sb = new StringBuilder();
            sb.append(f591a);
            String str2 = File.separator;
            b = fu.a(sb, str2, "BaiduMapSDKNew", str2, "cache");
        } else if (h.a() != null) {
            f591a = h.a().c();
            b = h.a().b();
        }
        if (h.a() != null) {
            c = h.a().d();
        }
        d = 52428800;
        e = 52428800;
        f = BmLocated.ALIGN_LEFT_TOP;
        g = 52428800;
    }

    public static void setSDCardPath(String str) {
        f591a = str;
    }
}
