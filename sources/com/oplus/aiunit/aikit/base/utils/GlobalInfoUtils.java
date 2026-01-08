package com.oplus.aiunit.aikit.base.utils;

import android.annotation.SuppressLint;
import android.content.Context;

/* loaded from: classes6.dex */
public class GlobalInfoUtils {
    @SuppressLint({"StaticFieldLeak"})
    private static Context sContext;

    public static Context getAppContext() {
        return sContext;
    }

    public static String getVersionFromContext(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Exception unused) {
            return "";
        }
    }

    public static void setAppContext(Context context) {
        Context context2;
        if (context == null || context.getApplicationContext() == null) {
            context2 = null;
        } else {
            context2 = context.getApplicationContext();
        }
        sContext = context2;
    }
}
