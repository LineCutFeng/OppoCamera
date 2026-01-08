package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import com.oplus.gallery.basebiz.R$dimen;
import com.oplus.gallery.business_lib.model.data.base.timeline.TimeNodeType;
import com.oplus.gallery.business_lib.timeline.Level;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: TimelineConfig.kt */
/* loaded from: classes8.dex */
public final class bbm {

    /* renamed from: a */
    public static final Lazy f2297a;
    public static final Lazy b = LazyKt.lazy(c.INSTANCE);
    public static final int c;
    public static final int d;

    /* compiled from: TimelineConfig.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f2298a;

        static {
            int[] iArr = new int[Level.values().length];
            try {
                iArr[Level.DAY_LESS_COL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Level.DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Level.DAY_MORE_COL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[Level.MONTH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[Level.YEAR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f2298a = iArr;
        }
    }

    /* compiled from: TimelineConfig.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Float> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            int f = bq4.f("feature_big_cache_mode_level", 0);
            sum.a("bigCacheModeLevel ", f, "TimelineConfig", null);
            return Float.valueOf(RangesKt.coerceAtMost((float) f, 1.5f));
        }
    }

    /* compiled from: TimelineConfig.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_immersive_presentation_supported", false, 6));
        }
    }

    static {
        Lazy lazy = LazyKt.lazy(b.INSTANCE);
        f2297a = lazy;
        c = RangesKt.coerceAtLeast((int) ((float) Math.floor((double) (((Number) lazy.getValue()).floatValue() * ((float) 4)))), 1) * 8;
        d = RangesKt.coerceAtLeast((int) ((float) Math.floor((double) (((Number) lazy.getValue()).floatValue() * ((float) 3)))), 1) * 1000;
    }

    public static int a(float f, int i, int i2, int i3) {
        return RangesKt.coerceAtLeast(((int) ((float) Math.ceil((double) (((float) i) / RangesKt.coerceAtLeast(f + ((float) i2), 1.0f))))) * i3, 1);
    }

    public static glb b(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        float dimension = context.getResources().getDimension(R$dimen.base_timeline_layout_day_gap);
        glb glb = new glb("DAY", e(Level.DAY, i), 1, 32, TimeNodeType.DAY);
        int i2 = (int) dimension;
        glb.f = i2;
        glb.g = i2;
        f(context, glb);
        glb.k = context.getResources().getDimensionPixelSize(R$dimen.base_timeline_time_node_bottom_margin);
        return glb;
    }

    public static x8j c(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        float dimension = context.getResources().getDimension(R$dimen.base_timeline_layout_day_gap);
        int e = e(Level.DAY, i);
        int d2 = d(dimension, e, i);
        int d3 = m6m.d(d2);
        int a2 = rfm.a(i2, d2, e, c);
        int i3 = d;
        x8j x8j = new x8j("DAY", TimeNodeType.DAY, e, 1, 0, m6m.e(d3), m6m.e(d3), RangesKt.coerceAtMost(a2, i3), 32, 128, 0, i3, 0, false, false, false, true, d3, 0, 832528);
        kg8.e("TimelineConfig", "generateDaySWConfig: " + x8j.a(), null);
        return x8j;
    }

    public static int d(float f, int i, int i2) {
        return (int) ((((((float) i2) - 0.0f) + f) / ((float) i)) - f);
    }

    @JvmStatic
    public static final int e(Level level, int i) {
        Intrinsics.checkNotNullParameter(level, "level");
        Rect rect = ogj.f8043a;
        int q = ogj.q(i);
        if (q < 600) {
            int i2 = a.f2298a[level.ordinal()];
            if (i2 == 1) {
                return 3;
            }
            if (i2 != 2) {
                if (i2 == 3) {
                    return 7;
                }
                if (i2 == 4) {
                    return 15;
                }
                if (i2 == 5) {
                    return 31;
                }
                throw new NoWhenBranchMatchedException();
            } else if (((Boolean) b.getValue()).booleanValue()) {
                return 5;
            } else {
                return 4;
            }
        } else if (q <= 880) {
            int i3 = a.f2298a[level.ordinal()];
            if (i3 == 1) {
                return 3;
            }
            if (i3 == 2) {
                return 5;
            }
            if (i3 == 3) {
                return 7;
            }
            if (i3 == 4) {
                return 27;
            }
            if (i3 == 5) {
                return 47;
            }
            throw new NoWhenBranchMatchedException();
        } else {
            int i4 = a.f2298a[level.ordinal()];
            if (i4 == 1) {
                return 3;
            }
            if (i4 == 2) {
                return 7;
            }
            if (i4 == 3) {
                return 9;
            }
            if (i4 == 4) {
                return 27;
            }
            if (i4 == 5) {
                return 67;
            }
            throw new NoWhenBranchMatchedException();
        }
    }

    public static void f(Context context, glb glb) {
        Intrinsics.checkNotNullParameter(glb, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Resources resources = context.getResources();
        if (((double) resources.getConfiguration().fontScale) > 1.35d) {
            glb.i = resources.getDimensionPixelSize(R$dimen.base_timeline_title_region_height_large);
            glb.j = resources.getDimensionPixelOffset(R$dimen.base_timeline_immersive_time_title_height_large);
            return;
        }
        glb.i = resources.getDimensionPixelSize(R$dimen.base_timeline_title_region_height);
        glb.j = resources.getDimensionPixelOffset(R$dimen.base_timeline_immersive_time_title_height);
    }

    public static boolean g(Context context, int i, int i2) {
        Intrinsics.checkNotNullParameter(context, "context");
        int q = ogj.q(i);
        int q2 = ogj.q(i2);
        if (q < 600 || q2 < 480) {
            return false;
        }
        return true;
    }

    public static boolean i(String str) {
        Intrinsics.checkNotNullParameter(str, "presentation");
        return CollectionsKt.listOf((Object[]) new String[]{"DAY", "DAY_MORE_COL", "DAY_LESS_COL"}).contains(str);
    }
}
