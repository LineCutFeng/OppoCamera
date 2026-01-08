package com.heytap.cloudkit.libcommon.utils;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Keep;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.heytap.cloudkit.libcommon.config.CloudConfig;
import com.heytap.cloudkit.libsync.BuildConfig;
import com.heytap.nearx.cloudconfig.DynamicAreaHost;
import com.oplus.aiunit.vision.b7d;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.s65;
import com.oplus.aiunit.vision.tr4;
import com.oplus.aiunit.vision.tsb;
import java.util.List;
import java.util.Locale;

@Keep
/* loaded from: classes6.dex */
public class CloudDeviceInfoUtil {
    private static String APP_NAME = null;
    private static String APP_PACKAGE_NAME = null;
    private static String APP_VERSION_CODE = null;
    private static String APP_VERSION_NAME = null;
    public static final String CLOUD_PACKAGE_NAME = "com.heytap.cloud";
    public static final String CONTRY_CODE_CN = "cn";
    private static final String CONTRY_CODE_OC = "OC";
    private static String DEVICE_NAME = null;
    private static String OS_OTA_VERSION = null;
    private static String OS_ROM_VERSION = null;
    public static final String PHONE_SYSTEM_PROPERTIES = "android.os.SystemProperties";
    private static String REGION = "";
    private static String ROM_DISPLAY_ID = null;
    private static String ROM_DISPLAY_OTA = null;
    private static final String TAG = "CloudDeviceInfoUtil";

    public static String getAndroidVersion() {
        return Build.VERSION.RELEASE;
    }

    public static String getCloudKitVersionName() {
        return BuildConfig.versionName;
    }

    public static String getDeviceBrand() {
        return Build.BRAND;
    }

    public static String getDeviceLanguageTag() {
        return Locale.getDefault().toLanguageTag();
    }

    public static String getDeviceLocaleLanguage() {
        return Locale.getDefault().getLanguage() + "_" + Locale.getDefault().getCountry();
    }

    public static String getDeviceModel() {
        return Build.MODEL;
    }

    public static String getDeviceName() {
        if (!TextUtils.isEmpty(DEVICE_NAME)) {
            return DEVICE_NAME;
        }
        if (TextUtils.isEmpty(DEVICE_NAME)) {
            DEVICE_NAME = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class}, new Object[]{"ro.vendor.oplus.market.name"});
        }
        if (TextUtils.isEmpty(DEVICE_NAME)) {
            DEVICE_NAME = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class}, new Object[]{b7d.a("ro.%s.market.name")});
        }
        return DEVICE_NAME;
    }

    public static String getDeviceRegionMark(Context context) {
        String str;
        if (!TextUtils.isEmpty(REGION)) {
            return REGION;
        }
        if (TextUtils.isEmpty("")) {
            str = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class, String.class}, new Object[]{DynamicAreaHost.USER_PI_REGION, ""});
            String str2 = TAG;
            el3.d(str2, "getDeviceRegionMark in 12.1:" + str);
        } else {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            str = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class, String.class}, new Object[]{DynamicAreaHost.TRACK_OP_REGION, ""});
            String str3 = TAG;
            el3.d(str3, "getDeviceRegionMark in pure:" + str);
        }
        if (TextUtils.isEmpty(str)) {
            str = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class, String.class}, new Object[]{b7d.a("ro.%s.regionmark"), ""});
            String str4 = TAG;
            el3.d(str4, "getDeviceRegionMark in notpure:" + str);
        }
        if (TextUtils.isEmpty(str)) {
            str = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class, String.class}, new Object[]{DynamicAreaHost.USER_OPLUS_REGION, ""});
            String str5 = TAG;
            el3.d(str5, "getDeviceRegionMark in from getPersistRegionPure:" + str);
        }
        if (TextUtils.isEmpty(str)) {
            str = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class, String.class}, new Object[]{b7d.a("persist.sys.%s.region"), ""});
            String str6 = TAG;
            el3.d(str6, "getDeviceRegionMark in getPersistRegionNotPure:" + str);
        }
        if (TextUtils.isEmpty(str)) {
            str = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class, String.class}, new Object[]{"ro.vendor.oplus.aftersale.region", ""});
            String str7 = TAG;
            el3.d(str7, "getDeviceRegionMark in aftersalePure:" + str);
        }
        if (TextUtils.isEmpty(str)) {
            str = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class, String.class}, new Object[]{b7d.a("ro.%s.aftersale.region"), ""});
            String str8 = TAG;
            el3.d(str8, "getDeviceRegionMark in aftersaleNotPure:" + str);
        }
        if (context != null && TextUtils.isEmpty(str)) {
            str = context.getResources().getConfiguration().getLocales().get(0).getCountry();
            String str9 = TAG;
            el3.d(str9, "getDeviceRegionMark in settingsLocale.getCountry():" + str);
        }
        String str10 = "cn";
        if ("OC".equalsIgnoreCase(str)) {
            str = str10;
        }
        if (TextUtils.isEmpty(str)) {
            el3.d(TAG, "getDeviceRegionMark in all not get so use build flavor:".concat(str10));
        } else {
            str10 = str;
        }
        REGION = str10.toLowerCase();
        el3.d(TAG, "getDeviceRegionMark in final rerturn:".concat(str10));
        return REGION;
    }

    public static String getIntegratedAppName(Context context) {
        if (!TextUtils.isEmpty(APP_NAME)) {
            return APP_NAME;
        }
        String string = context.getString(context.getApplicationInfo().labelRes);
        APP_NAME = string;
        return string;
    }

    public static String getIntegratedAppPackagename(Context context) {
        if (!TextUtils.isEmpty(APP_PACKAGE_NAME)) {
            return APP_PACKAGE_NAME;
        }
        String str = context.getApplicationContext().getApplicationInfo().packageName;
        APP_PACKAGE_NAME = str;
        return str;
    }

    public static String getIntegrationAppVersionCode(Context context) {
        if (!TextUtils.isEmpty(APP_VERSION_CODE)) {
            return APP_VERSION_CODE;
        }
        try {
            String valueOf = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).getLongVersionCode());
            APP_VERSION_CODE = valueOf;
            return valueOf;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getIntegrationAppVersionName(Context context) {
        if (!TextUtils.isEmpty(APP_VERSION_NAME)) {
            return APP_VERSION_NAME;
        }
        try {
            String valueOf = String.valueOf(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName);
            APP_VERSION_NAME = valueOf;
            return valueOf;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String getOsOtaVersion() {
        if (!TextUtils.isEmpty(OS_OTA_VERSION)) {
            return OS_OTA_VERSION;
        }
        String str = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class}, new Object[]{"ro.build.version.ota"});
        OS_OTA_VERSION = str;
        return str;
    }

    public static String getOsRomVersion() {
        if (!TextUtils.isEmpty(OS_ROM_VERSION)) {
            return OS_ROM_VERSION;
        }
        if (TextUtils.isEmpty(OS_ROM_VERSION)) {
            OS_ROM_VERSION = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class}, new Object[]{"ro.build.version.oplusrom"});
        }
        if (TextUtils.isEmpty(OS_ROM_VERSION)) {
            OS_ROM_VERSION = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class}, new Object[]{b7d.a("ro.build.version.%srom")});
        }
        return OS_ROM_VERSION;
    }

    public static String getRomDisplayId() {
        if (!TextUtils.isEmpty(ROM_DISPLAY_ID)) {
            return ROM_DISPLAY_ID;
        }
        if (TextUtils.isEmpty(ROM_DISPLAY_ID)) {
            ROM_DISPLAY_ID = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class}, new Object[]{HeaderInfoHelper.RO_BUILD_ID});
        }
        return ROM_DISPLAY_ID;
    }

    public static String getRomDisplayOTA() {
        if (!TextUtils.isEmpty(ROM_DISPLAY_OTA)) {
            return ROM_DISPLAY_OTA;
        }
        if (TextUtils.isEmpty(ROM_DISPLAY_OTA)) {
            ROM_DISPLAY_OTA = (String) tr4.g(PHONE_SYSTEM_PROPERTIES, "get", new Class[]{String.class}, new Object[]{"ro.build.display.ota"});
        }
        return ROM_DISPLAY_OTA;
    }

    private static boolean isAppDisEnable(Context context, String str) {
        boolean z;
        if (!TextUtils.isEmpty(str)) {
            try {
                ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(str, 512);
                if (!applicationInfo.enabled) {
                    z = true;
                    if ((applicationInfo.flags & 1) != 0) {
                        el3.d(TAG, "isAppDisEnable packageName = " + str + ", isAppDisEnable:" + z);
                        return z;
                    }
                }
                z = false;
                el3.d(TAG, "isAppDisEnable packageName = " + str + ", isAppDisEnable:" + z);
                return z;
            } catch (PackageManager.NameNotFoundException unused) {
                el3.b(TAG, "isAppDisEnable packageName = " + str + ",NameNotFoundException");
            }
        }
        return false;
    }

    public static boolean isCN() {
        return true;
    }

    public static boolean isCloudAppDisEnable(Context context) {
        return isAppDisEnable(context, CLOUD_PACKAGE_NAME);
    }

    public static boolean isCloudAppInstall(Context context) {
        try {
            context.getPackageManager().getPackageInfo(CLOUD_PACKAGE_NAME, 1);
            return true;
        } catch (Exception e) {
            s65.a(e, new StringBuilder("isCloudAppInstall getPackageInfo exception:"), TAG);
            return false;
        }
    }

    public static boolean isOsPure() {
        return b7d.b();
    }

    public static boolean isRegionSupport(CloudConfig cloudConfig) {
        if (cloudConfig == null) {
            el3.d(TAG, "config is null, regionSupport false");
            return false;
        } else if (cloudConfig.getCloudSupportRegionList() == null || cloudConfig.getCloudSupportRegionList().isEmpty()) {
            el3.d(TAG, "config list is null, regionSupport false");
            return false;
        } else {
            List<String> cloudSupportRegionList = cloudConfig.getCloudSupportRegionList();
            String deviceRegionMark = getDeviceRegionMark(tsb.b);
            if ("kh".equalsIgnoreCase(deviceRegionMark) || "apc".equalsIgnoreCase(deviceRegionMark)) {
                boolean isCloudAppInstall = isCloudAppInstall(cloudConfig.getApplication());
                String str = TAG;
                el3.d(str, "current region is: " + deviceRegionMark + " and cloud installed: " + isCloudAppInstall);
                return isCloudAppInstall;
            } else if (!cloudSupportRegionList.contains(deviceRegionMark)) {
                return false;
            } else {
                String str2 = TAG;
                el3.d(str2, "regionList contains: " + deviceRegionMark + "   regionSupport true");
                return true;
            }
        }
    }
}
