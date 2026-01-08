package com.oplus.aiunit.vision;

import android.content.res.Resources;
import com.oplus.gallery.cobox.solutions.SolutionType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: PopoutMenuCalculator.kt */
/* loaded from: classes8.dex */
public final class hih {

    /* renamed from: a  reason: collision with root package name */
    public final Resources f5093a;
    public final Lazy b = LazyKt.lazy(b.INSTANCE);
    public final Lazy c = LazyKt.lazy(f.INSTANCE);
    public final Lazy d = LazyKt.lazy(g.INSTANCE);
    public final Lazy e = LazyKt.lazy(h.INSTANCE);
    public final Lazy f = LazyKt.lazy(c.INSTANCE);
    public final Lazy g = LazyKt.lazy(d.INSTANCE);
    public final Lazy h = LazyKt.lazy(e.INSTANCE);

    /* compiled from: PopoutMenuCalculator.kt */
    /* loaded from: classes8.dex */
    public /* synthetic */ class a {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int[] f5094a;

        static {
            int[] iArr = new int[SolutionType.values().length];
            try {
                iArr[SolutionType.Poster.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SolutionType.Join.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f5094a = iArr;
        }
    }

    /* compiled from: PopoutMenuCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_collage_popout", false, 6));
        }
    }

    /* compiled from: PopoutMenuCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Long> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Long invoke() {
            return Long.valueOf(bq4.g("popout_olive_duration_limit", 0));
        }
    }

    /* compiled from: PopoutMenuCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bq4.f("popout_olive_frame_rate_limit", 0));
        }
    }

    /* compiled from: PopoutMenuCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bq4.f("popout_olive_resolution_limit", 0));
        }
    }

    /* compiled from: PopoutMenuCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bq4.f("popout_photo_ratio_limit", 0));
        }
    }

    /* compiled from: PopoutMenuCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bq4.f("popout_photo_size_limit", 0));
        }
    }

    /* compiled from: PopoutMenuCalculator.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Integer> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(bq4.f("popout_photo_count_limit", 0));
        }
    }

    public hih(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f5093a = resources;
    }
}
