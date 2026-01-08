package com.oplus.aiunit.vision;

import android.graphics.BlendMode;
import android.graphics.BlendModeColorFilter;
import android.graphics.RenderEffect;
import android.graphics.Shader;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.ColorInt;
import com.oplus.graphics.OplusRenderEffect;
import com.oplus.view.OplusViewBackgroundRenderEffect;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* compiled from: BackgroundBlurUtils.kt */
/* loaded from: classes8.dex */
public final class nj1 {

    /* renamed from: a  reason: collision with root package name */
    public static final Lazy f7615a = LazyKt.lazy(a.INSTANCE);
    public static final Lazy b = LazyKt.lazy(b.INSTANCE);
    public static final Lazy c = LazyKt.lazy(c.INSTANCE);

    /* compiled from: BackgroundBlurUtils.kt */
    /* loaded from: classes8.dex */
    public static final class a extends Lambda implements Function0<Boolean> {
        public static final a INSTANCE = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_background_blur_supported", false, 6));
        }
    }

    /* compiled from: BackgroundBlurUtils.kt */
    /* loaded from: classes8.dex */
    public static final class b extends Lambda implements Function0<Boolean> {
        public static final b INSTANCE = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bi8.L());
        }
    }

    /* compiled from: BackgroundBlurUtils.kt */
    /* loaded from: classes8.dex */
    public static final class c extends Lambda implements Function0<Boolean> {
        public static final c INSTANCE = new c();

        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(bq4.e("feature_is_tilt_shift_blur_supported", false, 6));
        }
    }

    @JvmStatic
    public static final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "targetView");
        if (b()) {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect((RenderEffect) null, view);
        }
    }

    public static final boolean b() {
        return ((Boolean) f7615a.getValue()).booleanValue();
    }

    public static final boolean c() {
        return ((Boolean) c.getValue()).booleanValue();
    }

    @JvmStatic
    public static final void d(View view, @ColorInt int i, BlendMode blendMode, @ColorInt int i2, BlendMode blendMode2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(blendMode, "firstBlendMode");
        Intrinsics.checkNotNullParameter(blendMode2, "secondBlendMode");
        if (b()) {
            RenderEffect createColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i, blendMode));
            Intrinsics.checkNotNullExpressionValue(createColorFilterEffect, "createColorFilterEffect(...)");
            if (i2 != 0) {
                createColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i2, blendMode2), createColorFilterEffect);
                Intrinsics.checkNotNullExpressionValue(createColorFilterEffect, "createColorFilterEffect(...)");
            }
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(createColorFilterEffect, view);
        }
    }

    @JvmStatic
    public static final void e(View view, @ColorInt int i, BlendMode blendMode, @ColorInt int i2, BlendMode blendMode2, float f) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(blendMode, "firstBlendMode");
        Intrinsics.checkNotNullParameter(blendMode2, "secondBlendMode");
        if (b()) {
            RenderEffect createBlurEffect = RenderEffect.createBlurEffect(f, f, Shader.TileMode.MIRROR);
            Intrinsics.checkNotNullExpressionValue(createBlurEffect, "createBlurEffect(...)");
            RenderEffect createColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i, blendMode), createBlurEffect);
            Intrinsics.checkNotNullExpressionValue(createColorFilterEffect, "createColorFilterEffect(...)");
            if (i2 != 0) {
                createColorFilterEffect = RenderEffect.createColorFilterEffect(new BlendModeColorFilter(i2, blendMode2), createColorFilterEffect);
                Intrinsics.checkNotNullExpressionValue(createColorFilterEffect, "createColorFilterEffect(...)");
            }
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(createColorFilterEffect, view);
        }
    }

    @JvmStatic
    public static final void f(ImageView imageView, float f, float f2) {
        Intrinsics.checkNotNullParameter(imageView, "targetView");
        if (c()) {
            OplusViewBackgroundRenderEffect.setBackgroundRenderEffect(OplusRenderEffect.createGradientBlurEffect(f, f2, true, 3.0f, 1, 0, 0), imageView);
        }
    }
}
