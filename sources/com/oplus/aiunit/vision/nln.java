package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Color;
import android.graphics.Outline;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewOutlineProvider;
import androidx.annotation.ColorRes;
import androidx.core.view.OneShotPreDrawListener;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.widget.BlurButtonWrapperView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: ViewBlurHelper.kt */
@SourceDebugExtension({"SMAP\nViewBlurHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewBlurHelper.kt\ncom/oplus/gallery/basebiz/helper/ViewBlurHelperKt\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,268:1\n84#2:269\n*S KotlinDebug\n*F\n+ 1 ViewBlurHelper.kt\ncom/oplus/gallery/basebiz/helper/ViewBlurHelperKt\n*L\n56#1:269\n*E\n"})
/* loaded from: classes8.dex */
public final class nln {

    /* compiled from: View.kt */
    @SourceDebugExtension({"SMAP\nView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 View.kt\nandroidx/core/view/ViewKt$doOnPreDraw$1\n+ 2 ViewBlurHelper.kt\ncom/oplus/gallery/basebiz/helper/ViewBlurHelperKt\n*L\n1#1,432:1\n57#2,2:433\n*E\n"})
    /* loaded from: classes8.dex */
    public static final class a implements Runnable {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f7646a;
        public final /* synthetic */ View b;

        public a(View view, View view2) {
            this.f7646a = view;
            this.b = view2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.b.setVisibility(0);
        }
    }

    /* compiled from: ViewBlurHelper.kt */
    /* loaded from: classes8.dex */
    public static final class b extends ViewOutlineProvider {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ View f7647a;
        public final /* synthetic */ Float b;

        public b(View view, Float f) {
            this.f7647a = view;
            this.b = f;
        }

        @Override // android.view.ViewOutlineProvider
        public final void getOutline(View view, Outline outline) {
            float f;
            Intrinsics.checkNotNullParameter(outline, "outline");
            View view2 = this.f7647a;
            Rect rect = new Rect(0, 0, view2.getWidth(), view2.getHeight());
            Float f2 = this.b;
            if (f2 != null) {
                f = f2.floatValue();
            } else {
                f = ((float) view2.getHeight()) / 2.0f;
            }
            outline.setRoundRect(rect, f);
        }
    }

    public static final void a(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view.getVisibility() == 0) {
            view.setVisibility(4);
            OneShotPreDrawListener.add(view, new a(view, view));
        }
    }

    public static final int b(Context context, @ColorRes int i, float f) {
        int color = context.getColor(i);
        return Color.argb((int) (((float) Color.alpha(color)) * f), Color.red(color), Color.green(color), Color.blue(color));
    }

    public static void c(BlurButtonWrapperView blurButtonWrapperView, boolean z, float f, int i, int i2) {
        if ((i2 & 2) != 0) {
            f = 1.0f;
        }
        if ((i2 & 4) != 0) {
            i = R$color.base_blur_button_color;
        }
        Intrinsics.checkNotNullParameter(blurButtonWrapperView, "<this>");
        View blurLayerView = blurButtonWrapperView.getBlurLayerView();
        if (!z) {
            Intrinsics.checkNotNullParameter(blurLayerView, "<this>");
            nj1.a(blurLayerView);
            Context context = blurLayerView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            int b2 = b(context, R$color.base_button_color_not_immersive, f);
            Intrinsics.checkNotNullParameter(blurLayerView, "<this>");
            blurLayerView.setBackgroundColor(b2);
            f(blurLayerView, null);
            return;
        }
        d(blurLayerView, f, i, null, 4);
    }

    public static void d(View view, float f, int i, Float f2, int i2) {
        BlendMode blendMode;
        int i3;
        int i4;
        if ((i2 & 1) != 0) {
            f = 1.0f;
        }
        if ((i2 & 2) != 0) {
            i = R$color.base_blur_button_color;
        }
        if ((i2 & 4) != 0) {
            f2 = null;
        }
        Intrinsics.checkNotNullParameter(view, "<this>");
        boolean b2 = nj1.b();
        if (COUIDarkModeUtil.isNightMode(view.getContext())) {
            blendMode = BlendMode.OVERLAY;
        } else {
            blendMode = BlendMode.COLOR_DODGE;
        }
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        if (b2) {
            i3 = R$color.base_blur_button_blend_color_first;
        } else {
            i3 = R$color.base_blur_disable_button_blend_color;
        }
        int b3 = b(context, i3, f);
        BlendMode blendMode2 = BlendMode.LUMINOSITY;
        if (b2) {
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            i4 = b(context2, R$color.base_blur_button_blend_color_second, f);
        } else {
            i4 = 0;
        }
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        if (!b2) {
            i = R$color.base_blur_disable_button_color;
        }
        int b4 = b(context3, i, f);
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setBackgroundColor(b4);
        f(view, f2);
        if (!b2) {
            Intrinsics.checkNotNullParameter(view, "<this>");
            nj1.a(view);
            nj1.d(view, b3, blendMode, 0, BlendMode.SRC_OVER);
            return;
        }
        nj1.e(view, b3, blendMode, i4, blendMode2, f * 120.0f);
    }

    public static final void e(View view, float f, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (!nj1.b() || !z) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            view.setBackgroundColor(b(context, R$color.base_blur_disable_tab_bg_color, f));
            Intrinsics.checkNotNullParameter(view, "<this>");
            nj1.a(view);
            return;
        }
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        view.setBackgroundColor(b(context2, R$color.base_blur_tab_bg_color, f));
        Context context3 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        nj1.e(view, b(context3, R$color.base_blur_tab_bg_blend_color, f), BlendMode.COLOR_DODGE, 0, BlendMode.SRC_OVER, f * 120.0f);
    }

    public static final void f(View view, Float f) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        view.setOutlineProvider(new b(view, f));
        view.setClipToOutline(true);
    }
}
