package com.coui.appcompat.darkmode;

import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.LightingColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;

/* loaded from: classes5.dex */
public class COUIDarkModeUtil {
    private static final int COLOR_DDDDDD = -2236963;
    private static final int ZERO = 0;

    private static ColorFilter getDarkFilter() {
        return new LightingColorFilter(COLOR_DDDDDD, 0);
    }

    public static boolean isNightMode(Context context) {
        if (32 == (context.getResources().getConfiguration().uiMode & 48)) {
            return true;
        }
        return false;
    }

    public static int makeDark(int i) {
        float[] fArr = new float[3];
        ColorUtils.colorToHSL(i, fArr);
        float f = fArr[2];
        float f2 = 1.0f - f;
        if (f2 >= f) {
            return i;
        }
        fArr[2] = f2;
        return ColorUtils.HSLToColor(fArr);
    }

    public static int makeDarkLimit(int i, float f) {
        float[] fArr = new float[3];
        ColorUtils.colorToHSL(i, fArr);
        float max = Math.max(f, 1.0f - fArr[2]);
        if (max >= fArr[2]) {
            return i;
        }
        fArr[2] = max;
        return ColorUtils.HSLToColor(fArr);
    }

    public static void makeDrawableDark(Drawable drawable) {
        if (drawable != null) {
            drawable.setColorFilter(getDarkFilter());
        }
    }

    public static void makeImageViewDark(ImageView imageView) {
        if (imageView != null) {
            imageView.setColorFilter(getDarkFilter());
        }
    }

    public static int makeLight(int i) {
        float[] fArr = new float[3];
        ColorUtils.colorToHSL(i, fArr);
        float f = fArr[2];
        float f2 = 1.0f - f;
        if (f2 <= f) {
            return i;
        }
        fArr[2] = f2;
        return ColorUtils.HSLToColor(fArr);
    }

    public static void setForceDarkAllow(View view, boolean z) {
        view.setForceDarkAllowed(z);
    }
}
