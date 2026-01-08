package com.oplus.aiunit.vision;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.WindowManager;
import com.heytap.cloudkit.libpay.R$dimen;

/* compiled from: CloudResponsiveUtil.java */
/* loaded from: classes6.dex */
public final class lq3 {
    public static boolean a(Context context) {
        Point point = new Point();
        Rect bounds = ((WindowManager) context.getApplicationContext().getSystemService("window")).getMaximumWindowMetrics().getBounds();
        point.x = bounds.width();
        int height = bounds.height();
        point.y = height;
        if (Math.min(point.x, height) < context.getResources().getDimensionPixelSize(R$dimen.cloudkit_medium_window_base_width)) {
            return true;
        }
        return false;
    }

    public static boolean b(Context context) {
        char c;
        int i = context.getResources().getDisplayMetrics().widthPixels;
        if (i < context.getResources().getDimensionPixelSize(R$dimen.cloudkit_medium_window_base_width)) {
            c = 0;
        } else if (i < context.getResources().getDimensionPixelSize(R$dimen.cloudkit_expanded_window_base_width)) {
            c = 1;
        } else {
            c = 5;
        }
        if (c == 0) {
            return true;
        }
        return false;
    }
}
