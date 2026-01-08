package com.coui.appcompat.tablayout;

import android.content.Context;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import androidx.interpolator.view.animation.FastOutLinearInInterpolator;
import androidx.interpolator.view.animation.FastOutSlowInInterpolator;
import androidx.interpolator.view.animation.LinearOutSlowInInterpolator;
import com.coui.appcompat.animation.COUILinearInterpolator;
import com.oplus.aiunit.vision.kw5;

/* loaded from: classes5.dex */
public class COUIAnimationUtils {
    private static final int SCALE_STANDARD = 100;
    public static final Interpolator LINEAR_INTERPOLATOR = new COUILinearInterpolator();
    public static final Interpolator FAST_OUT_SLOW_IN_INTERPOLATOR = new FastOutSlowInInterpolator();
    public static final Interpolator FAST_OUT_LINEAR_IN_INTERPOLATOR = new FastOutLinearInInterpolator();
    public static final Interpolator LINEAR_OUT_SLOW_IN_INTERPOLATOR = new LinearOutSlowInInterpolator();
    public static final Interpolator DECELERATE_INTERPOLATOR = new DecelerateInterpolator();

    public static int getScaleStandard(Context context) {
        return (int) (context.getResources().getDisplayMetrics().density * 100.0f);
    }

    public static float lerp(float f, float f2, float f3) {
        return kw5.a(f2, f, f3, f);
    }

    public static int lerp(int i, int i2, float f) {
        return Math.round(f * ((float) (i2 - i))) + i;
    }
}
