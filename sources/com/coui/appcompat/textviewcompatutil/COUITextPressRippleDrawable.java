package com.coui.appcompat.textviewcompatutil;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.RippleDrawable;
import android.os.Build;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.oplus.gallery.videoeditorpage.video.business.caption.adapter.data.ColorItem;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;

@RequiresApi(api = 23)
/* loaded from: classes5.dex */
public class COUITextPressRippleDrawable extends RippleDrawable {
    @ColorInt
    private static final int TRANSPARENT = Color.parseColor(ColorItem.CLEAR_COLOR_HEX_STRING);
    public static final int U = 34;

    public COUITextPressRippleDrawable(@NonNull Context context) {
        this(context, false);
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
    public COUITextPressRippleDrawable(@androidx.annotation.NonNull android.content.Context r4, boolean r5) {
        /*
            r3 = this;
            int r0 = parseThemeColor()
            int r0 = com.coui.appcompat.contextutil.COUIContextUtil.getAttrColor(r4, r0)
            int r1 = com.coui.appcompat.textviewcompatutil.COUITextPressRippleDrawable.TRANSPARENT
            android.content.res.ColorStateList r0 = com.coui.appcompat.statelistutil.COUIStateListUtil.createColorStateList(r0, r1)
            android.graphics.drawable.ColorDrawable r2 = new android.graphics.drawable.ColorDrawable
            r2.<init>(r1)
            com.coui.appcompat.textviewcompatutil.COUITextPressMaskDrawable r1 = new com.coui.appcompat.textviewcompatutil.COUITextPressMaskDrawable
            r1.<init>()
            r3.<init>(r0, r2, r1)
            if (r5 != 0) goto L_0x0020
            r3.initPadding(r4)
        L_0x0020:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.coui.appcompat.textviewcompatutil.COUITextPressRippleDrawable.<init>(android.content.Context, boolean):void");
    }
}
