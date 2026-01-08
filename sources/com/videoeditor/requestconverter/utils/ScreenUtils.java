package com.videoeditor.requestconverter.utils;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Toast;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;

/* loaded from: classes4.dex */
public class ScreenUtils {
    private static final int COLOR_RGB_WHITE_WITH_ALPHA = 16777215;
    private static final float DP_TO_PX_OFFSET = 0.5f;
    private static final float SCREEN_RATIO_DEFAULT = 0.5f;
    public static final int SEC_PER_MINUTE = 60;
    public static final int STATUS_BAR_CONTENT_COLOR_BLACK = 1;
    public static final int STATUS_BAR_CONTENT_COLOR_WHITE = 0;
    public static final int SYSTEM_UI_FLAG_OP_STATUS_BAR_TINT = 8192;
    private static final String TAG = "ScreenUtils";
    public static final int TIME_LIMIT_MS = 1000;
    public static boolean sHasNavigationBar = false;
    private static int sNavigationBarHeight;
    private static int sScreenHeight;
    private static int sScreenWidth;
    private static int sStatusBarHeight;
    private static int sThumbnailSize;
    private static Toast sToast;

    public static int alphaColor(int i, float f) {
        return (i & 16777215) | (((int) (f * 255.0f)) << 24);
    }

    public static void clearNavigationBar(Window window) {
        if (window != null) {
            window.clearFlags(Integer.MIN_VALUE);
        }
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    private static int getNavigationBarHeight(Context context) {
        int i;
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier <= 0 || !hasNavigationBar(context)) {
            i = 0;
        } else {
            i = resources.getDimensionPixelSize(identifier);
        }
        Debugger.d(TAG, "getNavigationBarHeight, navigationBarHeight = " + i);
        return i;
    }

    public static int getNormalNavigationBarHeight(Context context) {
        if (hasNavigationBar(context)) {
            return sNavigationBarHeight;
        }
        return 0;
    }

    public static int getScreenHeight() {
        return sScreenHeight;
    }

    public static float getScreenRatio() {
        int i = sScreenHeight;
        if (i == 0) {
            return 0.5f;
        }
        return ((float) sScreenWidth) / ((float) i);
    }

    public static int getScreenWidth() {
        return sScreenWidth;
    }

    public static int getShowingNavigationBarHeight() {
        if (isNavigationBarShowing()) {
            return sNavigationBarHeight;
        }
        return 0;
    }

    public static int getStatusBarHeight() {
        return sStatusBarHeight;
    }

    public static int getThumbnailSize() {
        return sThumbnailSize;
    }

    @SuppressLint({"PrivateApi"})
    public static boolean hasNavigationBar(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("config_showNavigationBar", "bool", "android");
        if (identifier > 0) {
            sHasNavigationBar = resources.getBoolean(identifier);
        }
        try {
            Class<?> cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
            String str = (String) cls.getMethod("get", String.class).invoke(cls, "qemu.hw.mainkeys");
            if ("1".equals(str)) {
                sHasNavigationBar = false;
            } else if ("0".equals(str)) {
                sHasNavigationBar = true;
            }
        } catch (Exception e) {
            Debugger.w(TAG, "hasNavigationBar, e " + e);
        }
        return sHasNavigationBar;
    }

    public static void hideNavigationBar(Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            window.getDecorView().setSystemUiVisibility(2566);
        }
    }

    public static void hideStatusBar(Window window) {
        if (window != null && (window.getAttributes().flags & 1024) == 0) {
            window.setFlags(1024, 1024);
        }
    }

    public static void initDisplayInfo(Context context) {
        hasNavigationBar(context);
        setScreenWidth(context);
    }

    public static boolean isLayoutRtl(Context context) {
        if (context.getResources().getConfiguration().getLayoutDirection() == 1) {
            return true;
        }
        return false;
    }

    public static boolean isNavigationBarShowing() {
        boolean z = false;
        if (!sHasNavigationBar) {
            return false;
        }
        if (1 == SystemProperties.getInt("oppo.hide.navigationbar", 0)) {
            z = true;
        }
        return !z;
    }

    public static boolean isNavigationBarTransparent(Window window) {
        if (window == null || window.getNavigationBarColor() != 0) {
            return false;
        }
        return true;
    }

    public static boolean isNightMode(Context context) {
        if (32 == (context.getResources().getConfiguration().uiMode & 48)) {
            return true;
        }
        return false;
    }

    public static void setImmersiveStatusBar(Activity activity) {
        setImmersiveStatusBar(activity.getApplicationContext(), activity.getWindow());
    }

    public static void setLightsOutMode(View view, boolean z) {
        int i;
        Debugger.d(TAG, "setLightsOutMode view = " + view + ", enabled = " + z);
        if (view != null) {
            if (z) {
                i = 1284;
            } else {
                i = VideoUtils.VIDEO_RESOLUTION_1280;
            }
            view.setSystemUiVisibility(i | 512);
        }
    }

    public static void setNavigationBarColor(Window window, int i) {
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setNavigationBarColor(i);
        }
    }

    public static void setNavigationBarColorResId(Window window, int i) {
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setNavigationBarColor(window.getContext().getColor(i));
        }
    }

    public static void setScreenWidth(Context context) {
        int i;
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        if (i2 < i3) {
            i = i2;
        } else {
            i = i3;
        }
        if (i2 < i3) {
            i2 = i3;
        }
        sScreenWidth = i;
        sScreenHeight = i2;
        sStatusBarHeight = getStatusBarHeight(context);
        sNavigationBarHeight = getNavigationBarHeight(context);
    }

    public static void setStatusBarColor(Window window, int i) {
        if (window != null) {
            window.addFlags(Integer.MIN_VALUE);
            window.setStatusBarColor(i);
        }
    }

    public static void setStatusBarContentColor(Activity activity, int i) {
        setStatusBarContentColor(activity.getWindow(), i);
    }

    public static void showNavigationBar(Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            window.getDecorView().setSystemUiVisibility(0);
        }
    }

    public static void showStatusBar(Window window) {
        if (window != null && (window.getAttributes().flags & 1024) != 0) {
            window.setFlags(0, 1024);
        }
    }

    public static void transparentStatusBarAndNavigationBar(Window window, boolean z) {
        if (window != null) {
            if (SDKUtils.hasN()) {
                window.addFlags(Integer.MIN_VALUE);
                window.setNavigationBarColor(0);
                View decorView = window.getDecorView();
                if (z) {
                    decorView.setSystemUiVisibility(1024);
                } else {
                    decorView.setSystemUiVisibility(256);
                }
                window.setStatusBarColor(0);
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            setStatusBarContentColor(window, 0);
        }
    }

    private static int getStatusBarHeight(Context context) {
        int identifier = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            try {
                return context.getResources().getDimensionPixelSize(identifier);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return 0;
    }

    public static void setImmersiveStatusBar(Context context, Window window) {
        window.addFlags(Integer.MIN_VALUE);
        View decorView = window.getDecorView();
        if (decorView != null) {
            decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
        }
    }

    public static void hideStatusBar(Activity activity) {
        hideStatusBar(activity.getWindow());
    }

    public static void setNavigationBarColor(Context context, int i) {
        if (context instanceof Activity) {
            setNavigationBarColor(((Activity) context).getWindow(), i);
        }
    }

    public static void setStatusBarContentColor(Window window, int i) {
        View decorView = window.getDecorView();
        Debugger.d(TAG, "setStatusBarContentColor decorView = " + decorView);
        if (decorView != null) {
            if (i == 0) {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() & -8193);
            } else if (i == 1) {
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
        }
    }

    public static void showStatusBar(Activity activity) {
        showStatusBar(activity.getWindow());
    }
}
