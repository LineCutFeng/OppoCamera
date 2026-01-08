package com.oplus.aiunit.aikit.base.http.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.heytap.nearx.cloudconfig.DynamicAreaHost;
import com.oplus.aiunit.aikit.base.utils.StdidUtil;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class OdinHeaderTools {
    public static final Companion Companion = new Companion(null);
    private static final String HEADER_AIUNIT_PLG_VERSION = "aiunitpluginversion";
    private static final String HEADER_AIUNIT_VERSION = "aiunitVersion";
    private static final String HEADER_ANDROID_VERSION = "androidVersion";
    private static final String HEADER_BC = "bc";
    private static final String HEADER_CALLING_PKG = "callingPkg";
    private static final String HEADER_COLOR_OS_VERSION = "colorOSVersion";
    private static final String HEADER_DEVICE_ID = "device";
    private static final String HEADER_DUID = "duid";
    private static final String HEADER_ENTER_WAY_1 = "enter_way_1";
    private static final String HEADER_ENV = "env";
    private static final String HEADER_IS_ROOTED = "isRooted";
    private static final String HEADER_LANGUAGE = "language";
    private static final String HEADER_MODEL = "model";
    private static final String HEADER_NETWORK = "network";
    private static final String HEADER_OPERATOR = "operator";
    private static final String HEADER_OTA_VERSION = "otaVersion";
    private static final String HEADER_O_REGION = "ORegion";
    private static final String HEADER_ROM_VERSION = "romVersion";
    private static final String HEADER_SDK_VERSION = "sdkVersion";
    private static final String HEADER_SPECIAL_MODEL = "specialModel";
    private static final String HEADER_TIME_STAMP = "timestamp";
    private static final String HEADER_TRACK_REGION = "trackRegion";
    private static final String HEADER_U_REGION = "uRegion";
    private static final String KEY_ANDROID_VERSION = "ro.build.version.release";
    private static final String KEY_IS_ROOTED = "ro.build.user";
    private static final String KEY_LANGUAGE = "persist.sys.locale";
    private static final String KEY_MODEL = "ro.product.model";
    private static final String KEY_OPERATOR = "gsm.operator.alpha";
    private static final String KEY_OS_VERSION = "ro.build.version.oplusrom";
    private static final String KEY_OTA_VERSION = "ro.build.version.ota";
    private static final String KEY_PIPE_LINE_KEY = "ro.oplus.pipeline_key";
    private static final String KEY_RELEASE_TYPE = "ro.build.release_type";
    private static final String KEY_ROM_VERSION = "ro.build.display.id";
    private static final String KEY_TRACK_REGION = "ro.vendor.oplus.regionmark";
    private static final String TAG = "OdinHeaderTools";
    private String duid = "";
    private final Map<String, String> headerMap = new LinkedHashMap();

    /* loaded from: classes6.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public static /* synthetic */ Map get$default(OdinHeaderTools odinHeaderTools, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return odinHeaderTools.get(str);
    }

    private final Map<String, String> getProp() {
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Result.Companion companion = Result.Companion;
            CountDownLatch countDownLatch = new CountDownLatch(2);
            Process exec = Runtime.getRuntime().exec("getprop");
            ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>(exec, countDownLatch) { // from class: com.oplus.aiunit.aikit.base.http.utils.OdinHeaderTools$getProp$1$1
                public final /* synthetic */ CountDownLatch $locker;
                public final /* synthetic */ Process $process;

                {
                    this.$process = r1;
                    this.$locker = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    new BufferedReader(new InputStreamReader(this.$process.getErrorStream()));
                    this.$locker.countDown();
                }
            }, 31, null);
            ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>(exec, countDownLatch, linkedHashMap) { // from class: com.oplus.aiunit.aikit.base.http.utils.OdinHeaderTools$getProp$1$2
                public final /* synthetic */ CountDownLatch $locker;
                public final /* synthetic */ Map<String, String> $output;
                public final /* synthetic */ Process $process;

                {
                    this.$process = r1;
                    this.$locker = r2;
                    this.$output = r3;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.$process.getInputStream()));
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null || readLine.length() == 0) {
                            this.$locker.countDown();
                            return;
                        } else if (readLine != null) {
                            Map<String, String> map = this.$output;
                            String[] split = StringTools.split(readLine, ": ");
                            if (split.length >= 2) {
                                String str = split[0];
                                String str2 = split[1];
                                Intrinsics.checkNotNull(str);
                                String substring = str.substring(1, str.length() - 1);
                                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                                Intrinsics.checkNotNull(str2);
                                String substring2 = str2.substring(1, str2.length() - 1);
                                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                                map.put(substring, substring2);
                            }
                        }
                    }
                }
            }, 31, null);
            obj = Result.m99constructorimpl(Boolean.valueOf(countDownLatch.await(2, TimeUnit.SECONDS)));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m99constructorimpl(ResultKt.createFailure(th));
        }
        Throwable r2 = Result.m102exceptionOrNullimpl(obj);
        if (r2 != null) {
            r2.printStackTrace();
        }
        if (Result.m106isSuccessimpl(obj)) {
            ((Boolean) obj).booleanValue();
        }
        return linkedHashMap;
    }

    private final String getURegion(Map<String, String> map) {
        String str = map.get(DynamicAreaHost.USER_OPLUS_REGION);
        if (str != null) {
            return str;
        }
        String str2 = map.get("persist.sys.remove.region.apk");
        if (str2 != null) {
            return str2;
        }
        String str3 = map.get(DynamicAreaHost.USER_PI_REGION);
        if (str3 != null) {
            return str3;
        }
        String str4 = map.get("ro.vendor.oplus.regionmark");
        if (str4 != null) {
            return str4;
        }
        return "";
    }

    public static /* synthetic */ void init$default(OdinHeaderTools odinHeaderTools, Context context, String str, String str2, String str3, String str4, boolean z, String str5, int i, Object obj) {
        boolean z2;
        String str6;
        if ((i & 32) != 0) {
            z2 = false;
        } else {
            z2 = z;
        }
        if ((i & 64) != 0) {
            str6 = null;
        } else {
            str6 = str5;
        }
        odinHeaderTools.init(context, str, str2, str3, str4, z2, str6);
    }

    private final void refreshTimeStamp() {
        this.headerMap.put("timestamp", String.valueOf(System.currentTimeMillis()));
    }

    public final Map<String, String> get(String str) {
        Map<String, String> map;
        synchronized (this.headerMap) {
            refreshTimeStamp();
            if (str != null) {
                this.headerMap.put(HEADER_BC, str);
            }
            map = MapsKt.toMap(this.headerMap);
        }
        return map;
    }

    public final String getNetWorkType(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Object systemService = context.getSystemService("connectivity");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            return "noNet";
        }
        int type = activeNetworkInfo.getType();
        if (type == 0) {
            return "mobile_phone";
        }
        if (type != 1) {
            return "";
        }
        return "wifi";
    }

    public final void init(Context context, String str, String str2, String str3, String str4, boolean z, String str5) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, HEADER_AIUNIT_VERSION);
        Intrinsics.checkNotNullParameter(str2, "aiunitPlgVersion");
        Intrinsics.checkNotNullParameter(str3, "appPackageName");
        Intrinsics.checkNotNullParameter(str4, "appTag");
        synchronized (this.headerMap) {
            Map<String, String> prop = getProp();
            this.headerMap.put(HEADER_DUID, StdidUtil.getDuid(context));
            this.headerMap.put(HEADER_SPECIAL_MODEL, z ? "1" : "0");
            Map<String, String> map = this.headerMap;
            String str6 = prop.get(KEY_MODEL);
            if (str6 == null) {
                str6 = "";
            }
            map.put("model", str6);
            Map<String, String> map2 = this.headerMap;
            String str7 = prop.get(KEY_OTA_VERSION);
            if (str7 == null) {
                str7 = "";
            }
            map2.put(HEADER_OTA_VERSION, str7);
            Map<String, String> map3 = this.headerMap;
            String str8 = prop.get(KEY_OS_VERSION);
            if (str8 == null) {
                str8 = "";
            }
            map3.put(HEADER_COLOR_OS_VERSION, str8);
            Map<String, String> map4 = this.headerMap;
            String str9 = prop.get(KEY_ANDROID_VERSION);
            if (str9 == null) {
                str9 = "";
            }
            map4.put(HEADER_SDK_VERSION, str9);
            Map<String, String> map5 = this.headerMap;
            String str10 = prop.get(KEY_ANDROID_VERSION);
            if (str10 == null) {
                str10 = "";
            }
            map5.put(HEADER_ANDROID_VERSION, str10);
            this.headerMap.put("timestamp", String.valueOf(System.currentTimeMillis()));
            this.headerMap.put(HEADER_AIUNIT_VERSION, str);
            this.headerMap.put(HEADER_AIUNIT_PLG_VERSION, str2);
            this.headerMap.put(HEADER_U_REGION, getURegion(prop));
            Map<String, String> map6 = this.headerMap;
            String str11 = prop.get("ro.vendor.oplus.regionmark");
            if (str11 == null) {
                str11 = "";
            }
            map6.put(HEADER_TRACK_REGION, str11);
            Map<String, String> map7 = this.headerMap;
            String str12 = prop.get("ro.build.display.id");
            if (str12 == null) {
                str12 = "";
            }
            map7.put(HEADER_ROM_VERSION, str12);
            Map<String, String> map8 = this.headerMap;
            String languageTags = context.getResources().getConfiguration().getLocales().toLanguageTags();
            Intrinsics.checkNotNullExpressionValue(languageTags, "toLanguageTags(...)");
            map8.put("language", languageTags);
            Map<String, String> map9 = this.headerMap;
            String str13 = prop.get(KEY_IS_ROOTED);
            if (str13 == null) {
                str13 = "";
            }
            map9.put(HEADER_IS_ROOTED, str13);
            Map<String, String> map10 = this.headerMap;
            String str14 = prop.get(KEY_OPERATOR);
            if (str14 == null) {
                str14 = "";
            }
            map10.put(HEADER_OPERATOR, str14);
            this.headerMap.put(HEADER_CALLING_PKG, str3);
            this.headerMap.put(HEADER_NETWORK, getNetWorkType(context));
            Map<String, String> map11 = this.headerMap;
            String country = context.getResources().getConfiguration().locale.getCountry();
            Intrinsics.checkNotNullExpressionValue(country, "getCountry(...)");
            String lowerCase = country.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            map11.put(HEADER_O_REGION, lowerCase);
            this.headerMap.put(HEADER_ENTER_WAY_1, str4);
            if (str5 != null) {
                this.headerMap.put(HEADER_BC, str5);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void isSellMode(boolean z) {
        String str;
        Map<String, String> map = this.headerMap;
        if (z) {
            str = "1";
        } else {
            str = "0";
        }
        map.put(HEADER_SPECIAL_MODEL, str);
    }

    public final void init(OdinHeaderConfig odinHeaderConfig) {
        Intrinsics.checkNotNullParameter(odinHeaderConfig, "config");
        init(odinHeaderConfig.getContext(), odinHeaderConfig.getAiunitVersion(), odinHeaderConfig.getAiunitPlgVersion(), odinHeaderConfig.getAppTag(), odinHeaderConfig.getAppTag(), odinHeaderConfig.isSellMode(), odinHeaderConfig.getBc());
    }
}
