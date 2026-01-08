package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Typeface;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: TypefaceUtil.kt */
/* loaded from: classes9.dex */
public final class c2n {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f2627a = LazyKt.lazy(h.INSTANCE);
    public static final Lazy b = LazyKt.lazy(d.INSTANCE);
    public static final Lazy c = LazyKt.lazy(e.INSTANCE);
    public static final Lazy d = LazyKt.lazy(f.INSTANCE);
    public static final Lazy e = LazyKt.lazy(a.INSTANCE);
    public static final Lazy f = LazyKt.lazy(g.INSTANCE);
    public static final Lazy g = LazyKt.lazy(b.INSTANCE);
    public static final Lazy h = LazyKt.lazy(c.INSTANCE);

    /* compiled from: TypefaceUtil.kt */
    /* loaded from: classes9.dex */
    public static final class a extends Lambda implements Function0<Typeface> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            Object obj;
            Lazy lazy = c2n.f2627a;
            Typeface typeface = Typeface.DEFAULT;
            try {
                Result.Companion companion = Result.Companion;
                typeface = Typeface.create("sys-sans-en", 0);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.s("TypefaceUtil", 3, null, new e2n(r0), 4);
            }
            Intrinsics.checkNotNullExpressionValue(typeface, "element");
            return typeface;
        }
    }

    /* compiled from: TypefaceUtil.kt */
    /* loaded from: classes9.dex */
    public static final class b extends Lambda implements Function0<Typeface> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            return c2n.a("'wght' 700");
        }
    }

    /* compiled from: TypefaceUtil.kt */
    /* loaded from: classes9.dex */
    public static final class c extends Lambda implements Function0<Typeface> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            return c2n.a("'wght' 850");
        }
    }

    /* compiled from: TypefaceUtil.kt */
    /* loaded from: classes9.dex */
    public static final class d extends Lambda implements Function0<Typeface> {
        public static final d INSTANCE = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            Object obj;
            Lazy lazy = c2n.f2627a;
            Typeface typeface = Typeface.DEFAULT;
            try {
                Result.Companion companion = Result.Companion;
                typeface = Typeface.create(COUIChangeTextUtil.MEDIUM_FONT, 0);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.s("TypefaceUtil", 3, null, new f2n(r0), 4);
            }
            Intrinsics.checkNotNullExpressionValue(typeface, "element");
            return typeface;
        }
    }

    /* compiled from: TypefaceUtil.kt */
    /* loaded from: classes9.dex */
    public static final class e extends Lambda implements Function0<Typeface> {
        public static final e INSTANCE = new e();

        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            Object obj;
            Lazy lazy = c2n.f2627a;
            Typeface typeface = Typeface.DEFAULT;
            try {
                Result.Companion companion = Result.Companion;
                typeface = Typeface.create(COUIChangeTextUtil.MEDIUM_FONT, 1);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.s("TypefaceUtil", 3, null, new g2n(r0), 4);
            }
            Intrinsics.checkNotNullExpressionValue(typeface, "element");
            return typeface;
        }
    }

    /* compiled from: TypefaceUtil.kt */
    /* loaded from: classes9.dex */
    public static final class f extends Lambda implements Function0<Typeface> {
        public static final f INSTANCE = new f();

        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            Object obj;
            Lazy lazy = c2n.f2627a;
            Typeface typeface = Typeface.DEFAULT;
            try {
                Result.Companion companion = Result.Companion;
                typeface = Typeface.create("sans-serif-regular", 0);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.s("TypefaceUtil", 3, null, new h2n(r0), 4);
            }
            Intrinsics.checkNotNullExpressionValue(typeface, "element");
            return typeface;
        }
    }

    /* compiled from: TypefaceUtil.kt */
    /* loaded from: classes9.dex */
    public static final class g extends Lambda implements Function0<Typeface> {
        public static final g INSTANCE = new g();

        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            Object obj;
            Lazy lazy = c2n.f2627a;
            Typeface typeface = Typeface.DEFAULT;
            try {
                Result.Companion companion = Result.Companion;
                typeface = Typeface.create("sans-serif-semibold", 0);
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.s("TypefaceUtil", 3, null, new i2n(r0), 4);
            }
            Intrinsics.checkNotNullExpressionValue(typeface, "element");
            return typeface;
        }
    }

    /* compiled from: TypefaceUtil.kt */
    /* loaded from: classes9.dex */
    public static final class h extends Lambda implements Function0<Typeface> {
        public static final h INSTANCE = new h();

        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Typeface invoke() {
            Object obj;
            Lazy lazy = c2n.f2627a;
            Typeface typeface = Typeface.DEFAULT;
            try {
                Result.Companion companion = Result.Companion;
                typeface = Typeface.createFromFile("/system/fonts/XType-Regular.otf");
                obj = Result.m99constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.Companion;
                obj = Result.m99constructorimpl(ResultKt.createFailure(th));
            }
            Throwable r0 = Result.m102exceptionOrNullimpl(obj);
            if (r0 != null) {
                kg8.s("TypefaceUtil", 3, null, new j2n(r0), 4);
            }
            Intrinsics.checkNotNullExpressionValue(typeface, "element");
            return typeface;
        }
    }

    @JvmStatic
    public static final Typeface a(String str) {
        String str2;
        Typeface typeface;
        Intrinsics.checkNotNullParameter(str, "weight");
        Context context = zt4.f13129a;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        try {
            if (!xxb.f(context)) {
                Context context2 = zt4.f13129a;
                if (context2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("context");
                    context2 = null;
                }
                if (!xxb.h(context2)) {
                    str2 = "/system/fonts/Roboto-Regular.ttf";
                    typeface = Typeface.DEFAULT;
                    Result.Companion companion = Result.Companion;
                    Typeface.Builder builder = new Typeface.Builder(str2);
                    builder.setFontVariationSettings(str);
                    Typeface build = builder.build();
                    Intrinsics.checkNotNullExpressionValue(build, "build(...)");
                    return build;
                }
            }
            Result.Companion companion = Result.Companion;
            Typeface.Builder builder = new Typeface.Builder(str2);
            builder.setFontVariationSettings(str);
            Typeface build = builder.build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            return build;
        } catch (Throwable th) {
            Result.Companion companion2 = Result.Companion;
            Throwable c2 = vp1.c(th);
            if (c2 != null) {
                kg8.s("TypefaceUtil", 3, null, new d2n(c2), 4);
            }
            Intrinsics.checkNotNull(typeface);
            return typeface;
        }
        str2 = "/system/fonts/SysSans-En-Regular.ttf";
        typeface = Typeface.DEFAULT;
    }

    @JvmName(name = "getSansSerifMedium")
    public static Typeface b() {
        return (Typeface) b.getValue();
    }
}
