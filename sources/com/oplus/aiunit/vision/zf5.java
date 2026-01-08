package com.oplus.aiunit.vision;

import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.oplus.gallery.photo_page.ui.section.details.PanelStructure;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* compiled from: DetailsPanelUtils.kt */
/* loaded from: classes9.dex */
public final class zf5 {

    /* compiled from: DetailsPanelUtils.kt */
    /* loaded from: classes9.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f12971a;

        static {
            int[] iArr = new int[PanelStructure.values().length];
            try {
                iArr[PanelStructure.VERTICAL_SLIDE_UP_SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PanelStructure.VERTICAL_SLIDE_UP_DOUBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f12971a = iArr;
        }
    }

    public static final Pair<Integer, Integer> a(AppUiResponder.b bVar, PanelStructure panelStructure) {
        Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
        if (panelStructure == null) {
            panelStructure = b(bVar);
        }
        int intValue = bVar.f14055a.f14056a.intValue();
        int intValue2 = bVar.b.f14056a.intValue();
        int i = a.f12971a[panelStructure.ordinal()];
        if (i == 1) {
            return new Pair<>(-1, Integer.valueOf(RangesKt.coerceAtLeast(intValue2 - intValue, (int) (((float) intValue2) * 0.37f))));
        }
        if (i == 2) {
            return new Pair<>(-1, Integer.valueOf((int) (((float) intValue2) * 0.37f)));
        }
        float intValue3 = ((float) bVar.c.f14056a.intValue()) / ((float) bVar.d.f14056a.intValue());
        if (intValue3 <= 1.3f) {
            return new Pair<>(Integer.valueOf((int) (((float) intValue) * 0.5f)), -1);
        }
        if (intValue3 >= 1.85f) {
            return new Pair<>(Integer.valueOf(intValue - intValue2), -1);
        }
        return new Pair<>(Integer.valueOf((int) (((float) intValue) * 0.37f)), -1);
    }

    public static final PanelStructure b(AppUiResponder.b bVar) {
        boolean z;
        Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
        float intValue = ((float) bVar.c.f14056a.intValue()) / ((float) bVar.d.f14056a.intValue());
        int intValue2 = bVar.c.f14056a.intValue();
        boolean z2 = true;
        if (intValue2 < 600) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return PanelStructure.VERTICAL_SLIDE_UP_SINGLE;
        }
        if (intValue2 < 600 || intValue < 0.8f) {
            z2 = false;
        }
        if (z2) {
            return PanelStructure.HORIZONTAL_SLIDE_SINGLE;
        }
        return PanelStructure.VERTICAL_SLIDE_UP_DOUBLE;
    }
}
