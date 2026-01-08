package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.basebiz.R$integer;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.timeline.Level;
import com.oplus.gallery.foundation.uikit.responsiveui.AppUiResponder;
import com.videoeditor.requestconverter.utils.VideoUtils;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import org.apache.commons.io.FilenameUtils;

/* compiled from: TimelineTabConfig.kt */
/* loaded from: classes10.dex */
public final class idm {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f5455a = LazyKt.lazy(a.INSTANCE);
    public static final int b = a(4) * 3;
    public static final int c = a(7) * 6;
    public static final int d = a(4) * 6;
    public static final int e = a(4) * 6;
    public static final int f;
    public static final int g;

    /* compiled from: TimelineTabConfig.kt */
    /* loaded from: classes10.dex */
    public static final class a extends Lambda implements Function0<Float> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            int f = bq4.f("feature_big_cache_mode_level", 0);
            mq.b("bigCacheModeLevel ", f, "TimelineTabConfig", 3);
            return Float.valueOf(RangesKt.coerceAtMost((float) f, 1.5f));
        }
    }

    static {
        int a2 = a(3) * 10000;
        f = a2;
        g = a2;
    }

    public static int a(int i) {
        return RangesKt.coerceAtLeast((int) ((float) Math.floor((double) (((Number) f5455a.getValue()).floatValue() * ((float) i)))), 1);
    }

    public static glb b(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float dimension = context.getResources().getDimension(R$dimen.base_timeline_layout_day_gap);
        glb glb = new glb("DAY", bbm.e(Level.DAY, i), 1, 32, TimeNodeType.DAY);
        int i2 = (int) dimension;
        glb.f = i2;
        glb.g = i2;
        Lazy lazy = bbm.f2297a;
        bbm.f(context, glb);
        kg8.c("TimelineTabConfig", 3, new jdm(glb));
        return glb;
    }

    public static glb c(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float dimension = context.getResources().getDimension(R$dimen.base_timeline_layout_day_gap);
        glb glb = new glb("DAY", bbm.e(Level.DAY, i), 1, 50, TimeNodeType.DAY);
        int i2 = (int) dimension;
        glb.f = i2;
        glb.g = i2;
        Lazy lazy = bbm.f2297a;
        bbm.f(context, glb);
        kg8.c("TimelineTabConfig", 3, new kdm(glb));
        return glb;
    }

    public static glb d(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float dimension = context.getResources().getDimension(R$dimen.base_timeline_layout_day_gap);
        glb glb = new glb("DAY_LESS_COL", bbm.e(Level.DAY_LESS_COL, i), 1, 18, TimeNodeType.DAY);
        int i2 = (int) dimension;
        glb.f = i2;
        glb.g = i2;
        Lazy lazy = bbm.f2297a;
        bbm.f(context, glb);
        kg8.c("TimelineTabConfig", 3, new ldm(glb));
        return glb;
    }

    public static glb e(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float dimension = context.getResources().getDimension(R$dimen.base_timeline_layout_day_gap);
        glb glb = new glb("DAY_MORE_COL", bbm.e(Level.DAY_MORE_COL, i), 1, 98, TimeNodeType.DAY);
        int i2 = (int) dimension;
        glb.f = i2;
        glb.g = i2;
        Lazy lazy = bbm.f2297a;
        bbm.f(context, glb);
        kg8.c("TimelineTabConfig", 3, new ndm(glb));
        return glb;
    }

    public static x8j f(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        float dimension = context.getResources().getDimension(R$dimen.base_timeline_layout_day_gap);
        int e2 = bbm.e(Level.DAY, i);
        Lazy lazy = bbm.f2297a;
        int d2 = bbm.d(dimension, e2, i);
        int d3 = m6m.d(d2);
        int coerceAtMost = RangesKt.coerceAtMost(rfm.a(i2, d2, e2, 3), 180);
        int coerceAtMost2 = RangesKt.coerceAtMost(coerceAtMost * 2, f);
        x8j x8j = new x8j("DAY", TimeNodeType.DAY, e2, 1, bbm.a(dimension, i2, d2, e2), m6m.e(d3), m6m.e(d3), coerceAtMost, 50, 200, 0, coerceAtMost2, 0, false, false, false, true, d3, 0, 832512);
        kg8.c("TimelineTabConfig", 3, new pdm(x8j));
        Job unused = BuildersKt__Builders_commonKt.launch$default(y41.f12395a, Dispatchers.getIO(), null, new qdm(x8j, null), 2, null);
        return x8j;
    }

    public static glb g(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        glb glb = new glb("MONTH", bbm.e(Level.MONTH, i), 8, 128, TimeNodeType.MONTH);
        Resources resources = context.getResources();
        int i2 = R$dimen.base_timeline_layout_month_gap;
        glb.f = resources.getDimensionPixelSize(i2);
        glb.g = context.getResources().getDimensionPixelSize(i2);
        Lazy lazy = bbm.f2297a;
        bbm.f(context, glb);
        kg8.c("TimelineTabConfig", 3, new rdm(glb));
        return glb;
    }

    public static glb h(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        glb glb = new glb("YEAR", bbm.e(Level.YEAR, i), 12, 256, TimeNodeType.YEAR);
        Resources resources = context.getResources();
        int i2 = R$dimen.base_timeline_layout_year_gap;
        glb.f = resources.getDimensionPixelSize(i2);
        glb.g = context.getResources().getDimensionPixelSize(i2);
        Lazy lazy = bbm.f2297a;
        bbm.f(context, glb);
        kg8.c("TimelineTabConfig", 3, new zdm(glb));
        return glb;
    }

    @JvmStatic
    public static final int i(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i <= 0 || i2 <= 0) {
            kg8.o("TimelineTabConfig", "getPickedDayColumn  " + i + ", " + i2 + FilenameUtils.EXTENSION_SEPARATOR, null);
            return 0;
        }
        float f2 = (float) i;
        if (f2 <= context.getResources().getDimension(R$dimen.base_picked_day_min_width)) {
            return 3;
        }
        if (f2 / ((float) i2) <= 1.34f) {
            return 4;
        }
        return 6;
    }

    @JvmStatic
    public static final int j(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i > 0 && i2 > 0) {
            return context.getResources().getInteger(R$integer.base_timeline_picked_month_column);
        }
        kg8.o("TimelineTabConfig", "getPickedMonthColumn  " + i + ", " + i2 + FilenameUtils.EXTENSION_SEPARATOR, null);
        return 1;
    }

    @JvmStatic
    public static final int k(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (i > 0 && i2 > 0) {
            return context.getResources().getInteger(R$integer.base_timeline_picked_year_column);
        }
        kg8.o("TimelineTabConfig", "getPickedYearColumn  " + i + ", " + i2 + FilenameUtils.EXTENSION_SEPARATOR, null);
        return 0;
    }

    public static int l(Context context, AppUiResponder.b bVar) {
        boolean z = true;
        if (!(bVar.e.f14056a.intValue() == 1 && bVar.g.f14056a == AppUiResponder.ScreenMode.SMALL && !bq4.e("is_tablet", false, 6))) {
            z = false;
        }
        if (z) {
            return context.getResources().getDimensionPixelSize(R$dimen.base_timeline_layout_picked_year_month_margin_start_end_portrait);
        }
        return context.getResources().getDimensionPixelSize(R$dimen.base_timeline_layout_picked_year_month_margin_start_end_landscape);
    }

    @JvmStatic
    public static final float m(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
        float o = o(bVar);
        if (o > 0.9f && o < 1.1f) {
            return 1.0f;
        }
        if (bVar.e.f14056a.intValue() == 2) {
            return 1.618f;
        }
        return 0.75f;
    }

    public static int n(Context context, int i, AppUiResponder.b bVar) {
        float intValue = ((float) bVar.f14055a.f14056a.intValue()) - ((float) (context.getResources().getDimensionPixelSize(R$dimen.base_timeline_layout_picked_year_month_margin_start_end) * 2));
        float dimension = context.getResources().getDimension(R$dimen.base_timeline_layout_picked_year_month_gap);
        return (int) ((((intValue - 0.0f) + dimension) / ((float) i)) - dimension);
    }

    @JvmStatic
    public static final float o(AppUiResponder.b bVar) {
        Intrinsics.checkNotNullParameter(bVar, "appUiConfig");
        AppUiResponder.c<Integer> cVar = bVar.b;
        if (cVar.f14056a.intValue() > 0) {
            return ((float) bVar.f14055a.f14056a.intValue()) / ((float) cVar.f14056a.intValue());
        }
        return 1.0f;
    }

    public static boolean p(String str) {
        Intrinsics.checkNotNullParameter(str, "presentation");
        return CollectionsKt.listOf((Object[]) new String[]{"PICKED_DAY", "PICKED_MONTH", "PICKED_YEAR"}).contains(str);
    }

    public static boolean q(String str, String str2) {
        Intrinsics.checkNotNullParameter(str, "fromType");
        Intrinsics.checkNotNullParameter(str2, "toType");
        if (!r(str) || !r(str2)) {
            return false;
        }
        return true;
    }

    public static boolean r(String str) {
        Intrinsics.checkNotNullParameter(str, "presentation");
        Intrinsics.checkNotNullParameter(str, "presentation");
        if (!CollectionsKt.listOf((Object[]) new String[]{"YEAR", "MONTH"}).contains(str)) {
            Lazy lazy = bbm.f2297a;
            if (!bbm.i(str)) {
                return false;
            }
        }
        return true;
    }

    public static int s(AppUiResponder.b bVar) {
        int intValue = bVar.f14055a.f14056a.intValue();
        int intValue2 = bVar.b.f14056a.intValue();
        AppUiResponder.ScreenMode screenMode = bVar.g.f14056a;
        int intValue3 = bVar.e.f14056a.intValue();
        boolean booleanValue = bVar.i.f14056a.booleanValue();
        Intrinsics.checkNotNullParameter(screenMode, "screenMode");
        if (booleanValue) {
            return intValue;
        }
        int intValue4 = ((Number) tgc.s(Integer.valueOf(intValue), Integer.valueOf(intValue2))).intValue();
        Ref.IntRef intRef = new Ref.IntRef();
        if (screenMode == AppUiResponder.ScreenMode.LARGE) {
            intRef.element = VideoUtils.VIDEO_RESOLUTION_1920;
        } else if (intValue3 == 1) {
            intRef.element = intValue4;
        } else {
            int i = intValue4 * 2;
            intRef.element = i;
            if (Math.abs(i - VideoUtils.VIDEO_RESOLUTION_1920) < 256) {
                intRef.element = VideoUtils.VIDEO_RESOLUTION_1920;
            }
        }
        kg8.c("TimelineTabConfig", 3, new bem(intRef, intValue, intValue2, screenMode, intValue3));
        return intRef.element;
    }
}
