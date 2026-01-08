package com.oplus.aiunit.vision;

import android.content.ContentResolver;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.provider.Settings;
import com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold;
import com.oplus.gallery.framework.app.GalleryApplication;
import com.videoeditor.requestconverter.utils.TextUtil;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: GalleryScanMonitor.kt */
@SourceDebugExtension({"SMAP\nGalleryScanMonitor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GalleryScanMonitor.kt\ncom/oplus/gallery/framework/abilities/scan/manager/GalleryScanMonitor\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 3 GalleryApplication.kt\ncom/oplus/gallery/framework/app/GalleryApplication\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1045:1\n13309#2,2:1046\n81#3:1048\n1#4:1049\n*S KotlinDebug\n*F\n+ 1 GalleryScanMonitor.kt\ncom/oplus/gallery/framework/abilities/scan/manager/GalleryScanMonitor\n*L\n450#1:1046,2\n456#1:1048\n*E\n"})
/* loaded from: classes9.dex */
public final class an8 {

    /* renamed from: a  reason: collision with root package name */
    public static long f2001a;
    public static long b;
    public static float c;
    public static float d;
    public static long e;
    public static final String[] f = {"face_scan_count_24h", "label_scan_count_24h", "memories_scan_count_24h", "ocr_scan_count_24h_key", "senior_select_scan_count_24h", "auto_crop_scan_count_24h", "pet_scan_count_24h", "study_scan_count_24h"};
    public static final AtomicBoolean g = new AtomicBoolean(false);
    public static zm8 h;

    /* compiled from: GalleryScanMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isAllowStartScan, isBatteryAllowStart is false";
        }
    }

    /* compiled from: GalleryScanMonitor.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<String> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return "isAllowStartScan, isCurrentBatteryAllowStartScan is false";
        }
    }

    @JvmStatic
    public static final boolean a(Context context) {
        if (s(context)) {
            return true;
        }
        int i = at8.f2072a;
        if (!r8j.b(context, null, "pref_face_scan_went_well_key", true) || !r8j.b(context, null, "pref_label_scan_went_well_key", true)) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void b(Context context) {
        boolean z = false;
        AtomicBoolean atomicBoolean = g;
        if (context == null || context.getContentResolver() == null) {
            atomicBoolean.compareAndSet(true, false);
            kg8.G(3, "GalleryScan.GalleryScanMonitor", "Deep sleep status changed to false, context is null or contentResolver is null");
            return;
        }
        long j = Settings.Global.getLong(context.getContentResolver(), "deep_sleep_enter_ts", 0);
        if (j > 0) {
            z = true;
        }
        kg8.G(3, "GalleryScan.GalleryScanMonitor", "Deep sleep status changed from " + atomicBoolean.getAndSet(z) + " to " + atomicBoolean + ", timestamp: " + j);
    }

    @JvmStatic
    public static final int c() {
        Integer num;
        int i;
        int i2;
        Object e2 = e("int_24h_max_image_scan_count");
        if (e2 instanceof Integer) {
            num = (Integer) e2;
        } else {
            num = null;
        }
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        if (i <= 0) {
            i2 = 5000;
        } else {
            i2 = i;
        }
        kg8.b("GalleryScan.GalleryScanMonitor", 3, cfi.a("getCloud24HMaxImageScanCount, cloudValue = ", i, ", return result = ", i2));
        return i2;
    }

    @JvmStatic
    public static final long d() {
        Integer num;
        int i;
        po3.f8587a.getClass();
        Object b2 = po3.b("module_photo_scan", "int_trigger_photo_scan_interval_time", "0", "group_public");
        if (b2 instanceof Integer) {
            num = (Integer) b2;
        } else {
            num = null;
        }
        if (num != null) {
            i = num.intValue();
        } else {
            i = 0;
        }
        mq.b("getCloudPhotoScanInterval ", i, "GalleryScan.GalleryScanMonitor", 3);
        return ((long) i) * TextUtil.ONE_DAY;
    }

    public static Object e(String str) {
        po3.f8587a.getClass();
        return po3.b("module_photo_scan", str, "0", "group_public");
    }

    @JvmStatic
    public static final int f(int i, int i2, long j, Context context, boolean z) {
        if (u()) {
            return 6;
        }
        if (!j(context)) {
            return 2;
        }
        if (!k(context)) {
            return 3;
        }
        if (!m(i, i2)) {
            return 5;
        }
        if (Intrinsics.areEqual(t(j), Boolean.TRUE)) {
            return 9;
        }
        if (!z || !r()) {
            return 0;
        }
        return 10;
    }

    @JvmStatic
    public static final void g(Context context) {
        int i = at8.f2072a;
        b = r8j.e(context, "pref_component", "scan_cost_time_24h_key", 0);
        d = (float) r8j.e(context, "pref_component", "scan_start_time_24h", 0);
    }

    @JvmStatic
    public static final boolean h(Context context, boolean z, boolean z2) {
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        if (z2) {
            z3 = l();
        } else {
            z3 = k(context);
        }
        if (!z3) {
            kg8.G(3, "GalleryScan.GalleryScanMonitor", "isAllowContinueScan cost too much time, not allow to continue scan");
            return false;
        }
        boolean z7 = bi8.f2380a;
        AtomicBoolean atomicBoolean = g;
        if (z7) {
            kg8.b("GalleryScan.GalleryScanMonitor", 3, "isAllowContinueScan isNormalScanPolicy:" + at8.e + ",isScreenOnAndKeyguardUnlocked:" + u() + ", isTemperatureAll:" + uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_CONTINUE_LEVEL) + ",isInDeepSleep:" + atomicBoolean.get() + ", isTemperatureAllInDeepSleep:" + uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_CONTINUE_DEEP_SLEEPING_LEVEL) + ",isCurrentBatteryAllowContinueScan:" + n(context, z) + ",isCostBatteryAllow:" + j(context));
        }
        if (z2) {
            z4 = uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_CONTINUE_ON_TOP_LEVEL);
        } else if (atomicBoolean.get()) {
            z4 = uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_CONTINUE_DEEP_SLEEPING_LEVEL);
        } else {
            z4 = uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_CONTINUE_LEVEL);
        }
        if (z2) {
            z5 = qz1.b();
        } else {
            z5 = n(context, z);
        }
        if (z2) {
            z6 = true;
        } else {
            z6 = j(context);
        }
        if ((!at8.e || !u() || z2) && z4 && z5 && z6) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean i(Context context, boolean z, boolean z2) {
        if (z2) {
            if (!qz1.b()) {
                kg8.c("GalleryScan.GalleryScanMonitor", 3, a.INSTANCE);
                return false;
            }
        } else if (!p(context, z)) {
            kg8.c("GalleryScan.GalleryScanMonitor", 3, b.INSTANCE);
            return false;
        }
        if (!z2) {
            b(context);
            TemperatureThreshold temperatureThreshold = TemperatureThreshold.TEMPERATURE_ALLOW_START_LEVEL;
            if (g.get()) {
                temperatureThreshold = TemperatureThreshold.TEMPERATURE_ALLOW_START_DEEP_SLEEPING_LEVEL;
            }
            if (!uul.b(temperatureThreshold)) {
                kg8.b("GalleryScan.GalleryScanMonitor", 3, "isAllowStartScan, " + temperatureThreshold.name() + " is false");
                return false;
            }
        } else if (!uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_START_TOP_LEVEL_LEVEL)) {
            kg8.b("GalleryScan.GalleryScanMonitor", 3, "isAllowStartScan, isTemperatureAllowStartScan is false");
            return false;
        }
        if (!u() || z2) {
            return true;
        }
        kg8.b("GalleryScan.GalleryScanMonitor", 3, "isAllowStartScan, isScreenOnAndKeyguardUnlocked is true");
        return false;
    }

    @JvmStatic
    public static final boolean j(Context context) {
        boolean z = true;
        if (qz1.f9218a) {
            return true;
        }
        float a2 = qz1.a(context);
        if (!qz1.c(false) || a2 <= c) {
            if ((c - a2) - 0.02f >= 1.0E-4f) {
                z = false;
            }
            if (!z) {
                kg8.G(3, "GalleryScan.GalleryScanMonitor", "isCostBatteryAllow, condition unmet. start battery=" + c + ", cur battery=" + a2);
            }
            return z;
        }
        c = a2;
        kg8.b("GalleryScan.GalleryScanMonitor", 3, "isCostBatteryAllow, the battery increase, so update start battery, return true");
        return true;
    }

    @JvmStatic
    public static final boolean k(Context context) {
        long j;
        Float f2;
        float f3;
        long j2;
        boolean z = false;
        if (!qz1.c(false)) {
            long uptimeMillis = (SystemClock.uptimeMillis() - f2001a) + b;
            b = uptimeMillis;
            int i = at8.f2072a;
            r8j.k(context, "pref_component", "scan_cost_time_24h_key", uptimeMillis);
            if (at8.g) {
                j = at8.j;
            } else {
                Object e2 = e("float_max_scan_cost_time_no_charging");
                if (e2 instanceof Float) {
                    f2 = (Float) e2;
                } else {
                    f2 = null;
                }
                if (f2 != null) {
                    f3 = f2.floatValue();
                } else {
                    f3 = 0.0f;
                }
                if (q()) {
                    j2 = 10800000;
                } else {
                    j2 = TextUtil.ONE_HOUR;
                }
                if (f3 <= 0.0f) {
                    j = j2;
                } else {
                    j = (long) (((float) j2) * f3);
                }
                kg8.b("GalleryScan.GalleryScanMonitor", 3, "getCloudMaxScanTimeNoCharging, cloudValue = " + f3 + ", return result = " + j);
            }
            if (b <= j) {
                z = true;
            }
            if (!z) {
                kg8.G(3, "GalleryScan.GalleryScanMonitor", "isCostTimeAllowScan, condition unmet. Scan too much time: " + b);
            }
            f2001a = SystemClock.uptimeMillis();
            return z;
        }
        f2001a = SystemClock.uptimeMillis();
        return true;
    }

    @JvmStatic
    public static final boolean l() {
        boolean z;
        long uptimeMillis = SystemClock.uptimeMillis() - e;
        if (uptimeMillis <= 1200000) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.G(3, "GalleryScan.GalleryScanMonitor", lp6.a("isCostTimeAllowScanOnTop, scanning time exceeded 20 minutes: ", uptimeMillis, " ms"));
        }
        return z;
    }

    @JvmStatic
    public static final boolean m(int i, int i2) {
        boolean z = true;
        if (at8.f) {
            return true;
        }
        if (i >= i2) {
            z = false;
        }
        if (!z) {
            kg8.G(3, "GalleryScan.GalleryScanMonitor", cfi.a("isCountAllow, condition unmet. count exceeds limit, scanCount:", i, ", maxScanCount:", i2));
        }
        return z;
    }

    @JvmStatic
    public static final boolean n(Context context, boolean z) {
        boolean o = o(context, z, 0.65f);
        if (bi8.f2380a && !o) {
            float a2 = qz1.a(context);
            kg8.G(3, "GalleryScan.GalleryScanMonitor", "isCurrentBatteryAllowContinueScan, condition unmet. current battery:" + a2 + " isCharging:" + qz1.c(false) + " cost battery:" + (c - a2));
        }
        return o;
    }

    @JvmStatic
    public static final boolean o(Context context, boolean z, float f2) {
        if (qz1.f9218a) {
            return true;
        }
        float a2 = qz1.a(context);
        if (z) {
            if (qz1.c(false) && a2 >= 0.3f) {
                return true;
            }
        } else if (qz1.c(false)) {
            if (a2 >= 0.3f) {
                return true;
            }
        } else if (a2 >= f2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean p(Context context, boolean z) {
        boolean o = o(context, z, 0.7f);
        if (bi8.f2380a && !o) {
            float a2 = qz1.a(context);
            kg8.G(3, "GalleryScan.GalleryScanMonitor", "isCurrentBatteryAllowStartScan, condition unmet. low battery:" + a2 + " isCharging:" + qz1.c(false));
        }
        return o;
    }

    @JvmStatic
    public static final boolean q() {
        return g.get();
    }

    @JvmStatic
    public static final boolean r() {
        if (!at8.e) {
            return false;
        }
        boolean c2 = nt.c();
        if (c2) {
            kg8.b("GalleryScan.GalleryScanMonitor", 3, "isGalleryRunOnTop, condition unmet. Gallery app is in the foreground.");
        }
        return c2;
    }

    @JvmStatic
    public static final boolean s(Context context) {
        int i = at8.f2072a;
        long e2 = r8j.e(context, null, "pref_scan_task_start_time_key", -1);
        if (e2 == -1) {
            e2 = System.currentTimeMillis();
            r8j.k(context, null, "pref_scan_task_start_time_key", e2);
        }
        long currentTimeMillis = System.currentTimeMillis();
        long d2 = d();
        if (d2 == 0) {
            d2 = 172800000;
        }
        kg8.G(3, "GalleryScan.GalleryScanMonitor", "isLastScanExpired, time=" + uam.j(currentTimeMillis) + ", scanTaskStartTime=" + uam.j(e2) + ", intervalTime=" + d2);
        if (currentTimeMillis - e2 > d2 || currentTimeMillis < e2) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final Boolean t(long j) {
        if (j == -1) {
            return null;
        }
        if (Math.abs(System.currentTimeMillis() - j) < TextUtil.ONE_HOUR) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    public static final boolean u() {
        if (!skh.c() || fy6.c()) {
            return false;
        }
        kg8.G(3, "GalleryScan.GalleryScanMonitor", "isScreenOnAndKeyguardUnlocked, condition unmet. Screen on and keyguard is unlocked.");
        return true;
    }

    @JvmStatic
    public static final void v(Context context) {
        if (context != null) {
            long currentTimeMillis = System.currentTimeMillis();
            float f2 = (float) currentTimeMillis;
            float f3 = d;
            if (f2 - f3 > 8.64E7f) {
                SharedPreferences.Editor edit = r8j.f(context, "pref_component").edit();
                String[] strArr = f;
                for (int i = 0; i < 8; i++) {
                    edit.putInt(strArr[i], 0);
                }
                edit.putLong("scan_cost_time_24h_key", 0);
                edit.putLong("scan_start_time_24h", currentTimeMillis);
                edit.apply();
                m7a m7a = (m7a) ((GalleryApplication) context).a(m7a.class);
                if (m7a != null) {
                    try {
                        m7a.z1(0, "scan_count_24h");
                        m7a.z1(0, "travel_scan_count_24h");
                        m7a.z1(0, "travel_cover_scan_count_24h");
                        m7a.z1(0, "caption_scan_count_24h");
                        Unit unit = Unit.INSTANCE;
                        th = null;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } finally {
                            AutoCloseableKt.closeFinally(m7a, th);
                        }
                    }
                }
                g(context);
            } else if (f2 < f3) {
                int i2 = at8.f2072a;
                r8j.k(context, "pref_component", "scan_start_time_24h", currentTimeMillis);
                g(context);
            }
        }
    }

    @JvmStatic
    public static final void w(Context context, String str, boolean z) {
        u4c.a("refreshScanWentWellFlag, flag=", z, "GalleryScan.GalleryScanMonitor", 3);
        if (z) {
            int i = at8.f2072a;
            if (!r8j.b(context, null, str, true)) {
                r8j.h(context, null, str, true);
            }
        }
    }

    @JvmStatic
    public static final void x(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        zm8 zm8 = h;
        if (zm8 != null) {
            ContentResolver contentResolver = context.getContentResolver();
            if (contentResolver != null) {
                contentResolver.unregisterContentObserver(zm8);
            }
            h = null;
        }
    }
}
