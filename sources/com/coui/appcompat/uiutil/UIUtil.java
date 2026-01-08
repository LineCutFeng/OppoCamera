package com.coui.appcompat.uiutil;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Selection;
import android.text.Spannable;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.Display;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.state.DrawableStateProxy;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.aiunit.vision.kw5;
import com.support.appcompat.R$dimen;
import java.util.List;

/* loaded from: classes5.dex */
public class UIUtil {
    public static final int ANIM_LEVEL_HIGN_END = 1;
    public static final int ANIM_LEVEL_INVALID = -1;
    public static final int ANIM_LEVEL_LOW_END = 3;
    public static final int ANIM_LEVEL_MID_END = 2;
    public static final int ANIM_LEVEL_ULTRA_LOW_END = 4;
    public static final int CONSTANT_COLOR_MASK = 16777215;
    public static final int CONSTANT_INT_EIGHT = 8;
    public static final int CONSTANT_INT_EIGHTEEN = 18;
    public static final int CONSTANT_INT_ELEVEN = 11;
    public static final int CONSTANT_INT_FIFTEEN = 15;
    public static final int CONSTANT_INT_FIVE = 5;
    public static final int CONSTANT_INT_FORE = 4;
    public static final int CONSTANT_INT_FOURTEEN = 14;
    public static final int CONSTANT_INT_NINE = 9;
    public static final int CONSTANT_INT_NINETY = 90;
    public static final int CONSTANT_INT_ONE_HUNDRED = 100;
    public static final int CONSTANT_INT_ONE_HUNDRED_TEENTY = 120;
    public static final int CONSTANT_INT_ONE_THOUSAND = 1000;
    public static final int CONSTANT_INT_SEVEN = 7;
    public static final int CONSTANT_INT_SIX = 6;
    public static final int CONSTANT_INT_SIXTEEN = 16;
    public static final int CONSTANT_INT_SIXTY = 60;
    public static final int CONSTANT_INT_TEN = 10;
    public static final int CONSTANT_INT_THIRTEEN = 13;
    public static final int CONSTANT_INT_THIRTY = 30;
    public static final int CONSTANT_INT_THREE = 3;
    public static final int CONSTANT_INT_THREE_HUNDRED = 300;
    public static final int CONSTANT_INT_THTEE_HUNDRED_THIRTY = 330;
    public static final int CONSTANT_INT_TWELVE = 12;
    public static final int CONSTANT_INT_TWO_HUNDRED_SEVENTY = 270;
    public static final boolean DEBUG = false;
    public static final int DIRECTION_BOTTOM = 3;
    public static final int DIRECTION_END = 4;
    public static final int DIRECTION_LEFT = 0;
    public static final int DIRECTION_RIGHT = 2;
    public static final int DIRECTION_START = 5;
    public static final int DIRECTION_TOP = 1;
    public static final int INT_TWENTY_FOUR = 24;
    public static final int LARGE_WIDTH_DP = 840;
    public static final int MEDIUM_WIDTH_DP = 600;
    private static final String TAG = "UIUtil";
    public static final int TWO_FIVE_FIVE = 255;
    private static SparseArray<String> sStringMap;
    public static final AnimLevel ANIM_LEVEL_SUPPORT_BLUR_MIN = AnimLevel.MID_END;
    private static int sCurrentAnimLevel = -1;

    public static int alphaColor(int i, float f) {
        return (i & 16777215) | (((int) (f * 255.0f)) << 24);
    }

    public static float[] colorToFloats(@ColorInt int i) {
        return new float[]{((float) ((i >> 16) & 255)) / 255.0f, ((float) ((i >> 8) & 255)) / 255.0f, ((float) (i & 255)) / 255.0f, ((float) ((i >> 24) & 255)) / 255.0f};
    }

    public static boolean confirmLevelAnim(AnimLevel animLevel) {
        if (sCurrentAnimLevel == -1) {
            sCurrentAnimLevel = getAnimLevelVersion();
        }
        if (sCurrentAnimLevel > animLevel.getIntValue() || sCurrentAnimLevel == -1) {
            return false;
        }
        return true;
    }

    public static Activity contextToActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    public static int dip2px(Context context, float f) {
        return Math.round(f * context.getResources().getDisplayMetrics().density);
    }

    public static int getAdjustmentPointerIndex(MotionEvent motionEvent, int i) {
        return Math.min(Math.max(0, i), motionEvent.getPointerCount() - 1);
    }

    public static int getAnimLevel() {
        if (sCurrentAnimLevel == -1) {
            sCurrentAnimLevel = getAnimLevelVersion();
        }
        return sCurrentAnimLevel;
    }

    public static int getAnimLevelVersion() {
        try {
            String str = (String) Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getMethod("get", String.class).invoke(null, "persist.sys.oplus.anim_level");
            if (!TextUtils.isEmpty(str)) {
                return Integer.parseInt(str.trim());
            }
            return -1;
        } catch (Exception e) {
            COUILog.e(TAG, "getAnimLevelVersion e: " + e);
            return -1;
        }
    }

    public static ColorStateList getColorStateListCompatNoCache(Context context, int i) {
        return context.getResources().getColorStateList(i, context.getTheme());
    }

    public static final float getConvertedFraction(float f, float f2, float f3) {
        return kw5.a(f2, f, f3, f);
    }

    public static String getPrice(double d) {
        return removeZero(d + "");
    }

    public static int getPx(Context context, int i) {
        return context.getResources().getDimensionPixelSize(i);
    }

    public static int getScreenHeightMetrics(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.heightPixels;
    }

    public static int getScreenHeightRealSize(Context context) {
        return getScreenSize(context).y;
    }

    public static Point getScreenSize(Context context) {
        WindowManager windowManager;
        Display defaultDisplay;
        Point point = new Point();
        if (!(context == null || (windowManager = (WindowManager) context.getSystemService("window")) == null || (defaultDisplay = windowManager.getDefaultDisplay()) == null)) {
            defaultDisplay.getRealSize(point);
        }
        return point;
    }

    public static int getScreenWidthMetrics(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    public static int getScreenWidthRealSize(Context context) {
        return getScreenSize(context).x;
    }

    public static int getStatusBarHeight(Context context) {
        int identifier = context.getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            try {
                return context.getApplicationContext().getResources().getDimensionPixelSize(identifier);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return -1;
    }

    public static String getString(Context context, int i) {
        if (sStringMap == null) {
            sStringMap = new SparseArray<>();
        }
        String str = sStringMap.get(i);
        if (str != null) {
            return str;
        }
        String string = context.getString(i);
        sStringMap.put(i, string);
        return string;
    }

    public static void initEditViewCursor(TextView textView, int i) {
        if (textView != null) {
            CharSequence text = textView.getText();
            if (text instanceof Spannable) {
                Spannable spannable = (Spannable) text;
                if (i <= text.length()) {
                    Selection.setSelection(spannable, i);
                    return;
                }
                try {
                    throw new Exception("the cursor of EditText is indexOutOfBoundException!!!!!");
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static boolean isInMarketStack(Context context) {
        List<ActivityManager.RunningTaskInfo> runningTasks = ((ActivityManager) context.getApplicationContext().getSystemService("activity")).getRunningTasks(1);
        if (runningTasks == null || runningTasks.isEmpty()) {
            return false;
        }
        return context.getPackageName().equals(runningTasks.get(0).baseActivity.getPackageName());
    }

    public static boolean isInVisibleRect(View view) {
        boolean localVisibleRect = view.getLocalVisibleRect(new Rect());
        int visibility = view.getVisibility();
        boolean isShown = view.isShown();
        if (!localVisibleRect || visibility != 0 || !isShown) {
            return false;
        }
        return true;
    }

    public static boolean isLargeScreenBaseOnRealSize(Context context) {
        if (px2dip(context, getScreenWidthRealSize(context)) >= 840) {
            return true;
        }
        return false;
    }

    public static boolean isSmallScreenBaseOnRealSize(Context context) {
        if (px2dip(context, getScreenWidthRealSize(context)) < 600) {
            return true;
        }
        return false;
    }

    public static GradientDrawable makeGradientDrawable(int i, int i2) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{i, i2});
        return gradientDrawable;
    }

    public static StateListDrawable makeSelector(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{-16842908, -16842913, -16842919}, drawable);
        stateListDrawable.addState(new int[]{-16842908, DrawableStateProxy.STATE_SELECTED, -16842919}, drawable2);
        stateListDrawable.addState(new int[]{DrawableStateProxy.STATE_FOCUSED, -16842913, -16842919}, drawable2);
        stateListDrawable.addState(new int[]{DrawableStateProxy.STATE_FOCUSED, DrawableStateProxy.STATE_SELECTED, -16842919}, drawable2);
        stateListDrawable.addState(new int[]{DrawableStateProxy.STATE_SELECTED, DrawableStateProxy.STATE_PRESSED}, drawable2);
        stateListDrawable.addState(new int[]{DrawableStateProxy.STATE_PRESSED}, drawable2);
        return stateListDrawable;
    }

    public static GradientDrawable makeShapeDrawable(float f, int i, int i2, int i3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i3);
        if (f > 0.0f) {
            gradientDrawable.setCornerRadius(f);
        }
        if (i > 0) {
            gradientDrawable.setStroke(i, i2);
        }
        return gradientDrawable;
    }

    public static int px2dip(Context context, int i) {
        return Math.round(((float) i) / context.getResources().getDisplayMetrics().density);
    }

    public static String removeZero(String str) {
        if (str.indexOf(".") > 0) {
            return str.replaceAll("0+?$", "").replaceAll("[.]$", "");
        }
        return str;
    }

    public static void safeForceHasOverlappingRendering(View view, boolean z) {
        if (view != null) {
            view.forceHasOverlappingRendering(z);
        }
    }

    public static void safeSetOutlineAmbientShadowColor(View view, int i) {
        if (view != null) {
            view.setOutlineAmbientShadowColor(i);
        }
    }

    public static void safeSetOutlineSpotShadowColor(View view, int i) {
        if (view != null) {
            view.setOutlineSpotShadowColor(i);
        }
    }

    public static void setElevationToView(View view, int i, int i2) {
        setElevationToView(view, i, i2, view.getResources().getDimensionPixelOffset(R$dimen.support_shadow_size_level_for_lowerP));
    }

    public static void setMargin(View view, int i, int i2) {
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                if (i == 0) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin = i2;
                } else if (i == 1) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i2;
                } else if (i == 2) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin = i2;
                } else if (i == 3) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = i2;
                } else if (i == 4) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(i2);
                } else if (i == 5) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(i2);
                }
                view.setLayoutParams(layoutParams);
            }
        }
    }

    public static void setElevationToView(View view, int i, int i2, int i3) {
        if (view != null) {
            view.setOutlineSpotShadowColor(i2);
            view.setElevation((float) i);
        }
    }

    public static StateListDrawable makeSelector(int i, int i2) {
        return makeSelector(new ColorDrawable(i), new ColorDrawable(i2));
    }
}
