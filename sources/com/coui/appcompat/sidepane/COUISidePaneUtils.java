package com.coui.appcompat.sidepane;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.support.sidenavigationbar.R$dimen;

/* loaded from: classes5.dex */
public class COUISidePaneUtils {
    private static final int LARGE_SCREEN_HEIGHT_DP_THRESHOLD = 900;
    private static final int LARGE_SCREEN_WIDTH_DP_THRESHOLD = 600;
    private static final int SMALLEST_SCREEN_HEIGHT_DP_THRESHOLD = 480;
    private static final int SMALLEST_SCREEN_WIDTH_DP_THRESHOLD = 600;
    private static final float START_EDIT_ICON_ALPHA_OFFSET = 0.9f;

    public static boolean isInMultiWindowMode(Activity activity) {
        if (activity == null || !activity.isInMultiWindowMode()) {
            return false;
        }
        return true;
    }

    public static boolean isLargeScreenStyle(Context context) {
        if (context.getResources().getConfiguration().screenWidthDp < 600 || context.getResources().getConfiguration().screenHeightDp < 900) {
            return false;
        }
        return true;
    }

    public static boolean isMediumScreenStyle(Activity activity) {
        if (activity.getResources().getConfiguration().screenWidthDp < 600 || (activity.getResources().getConfiguration().screenHeightDp < 480 && !isInMultiWindowMode(activity))) {
            return false;
        }
        return true;
    }

    public static void makeFirstEditIconAnim(float f, View view, Context context) {
        if (f <= 1.0f && f >= 0.0f) {
            if (f >= 0.9f) {
                view.setAlpha((f - 0.9f) / 0.100000024f);
                view.setVisibility(0);
                return;
            }
            view.setAlpha(0.0f);
            view.setVisibility(8);
        }
    }

    public static void makeSecToolbarAnim(float f, View view, Context context) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart((int) ((1.0f - f) * ((float) context.getResources().getDimensionPixelOffset(R$dimen.coui_side_pane_layout_toolbar_margin_start))));
        }
    }

    public static void restoreInstanceToolbar(View view, Context context) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(context.getResources().getDimensionPixelOffset(R$dimen.coui_side_pane_layout_toolbar_margin_start));
        }
    }
}
