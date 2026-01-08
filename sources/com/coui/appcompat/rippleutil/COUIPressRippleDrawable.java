package com.coui.appcompat.rippleutil;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.ColorItem;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;

/* loaded from: classes5.dex */
public class COUIPressRippleDrawable extends RippleDrawable {
    @ColorInt
    private static final int TRANSPARENT = Color.parseColor(ColorItem.CLEAR_COLOR_HEX_STRING);
    public static final int U = 34;

    public COUIPressRippleDrawable(@NonNull Context context, int i) {
        this(context, i, false);
    }

    private void initPadding(Context context) {
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.text_ripple_bg_padding_horizontal);
        int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R$dimen.text_ripple_bg_padding_vertical);
        setPadding(dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset, dimensionPixelOffset2);
    }

    private static int parseThemeColor() {
        if (Build.VERSION.SDK_INT >= 34) {
            return R$attr.couiColorPressBackground;
        }
        return R$attr.couiColorRipplePressBackground;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public COUIPressRippleDrawable(@androidx.annotation.NonNull android.content.Context r4, int r5, boolean r6) {
        /*
            r3 = this;
            int r0 = parseThemeColor()
            int r0 = com.coui.appcompat.contextutil.COUIContextUtil.getAttrColor(r4, r0)
            int r1 = com.coui.appcompat.rippleutil.COUIPressRippleDrawable.TRANSPARENT
            android.content.res.ColorStateList r0 = com.coui.appcompat.statelistutil.COUIStateListUtil.createColorStateList(r0, r1)
            android.graphics.drawable.ColorDrawable r2 = new android.graphics.drawable.ColorDrawable
            r2.<init>(r1)
            com.coui.appcompat.rippleutil.COUIPressMaskDrawable r1 = new com.coui.appcompat.rippleutil.COUIPressMaskDrawable
            r1.<init>(r5)
            r3.<init>(r0, r2, r1)
            if (r6 == 0) goto L_0x0020
            r3.initPadding(r4)
        L_0x0020:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.rippleutil.COUIPressRippleDrawable.<init>(android.content.Context, int, boolean):void");
    }
}
