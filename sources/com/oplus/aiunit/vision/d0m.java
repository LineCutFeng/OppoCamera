package com.oplus.aiunit.vision;

import android.content.Context;
import android.util.TypedValue;
import androidx.annotation.ColorInt;
import androidx.annotation.StyleRes;
import androidx.core.content.ContextCompat;
import com.oplus.gallery.collagepage.R$style;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$color;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThemeHelper.kt */
/* loaded from: classes8.dex */
public final class d0m {
    @JvmStatic
    @ColorInt
    public static final int a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = R$attr.couiColorContainerTheme;
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i, typedValue, true)) {
            return typedValue.data;
        }
        return ContextCompat.getColor(context, R$color.coui_color_container_theme_yellow);
    }

    @JvmStatic
    @StyleRes
    public static final int b() {
        if (bq4.e("feature_is_support_hassel_device", false, 6)) {
            return R$style.Theme_Collage_AlertDialog_Hassel;
        }
        return com.support.appcompat.R$style.Theme_COUI_Dark_Yellow;
    }

    @JvmStatic
    @StyleRes
    public static final int c() {
        if (bq4.e("feature_is_support_hassel_device", false, 6)) {
            return R$style.Theme_CollageActivity_Hassel;
        }
        return R$style.Theme_CollageActivity_Yellow;
    }
}
