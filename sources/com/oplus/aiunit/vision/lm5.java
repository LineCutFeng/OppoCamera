package com.oplus.aiunit.vision;

import android.app.Activity;
import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.hardware.display.DisplayManager;
import android.view.Display;
import androidx.annotation.ColorInt;
import com.coui.appcompat.darkmode.COUIDarkModeHelper;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.oplus.dmp.sdk.index.IndexProtocol;

/* compiled from: DisplayUtils.java */
/* loaded from: classes9.dex */
public final class lm5 {
    public static int a(@ColorInt int i, Context context) {
        if (context == null) {
            return i;
        }
        if (COUIDarkModeUtil.isNightMode(context)) {
            return COUIDarkModeHelper.getInstance().makeDark(i);
        }
        return i;
    }

    public static Point b(Activity activity) {
        Point point = new Point();
        Rect bounds = activity.getWindowManager().getCurrentWindowMetrics().getBounds();
        point.x = bounds.width();
        point.y = bounds.height();
        return point;
    }

    public static boolean c(Context context) {
        DisplayManager displayManager;
        Display[] displays;
        if (context == null || (displayManager = (DisplayManager) context.getSystemService(IndexProtocol.CONFIG_DISPLAY)) == null || (displays = displayManager.getDisplays()) == null) {
            return false;
        }
        for (Display display : displays) {
            Display.HdrCapabilities hdrCapabilities = display.getHdrCapabilities();
            if (hdrCapabilities != null && hdrCapabilities.getSupportedHdrTypes().length > 0) {
                return true;
            }
        }
        return false;
    }
}
