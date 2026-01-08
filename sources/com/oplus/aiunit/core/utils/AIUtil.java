package com.oplus.aiunit.core.utils;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import com.oplus.aiunit.core.data.ConfigKt;
import com.oplus.aiunit.eraser.data.RequestParamConstant;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010\u001f\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010 \u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0018\u0010!\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0004H\u0007J \u0010!\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0007J\u0010\u0010$\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0018\u0010%\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0004H\u0007J\u0010\u0010&\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010'\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010(\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0007J\u0018\u0010*\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0004H\u0007J\u0018\u0010+\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0004H\u0007J\u0018\u0010,\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0004H\u0007J\u0018\u0010-\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\u0004H\u0007J\u0010\u0010.\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001eH\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eXT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R&\u0010\u0010\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00120\u0011X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0004\n\u0002\u0010\u0016R\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0004\n\u0002\u0010\u0019R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/oplus/aiunit/core/utils/AIUtil;", "", "()V", "HARD_WARE_BITMAP_SUPPORT_META_KEY", "", "META_KEY_DOWNLOAD_ENABLE", "META_KEY_DOWNLOAD_GROUP", "META_KEY_LLM_SUPPORT", "META_KEY_LOCAL_LLM_SETTINGS_UI", "META_KEY_SETTINGS_UI", "OCRSERVICE_SUPPORT_META_KEY", "PROTOCOL_META_KEY", "TAG", "TIMEOUT_CACHE_METADATA", "", RequestParamConstant.PARAM_KEY_APP_VERSION, "cacheMetaDataMap", "Ljava/util/concurrent/ConcurrentMap;", "Lkotlin/Pair;", "", "Landroid/os/Bundle;", "coreSdkVersion", "Ljava/lang/Integer;", "metaDownloadEnable", "", "Ljava/lang/Boolean;", "metaDownloadGroup", "packageMetaData", "getCoreSdkVersion", "context", "Landroid/content/Context;", "getDownloadEnable", "getDownloadGroup", "getMetaData", "key", "pkgName", "getMyAppVersion", "getVersionCode", "hasAccessNetworkStatePermission", "hasInternetPermission", "isHardwareBitmapSupported", "isInternetValidated", "isLLMMetaSupported", "isLocalLLMSettingsUISupported", "isMetaAIUnitSupported", "isSettingsUISupported", "isWifiValidated", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAIUtil.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIUtil.kt\ncom/oplus/aiunit/core/utils/AIUtil\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,214:1\n1#2:215\n*E\n"})
/* loaded from: classes6.dex */
public final class AIUtil {
    private static final String HARD_WARE_BITMAP_SUPPORT_META_KEY = "supportHardwareBitmap";
    public static final String META_KEY_DOWNLOAD_ENABLE = "aiunit_download_enable";
    public static final String META_KEY_DOWNLOAD_GROUP = "aiunit_download_group";
    private static final String META_KEY_LLM_SUPPORT = "com.oplus.aiunit.large.model";
    private static final String META_KEY_LOCAL_LLM_SETTINGS_UI = "ai::meta::enable_local_llm_settings_ui";
    private static final String META_KEY_SETTINGS_UI = "ai::meta::enable_settings_ui";
    private static final String OCRSERVICE_SUPPORT_META_KEY = "supportAIUnitAndOcrService";
    private static final String PROTOCOL_META_KEY = "protocol_version_codes";
    private static final String TAG = "AIUtil";
    private static final int TIMEOUT_CACHE_METADATA = 300000;
    private static int appVersion;
    private static Integer coreSdkVersion;
    private static Boolean metaDownloadEnable;
    private static String metaDownloadGroup;
    private static Bundle packageMetaData;
    public static final AIUtil INSTANCE = new AIUtil();
    private static final ConcurrentMap<String, Pair<Long, Bundle>> cacheMetaDataMap = new ConcurrentHashMap();

    private AIUtil() {
    }

    @JvmStatic
    public static final int getCoreSdkVersion(Context context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Integer num = coreSdkVersion;
        if (num != null) {
            return num.intValue();
        }
        Integer intOrNull = StringsKt.toIntOrNull(getMetaData(context, PROTOCOL_META_KEY));
        if (intOrNull != null) {
            i = intOrNull.intValue();
        } else {
            i = 0;
        }
        coreSdkVersion = Integer.valueOf(i);
        return i;
    }

    @JvmStatic
    public static final boolean getDownloadEnable(Context context) {
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Boolean bool = metaDownloadEnable;
        if (bool != null) {
            return bool.booleanValue();
        }
        Boolean booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(getMetaData(context, META_KEY_DOWNLOAD_ENABLE));
        if (booleanStrictOrNull != null) {
            z = booleanStrictOrNull.booleanValue();
        } else {
            z = false;
        }
        metaDownloadEnable = Boolean.valueOf(z);
        return z;
    }

    @JvmStatic
    public static final String getDownloadGroup(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String str = metaDownloadGroup;
        if (str != null) {
            return str;
        }
        String metaData = getMetaData(context, META_KEY_DOWNLOAD_GROUP);
        metaDownloadGroup = metaData;
        return metaData;
    }

    @JvmStatic
    public static final String getMetaData(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "key");
        Bundle bundle = packageMetaData;
        if (bundle != null) {
            return String.valueOf(bundle.get(str));
        }
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128);
        Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
        Bundle bundle2 = applicationInfo.metaData;
        if (bundle2 == null) {
            return "";
        }
        packageMetaData = bundle2;
        return String.valueOf(bundle2.get(str));
    }

    @JvmStatic
    public static final int getMyAppVersion(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = appVersion;
        if (i > 0) {
            return i;
        }
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        int versionCode = getVersionCode(context, packageName);
        appVersion = versionCode;
        return versionCode;
    }

    @JvmStatic
    public static final int getVersionCode(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "pkgName");
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            return packageManager.getPackageInfo(str, 0).versionCode;
        } catch (PackageManager.NameNotFoundException unused) {
            return -1;
        }
    }

    @JvmStatic
    public static final boolean hasAccessNetworkStatePermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.checkSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean hasInternetPermission(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.checkSelfPermission("android.permission.INTERNET") == 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isHardwareBitmapSupported(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Boolean.parseBoolean(getMetaData(context, "com.oplus.aiunit", HARD_WARE_BITMAP_SUPPORT_META_KEY)) || Boolean.parseBoolean(getMetaData(context, ConfigKt.OCRSERVICE_PACKAGE_NAME, HARD_WARE_BITMAP_SUPPORT_META_KEY))) {
            return true;
        }
        return false;
    }

    @JvmStatic
    @SuppressLint({"MissingPermission"})
    public static final boolean isInternetValidated(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null || !networkCapabilities.hasCapability(12)) {
                return false;
            }
            if (networkCapabilities.hasCapability(16)) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            AILog.e(TAG, "isInternetValidated check err. " + th);
            return false;
        }
    }

    @JvmStatic
    public static final boolean isLLMMetaSupported(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "pkgName");
        Boolean booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(getMetaData(context, str, META_KEY_LLM_SUPPORT));
        if (booleanStrictOrNull != null) {
            return booleanStrictOrNull.booleanValue();
        }
        return false;
    }

    @JvmStatic
    public static final boolean isLocalLLMSettingsUISupported(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "pkgName");
        Boolean booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(getMetaData(context, str, META_KEY_LOCAL_LLM_SETTINGS_UI));
        if (booleanStrictOrNull != null) {
            return booleanStrictOrNull.booleanValue();
        }
        return false;
    }

    @JvmStatic
    public static final boolean isMetaAIUnitSupported(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "pkgName");
        return Boolean.parseBoolean(getMetaData(context, str, OCRSERVICE_SUPPORT_META_KEY));
    }

    @JvmStatic
    public static final boolean isSettingsUISupported(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "pkgName");
        Boolean booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(getMetaData(context, str, META_KEY_SETTINGS_UI));
        if (booleanStrictOrNull != null) {
            return booleanStrictOrNull.booleanValue();
        }
        return false;
    }

    @JvmStatic
    @SuppressLint({"MissingPermission"})
    public static final boolean isWifiValidated(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Object systemService = context.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            ConnectivityManager connectivityManager = (ConnectivityManager) systemService;
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
            if (networkCapabilities == null || !networkCapabilities.hasTransport(1) || !networkCapabilities.hasCapability(12)) {
                return false;
            }
            if (networkCapabilities.hasCapability(16)) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            AILog.e(TAG, "isWifiValidated check err. " + th);
            return false;
        }
    }

    @JvmStatic
    public static final String getMetaData(Context context, String str, String str2) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "pkgName");
        Intrinsics.checkNotNullParameter(str2, "key");
        long currentTimeMillis = System.currentTimeMillis();
        ConcurrentMap<String, Pair<Long, Bundle>> concurrentMap = cacheMetaDataMap;
        Pair<Long, Bundle> pair = concurrentMap.get(str);
        if (pair != null) {
            if (!(currentTimeMillis - pair.getFirst().longValue() < 300000)) {
                pair = null;
            }
            if (pair != null) {
                return String.valueOf(pair.getSecond().get(str2));
            }
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
            ApplicationInfo applicationInfo = packageManager.getApplicationInfo(str, 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
            Bundle bundle = applicationInfo.metaData;
            if (bundle == null) {
                return "";
            }
            concurrentMap.put(str, new Pair<>(Long.valueOf(currentTimeMillis), bundle));
            return String.valueOf(bundle.get(str2));
        } catch (PackageManager.NameNotFoundException unused) {
            return "";
        }
    }
}
