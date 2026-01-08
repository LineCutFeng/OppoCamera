package com.coui.appcompat.panel;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.provider.Settings;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowInsets;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.coui.appcompat.orientationutil.COUIOrientationUtil;
import com.coui.appcompat.uiutil.FollowHandManager;
import com.coui.appcompat.uiutil.UIUtil;
import com.support.panel.R$dimen;

/* loaded from: classes5.dex */
public class COUIPanelMultiWindowUtils {
    private static final int DEFAULT_MARGIN_TOP = 40;
    private static final float LARGEST_SCREEN_HEIGHT_DP_THRESHOLD = 809.0f;
    private static final int NAV_STATE_SWIPE_SIDE_GESTURE = 3;
    private static final int SETTING_CLOSE_FLAG = 0;
    private static final int SETTING_OPEN_FLAG = 1;
    private static final float SMALLEST_SCREEN_WIDTH_DP_THRESHOLD = 600.0f;
    private static final float TWO_THIRDS = 0.66f;

    public static Activity contextToActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static int dp2px(Context context, int i) {
        return Double.valueOf(((double) (context.getResources().getDisplayMetrics().density * ((float) i))) + 0.5d).intValue();
    }

    public static int getCurrentPanelWindowVisibleHeight(@NonNull Activity activity, Configuration configuration) {
        Rect currentWindowVisibleRect;
        int i = (!isInMultiWindowMode(activity) || (currentWindowVisibleRect = getCurrentWindowVisibleRect(activity)) == null) ? 0 : currentWindowVisibleRect.bottom - currentWindowVisibleRect.top;
        return i == 0 ? getPanelNormalVisibleHeight(activity, configuration) : i;
    }

    public static int getCurrentWindowVisibleHeight(@NonNull Activity activity, Configuration configuration) {
        int i;
        Rect currentWindowVisibleRect;
        if (!isInMultiWindowMode(activity) || (currentWindowVisibleRect = getCurrentWindowVisibleRect(activity)) == null) {
            i = 0;
        } else {
            i = currentWindowVisibleRect.bottom - currentWindowVisibleRect.top;
        }
        if (i == 0) {
            return getNormalVisibleHeight(activity, configuration);
        }
        return i;
    }

    public static Rect getCurrentWindowVisibleRect(Activity activity) {
        if (activity == null) {
            return null;
        }
        View decorView = activity.getWindow().getDecorView();
        Rect rect = new Rect();
        decorView.getGlobalVisibleRect(rect);
        return rect;
    }

    public static int getNormalVisibleHeight(Context context, Configuration configuration) {
        boolean z;
        int i = 0;
        if (context == null) {
            return 0;
        }
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int screenHeightRealSize = UIUtil.getScreenHeightRealSize(context);
        int statusBarHeight = getStatusBarHeight(context);
        if (COUINavigationBarUtil.isNavigationBarShow(context)) {
            if (((float) configuration.screenWidthDp) >= SMALLEST_SCREEN_WIDTH_DP_THRESHOLD) {
                z = true;
            } else {
                z = false;
            }
            if (z || isPortrait(configuration)) {
                i = COUINavigationBarUtil.getNavigationBarHeight(context);
            }
        }
        return (screenHeightRealSize - statusBarHeight) - i;
    }

    public static int getPanelMarginBottom(Context context, Configuration configuration) {
        if (context == null || configuration == null) {
            return 0;
        }
        int i = configuration.screenWidthDp;
        boolean z = true;
        boolean z2 = (configuration.screenLayout & 15) == 1;
        if (configuration.orientation != 2) {
            z = false;
        }
        if (((float) i) < SMALLEST_SCREEN_WIDTH_DP_THRESHOLD && (z2 || !z)) {
            return 0;
        }
        if (getStatusBarHeight(context) == 0) {
            return context.createConfigurationContext(configuration).getResources().getDimensionPixelOffset(R$dimen.coui_bottom_sheet_margin_vertical_without_status_bar);
        }
        return context.createConfigurationContext(configuration).getResources().getDimensionPixelOffset(R$dimen.coui_bottom_sheet_margin_bottom_default);
    }

    public static int getPanelMaxHeight(@NonNull Context context, Configuration configuration) {
        int i;
        int i2;
        if (context == null) {
            return 0;
        }
        Activity contextToActivity = contextToActivity(context);
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        if (contextToActivity != null) {
            i2 = getCurrentPanelWindowVisibleHeight(contextToActivity, configuration);
            i = getPanelMarginBottom(context, configuration);
        } else {
            i2 = getPanelNormalVisibleHeight(context, configuration);
            i = getPanelMarginBottom(context, configuration);
        }
        return Math.min(i2 - i, getPanelPercentFrameLayoutMaxHeight(context, context.getResources().getDimensionPixelOffset(R$dimen.coui_panel_max_height)));
    }

    public static int getPanelNormalVisibleHeight(Context context, Configuration configuration) {
        int i = 0;
        if (context == null) {
            return 0;
        }
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int screenHeightRealSize = UIUtil.getScreenHeightRealSize(context);
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_panel_min_padding_top);
        if (getStatusBarHeight(context) == 0) {
            dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_bottom_sheet_margin_vertical_without_status_bar);
        }
        boolean isNavigationBarShow = COUINavigationBarUtil.isNavigationBarShow(context);
        boolean z = true;
        boolean z2 = ((configuration.screenLayout & 15) == 2) && (configuration.orientation == 2);
        if (isNavigationBarShow) {
            if (((float) configuration.screenWidthDp) < SMALLEST_SCREEN_WIDTH_DP_THRESHOLD) {
                z = false;
            }
            if ((z || isPortrait(configuration)) && isVirtualNavigation(context) && !z2) {
                i = COUINavigationBarUtil.getNavigationBarHeight(context);
            }
        }
        return (screenHeightRealSize - dimensionPixelOffset) - i;
    }

    public static int getStatusBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    @RequiresApi(api = 30)
    public static int getStatusBarHeightAfterR(WindowInsets windowInsets) {
        return Math.abs(windowInsets.getInsets(WindowInsets.Type.statusBars()).bottom - windowInsets.getInsets(WindowInsets.Type.statusBars()).top);
    }

    public static boolean isDisplayInHorizontal(Activity activity) {
        if (activity == null || activity.getResources().getConfiguration().orientation != 2 || !isInMultiWindowMode(activity)) {
            return false;
        }
        View decorView = activity.getWindow().getDecorView();
        Rect rect = new Rect();
        decorView.getWindowVisibleDisplayFrame(rect);
        if (((float) (rect.right - rect.left)) < ((float) UIUtil.getScreenWidthRealSize(activity)) * TWO_THIRDS) {
            return true;
        }
        return false;
    }

    public static boolean isDisplayInPrimaryScreen(Activity activity) {
        if (activity == null) {
            return true;
        }
        int statusBarHeight = getStatusBarHeight(activity);
        int[] iArr = new int[2];
        activity.getWindow().getDecorView().getLocationOnScreen(iArr);
        if (iArr[0] > statusBarHeight || iArr[1] > statusBarHeight) {
            return false;
        }
        return true;
    }

    public static boolean isDisplayInUpperWindow(Activity activity) {
        if (activity == null) {
            return true;
        }
        int[] iArr = new int[2];
        activity.getWindow().getDecorView().getLocationOnScreen(iArr);
        if (iArr[1] <= getStatusBarHeight(activity)) {
            return true;
        }
        return false;
    }

    public static boolean isInMultiWindowMode(Activity activity) {
        if (activity == null || !activity.isInMultiWindowMode()) {
            return false;
        }
        return true;
    }

    public static boolean isLand(@NonNull Context context) {
        if (context.getResources().getConfiguration().orientation == 2) {
            return true;
        }
        return false;
    }

    public static boolean isLargeHeightScreen(Context context, Configuration configuration) {
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        if (((float) configuration.screenHeightDp) > LARGEST_SCREEN_HEIGHT_DP_THRESHOLD) {
            return true;
        }
        return false;
    }

    public static boolean isNormalLandScreen(Context context, Configuration configuration) {
        boolean z;
        boolean z2;
        if (context == null || configuration == null) {
            return false;
        }
        if ((configuration.screenLayout & 15) == 2) {
            z = true;
        } else {
            z = false;
        }
        if (configuration.orientation == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z || !z2) {
            return false;
        }
        return true;
    }

    public static boolean isNormalScreen(Context context, Configuration configuration) {
        if (context == null || configuration == null || (configuration.screenLayout & 15) != 2) {
            return false;
        }
        return true;
    }

    public static boolean isPortrait(@NonNull Context context) {
        return isPortrait(context.getResources().getConfiguration());
    }

    public static boolean isSmallScreen(Context context, Configuration configuration) {
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        if (((float) configuration.screenWidthDp) < SMALLEST_SCREEN_WIDTH_DP_THRESHOLD) {
            return true;
        }
        return false;
    }

    public static boolean isTaskBarShowInApp(Context context) {
        if (Settings.System.getInt(context.getContentResolver(), "enable_launcher_taskbar", 0) == 1) {
            return true;
        }
        return false;
    }

    public static boolean isVirtualNavigation(Context context) {
        if (Settings.Secure.getInt(context.getContentResolver(), "hide_navigationbar_enable", 0) != 3) {
            return true;
        }
        return false;
    }

    public static boolean isPortrait(@NonNull Configuration configuration) {
        return configuration.orientation == 1;
    }

    public static int getStatusBarHeight(WindowInsets windowInsets, Context context) {
        return getStatusBarHeightAfterR(windowInsets);
    }

    public static int getCurrentPanelWindowVisibleHeight(@NonNull Activity activity, Configuration configuration, WindowInsets windowInsets) {
        int i;
        if (isInMultiWindowMode(activity)) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            activity.getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
            int dimensionPixelOffset = activity.getResources().getDimensionPixelOffset(R$dimen.coui_panel_min_padding_top);
            if (getStatusBarHeight(windowInsets, activity) == 0) {
                dimensionPixelOffset = activity.getResources().getDimensionPixelOffset(R$dimen.coui_bottom_sheet_margin_vertical_without_status_bar);
            }
            i = (displayMetrics.heightPixels - windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom) - dimensionPixelOffset;
        } else {
            i = 0;
        }
        return i == 0 ? getPanelNormalVisibleHeight(activity, configuration, windowInsets) : i;
    }

    @Deprecated
    public static int getPanelMarginBottom(Context context, Configuration configuration, WindowInsets windowInsets, boolean z) {
        return getPanelMarginBottom(context, configuration, windowInsets, z, false);
    }

    @Deprecated
    public static int getPanelMaxHeight(@NonNull Context context, Configuration configuration, WindowInsets windowInsets, boolean z) {
        return getPanelMaxHeight(context, configuration, windowInsets, z, false);
    }

    public static int getPanelMarginBottom(Context context, Configuration configuration, WindowInsets windowInsets, boolean z, boolean z2) {
        if (context == null || configuration == null || z) {
            return 0;
        }
        int i = configuration.screenWidthDp;
        boolean z3 = true;
        boolean z4 = (configuration.screenLayout & 15) == 1;
        if (configuration.orientation != 2) {
            z3 = false;
        }
        if (((float) i) < SMALLEST_SCREEN_WIDTH_DP_THRESHOLD && (z4 || !z3)) {
            return 0;
        }
        int i2 = windowInsets.getInsets(WindowInsets.Type.navigationBars()).bottom;
        if ((context.getResources().getConfiguration().screenLayout & 48) == 32) {
            return Math.max(0, context.createConfigurationContext(configuration).getResources().getDimensionPixelOffset(R$dimen.coui_bottom_sheet_margin_bottom_smallland_default) - i2);
        }
        int dimensionPixelOffset = context.createConfigurationContext(configuration).getResources().getDimensionPixelOffset(R$dimen.coui_bottom_sheet_margin_bottom_default);
        if (z2) {
            return dimensionPixelOffset;
        }
        return Math.max(0, (!FollowHandManager.ifWidthDpIsFullScreen(context) || !COUIOrientationUtil.isInMultiWindowMode(contextToActivity(context)) || isVirtualNavigation(context) || !isTaskBarShowInApp(context)) ? dimensionPixelOffset - i2 : Math.max(dimensionPixelOffset, i2));
    }

    public static int getPanelMaxHeight(@NonNull Context context, Configuration configuration, WindowInsets windowInsets, boolean z, boolean z2) {
        int i;
        int i2;
        if (context == null) {
            return 0;
        }
        Activity contextToActivity = contextToActivity(context);
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        if (contextToActivity != null) {
            i2 = getCurrentPanelWindowVisibleHeight(contextToActivity, configuration, windowInsets);
            i = getPanelMarginBottom(context, configuration, windowInsets, z, z2);
        } else {
            i2 = getPanelNormalVisibleHeight(context, configuration, windowInsets);
            i = getPanelMarginBottom(context, configuration, windowInsets, z, z2);
        }
        return Math.min(i2 - i, getPanelPercentFrameLayoutMaxHeight(context, context.getResources().getDimensionPixelOffset(R$dimen.coui_panel_max_height)));
    }

    public static int getPanelNormalVisibleHeight(Context context, Configuration configuration, WindowInsets windowInsets) {
        int i = 0;
        if (context == null) {
            return 0;
        }
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int screenHeightRealSize = UIUtil.getScreenHeightRealSize(context);
        int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_panel_min_padding_top);
        if (getStatusBarHeight(windowInsets, context) == 0) {
            dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R$dimen.coui_bottom_sheet_margin_vertical_without_status_bar);
        }
        boolean isNavigationBarShow = COUINavigationBarUtil.isNavigationBarShow(context);
        boolean z = true;
        boolean z2 = ((configuration.screenLayout & 15) == 2) && (configuration.orientation == 2);
        if (isNavigationBarShow) {
            if (((float) configuration.screenWidthDp) < SMALLEST_SCREEN_WIDTH_DP_THRESHOLD) {
                z = false;
            }
            if ((z || isPortrait(configuration)) && isVirtualNavigation(context) && !z2) {
                i = COUINavigationBarUtil.getNavigationBarHeight(context);
            }
        }
        return (screenHeightRealSize - dimensionPixelOffset) - i;
    }

    public static int getPanelPercentFrameLayoutMaxHeight(Context context, int i) {
        return i;
    }
}
