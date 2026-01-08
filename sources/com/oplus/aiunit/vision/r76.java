package com.oplus.aiunit.vision;

import android.content.Context;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.component.responsiveui.ResponsiveUIModel;
import com.coui.component.responsiveui.layoutgrid.MarginType;
import com.oplus.gallery.basebiz.R$color;
import com.oplus.gallery.business_lib.viewmodel.style.StyleType;
import com.oplus.gallery.foundation.ui.R$attr;
import com.oplus.gallery.foundation.ui.R$dimen;
import com.oplus.gallery.standard_lib.graphics.StyleData;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditShortcutStyleUtils.kt */
/* loaded from: classes8.dex */
public final class r76 {
    @JvmStatic
    public static final int a(Context context, int i, int i2) {
        if (context == null || i2 <= 0) {
            return 0;
        }
        ResponsiveUIModel chooseMargin = new ResponsiveUIModel(context, i, 0).chooseMargin(MarginType.MARGIN_SMALL);
        int margin = chooseMargin.margin();
        int[] columnWidth = chooseMargin.columnWidth();
        if (columnWidth.length < i2) {
            return 0;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            margin += chooseMargin.gutter() + columnWidth[i3];
        }
        return margin;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x0150  */
    @kotlin.jvm.JvmStatic
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final com.oplus.aiunit.vision.y2n b(int r17, android.content.Context r18) {
        /*
        // Method dump skipped, instructions count: 371
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.aiunit.vision.r76.b(int, android.content.Context):com.oplus.aiunit.vision.y2n");
    }

    @JvmStatic
    public static final void c(Context context, ina ina, int i, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ina, "stylePool");
        float dimension = context.getResources().getDimension(R$dimen.common_round_drawable_frame_stroke_width);
        int color = context.getColor(R$color.common_round_drawable_frame_stroke_color);
        int attrColor = COUIContextUtil.getAttrColor(context, R$attr.gColorPressBackground);
        StyleData styleData = new StyleData();
        styleData.put(StyleData.KEY_THUMB_LAYOUT_STYLE, 0);
        styleData.put(StyleData.KEY_THUMB_LAYOUT_CORNER_RADIUS, Float.valueOf(f));
        styleData.put(StyleData.KEY_THUMB_SIZE_TYPE, Integer.valueOf(m6m.d(i)));
        styleData.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(dimension));
        styleData.put(StyleData.KEY_THUMB_STROKE_PAINT_COLOR, Integer.valueOf(color));
        styleData.put(StyleData.KEY_THUMB_BACKGROUND_PAINT_COLOR, Integer.valueOf(attrColor));
        StyleData copy = styleData.copy();
        copy.put(StyleData.KEY_THUMB_STROKE_WIDTH, Float.valueOf(dimension));
        ina.addStyle(StyleType.TYPE_THUMB_STYLE, styleData);
        ina.addStyle(StyleType.TYPE_DRAWABLE_THUMB_STYLE, copy);
    }
}
