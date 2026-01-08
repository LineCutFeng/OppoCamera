package com.oplus.aiunit.vision;

import android.content.Context;
import com.oplus.gallery.photoeditor.R$color;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ThemeColorConfigHelper.kt */
/* loaded from: classes10.dex */
public final class vzl {
    @JvmStatic
    public static final int a() {
        if (bq4.e("feature_is_support_hassel_device", false, 6)) {
            return R$color.picture3d_editor_text_selector_hassel;
        }
        return R$color.picture3d_editor_text_selector;
    }

    @JvmStatic
    public static final int b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (bq4.e("feature_is_support_hassel_device", false, 6)) {
            return context.getResources().getColor(com.oplus.gallery.basebiz.R$color.base_editor_theme_color_hassel_device, null);
        }
        return context.getResources().getColor(com.oplus.gallery.basebiz.R$color.base_editor_theme_color, null);
    }
}
