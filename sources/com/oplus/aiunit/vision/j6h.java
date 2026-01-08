package com.oplus.aiunit.vision;

import com.oplus.tbluniformeditor.plugins.aieliminate.constvalue.Constant;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: PickedParamManager.kt */
/* loaded from: classes8.dex */
public final class j6h {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f5778a = {"/Pictures/Screenshots", "/DCIM/Screenshots"};
    public static final int[] b = {83, 112, Constant.CODE_EXECUTE_REQUESTER_NULL, 86};
    public static final Lazy c = LazyKt.lazy(f.INSTANCE);
    public static final Lazy d = LazyKt.lazy(d.INSTANCE);
    public static final Lazy e = LazyKt.lazy(h.INSTANCE);
    public static final Lazy f = LazyKt.lazy(c.INSTANCE);
    public static final Lazy g = LazyKt.lazy(g.INSTANCE);
    public static final Lazy h = LazyKt.lazy(e.INSTANCE);
    public static final Lazy i = LazyKt.lazy(m.INSTANCE);
    public static final Lazy j = LazyKt.lazy(k.INSTANCE);
    public static final Lazy k = LazyKt.lazy(l.INSTANCE);
    public static final Lazy l = LazyKt.lazy(j.INSTANCE);
    public static final Lazy m = LazyKt.lazy(b.INSTANCE);
    public static final Lazy n = LazyKt.lazy(i.INSTANCE);

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<String> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            StringBuilder sb = new StringBuilder("init, imageMinResolution:");
            String[] strArr = j6h.f5778a;
            x63.a((Number) j6h.c.getValue(), sb, ", imageMaxResolution:");
            x63.a((Number) j6h.d.getValue(), sb, ", imageWidthHeightLimit:");
            sb.append(((Number) j6h.e.getValue()).floatValue());
            sb.append(", imageHeightWidthLimit:");
            sb.append(((Number) j6h.f.getValue()).floatValue());
            sb.append(", imageMinSize:");
            sb.append(((Number) j6h.g.getValue()).longValue());
            sb.append(", imageMaxSize:");
            sb.append(((Number) j6h.h.getValue()).longValue());
            sb.append(", videoMinSize:");
            sb.append(((Number) j6h.i.getValue()).longValue());
            sb.append(", videoMaxSize:");
            sb.append(((Number) j6h.j.getValue()).longValue());
            sb.append(", videoMinDuration:");
            x63.a((Number) j6h.k.getValue(), sb, ", videoMaxDuration:");
            x63.a((Number) j6h.l.getValue(), sb, ", displayStateThreshold:");
            x63.a((Number) j6h.m.getValue(), sb, ", maxCountInOneDay:");
            sb.append(((Number) j6h.n.getValue()).intValue());
            return sb.toString();
        }
    }

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i = 15;
            int b = j6h.b("display_threshold", 15);
            if (b > 0) {
                i = b;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Float> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(j6h.a("image_height_width_limit"));
        }
    }

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(j6h.b("image_max_resolution", 20000));
        }
    }

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Long> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(((long) j6h.b("image_max_size", 51200)) * 1024);
        }
    }

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(j6h.b("image_min_resolution", 800));
        }
    }

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Long> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(((long) j6h.b("image_min_size", 100)) * 1024);
        }
    }

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Float> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return Float.valueOf(j6h.a("image_width_height_limit"));
        }
    }

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Integer> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i = 100;
            int b = j6h.b("max_count_in_one_day", 100);
            if (b > 0) {
                i = b;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class j extends Lambda implements Function0<Integer> {
        public static final j INSTANCE = new j();

        public j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(j6h.b("video_max_duration", 600) * 1000);
        }
    }

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class k extends Lambda implements Function0<Long> {
        public static final k INSTANCE = new k();

        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(((long) j6h.b("video_max_size", 1024)) * 1048576);
        }
    }

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class l extends Lambda implements Function0<Integer> {
        public static final l INSTANCE = new l();

        public l() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(j6h.b("video_min_duration", 5) * 1000);
        }
    }

    /* compiled from: PickedParamManager.kt */
    /* loaded from: classes8.dex */
    public static final class m extends Lambda implements Function0<Long> {
        public static final m INSTANCE = new m();

        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(((long) j6h.b("video_min_size", 10)) * 1048576);
        }
    }

    static {
        kg8.i("PickedParamManager", a.INSTANCE, 2);
    }

    public static final float a(String str) {
        Float f2 = null;
        Object c2 = po3.c(po3.f8587a, "module_art_show", "float_".concat(str), null, 12);
        if (c2 instanceof Float) {
            f2 = (Float) c2;
        }
        if (f2 != null) {
            return f2.floatValue();
        }
        return 3.0f;
    }

    public static final int b(String str, int i2) {
        Integer num = null;
        Object c2 = po3.c(po3.f8587a, "module_art_show", "int_".concat(str), null, 12);
        if (c2 instanceof Integer) {
            num = (Integer) c2;
        }
        if (num != null) {
            return num.intValue();
        }
        return i2;
    }
}
