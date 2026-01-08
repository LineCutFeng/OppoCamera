package com.coui.appcompat.uiutil;

import android.content.res.Resources;
import android.graphics.Color;
import android.view.View;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.view.OplusView;
import com.support.appcompat.R$attr;
import com.support.appcompat.R$dimen;
import com.support.appcompat.R$integer;

/* loaded from: classes5.dex */
public class ShadowUtils {
    public static final int SDK_SUB_VERSION = 2;
    public static final int SDK_VERSION = 34;
    public static final int SHADOW_LV1 = 0;
    public static final int SHADOW_LV2 = 1;
    public static final int SHADOW_LV3 = 2;
    public static final int SHADOW_LV4 = 3;
    public static final int SHADOW_LV5 = 4;
    private static final String TAG = "ShadowUtils";

    public static boolean checkOPlusViewElevationSDK() {
        return COUIVersionUtil.checkOPlusViewSubSDK(34, 2);
    }

    public static void clearShadow(View view) {
        if (checkOPlusViewElevationSDK()) {
            setElevationToViewFromOPlusView(view, 0, 0, 0, 0, 0, -1);
        } else {
            setElevationToViewFromLower(view, 0, 0, 0);
        }
    }

    public static void setElevationToFloatingActionButton(View view, int i, int i2) {
        setElevationToFloatingActionButton(view, i, i2, COUIContextUtil.getAttrColor(view.getContext(), R$attr.couiColorPrimary));
    }

    public static void setElevationToView(View view, int i) {
        setElevationToView(view, i, 0, 0, 0);
    }

    public static void setElevationToViewFromLower(View view, int i, int i2, int i3) {
        if (view != null) {
            view.setOutlineSpotShadowColor(i2);
            view.setElevation((float) i);
        }
    }

    public static void setElevationToViewFromOPlusView(View view, int i, int i2, int i3, int i4, int i5, int i6) {
        if (view != null && checkOPlusViewElevationSDK()) {
            view.setOutlineAmbientShadowColor(i2);
            view.setOutlineSpotShadowColor(i2);
            view.setElevation((float) i);
            try {
                new OplusView(view).setOverrideLightSourceGeometry(-1.0f, (float) i3, (float) i4, (float) i5, (float) i6);
            } catch (Exception e) {
                COUILog.d(TAG, "setOverrideLightSourceGeometry error:" + e.getMessage());
            }
        }
    }

    public static void setElevationToView(View view, int i, int i2, int i3) {
        setElevationToView(view, i, i2, view.getResources().getDimensionPixelOffset(R$dimen.support_shadow_size_level_for_lowerP), i3);
    }

    public static void setElevationToFloatingActionButton(View view, int i, int i2, int i3) {
        if (view == null) {
            COUILog.e(TAG, "setElevationToFloatingActionButton target view is null");
            return;
        }
        if (i3 == -1) {
            i3 = COUIContextUtil.getAttrColor(view.getContext(), R$attr.couiColorPrimary);
        }
        if (checkOPlusViewElevationSDK()) {
            Resources resources = view.getContext().getResources();
            setElevationToViewFromOPlusView(view, resources.getDimensionPixelSize(R$dimen.coui_float_btn_shadow_elevation), Color.argb(resources.getInteger(R$integer.coui_shadow_color_float_btn), Color.red(i3), Color.green(i3), Color.blue(i3)), resources.getDimensionPixelSize(R$dimen.coui_float_btn_shadow_light_y), resources.getDimensionPixelSize(R$dimen.coui_float_btn_shadow_light_z), resources.getDimensionPixelSize(R$dimen.coui_float_btn_shadow_light_r), resources.getDimensionPixelSize(R$dimen.coui_float_btn_shadow_blur_r));
            return;
        }
        setElevationToViewFromLower(view, i, i2, view.getResources().getDimensionPixelOffset(R$dimen.support_shadow_size_level_for_lowerP));
    }

    public static void setElevationToView(View view, int i, int i2, int i3, int i4) {
        if (view == null) {
            COUILog.e(TAG, "setElevationToView view is null");
        } else if (checkOPlusViewElevationSDK()) {
            Resources resources = view.getContext().getResources();
            int dimensionPixelSize = resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_default);
            if (i == 0) {
                setElevationToViewFromOPlusView(view, dimensionPixelSize, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv1), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level1), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level1), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level1), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level1));
            } else if (i == 1) {
                setElevationToViewFromOPlusView(view, dimensionPixelSize, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv2), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level2), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level2), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level2), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level2));
            } else if (i == 2) {
                setElevationToViewFromOPlusView(view, dimensionPixelSize, Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv3), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level3), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level3), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level3), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level3));
            } else if (i == 3) {
                setElevationToViewFromOPlusView(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_four), Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv4), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level4), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level4), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level4), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level4));
            } else if (i == 4) {
                setElevationToViewFromOPlusView(view, resources.getDimensionPixelSize(R$dimen.coui_shadow_elevation_five), Color.argb(resources.getInteger(R$integer.coui_shadow_color_lv5), 0, 0, 0), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_y_level5), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_z_level5), resources.getDimensionPixelSize(R$dimen.coui_shadow_light_r_level5), resources.getDimensionPixelSize(R$dimen.coui_shadow_blur_r_level5));
            }
        } else {
            setElevationToViewFromLower(view, i2, i4, i3);
        }
    }
}
