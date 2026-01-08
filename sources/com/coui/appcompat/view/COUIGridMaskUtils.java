package com.coui.appcompat.view;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.coui.component.responsiveui.layoutgrid.MarginType;

/* loaded from: classes5.dex */
public class COUIGridMaskUtils {
    private static final String TAG = "COUIGridMaskUtils";

    public static void injectMask(Activity activity, MarginType marginType) {
        if (!isMaskAlreadyExist(activity)) {
            COUIResponsiveGridMaskView cOUIResponsiveGridMaskView = new COUIResponsiveGridMaskView(activity);
            cOUIResponsiveGridMaskView.setMarginType(marginType);
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
            if (viewGroup != null) {
                viewGroup.addView(cOUIResponsiveGridMaskView);
            }
        }
    }

    public static boolean isMaskAlreadyExist(Activity activity) {
        ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
        if (viewGroup != null) {
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                if (viewGroup.getChildAt(i) instanceof COUIResponsiveGridMaskView) {
                    return true;
                }
            }
        }
        return false;
    }

    public static void removeMask(Activity activity) {
        if (isMaskAlreadyExist(activity)) {
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(16908290);
            if (viewGroup == null) {
                Log.w(TAG, "removeMask: content is null!");
                return;
            }
            View view = null;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                if (viewGroup.getChildAt(i) instanceof COUIResponsiveGridMaskView) {
                    view = viewGroup.getChildAt(i);
                }
            }
            viewGroup.removeView(view);
        }
    }

    public static void injectMask(Activity activity) {
        injectMask(activity, MarginType.MARGIN_LARGE);
    }
}
