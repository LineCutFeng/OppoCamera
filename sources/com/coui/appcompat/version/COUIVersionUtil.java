package com.coui.appcompat.version;

import android.content.Context;
import android.util.Log;
import com.oplus.aiunit.vision.df1;
import com.oplus.os.OplusBuild;

/* loaded from: classes5.dex */
public class COUIVersionUtil {
    public static final int COUI_1_0 = 1;
    public static final int COUI_1_2 = 2;
    public static final int COUI_1_4 = 3;
    public static final int COUI_2_0 = 4;
    public static final int COUI_2_1 = 5;
    public static final int COUI_3_0 = 6;
    public static final int COUI_3_1 = 7;
    public static final int COUI_3_2 = 8;
    public static final int COUI_5_0 = 9;
    public static final int COUI_5_1 = 10;
    public static final int COUI_5_2 = 11;
    public static final int COUI_6_0 = 12;
    public static final int COUI_6_1 = 13;
    public static final int COUI_6_2 = 14;
    public static final int COUI_6_7 = 15;
    public static final int COUI_7_0 = 16;
    public static final int COUI_7_1 = 17;
    public static final int COUI_7_2 = 18;
    public static final int COUI_8_0 = 19;
    public static final int COUI_8_1 = 20;
    public static final int COUI_8_2 = 21;
    private static final String GET_OS_VERSION_METHOD = "getOplusOSVERSION";
    private static final String TAG = "COUIVersionUtil";
    public static final int UNKNOWN = 0;
    private static final String VERSION_WRAPPER = "com.oplus.os.OplusBuild";
    private static String mGetOsVersionMethodName;
    private static String mVersionWrapperName;

    private static boolean canReachFrameworkWrapper() {
        try {
            Class.forName(VERSION_WRAPPER);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean checkOPlusViewSubSDK(int i, int i2) {
        if (getOSVersionCode() > i) {
            return true;
        }
        if (getOSVersionCode() != i || getSDKSubVersion() < i2) {
            return false;
        }
        return true;
    }

    public static String getDeviceName(Context context) {
        String str;
        if (canReachFrameworkWrapper()) {
            str = VERSION_WRAPPER;
        } else {
            str = COUICompatUtil.getInstance().getOsBuildName();
        }
        mVersionWrapperName = str;
        try {
            Class<?> cls = Class.forName(str);
            return (String) cls.getDeclaredMethod("getDeviceName", Context.class).invoke(cls, context);
        } catch (Exception e) {
            df1.a(e, new StringBuilder("getDeviceName failed. error = "), TAG);
            return "";
        }
    }

    public static int getOSVersionCode() {
        String str;
        String str2;
        if (canReachFrameworkWrapper()) {
            str = VERSION_WRAPPER;
        } else {
            str = COUICompatUtil.getInstance().getOsBuildName();
        }
        mVersionWrapperName = str;
        if (canReachFrameworkWrapper()) {
            str2 = GET_OS_VERSION_METHOD;
        } else {
            str2 = COUICompatUtil.getInstance().getOsVersionMethodName();
        }
        mGetOsVersionMethodName = str2;
        try {
            Class.forName(mVersionWrapperName);
            return OplusBuild.VERSION.SDK_VERSION;
        } catch (Throwable th) {
            Log.e(TAG, "getOSVersionCode failed. error = " + th.getMessage());
            return 0;
        }
    }

    public static int getSDKSubVersion() {
        try {
            return OplusBuild.VERSION.SDK_SUB_VERSION;
        } catch (Throwable unused) {
            return 0;
        }
    }

    public static boolean isColorOS() {
        if (getOSVersionCode() != 0) {
            return true;
        }
        return false;
    }
}
