package com.coui.appcompat.rippleutil;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import androidx.annotation.DrawableRes;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.state.COUIMaskRippleDrawable;
import com.coui.appcompat.state.COUIStateEffectDrawable;

/* loaded from: classes5.dex */
public class COUIRippleDrawableUtil {
    public static Drawable getRippleDrawable(Context context, @DrawableRes int i, int i2) {
        return context.getDrawable(i);
    }

    public static void setIconPressRippleDrawable(View view, int i) {
        if (view != null) {
            COUIMaskRippleDrawable cOUIMaskRippleDrawable = new COUIMaskRippleDrawable(view.getContext());
            cOUIMaskRippleDrawable.setCircleRippleMask(i);
            view.setBackground(new COUIStateEffectDrawable(new Drawable[]{cOUIMaskRippleDrawable}));
            COUIDarkModeUtil.setForceDarkAllow(view, false);
        }
    }

    public static void setPressRippleDrawable(View view, int i) {
        if (view != null) {
            view.setBackground(new COUIPressRippleDrawable(view.getContext(), i));
        }
    }

    public static void setRadiusAdaptation(RippleDrawable rippleDrawable, int i) {
        rippleDrawable.setRadius(i);
    }

    public static void setPressRippleDrawable(View view, int i, boolean z) {
        if (view != null) {
            view.setBackground(new COUIPressRippleDrawable(view.getContext(), i, z));
        }
    }
}
