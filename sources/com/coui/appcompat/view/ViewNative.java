package com.coui.appcompat.view;

import android.util.Log;
import android.view.View;
import com.coui.appcompat.version.COUICompatUtil;
import java.lang.reflect.Field;

/* loaded from: classes5.dex */
public class ViewNative {
    private static final String TAG = "ViewNative";
    private static final boolean USE_WRAPPER = true;
    private static final String VIEW_WRAPPER_PATH_NEW = "com.oplus.inner.view.ViewWrapper";
    private static String sViewNativeWrapperName;

    private static boolean canReachFrameworkWrapper() {
        try {
            Class.forName(VIEW_WRAPPER_PATH_NEW);
            return true;
        } catch (Exception e) {
            Log.d(TAG, e.toString());
            return false;
        }
    }

    public static void setScrollX(View view, int i) {
        String str;
        if (canReachFrameworkWrapper()) {
            str = VIEW_WRAPPER_PATH_NEW;
        } else {
            str = COUICompatUtil.getInstance().getViewNativeName();
        }
        sViewNativeWrapperName = str;
        try {
            if (USE_WRAPPER) {
                Class.forName(str).getDeclaredMethod("setScrollXForColor", View.class, Integer.TYPE).invoke(null, view, Integer.valueOf(i));
                return;
            }
            Field declaredField = View.class.getDeclaredField("mScrollX");
            declaredField.setAccessible(true);
            declaredField.setInt(view, i);
        } catch (Exception e) {
            while (true) {
                Log.d(TAG, e.toString());
                return;
            }
        }
    }

    public static void setScrollY(View view, int i) {
        String str;
        if (canReachFrameworkWrapper()) {
            str = VIEW_WRAPPER_PATH_NEW;
        } else {
            str = COUICompatUtil.getInstance().getViewNativeName();
        }
        sViewNativeWrapperName = str;
        try {
            if (USE_WRAPPER) {
                Class.forName(str).getDeclaredMethod("setScrollYForColor", View.class, Integer.TYPE).invoke(null, view, Integer.valueOf(i));
                return;
            }
            Field declaredField = View.class.getDeclaredField("mScrollY");
            declaredField.setAccessible(true);
            declaredField.setInt(view, i);
        } catch (Exception e) {
            while (true) {
                Log.d(TAG, e.toString());
                return;
            }
        }
    }
}
