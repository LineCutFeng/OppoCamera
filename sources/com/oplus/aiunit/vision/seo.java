package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.LocaleList;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.WindowManager;
import android.webkit.WebView;
import com.customer.feedback.sdk.feedbacka;
import com.customer.feedback.sdk.util.LogUtil;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.nearx.cloudconfig.DynamicAreaHost;
import java.util.Locale;

/* loaded from: classes4.dex */
public final class seo {

    /* renamed from: a  reason: collision with root package name */
    public static int f9881a = 0;
    public static final byte[] b = {111, 112, 112, 111};
    public static final byte[] c = {67, 79, 76, 79, 82, 79, 83};
    public static final byte[] d = {111, 110, 101, 112, 108, 117, 115};
    public static boolean e = false;
    public static int f;

    public static String a(Context context) {
        boolean z = false;
        if (context != null && !TextUtils.isEmpty("com.google.android.documentsui")) {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo("com.google.android.documentsui", 8192);
                if (applicationInfo != null) {
                    LogUtil.d("FbUtils", "doc package -> " + applicationInfo.packageName);
                    z = true;
                }
            } catch (PackageManager.NameNotFoundException e2) {
                LogUtil.e("FbUtils", "getPackageManager failed", e2);
            }
        }
        if (z) {
            return "com.google.android.documentsui";
        }
        return "com.android.documentsui";
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public static String c(String str, String str2) {
        try {
            Class<?> cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, str2);
        } catch (Throwable th) {
            Log.e("FbUtils", "exceptionInfo:" + th);
            return str2;
        }
    }

    public static Locale d() {
        LocaleList localeList = LocaleList.getDefault();
        if (localeList != null && !localeList.isEmpty()) {
            return localeList.get(0);
        }
        LogUtil.e("FbUtils", "getNewLocal  LocaleList is null or empty");
        return Locale.getDefault();
    }

    public static void e(boolean z, WebView webView) {
        if (webView != null && webView.getSettings() != null) {
            if (z) {
                webView.getSettings().setAlgorithmicDarkeningAllowed(true);
            } else {
                webView.getSettings().setAlgorithmicDarkeningAllowed(false);
            }
        }
    }

    public static boolean f(Intent intent, String str) {
        try {
            return intent.getBooleanExtra(str, false);
        } catch (Exception e2) {
            LogUtil.e("FbUtils", " getBooleanFromIntent error " + e2.getMessage());
            return false;
        }
    }

    public static int g(Context context) {
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(resources.getIdentifier("navigation_bar_height", "dimen", "android"));
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics2);
        float f2 = displayMetrics2.density;
        float f3 = displayMetrics.density;
        if (f2 == f3) {
            return dimensionPixelSize;
        }
        return (int) ((((float) dimensionPixelSize) * (f2 / f3)) + 0.5f);
    }

    public static boolean h() {
        String c2 = c("persist.sys.oem.region", "NOTHING");
        String c3 = c(oeo.f8017a, "NOTHING");
        if (c3.equals("NOTHING")) {
            c3 = c(DynamicAreaHost.USER_OPLUS_REGION, "NOTHING");
        }
        boolean equals = "NOTHING".equals(c3);
        boolean equals2 = "NOTHING".equals(c2);
        if (!(equals ^ equals2)) {
            return false;
        }
        if (equals2) {
            if ("CN".equals(c3)) {
                return false;
            }
        } else if ("CN".equals(c2)) {
            return false;
        }
        return true;
    }

    public static int i(Context context) {
        int identifier;
        if (f9881a == 0 && (identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android")) > 0) {
            f9881a = context.getResources().getDimensionPixelSize(identifier);
        }
        return f9881a;
    }

    public static boolean j() {
        int i = feedbacka.feedbacki;
        LogUtil.d("FbUtils", " isNightMode ,mode = " + i);
        if (i == 0) {
            return true;
        }
        if (i == 1) {
            return false;
        }
        String str = meo.f7154a;
        if ((Resources.getSystem().getConfiguration().uiMode & 48) == 32) {
            return true;
        }
        return false;
    }

    public static boolean k(Context context) {
        if (Settings.Secure.getInt(context.getContentResolver(), "navigation_mode", 0) == 2) {
            return true;
        }
        return false;
    }
}
