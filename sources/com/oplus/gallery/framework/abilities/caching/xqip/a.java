package com.oplus.gallery.framework.abilities.caching.xqip;

import com.oplus.aiunit.vision.av2;
import com.oplus.aiunit.vision.b8o;
import com.oplus.aiunit.vision.kg8;
import com.oplus.aiunit.vision.qz1;
import com.oplus.aiunit.vision.uul;
import com.oplus.aiunit.vision.x7o;
import com.oplus.aiunit.vision.yca;
import com.oplus.aiunit.vision.zt4;
import com.oplus.gallery.foundation.util.systemcore.TemperatureThreshold;
import com.oplus.gallery.framework.abilities.caching.xqip.XqipCacheDataLoader;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: XqipCacheProcessor.kt */
/* loaded from: classes9.dex */
public abstract class a implements x7o {
    public static final int b = b8o.c;

    /* renamed from: a  reason: collision with root package name */
    public final yca f14079a;

    public a(yca yca) {
        Intrinsics.checkNotNullParameter(yca, "taskOwner");
        this.f14079a = yca;
    }

    public static boolean c() {
        float f;
        boolean z;
        if (!uul.b(TemperatureThreshold.TEMPERATURE_ALLOW_CONTINUE_LEVEL)) {
            return false;
        }
        float a2 = qz1.a(zt4.f13129a);
        if (qz1.c(false)) {
            f = 0.3f;
        } else {
            f = 0.65f;
        }
        if (a2 > f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            kg8.e("BatteryStatusUtil", "isBatteryAllowRun, condition unmet. low power:" + a2, null);
        }
        if (z) {
            return true;
        }
        return false;
    }

    public final XqipCacheDataLoader d(XqipCacheDataLoader.LoadType loadType, av2 av2) {
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        Intrinsics.checkNotNullParameter(av2, "cachePrepareOptions");
        yca yca = this.f14079a;
        return new XqipCacheDataLoader(yca, yca.getTaskConfigStrategy().d(yca, null), loadType, av2);
    }
}
