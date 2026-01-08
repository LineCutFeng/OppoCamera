package com.oplus.aiunit.tools.odinheader;

import android.content.Context;
import com.heytap.nearx.cloudconfig.DynamicAreaHost;
import com.oplus.aiunit.vision.s8l;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.concurrent.ThreadsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: OdinHeaderTools.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u001e\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040%2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004J\u0010\u0010'\u001a\u00020\u00042\u0006\u0010(\u001a\u00020)H\u0002J\u0014\u0010*\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040%H\u0002J\u001c\u0010+\u001a\u00020\u00042\u0012\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040%H\u0002J<\u0010-\u001a\u00020.2\u0006\u0010(\u001a\u00020)2\u0006\u0010/\u001a\u00020\u00042\u0006\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00020\u00042\b\b\u0002\u00102\u001a\u0002032\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u0004J\u000e\u00102\u001a\u00020.2\u0006\u00102\u001a\u000203J\b\u00104\u001a\u00020.H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040#X\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/oplus/aiunit/tools/odinheader/OdinHeaderTools;", "", "()V", "HEADER_AIUNIT_PLG_VERSION", "", "HEADER_AIUNIT_VERSION", "HEADER_ANDROID_VERSION", "HEADER_BC", "HEADER_CALLING_PKG", "HEADER_COLOR_OS_VERSION", "HEADER_DUID", "HEADER_IS_ROOTED", "HEADER_LANGUAGE", "HEADER_MODEL", "HEADER_OPERATOR", "HEADER_OTA_VERSION", "HEADER_ROM_VERSION", "HEADER_SDK_VERSION", "HEADER_SPECIAL_MODEL", "HEADER_TIME_STAMP", "HEADER_TRACK_REGION", "HEADER_U_REGION", "KEY_ANDROID_VERSION", "KEY_IS_ROOTED", "KEY_LANGUAGE", "KEY_MODEL", "KEY_OPERATOR", "KEY_OS_VERSION", "KEY_OTA_VERSION", "KEY_PIPE_LINE_KEY", "KEY_RELEASE_TYPE", "KEY_ROM_VERSION", "KEY_TRACK_REGION", OdinHeaderTools.HEADER_DUID, "headerMap", "", "get", "", OdinHeaderTools.HEADER_BC, "getDUID", "context", "Landroid/content/Context;", "getProp", "getURegion", "prop", "init", "", OdinHeaderTools.HEADER_AIUNIT_VERSION, OdinHeaderTools.HEADER_AIUNIT_PLG_VERSION, "appPackageName", "isSellMode", "", "refreshTimeStamp", "OdinHeader_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class OdinHeaderTools {
    private static final String HEADER_AIUNIT_PLG_VERSION;
    private static final String HEADER_AIUNIT_VERSION;
    private static final String HEADER_ANDROID_VERSION;
    private static final String HEADER_BC;
    private static final String HEADER_CALLING_PKG;
    private static final String HEADER_COLOR_OS_VERSION;
    private static final String HEADER_DUID;
    private static final String HEADER_IS_ROOTED;
    private static final String HEADER_LANGUAGE;
    private static final String HEADER_MODEL;
    private static final String HEADER_OPERATOR;
    private static final String HEADER_OTA_VERSION;
    private static final String HEADER_ROM_VERSION;
    private static final String HEADER_SDK_VERSION;
    private static final String HEADER_SPECIAL_MODEL;
    private static final String HEADER_TIME_STAMP;
    private static final String HEADER_TRACK_REGION;
    private static final String HEADER_U_REGION;
    private static final String KEY_ANDROID_VERSION;
    private static final String KEY_IS_ROOTED;
    private static final String KEY_LANGUAGE;
    private static final String KEY_MODEL;
    private static final String KEY_OPERATOR;
    private static final String KEY_OS_VERSION;
    private static final String KEY_OTA_VERSION;
    private static final String KEY_PIPE_LINE_KEY;
    private static final String KEY_RELEASE_TYPE;
    private static final String KEY_ROM_VERSION;
    private static final String KEY_TRACK_REGION;
    public static final OdinHeaderTools INSTANCE = new OdinHeaderTools();
    private static String duid = "";
    private static final Map<String, String> headerMap = new LinkedHashMap();

    private OdinHeaderTools() {
    }

    public static /* synthetic */ Map get$default(OdinHeaderTools odinHeaderTools, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        return odinHeaderTools.get(str);
    }

    private final String getDUID(Context context) {
        boolean z = true;
        CountDownLatch countDownLatch = new CountDownLatch(1);
        synchronized (duid) {
            if (duid.length() <= 0) {
                z = false;
            }
            if (z) {
                return duid;
            }
            ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>(countDownLatch, context) { // from class: com.oplus.aiunit.tools.odinheader.OdinHeaderTools$getDUID$1$1
                final /* synthetic */ Context $context;
                final /* synthetic */ CountDownLatch $locker;

                {
                    this.$locker = r1;
                    this.$context = r2;
                }

                @Override // kotlin.jvm.functions.Function0
                public final void invoke() {
                    Object obj;
                    OdinHeaderTools odinHeaderTools = OdinHeaderTools.INSTANCE;
                    try {
                        Result.Companion companion = Result.Companion;
                        String str = s8l.b(4).c;
                        if (str == null) {
                            str = "";
                        } else {
                            Intrinsics.checkNotNull(str);
                        }
                        OdinHeaderTools.duid = str;
                        obj = Result.m99constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        Result.Companion companion2 = Result.Companion;
                        obj = Result.m99constructorimpl(ResultKt.createFailure(th));
                    }
                    Throwable r1 = Result.m102exceptionOrNullimpl(obj);
                    if (r1 != null) {
                        r1.printStackTrace();
                    }
                    if (Result.m106isSuccessimpl(obj)) {
                        Unit unit = (Unit) obj;
                    }
                    this.$locker.countDown();
                }
            }, 31, null);
            countDownLatch.await(2, TimeUnit.SECONDS);
            return duid;
        }
    }

    private final Map<String, String> getProp() {
        Object obj;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        try {
            Result.Companion companion = Result.Companion;
            CountDownLatch countDownLatch = new CountDownLatch(2);
            Process exec = Runtime.getRuntime().exec("getprop");
            ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>(exec, countDownLatch) { // from class: com.oplus.aiunit.tools.odinheader.OdinHeaderTools$getProp$1$1
                final /* synthetic */ CountDownLatch $locker;
                final /* synthetic */ Process $process;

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
            ThreadsKt.thread$default(false, false, null, null, 0, new Function0<Unit>(exec, countDownLatch, linkedHashMap) { // from class: com.oplus.aiunit.tools.odinheader.OdinHeaderTools$getProp$1$2
                final /* synthetic */ CountDownLatch $locker;
                final /* synthetic */ Map<String, String> $output;
                final /* synthetic */ Process $process;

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
                            List list = StringsKt__StringsKt.split$default(readLine, new String[]{": "}, false, 0, 6, (Object) null);
                            if (list.size() >= 2) {
                                String str = (String) list.get(0);
                                String str2 = (String) list.get(1);
                                String substring = str.substring(1, str.length() - 1);
                                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String…ing(startIndex, endIndex)");
                                String substring2 = str2.substring(1, str2.length() - 1);
                                Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String…ing(startIndex, endIndex)");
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

    public static /* synthetic */ void init$default(OdinHeaderTools odinHeaderTools, Context context, String str, String str2, String str3, boolean z, String str4, int i, Object obj) {
        if ((i & 16) != 0) {
            z = false;
        }
        if ((i & 32) != 0) {
            str4 = null;
        }
        odinHeaderTools.init(context, str, str2, str3, z, str4);
    }

    private final void refreshTimeStamp() {
        headerMap.put("timestamp", String.valueOf(System.currentTimeMillis()));
    }

    public final Map<String, String> get(String str) {
        Map<String, String> map = headerMap;
        synchronized (map) {
            INSTANCE.refreshTimeStamp();
            if (str != null) {
                map.put(HEADER_BC, str);
            }
        }
        return map;
    }

    public final void init(Context context, String str, String str2, String str3, boolean z, String str4) {
        String str5;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, HEADER_AIUNIT_VERSION);
        Intrinsics.checkNotNullParameter(str2, HEADER_AIUNIT_PLG_VERSION);
        Intrinsics.checkNotNullParameter(str3, "appPackageName");
        Map<String, String> map = headerMap;
        synchronized (map) {
            OdinHeaderTools odinHeaderTools = INSTANCE;
            Map<String, String> prop = odinHeaderTools.getProp();
            map.put(HEADER_DUID, odinHeaderTools.getDUID(context));
            if (z) {
                str5 = "1";
            } else {
                str5 = "0";
            }
            map.put(HEADER_SPECIAL_MODEL, str5);
            String str6 = prop.get(KEY_MODEL);
            if (str6 == null) {
                str6 = "";
            }
            map.put("model", str6);
            String str7 = prop.get(KEY_OTA_VERSION);
            if (str7 == null) {
                str7 = "";
            }
            map.put(HEADER_OTA_VERSION, str7);
            String str8 = prop.get(KEY_OS_VERSION);
            if (str8 == null) {
                str8 = "";
            }
            map.put(HEADER_COLOR_OS_VERSION, str8);
            String str9 = prop.get(KEY_ANDROID_VERSION);
            if (str9 == null) {
                str9 = "";
            }
            map.put(HEADER_SDK_VERSION, str9);
            String str10 = prop.get(KEY_ANDROID_VERSION);
            if (str10 == null) {
                str10 = "";
            }
            map.put(HEADER_ANDROID_VERSION, str10);
            map.put("timestamp", String.valueOf(System.currentTimeMillis()));
            map.put(HEADER_AIUNIT_VERSION, str);
            map.put(HEADER_AIUNIT_PLG_VERSION, str2);
            map.put(HEADER_U_REGION, odinHeaderTools.getURegion(prop));
            String str11 = prop.get("ro.vendor.oplus.regionmark");
            if (str11 == null) {
                str11 = "";
            }
            map.put(HEADER_TRACK_REGION, str11);
            String str12 = prop.get("ro.build.display.id");
            if (str12 == null) {
                str12 = "";
            }
            map.put(HEADER_ROM_VERSION, str12);
            String str13 = prop.get(KEY_LANGUAGE);
            if (str13 == null) {
                str13 = "";
            }
            map.put("language", str13);
            String str14 = prop.get(KEY_IS_ROOTED);
            if (str14 == null) {
                str14 = "";
            }
            map.put(HEADER_IS_ROOTED, str14);
            String str15 = prop.get(KEY_OPERATOR);
            if (str15 == null) {
                str15 = "";
            }
            map.put(HEADER_OPERATOR, str15);
            map.put(HEADER_CALLING_PKG, str3);
            if (str4 != null) {
                map.put(HEADER_BC, str4);
                Unit unit = Unit.INSTANCE;
            }
        }
    }

    public final void isSellMode(boolean z) {
        String str;
        Map<String, String> map = headerMap;
        if (z) {
            str = "1";
        } else {
            str = "0";
        }
        map.put(HEADER_SPECIAL_MODEL, str);
    }
}
