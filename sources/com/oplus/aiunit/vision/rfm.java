package com.oplus.aiunit.vision;

import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.RangesKt;

/* compiled from: TimelineUtils.kt */
/* loaded from: classes8.dex */
public final class rfm {

    /* renamed from: a  reason: collision with root package name */
    public static final boolean f9454a = fo7.h("debug.timeline.log", false);
    public static final int b = fo7.j("debug.timeline.draw", -1);
    public static final boolean c = fo7.h("debug.timeline.block.pixel", true);
    public static final boolean d = fo7.h("debug.timeline.block.reuse", true);
    public static final boolean e = fo7.h("debug.timeline.crop", false);
    public static final boolean f = fo7.h("debug.timeline.senior", false);
    public static int g = ogj.a(fo7.j("debug.check.extra.width.height.dp", 50));
    public static final Lazy h = LazyKt.lazy(a.INSTANCE);
    public static final boolean i = fo7.h("debug.timeline.animation.config", false);

    /* compiled from: TimelineUtils.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(fo7.h("debug.seniorpicked.displayall", false));
        }
    }

    static {
        fo7.h("debug.timeline.block.dump", false);
    }

    @JvmStatic
    public static final int a(int i2, int i3, int i4, int i5) {
        if (i2 < i3) {
            kg8.K("TIMELINE..TimelineUtils", cfi.a("windowHeight cannot be less than itemHeight. windowHeight=", i2, ", itemHeight=", i3), null);
        }
        return ((int) ((float) Math.ceil((double) (((float) RangesKt.coerceAtLeast(i2, i3)) / ((float) i3))))) * i4 * i5;
    }
}
