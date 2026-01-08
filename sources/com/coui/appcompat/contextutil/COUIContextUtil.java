package com.coui.appcompat.contextutil;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Bundle;
import android.util.Log;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import androidx.core.graphics.ColorUtils;
import com.coui.appcompat.log.COUILog;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$style;
import com.support.appcompat.R$styleable;

/* loaded from: classes5.dex */
public class COUIContextUtil {
    private static final String METADATA_STYLE_TITLE = "coui.appcompat.options";
    private static final String METADATA_STYLE_VALUE = "true";
    private static final String TAG = "COUIContextUtil";
    private Context mContext;

    public COUIContextUtil(Context context) {
        this.mContext = null;
        this.mContext = context;
    }

    public static int getAttrColor(Context context, int i) {
        if (i == R$attr.couiColorFocus || i == R$attr.couiColorDisable) {
            return makeColorAlpha(getAttrColor(context, i, 0), getAttrColor(context, R$attr.couiColorContainerTheme, 0));
        }
        if (i == R$attr.couiColorFocusOutline) {
            return makeColorAlpha(getAttrColor(context, i, 0), getAttrColor(context, R$attr.couiColorLabelTheme, 0));
        }
        return getAttrColor(context, i, 0);
    }

    public static int getAttrDimens(Context context, int i) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, 0);
        obtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static float getAttrDimensFloat(Context context, int i) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        float dimension = obtainStyledAttributes.getDimension(0, 0.0f);
        obtainStyledAttributes.recycle();
        return dimension;
    }

    public static float getAttrFloat(Context context, int i) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        float f = obtainStyledAttributes.getFloat(0, 0.0f);
        obtainStyledAttributes.recycle();
        return f;
    }

    public static int getAttrId(Context context, int i, int i2) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        int resourceId = obtainStyledAttributes.getResourceId(0, i2);
        obtainStyledAttributes.recycle();
        return resourceId;
    }

    public static String getAttrString(Context context, int i) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        String string = obtainStyledAttributes.getString(0);
        obtainStyledAttributes.recycle();
        return string;
    }

    public static Context getCOUIThemeContext(Context context) {
        if (isCOUITheme(context)) {
            return context;
        }
        return new ContextThemeWrapper(context, R$style.Theme_COUI);
    }

    public static int getColor(Context context, int i) {
        return context.getColor(i);
    }

    public static float getFloat(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        try {
            context.getResources().getValue(i, typedValue, true);
            return typedValue.getFloat();
        } catch (Resources.NotFoundException | NumberFormatException e) {
            Log.e(TAG, "getFloat: failed error=" + e);
            return 0.0f;
        }
    }

    public static int getResId(Context context, int i) {
        TypedValue typedValue = new TypedValue();
        context.getResources().getValue(i, typedValue, true);
        return typedValue.resourceId;
    }

    public static boolean isCOUIDarkTheme(Context context) {
        if (context == null) {
            return false;
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(R$styleable.COUITheme);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.COUITheme_isCOUIDarkTheme, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    public static boolean isCOUIStyle(Context context) {
        Bundle bundle;
        try {
            if ((context instanceof Activity) && (bundle = context.getPackageManager().getActivityInfo(((Activity) context).getComponentName(), 128).metaData) != null) {
                if ("true".equals(bundle.getString(METADATA_STYLE_TITLE))) {
                    return true;
                }
            }
        } catch (Exception e) {
            COUILog.e(TAG, e.toString());
        }
        return isCOUITheme(context);
    }

    private static int makeColorAlpha(int i, int i2) {
        return ColorUtils.setAlphaComponent(i2, Color.alpha(i));
    }

    public boolean isCOUITheme() {
        return isCOUITheme(this.mContext);
    }

    public void setContext(Context context) {
        if (context != null) {
            this.mContext = context;
        }
    }

    public static boolean isCOUITheme(Context context) {
        if (context == null) {
            return false;
        }
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(R$styleable.COUITheme);
        boolean z = obtainStyledAttributes.getBoolean(R$styleable.COUITheme_isCOUITheme, false);
        obtainStyledAttributes.recycle();
        return z;
    }

    public static int getAttrColor(Context context, int i, int i2) {
        TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{i});
        int color = obtainStyledAttributes.getColor(0, i2);
        obtainStyledAttributes.recycle();
        return color;
    }
}
