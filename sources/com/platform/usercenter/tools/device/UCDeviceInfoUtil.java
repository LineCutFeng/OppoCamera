package com.platform.usercenter.tools.device;

import android.annotation.TargetApi;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.webkit.ProxyConfig;
import com.coui.appcompat.baseview.util.FoldSettingsHelper;
import com.customer.feedback.sdk.util.HeaderInfoHelper;
import com.heytap.nearx.cloudconfig.AreaHostServiceKt;
import com.oplus.aiunit.vision.wdo;
import com.oplus.deepthinker.sdk.app.aidl.eventfountain.EventType;
import com.oplus.nearx.track.internal.remoteconfig.cloudconfig.entity.EventRuleEntity;
import com.platform.usercenter.BaseApp;
import com.platform.usercenter.basic.provider.UCCommonXor8Provider;
import com.platform.usercenter.basic.provider.UCSystemInfoXor8Provider;
import com.platform.usercenter.tools.ApkInfoHelper;
import com.platform.usercenter.tools.algorithm.XORUtils;
import com.platform.usercenter.tools.datastructure.StringUtil;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.os.SystemPropertyUtils;
import com.platform.usercenter.tools.os.UCOSVersionUtil;
import com.platform.usercenter.tools.os.UCRuntimeEnvironment;
import com.platform.usercenter.tools.os.Version;
import com.platform.usercenter.tools.reflect.Reflect;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.net.SocketException;
import java.net.URLEncoder;
import java.util.Enumeration;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public class UCDeviceInfoUtil {
    public static final String CONTEXT_IS_NULL = "context is null.";
    public static final String DEFAULT_MAC = "0";
    public static final String DEFAULT_NULL = "";
    public static final String DEFAULT_REGION = "CN";
    private static final String IDENTIFIER_NAME = "language_values_exam";
    private static final String IDENTIFIER_PACKAGE = "oplus";
    private static final String IDENTIFIER_TYPE = "string";
    public static final String PROC_CPU_INFO = "/proc/cpuinfo";
    private static final String SYSTEM_PROPERTY = "gxxg&kgeegfWkmf|mz&ei{|mz";
    public static final String TAG = "UCDeviceInfoUtil";
    private static String ipadSerialNo;
    private static String mCacheDeviceId;
    private static String mCacheDeviceName;
    private static String mCacheSerialNum;
    private static String sResolution;

    public static boolean checkBetaEnv(Context context) {
        if (context == null) {
            return false;
        }
        return context.getPackageManager().hasSystemFeature(XORUtils.encrypt(SYSTEM_PROPERTY, 8));
    }

    private static String getAfterSaleRegion() {
        String str = SystemPropertyUtils.get(UCSystemInfoXor8Provider.regionMarkGreenOldSystemName(), "CN");
        if (AreaHostServiceKt.OC.equalsIgnoreCase(str)) {
            return "CN";
        }
        return str;
    }

    @Deprecated
    public static String getAndroidId(Context context) {
        return "";
    }

    public static String getAndroidVersion() {
        try {
            return getFormatString(Build.VERSION.RELEASE);
        } catch (Exception e) {
            UCLogUtil.e("UCDeviceInfoUtil", e);
            return "";
        }
    }

    public static String getBrand() {
        return Build.BRAND;
    }

    public static long getBuildTime() {
        return Build.TIME;
    }

    public static String getCPUInfo() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(SystemPropertyUtils.get("ro.product.cpuinfo", ""));
        if (TextUtils.isEmpty(stringBuffer)) {
            try {
                FileReader fileReader = new FileReader(PROC_CPU_INFO);
                BufferedReader bufferedReader = new BufferedReader(fileReader);
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    } else if (!TextUtils.isEmpty(readLine) && readLine.toLowerCase().contains("hardware")) {
                        stringBuffer.append(readLine.substring(readLine.indexOf(EventType.EventAssociationExtra.JOINT) + 1, readLine.length()).trim());
                    }
                }
                bufferedReader.close();
                fileReader.close();
            } catch (IOException e) {
                UCLogUtil.e("UCDeviceInfoUtil", e);
            }
        }
        return stringBuffer.toString();
    }

    public static String getCPU_ABI() {
        String str = "";
        if (Version.hasL()) {
            for (String str2 : Build.SUPPORTED_ABIS) {
                StringBuilder a2 = wdo.a(str);
                a2.append(str2);
                str = a2.toString();
            }
            return str;
        }
        try {
            return Build.CPU_ABI + Build.CPU_ABI2;
        } catch (Exception e) {
            UCLogUtil.e("UCDeviceInfoUtil", e);
            return str;
        }
    }

    public static String getCpuName2() {
        String str = SystemPropertyUtils.get("ro.product.cpuinfo", "");
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            FileReader fileReader = new FileReader(PROC_CPU_INFO);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            while (true) {
                try {
                    String readLine = bufferedReader.readLine();
                    if (readLine == null) {
                        break;
                    } else if (readLine.contains("Hardware") && (readLine.contains("MSM") || readLine.contains("SDM"))) {
                        Matcher matcher = Pattern.compile("MSM\\s*\\w+").matcher(readLine);
                        if (!matcher.find()) {
                            Matcher matcher2 = Pattern.compile("SDM\\s*\\w+").matcher(readLine);
                            if (matcher2.find()) {
                                str = matcher2.group(0).replaceAll("\\s*", "");
                            }
                        } else {
                            str = matcher.group(0).replaceAll("\\s*", "");
                        }
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            }
            bufferedReader.close();
            fileReader.close();
        } catch (IOException e) {
            UCLogUtil.e("UCDeviceInfoUtil", e);
        }
        return str;
    }

    public static String getCurRegion() {
        String str;
        if (UCOSVersionUtil.getOSVersionCode() >= 22) {
            str = SystemPropertyUtils.get(UCSystemInfoXor8Provider.regionOPlusPropertySystemName(), "");
        } else {
            str = SystemPropertyUtils.get(UCSystemInfoXor8Provider.regionPropertySystemName(), "CN");
        }
        if (AreaHostServiceKt.OC.equalsIgnoreCase(str)) {
            return "CN";
        }
        return str;
    }

    public static int getDPI(Context context) {
        if (context != null) {
            try {
                return context.getResources().getDisplayMetrics().densityDpi;
            } catch (Exception e) {
                UCLogUtil.e("UCDeviceInfoUtil", e);
                return 0;
            }
        } else {
            throw new NullPointerException(CONTEXT_IS_NULL);
        }
    }

    @TargetApi(23)
    @Deprecated
    public static String getDeviceId(Context context) {
        return null;
    }

    public static String getDeviceIdCompat(Context context) {
        if (StringUtil.isEmpty(OpenIDHelper.getGUID())) {
            OpenIDHelper.getOpenIdHeader(context);
        }
        if (!StringUtil.isEmpty(OpenIDHelper.getGUID())) {
            return OpenIDHelper.getGUID();
        }
        if (!StringUtil.isEmpty(OpenIDHelper.getAPID())) {
            return OpenIDHelper.getAPID();
        }
        if (!StringUtil.isEmpty(OpenIDHelper.getAUID())) {
            return OpenIDHelper.getAUID();
        }
        if (!StringUtil.isEmpty(OpenIDHelper.getOUID())) {
            return OpenIDHelper.getOUID();
        }
        return null;
    }

    public static String getDeviceName(Context context) {
        if (!TextUtils.isEmpty(mCacheDeviceName)) {
            return mCacheDeviceName;
        }
        try {
            String subString = StringUtil.subString((String) Reflect.on(UCSystemInfoXor8Provider.clazzColorSysBuild()).call("getDeviceName", context).get(), 100);
            mCacheDeviceName = subString;
            return subString;
        } catch (Exception e) {
            UCLogUtil.e("UCDeviceInfoUtil", e);
            return "";
        }
    }

    public static String getDisplay() {
        return Build.DISPLAY;
    }

    public static String getFingerPrint() {
        return Build.FINGERPRINT;
    }

    public static String getFoldMode(Context context) {
        String str;
        try {
            str = Settings.Global.getString(context.getContentResolver(), FoldSettingsHelper.SYSTEM_FOLDING_MODE_KEY);
        } catch (Exception e) {
            UCLogUtil.e("UCDeviceInfoUtil", e);
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static String getFormatString(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (str.length() > 15) {
            str = str.substring(0, 15);
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (Exception e) {
            UCLogUtil.e("UCDeviceInfoUtil", e);
            return "";
        }
    }

    @Deprecated
    public static String getInternalMacAddress(Context context) {
        return "";
    }

    public static String getIpAddress(Context context) {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                Enumeration<InetAddress> inetAddresses = networkInterfaces.nextElement().getInetAddresses();
                while (inetAddresses.hasMoreElements()) {
                    InetAddress nextElement = inetAddresses.nextElement();
                    if ((nextElement instanceof Inet4Address) && !nextElement.isLoopbackAddress()) {
                        return nextElement.getHostAddress();
                    }
                }
            }
            return "";
        } catch (SocketException e) {
            UCLogUtil.e("UCDeviceInfoUtil", e);
            return "";
        }
    }

    public static String getLanguage() {
        return Locale.getDefault().getLanguage();
    }

    public static String getLanguageTag() {
        String str;
        if (UCRuntimeEnvironment.sIsExp) {
            str = "en-US";
        } else {
            str = "zh-CN";
        }
        if (Version.hasL()) {
            if (UCOSVersionUtil.getOSVersionCode() >= 24) {
                Context context = BaseApp.mContext;
                if (context != null) {
                    try {
                        int identifier = context.getResources().getIdentifier(IDENTIFIER_NAME, "string", IDENTIFIER_PACKAGE);
                        if (identifier != -1) {
                            str = BaseApp.mContext.getResources().getString(identifier);
                        }
                    } catch (Exception e) {
                        UCLogUtil.e("UCDeviceInfoUtil", e);
                    }
                } else {
                    throw new NullPointerException(CONTEXT_IS_NULL);
                }
            } else {
                String languageTag = Locale.getDefault().toLanguageTag();
                if ("id-ID".equalsIgnoreCase(languageTag)) {
                    str = "in-ID";
                } else {
                    Locale forLanguageTag = Locale.forLanguageTag(languageTag);
                    str = forLanguageTag.getLanguage() + "-" + forLanguageTag.getCountry();
                }
            }
        }
        UCLogUtil.e("UCDeviceInfoUtil", "languageTag:" + str);
        return str;
    }

    public static String getLocale(Context context) {
        if (context != null) {
            try {
                return context.getResources().getConfiguration().locale.toString();
            } catch (Exception unused) {
                return "";
            }
        } else {
            throw new NullPointerException(CONTEXT_IS_NULL);
        }
    }

    @Deprecated
    public static String getMacAddress(Context context) {
        return "";
    }

    public static String getManufacture() {
        try {
            return getFormatString(Build.MANUFACTURER);
        } catch (Exception e) {
            UCLogUtil.e("UCDeviceInfoUtil", e);
            return "";
        }
    }

    public static String getManufactureBySystemInfo() {
        try {
            String str = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str)) {
                String str2 = Build.BRAND;
                if (str2.toLowerCase().equals(UCCommonXor8Provider.getBrandGreen())) {
                    return str2;
                }
                if (!str.equalsIgnoreCase("unknown")) {
                    return str;
                }
            }
            return "0";
        } catch (Exception e) {
            UCLogUtil.e("UCDeviceInfoUtil", e);
            return "0";
        }
    }

    public static String getManufacturer() {
        return Build.MANUFACTURER;
    }

    public static String getMarketName() {
        String str;
        if (Version.hasR()) {
            str = SystemPropertyUtils.get(UCSystemInfoXor8Provider.marketNameAfterOplusSystemName(), "");
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = SystemPropertyUtils.get(UCSystemInfoXor8Provider.marketNameBeforOplusSystemName(), "");
        }
        return StringUtil.subString(str, 100);
    }

    private static long getMemoryInfo(File file, Context context) {
        if (context != null) {
            StatFs statFs = new StatFs(file.getPath());
            long blockSize = (long) statFs.getBlockSize();
            statFs.getAvailableBlocks();
            return ((long) statFs.getBlockCount()) * blockSize;
        }
        throw new NullPointerException(CONTEXT_IS_NULL);
    }

    public static String getModel() {
        return Build.MODEL;
    }

    public static String getNetworkName(Context context) {
        if (context != null) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                return "";
            }
            if (activeNetworkInfo.getType() == 1) {
                return EventRuleEntity.ACCEPT_NET_WIFI;
            }
            if (activeNetworkInfo.getType() != 0) {
                return "";
            }
            switch (activeNetworkInfo.getSubtype()) {
                case 1:
                case 2:
                case 4:
                case 7:
                case 11:
                case 16:
                    return "2G";
                case 3:
                case 5:
                case 6:
                case 8:
                case 9:
                case 10:
                case 12:
                case 14:
                case 15:
                case 17:
                    return "3G";
                case 13:
                case 18:
                case 19:
                    return EventRuleEntity.ACCEPT_NET_4G;
                case 20:
                    return EventRuleEntity.ACCEPT_NET_5G;
                default:
                    return "Mobile";
            }
        } else {
            throw new NullPointerException(CONTEXT_IS_NULL);
        }
    }

    @Deprecated
    public static String getOSIMEI(Context context) {
        return null;
    }

    @Deprecated
    public static String getOperators(Context context) {
        return "";
    }

    public static String getOsVersion() {
        return UCOSVersionUtil.getOsVersion();
    }

    public static String getOsVersionRelease() {
        return Build.VERSION.RELEASE;
    }

    public static String getOsVersionSDK() {
        return String.valueOf(Build.VERSION.SDK_INT);
    }

    @Deprecated
    private static String getPhoneSerial() {
        return null;
    }

    public static long getRamMemoryTotalSize(Context context) {
        long j = 0;
        try {
            FileReader fileReader = new FileReader("/proc/meminfo");
            BufferedReader bufferedReader = new BufferedReader(fileReader, 8192);
            String readLine = bufferedReader.readLine();
            String[] split = readLine.split("\\s+");
            for (String str : split) {
                UCLogUtil.i(readLine, str + "\t");
            }
            j = Long.valueOf(split[1]).longValue() * 1024;
            bufferedReader.close();
            fileReader.close();
        } catch (IOException e) {
            UCLogUtil.e("UCDeviceInfoUtil", e);
        }
        return j;
    }

    public static String getRegionMark() {
        String str = SystemPropertyUtils.get(UCSystemInfoXor8Provider.regionMarkGreenSystemName(), "CN");
        if (TextUtils.isEmpty(str)) {
            return getAfterSaleRegion();
        }
        if (AreaHostServiceKt.OC.equalsIgnoreCase(str)) {
            return "CN";
        }
        return str;
    }

    public static String getResolution(Context context) {
        if (context != null) {
            if (sResolution == null) {
                DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
                sResolution = displayMetrics.widthPixels + ProxyConfig.MATCH_ALL_SCHEMES + displayMetrics.heightPixels;
            }
            return sResolution;
        }
        throw new NullPointerException(CONTEXT_IS_NULL);
    }

    public static String getRomBuildDisplay() {
        String str = SystemPropertyUtils.get("ro.build.time.fix", "");
        if (TextUtils.isEmpty(str)) {
            str = SystemPropertyUtils.get("sys.build.display.full_id", "");
        }
        if (TextUtils.isEmpty(str)) {
            str = SystemPropertyUtils.get(HeaderInfoHelper.RO_BUILD_ID, "");
        }
        if (TextUtils.isEmpty(str)) {
            str = SystemPropertyUtils.get(HeaderInfoHelper.RO_BUILD_ID, "");
        }
        if (TextUtils.isEmpty(str)) {
            return Build.DISPLAY;
        }
        return str;
    }

    public static String getRomBuildOtaVersion() {
        return SystemPropertyUtils.get(UCSystemInfoXor8Provider.buildOtaVersionSystemName(), "");
    }

    public static long getRomMemoryTotalSize(Context context) {
        if (context != null) {
            try {
                return getMemoryInfo(Environment.getDataDirectory(), context);
            } catch (Exception e) {
                UCLogUtil.e("UCDeviceInfoUtil", e);
                return 0;
            }
        } else {
            throw new NullPointerException(CONTEXT_IS_NULL);
        }
    }

    public static String getRomProductName() {
        return SystemPropertyUtils.get(UCSystemInfoXor8Provider.productNameSystemName(), "");
    }

    @Deprecated
    public static String getSerialNum() {
        return "";
    }

    @Deprecated
    public static String getSerialNumber() {
        return "";
    }

    @Deprecated
    public static String getSimMCC(Context context) {
        return "";
    }

    @Deprecated
    public static String getSimMNC(Context context) {
        return "";
    }

    public static String getValueEncoded(String str) {
        if (str == null) {
            return "0";
        }
        String replace = str.replace("\n", "");
        int length = replace.length();
        for (int i = 0; i < length; i++) {
            char charAt = replace.charAt(i);
            if (charAt <= 31 || charAt >= 127) {
                try {
                    return URLEncoder.encode(replace, "UTF-8");
                } catch (UnsupportedEncodingException e) {
                    UCLogUtil.e("UCDeviceInfoUtil", e);
                }
            }
        }
        return replace;
    }

    @Deprecated
    public static String getWifiSSID(Context context) {
        return "";
    }

    public static boolean hasNfcFeature(Context context) {
        if (!Version.hasO() || !context.getPackageManager().hasSystemFeature("android.hardware.nfc")) {
            return false;
        }
        return true;
    }

    public static boolean isGrantTelephone(Context context) {
        if ((!Version.hasM() || context.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0) && ApkInfoHelper.hasAccountOrOwn(context)) {
            return true;
        }
        return false;
    }

    public static boolean isLargeScreenDevice(Context context) {
        if (!Version.hasR()) {
            return false;
        }
        if (!context.getPackageManager().hasSystemFeature("oplus.feature.largescreen") && !oplusHasFeature("oplus.hardware.type.tablet") && !oplusHasFeature("oplus.hardware.type.fold")) {
            return false;
        }
        return true;
    }

    public static boolean isOrange() {
        String brandOrange = UCCommonXor8Provider.getBrandOrange();
        if (brandOrange.equalsIgnoreCase(Build.BRAND) || brandOrange.equalsIgnoreCase(SystemPropertyUtils.get("ro.product.brand.sub", UCCommonXor8Provider.getBrandGreen()))) {
            return true;
        }
        return false;
    }

    public static boolean isRed(Context context) {
        String brandRed = UCCommonXor8Provider.getBrandRed();
        if (!context.getPackageManager().hasSystemFeature(UCSystemInfoXor8Provider.getPropertyFeatureRedXor8())) {
            String str = Build.BRAND;
            if (!brandRed.equalsIgnoreCase(str) && !"Kepler".equalsIgnoreCase(str)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isRoot() {
        try {
            if (!new File("/system/bin/su").exists()) {
                if (!new File("/system/xbin/su").exists()) {
                    return false;
                }
            }
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean isSellmode(Context context) {
        if (context == null) {
            return false;
        }
        return context.getApplicationContext().getPackageManager().hasSystemFeature(UCSystemInfoXor8Provider.getPropertySpecialversionSellmodeXor8());
    }

    public static boolean oplusHasFeature(String str) {
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Method method = cls.getMethod("getInstance", new Class[0]);
            method.setAccessible(true);
            Object invoke = method.invoke(cls, new Object[0]);
            Method method2 = cls.getMethod("hasFeature", String.class);
            method2.setAccessible(true);
            return ((Boolean) method2.invoke(cls.cast(invoke), str)).booleanValue();
        } catch (Exception e) {
            UCLogUtil.e("UCDeviceInfoUtil", e);
            return false;
        }
    }
}
