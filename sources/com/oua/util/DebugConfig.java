package com.oua.util;

import android.util.Log;
import java.io.File;

/* loaded from: classes4.dex */
public class DebugConfig {
    public static int debugLevel = 4;
    public static String debugRoot = "/sdcard/oua/debug";

    public static boolean isLogDebug() {
        if (debugLevel <= 3) {
            return true;
        }
        return false;
    }

    public static boolean isLogInfo() {
        if (debugLevel <= 4) {
            return true;
        }
        return false;
    }

    public static boolean isLogVerbose() {
        if (debugLevel <= 2) {
            return true;
        }
        return false;
    }

    public static void logd(String str, String str2) {
        if (isLogDebug()) {
            Log.d(str, str2);
        }
    }

    public static void logi(String str, String str2) {
        if (isLogInfo()) {
            Log.i(str, str2);
        }
    }

    public static void logv(String str, String str2) {
        if (isLogVerbose()) {
            Log.v(str, str2);
        }
    }

    public static void setDebugLevel(int i, String str) {
        debugLevel = i;
        debugRoot = str;
        if (isLogVerbose() && str != null) {
            new File(str).mkdirs();
        }
    }

    public static void logv(String str, String str2, Object obj) {
        if (isLogVerbose()) {
            try {
                Log.v(str, String.format("%s:%s", str2, StringUtil.toString(obj)));
            } catch (Exception e) {
                Log.w(str, String.format("log %s error!  %s", str2, e.toString()));
            }
        }
    }
}
