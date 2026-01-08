package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TemperatureUtil.kt */
/* loaded from: classes9.dex */
public final class uul {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f10987a = fo7.h("debug.gallery.temperature.test", false);

    /* JADX WARNING: Removed duplicated region for block: B:24:0x006f  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00c2  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00c7  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final float a() {
        /*
        // Method dump skipped, instructions count: 264
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.uul.a():float");
    }

    @JvmStatic
    public static final boolean b(TemperatureThreshold temperatureThreshold) {
        boolean z;
        Intrinsics.checkNotNullParameter(temperatureThreshold, "checkTemperature");
        float a2 = a();
        if (a2 < temperatureThreshold.getTemp()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.K("TemperatureUtil", "isTemperatureAllow, condition unmet. current: " + a2 + ", high temperature: " + temperatureThreshold, null);
        }
        return z;
    }
}
