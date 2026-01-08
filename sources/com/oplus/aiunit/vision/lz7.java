package com.oplus.aiunit.vision;

import com.oplus.gallery.basebiz.R$array;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* compiled from: FilterMenuConstant.kt */
/* loaded from: classes8.dex */
public final class lz7 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f6983a = LazyKt.lazy(i.INSTANCE);
    public static final Lazy b = LazyKt.lazy(h.INSTANCE);
    public static final Lazy c = LazyKt.lazy(a.INSTANCE);
    public static final Lazy d = LazyKt.lazy(c.INSTANCE);
    public static final Lazy e = LazyKt.lazy(b.INSTANCE);
    public static final Lazy f = LazyKt.lazy(f.INSTANCE);
    public static final Lazy g = LazyKt.lazy(d.INSTANCE);
    public static final Lazy h = LazyKt.lazy(e.INSTANCE);
    public static final Lazy i = LazyKt.lazy(g.INSTANCE);

    /* compiled from: FilterMenuConstant.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Integer> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            if (lz7.b() && !lz7.a()) {
                i = R$array.filter_types_not_support_olive;
            } else if (lz7.a() && !lz7.b()) {
                i = R$array.filter_types_not_support_parametric;
            } else if (lz7.b() || lz7.a()) {
                i = R$array.filter_types;
            } else {
                i = R$array.filter_types_not_support_parametric_and_olive;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: FilterMenuConstant.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Integer> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            if (lz7.b() && !lz7.a()) {
                i = R$array.filter_types_card_case_not_support_olive;
            } else if (lz7.a() && !lz7.b()) {
                i = R$array.filter_types_card_case_not_support_parametric;
            } else if (lz7.b() || lz7.a()) {
                i = R$array.filter_types_card_case;
            } else {
                i = R$array.filter_types_card_case_not_support_parametric_and_olive;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: FilterMenuConstant.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Integer> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            if (lz7.b() && !lz7.a()) {
                i = R$array.filter_types_favorites_not_support_olive;
            } else if (lz7.a() && !lz7.b()) {
                i = R$array.filter_types_favorites_not_support_parametric;
            } else if (lz7.b() || lz7.a()) {
                i = R$array.filter_types_favorites;
            } else {
                i = R$array.filter_types_favorites_not_support_parametric_and_olive;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: FilterMenuConstant.kt */
    /* loaded from: classes8.dex */
    public static final class d extends Lambda implements Function0<Integer> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            if (lz7.b()) {
                i = R$array.filter_types_favorites_edited;
            } else {
                i = R$array.filter_types_favorites_edited_not_support_parametric;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: FilterMenuConstant.kt */
    /* loaded from: classes8.dex */
    public static final class e extends Lambda implements Function0<Integer> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            return Integer.valueOf(R$array.filter_types_favorites_only);
        }
    }

    /* compiled from: FilterMenuConstant.kt */
    /* loaded from: classes8.dex */
    public static final class f extends Lambda implements Function0<Integer> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            if (lz7.b() && !lz7.a()) {
                i = R$array.filter_types_memories_not_support_olive;
            } else if (lz7.a() && !lz7.b()) {
                i = R$array.filter_types_memories_not_support_parametric;
            } else if (lz7.b() || lz7.a()) {
                i = R$array.filter_types_memories;
            } else {
                i = R$array.filter_types_memories_not_support_parametric_and_olive;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: FilterMenuConstant.kt */
    /* loaded from: classes8.dex */
    public static final class g extends Lambda implements Function0<Integer> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i;
            if (lz7.b() && !lz7.a()) {
                i = R$array.filter_types_others_not_support_olive;
            } else if (lz7.a() && !lz7.b()) {
                i = R$array.filter_types_others_not_support_parametric;
            } else if (lz7.b() || lz7.a()) {
                i = R$array.filter_types_others;
            } else {
                i = R$array.filter_types_others_not_support_parametric_and_olive;
            }
            return Integer.valueOf(i);
        }
    }

    /* compiled from: FilterMenuConstant.kt */
    /* loaded from: classes8.dex */
    public static final class h extends Lambda implements Function0<Boolean> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_olive", false, 6));
        }
    }

    /* compiled from: FilterMenuConstant.kt */
    /* loaded from: classes8.dex */
    public static final class i extends Lambda implements Function0<Boolean> {
        public static final i INSTANCE = new i();

        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_support_project_save", false, 6));
        }
    }

    public static final boolean a() {
        return ((Boolean) b.getValue()).booleanValue();
    }

    public static final boolean b() {
        return ((Boolean) f6983a.getValue()).booleanValue();
    }
}
