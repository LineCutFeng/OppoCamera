package com.oplus.aiunit.vision;

import java.time.Clock;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: timeUtil.kt */
/* loaded from: classes6.dex */
public final class eam {

    /* renamed from: a  reason: collision with root package name */
    public static Clock f3605a;
    public static final eam b = new eam();

    public static long a() {
        Clock clock = f3605a;
        if (clock != null) {
            Intrinsics.checkNotNull(clock);
            return clock.millis();
        }
        if (clock == null) {
            synchronized (eam.class) {
                f3605a = Clock.systemDefaultZone();
                Unit unit = Unit.INSTANCE;
            }
        }
        return System.currentTimeMillis();
    }
}
