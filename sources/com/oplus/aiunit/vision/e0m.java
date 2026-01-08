package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.annotation.ColorInt;
import androidx.annotation.StyleRes;
import androidx.core.content.ContextCompat;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.basebiz.R$style;
import com.oplus.gallery.basebiz.uikit.activity.BaseActivity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThemeHelper.kt */
/* loaded from: classes8.dex */
public final class e0m {
    @JvmStatic
    @ColorInt
    public static final int a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (bq4.e("feature_is_support_hassel_device", false, 6)) {
            return ContextCompat.getColor(context, R$color.color_container_theme_hassel);
        }
        return ContextCompat.getColor(context, R$color.base_editor_theme_color);
    }

    @JvmStatic
    @ColorInt
    public static final int b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (bq4.e("feature_is_support_hassel_device", false, 6)) {
            return ContextCompat.getColor(context, R$color.color_container_theme_halftone_hassel);
        }
        return ContextCompat.getColor(context, com.support.appcompat.R$color.coui_color_container_theme_halftone_yellow_light);
    }

    @JvmStatic
    @StyleRes
    public static final int c() {
        if (bq4.e("feature_is_support_hassel_device", false, 6)) {
            return R$style.VideoEditor_Theme_Hassel;
        }
        return R$style.VideoEditor_Theme;
    }

    @JvmStatic
    public static final int d(BaseActivity baseActivity) {
        Intrinsics.checkNotNullParameter(baseActivity, "context");
        if (bq4.e("feature_is_support_hassel_device", false, 6)) {
            return baseActivity.getResources().getColor(R$color.base_editor_theme_color_hassel_device_light, null);
        }
        return baseActivity.getResources().getColor(R$color.base_editor_theme_color_light, null);
    }
}
