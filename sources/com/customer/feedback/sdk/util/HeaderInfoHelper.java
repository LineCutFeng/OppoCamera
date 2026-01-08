package com.customer.feedback.sdk.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.heytap.nearx.cloudconfig.DynamicAreaHost;
import com.oplus.aiunit.vision.meo;
import com.oplus.aiunit.vision.oeo;
import com.oplus.aiunit.vision.seo;
import com.oplus.aiunit.vision.w90;
import com.oplus.aiunit.vision.zm7;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes5.dex */
public class HeaderInfoHelper {
    private static String APP_CODE = null;
    private static final int BUILD_DISPLAY_SPLIT_SIZE = 3;
    public static final boolean IS_BASE64 = false;
    private static final String PRODUCT_EXP_VERSION = "ro.vendor.oplus.exp.version";
    public static final String RO_BUILD_ID = "ro.build.display.id";
    private static final String SDK_VERSION = "16.1.5";
    public static final String SYS_BUILD_ID = "sys.build.display.id";
    private static final String TAG = "HeaderInfoHelper";

    public static String getAppCode(Context context) {
        String str = APP_CODE;
        if (str != null && !TextUtils.isEmpty(str) && !APP_CODE.equals("0") && !APP_CODE.equals("")) {
            return specCode(APP_CODE);
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
            if (bundle != null) {
                int i = bundle.getInt("feedback_product_code");
                if (i == 0) {
                    i = bundle.getInt("upgrade_product_code");
                }
                return specCode(i);
            }
            try {
                throw new Exception("You should set meta-data with upgrade_product_code first ");
            } catch (Exception e) {
                LogUtil.e(TAG, "exceptionInfo：" + e);
                return "0";
            }
        } catch (PackageManager.NameNotFoundException e2) {
            LogUtil.e(TAG, "exceptionInfo：" + e2);
            return "0";
        }
    }

    public static String getAppVersion(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }

    public static String getBrand() {
        return Build.BRAND;
    }

    private static String getBuildNumber(String str) {
        String str2 = Build.DISPLAY;
        boolean equals = TextUtils.equals(str, "CN");
        if (equals) {
            String c = seo.c(PRODUCT_EXP_VERSION, "");
            if (!TextUtils.isEmpty(c)) {
                return c;
            }
        }
        String c2 = seo.c("ro.build.time.fix", "");
        if (!TextUtils.isEmpty(c2)) {
            return c2;
        }
        String c3 = seo.c(SYS_BUILD_ID, null);
        if (!TextUtils.isEmpty(c3)) {
            return c3;
        }
        if (equals) {
            String[] split = str2.split("_");
            if (split.length >= 3) {
                if (TextUtils.equals(str, "MX")) {
                    return split[0] + "_" + split[1];
                }
                String format = String.format("%s_%s_%s", split[0], split[1], split[2]);
                if (split.length <= 3) {
                    return format;
                }
                StringBuilder b = zm7.b(format, "_");
                b.append(split[3]);
                return b.toString();
            }
        }
        return str2;
    }

    public static String getCommonLanguage(String str) {
        String str2;
        if (str == null) {
            return "";
        }
        if (str.startsWith("ar")) {
            return "ar_EG";
        }
        if (TextUtils.isEmpty(str) || !str.contains("#")) {
            return str;
        }
        if (str.startsWith("zh") || str.startsWith("yue")) {
            str2 = "zh_CN";
            if (!str.contains("Hans") && str.contains("Hant")) {
                str2 = str.contains("TW") ? "zh_TW" : "zh_HK";
            }
        } else {
            str2 = str;
        }
        LogUtil.d(TAG, "getCommonLanguage -> " + str + " | " + str2);
        return str2;
    }

    public static String getCountry(Context context) {
        return Locale.getDefault().getCountry();
    }

    private static String getEncryptString(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return " not empty";
    }

    public static String getFirmwareVersion(Context context) {
        return Build.DISPLAY;
    }

    public static Map<String, String> getHeader(Context context, boolean z) {
        return getHeader(context);
    }

    public static String getIAdd() {
        return "empty";
    }

    public static String getLanguage(Context context) {
        if (seo.d() == null) {
            return "";
        }
        return seo.d().toString();
    }

    public static String getModel() {
        String str = Build.MODEL;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return "";
    }

    public static String getNetType(Context context) {
        NetworkInfo networkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                networkInfo = null;
            } else {
                networkInfo = connectivityManager.getActiveNetworkInfo();
            }
            if (networkInfo != null) {
                String trim = networkInfo.getTypeName().toLowerCase().trim();
                if (trim != null && trim.equals("mobile")) {
                    trim = networkInfo.getExtraInfo().toLowerCase();
                }
                if (trim == null) {
                    return "null";
                }
                return trim;
            }
        } catch (Exception e) {
            LogUtil.e(TAG, "exceptionInfo：" + e);
        }
        return "null";
    }

    public static String getRegion(Context context) {
        try {
            String c = seo.c("persist.sys.oem.region", "NOTHING");
            String c2 = seo.c(oeo.f8017a, "NOTHING");
            if (c2.equals("NOTHING")) {
                c2 = seo.c(DynamicAreaHost.USER_OPLUS_REGION, "NOTHING");
            }
            boolean equals = "NOTHING".equals(c2);
            boolean equals2 = "NOTHING".equals(c);
            if (!(equals ^ equals2)) {
                return "CN";
            }
            if (equals2) {
                return c2;
            }
            return c;
        } catch (Exception e) {
            LogUtil.e(TAG, "exceptionInfo：" + e);
            return "CN";
        }
    }

    public static String getRomVersion() {
        String str = Build.VERSION.RELEASE;
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return "";
    }

    public static String getSdkVersion(Context context) {
        return SDK_VERSION;
    }

    public static String getStandardLanguage(Context context, String str) {
        if ("bo_CN".equalsIgnoreCase(str)) {
            return str;
        }
        try {
            int identifier = context.getResources().getIdentifier("language_values_exam", "string", "oplus");
            if (identifier <= 0) {
                return "";
            }
            String string = context.getResources().getString(identifier);
            if (!TextUtils.isEmpty(string)) {
                return string.replace("-", "_");
            }
            return string;
        } catch (Exception e) {
            LogUtil.w(TAG, "get standard language mark failed: " + e.getMessage());
            return "";
        }
    }

    public static String getSysBuildID() {
        String c = seo.c(SYS_BUILD_ID, "");
        if (TextUtils.isEmpty(c)) {
            c = seo.c(RO_BUILD_ID, "");
        }
        try {
            if (c.length() > 31) {
                return c.substring(0, 31);
            }
            return c;
        } catch (Exception e) {
            LogUtil.e(TAG, "catch exception when split string:" + e.getMessage());
            return c;
        }
    }

    public static String getTimezone() {
        TimeZone timeZone = Calendar.getInstance().getTimeZone();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("ZZZZ");
        simpleDateFormat.setTimeZone(timeZone);
        return simpleDateFormat.format(Calendar.getInstance().getTime());
    }

    public static String getVersion() {
        if (!TextUtils.isEmpty(w90.f11606a)) {
            return "V" + w90.f11606a;
        }
        String a2 = meo.a("ro.build.version.oplusrom");
        if (TextUtils.isEmpty(a2)) {
            a2 = meo.a(meo.f7154a);
        }
        if (a2 == null) {
            return "";
        }
        return a2;
    }

    public static int getVersionCode(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0;
        }
    }

    private static String intIP2StringIP(int i) {
        return (i & 255) + "." + ((i >> 8) & 255) + "." + ((i >> 16) & 255) + "." + ((i >> 24) & 255);
    }

    public static void setAppCode(String str) {
        APP_CODE = str;
    }

    private static String specCode(int i) {
        return specCode(String.valueOf(i));
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:19:0x01e8
        	at jadx.core.dex.visitors.blocks.BlockProcessor.checkForUnreachableBlocks(BlockProcessor.java:86)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:52)
        	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:44)
        */
    public static java.util.Map<java.lang.String, java.lang.String> getHeader(android.content.Context r31) {
        /*
        // Method dump skipped, instructions count: 768
        */
        throw new UnsupportedOperationException("Method not decompiled: com.customer.feedback.sdk.util.HeaderInfoHelper.getHeader(android.content.Context):java.util.Map");
    }

    private static String specCode(String str) {
        str.getClass();
        char c = 65535;
        switch (str.hashCode()) {
            case 49:
                if (str.equals("1")) {
                    c = 0;
                    break;
                }
                break;
            case 50:
                if (str.equals("2")) {
                    c = 1;
                    break;
                }
                break;
            case 51:
                if (str.equals("3")) {
                    c = 2;
                    break;
                }
                break;
            case 52:
                if (str.equals("4")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "001";
            case 1:
                return "002";
            case 2:
                return "003";
            case 3:
                return "004";
            default:
                return str.concat("");
        }
    }
}
