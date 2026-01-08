package com.oplus.stdmpp.pixelatesdk.util;

import android.util.Log;

/* loaded from: classes11.dex */
public class LogUtil {
    private static boolean DEBUG = false;

    public static void d(String str, String str2) {
        if (DEBUG) {
            Log.d(str, str2);
        }
    }

    public static void e(String str, String str2) {
        Log.e(str, str2);
    }

    public static void i(String str, String str2) {
        Log.i(str, str2);
    }
}
