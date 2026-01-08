package com.oplus.aiunit.vision;

import android.view.Display;
import com.oplus.gallery.cobox.preview.CoBoxView;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: ColorStandards.kt */
/* loaded from: classes8.dex */
public final class g06 {

    /* renamed from: a  reason: collision with root package name */
    public static final ClosedFloatingPointRange<Float> f4356a = RangesKt.rangeTo(1.0f, 4.9261084f);

    public static float a(float f, float f2, boolean z, boolean z2) {
        boolean z3;
        boolean z4 = true;
        if (!z) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (z2) {
            z4 = false;
        }
        Float valueOf = Float.valueOf(f);
        ClosedFloatingPointRange<Float> closedFloatingPointRange = f4356a;
        float floatValue = ((Number) RangesKt___RangesKt.coerceIn(valueOf, (ClosedFloatingPointRange<Float>) closedFloatingPointRange)).floatValue();
        float floatValue2 = ((Number) RangesKt___RangesKt.coerceIn(Float.valueOf(f2), (ClosedFloatingPointRange<Float>) closedFloatingPointRange)).floatValue();
        if (z && z2) {
            return 1.0f;
        }
        if (z && z4) {
            return 1.0f / floatValue;
        }
        if (!z3 || !z2) {
            return 1.0f;
        }
        return 1.0f / floatValue2;
    }

    public static float b(CoBoxView coBoxView) {
        Display display;
        if (!il4.d() || coBoxView == null || (display = coBoxView.getDisplay()) == null) {
            return 1.0f;
        }
        return display.getHdrSdrRatio();
    }

    public static boolean c(int i) {
        if (i == 411107328 || i == 406913024 || i == f65.b || i == f65.d || i == f65.c || i == f65.g) {
            return true;
        }
        if (i == f65.e) {
            return il4.c();
        }
        if (i == f65.f) {
            return il4.c();
        }
        if (i == f65.h) {
            return il4.c();
        }
        if (i == f65.i) {
            return il4.c();
        }
        return false;
    }
}
