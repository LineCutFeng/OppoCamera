package com.videoeditor.requestconverter.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import com.videoeditor.requestconverter.BuildConfig;
import java.util.Locale;

/* loaded from: classes4.dex */
public class SystemUtils {
    private static final String ANDROID_VERSION_TAG = "ro.build.version.release";
    private static final String BUILD_MODEL_REALME = "realme";
    private static final String CMCC_VERSION_NAME = "oppo.videoeditor.cmcc";
    private static final String COUNTRY_CHINA = "CN";
    private static final String FLAVOR_NAME_EU = "eu";
    public static final int HASH_CODE_MAGIC = 31;
    private static final String IS_PERMISSION_NOT_REMIND_AGAIN = "is_permission_not_remind_again";
    private static final String LANGUAGE_CHINESE = "zh";
    private static final String LANGUAGE_CHINESE_SIMP = "zh_cn";
    private static final String LANGUAGE_CHINESE_TRAD = "zh_tw";
    private static final String OPPO_ROM_TAG = "ro.build.version.opporom";
    public static final String PREF_USE_NETWORK_REMIND = "pref_use_network_remind";
    private static final String REGION_TAG = "persist.sys.oppo.region";
    private static final String TAG = "SystemUtils";
    private static String sAndroidVersion = null;
    private static String sAppVersion = null;
    private static String sColorVersion = null;
    @SuppressLint({"StaticFieldLeak"})
    private static Context sContext = null;
    private static String sCountry = null;
    private static boolean sIsCMCC = false;
    private static boolean sIsCN = false;
    private static boolean sIsEuFlavor = false;
    private static boolean sIsMTKPlatform = false;
    private static boolean sIsRealme = false;
    private static boolean sIsUseNetworkRemind = false;
    private static boolean sIsWestEurp = false;
    private static boolean sNetworkEnable = false;
    private static String sPlatformMessage = null;
    private static boolean sRuntimePermissionAlertSupport = false;
    private static boolean sSwitcherNetworkRemind = false;

    public static String getAndroidVersion() {
        if (TextUtils.isEmpty(sAndroidVersion)) {
            sAndroidVersion = SystemProperties.get(ANDROID_VERSION_TAG);
        }
        return sAndroidVersion;
    }

    public static String getAppVersion() {
        if (TextUtils.isEmpty(sAppVersion)) {
            sAppVersion = BuildConfig.VERSION_NAME;
        }
        return sAppVersion;
    }

    public static boolean getBooleanPref(Context context, String str, boolean z) {
        try {
            return PreferenceManager.getDefaultSharedPreferences(context).getBoolean(str, z);
        } catch (Exception unused) {
            return false;
        }
    }

    public static String getColorVersion() {
        if (TextUtils.isEmpty(sColorVersion)) {
            sColorVersion = SystemProperties.get(OPPO_ROM_TAG);
        }
        return sColorVersion;
    }

    public static String getCountry() {
        if (TextUtils.isEmpty(sCountry)) {
            sCountry = SystemProperties.get(REGION_TAG);
        }
        return sCountry;
    }

    public static String getCurrentPlatformMessage() {
        return sPlatformMessage;
    }

    public static String getLang() {
        Locale locale = Locale.getDefault();
        if (locale == null) {
            locale = Locale.SIMPLIFIED_CHINESE;
        }
        return locale.toString();
    }

    public static void initialize(Context context) {
        boolean z;
        boolean z2;
        sContext = context;
        PackageManager packageManager = context.getPackageManager();
        sIsCN = !packageManager.hasSystemFeature("oppo.version.exp");
        sIsCMCC = packageManager.hasSystemFeature(CMCC_VERSION_NAME);
        boolean hasSystemFeature = packageManager.hasSystemFeature("oppo.runtime.permission.alert.support");
        sRuntimePermissionAlertSupport = hasSystemFeature;
        if (sIsCMCC || !sIsCN || hasSystemFeature) {
            z = false;
        } else {
            z = true;
        }
        sSwitcherNetworkRemind = z;
        if (!z || getBooleanPref(context, PREF_USE_NETWORK_REMIND, sIsCN)) {
            z2 = false;
        } else {
            z2 = true;
        }
        sNetworkEnable = z2;
        sIsUseNetworkRemind = getBooleanPref(context, PREF_USE_NETWORK_REMIND, true);
        sPlatformMessage = SystemProperties.get("ro.board.platform");
        sIsWestEurp = SystemProperties.get("ro.oppo.regionmark", "").equalsIgnoreCase("EUEX");
        sIsMTKPlatform = packageManager.hasSystemFeature("oppo.hw.manufacturer.mtk");
        sIsEuFlavor = false;
        sIsRealme = BUILD_MODEL_REALME.equalsIgnoreCase(SystemProperties.get("ro.product.brand.sub"));
        Debugger.d(TAG, "initialize sIsUseNetworkRemind = " + sIsUseNetworkRemind);
    }

    public static boolean isCN() {
        return sIsCN;
    }

    public static boolean isCurrentCountryCN() {
        Locale locale = Locale.getDefault();
        if (locale == null || !"CN".equalsIgnoreCase(locale.getCountry())) {
            return false;
        }
        return true;
    }

    public static boolean isCurrentLanguageChinese() {
        String language = Locale.getDefault().getLanguage();
        if (LANGUAGE_CHINESE.equalsIgnoreCase(language) || LANGUAGE_CHINESE_TRAD.equalsIgnoreCase(language) || LANGUAGE_CHINESE_SIMP.equalsIgnoreCase(language)) {
            return true;
        }
        return false;
    }

    public static boolean isEuFlavor() {
        return sIsEuFlavor;
    }

    public static boolean isMTKPlatform() {
        return sIsMTKPlatform;
    }

    public static boolean isNetworkEnable() {
        if (sNetworkEnable || !isCN()) {
            return true;
        }
        return false;
    }

    public static boolean isPermissionNotRemindAgain(Context context) {
        return getBooleanPref(context, IS_PERMISSION_NOT_REMIND_AGAIN, false);
    }

    public static boolean isRealme() {
        return sIsRealme;
    }

    public static boolean isRuntimePermissionAlertSupport() {
        return sRuntimePermissionAlertSupport;
    }

    public static boolean isUseNetworkRemind() {
        return sIsUseNetworkRemind;
    }

    public static boolean isWestEuropeVersion() {
        return sIsWestEurp;
    }

    public static void setBooleanPref(Context context, String str, boolean z) {
        SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        edit.putBoolean(str, z);
        edit.apply();
    }

    public static void setIsPermissionNotRemindAgain(Context context, boolean z) {
        setBooleanPref(context, IS_PERMISSION_NOT_REMIND_AGAIN, z);
    }

    public static void setIsUseNetworkRemind(boolean z) {
        boolean z2;
        setBooleanPref(sContext, PREF_USE_NETWORK_REMIND, z);
        sIsUseNetworkRemind = z;
        if (!sSwitcherNetworkRemind || getBooleanPref(sContext, PREF_USE_NETWORK_REMIND, sIsCN)) {
            z2 = false;
        } else {
            z2 = true;
        }
        sNetworkEnable = z2;
    }

    public static void updateCountry() {
        sCountry = SystemProperties.get(REGION_TAG);
    }
}
