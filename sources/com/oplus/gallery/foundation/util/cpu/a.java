package com.oplus.gallery.foundation.util.cpu;

import com.oplus.gallery.foundation.util.cpu.PerformanceLevelUtils;

/* compiled from: PerformanceLevelUtils.kt */
/* loaded from: classes9.dex */
public final class a {
    public static final PerformanceLevelUtils.PerformanceLevel a(int i) {
        if (i == 1) {
            return PerformanceLevelUtils.PerformanceLevel.LOWER;
        }
        if (i == 2) {
            return PerformanceLevelUtils.PerformanceLevel.MIDDLE;
        }
        if (i != 3) {
            return PerformanceLevelUtils.PerformanceLevel.UNDEF;
        }
        return PerformanceLevelUtils.PerformanceLevel.HIGH;
    }
}
