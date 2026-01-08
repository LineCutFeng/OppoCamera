package com.platform.usercenter.tools.ui;

import android.content.ContentResolver;
import android.provider.Settings;
import android.view.Window;
import android.view.WindowManager;
import androidx.annotation.IntRange;
import androidx.annotation.NonNull;
import com.platform.usercenter.tools.UCBasicUtils;
import com.platform.usercenter.tools.log.UCLogUtil;

/* loaded from: classes4.dex */
public final class BrightnessUtils {
    private static final String TAG = "BrightnessUtils";

    private BrightnessUtils() {
        throw new UnsupportedOperationException("u can't instantiate me...");
    }

    public static int getBrightness() {
        try {
            return Settings.System.getInt(UCBasicUtils.sContext.getContentResolver(), "screen_brightness");
        } catch (Settings.SettingNotFoundException e) {
            UCLogUtil.e(TAG, e);
            return 0;
        }
    }

    public static int getWindowBrightness(Window window) {
        float f = window.getAttributes().screenBrightness;
        if (f < 0.0f) {
            return getBrightness();
        }
        return (int) (f * 255.0f);
    }

    public static boolean isAutoBrightnessEnabled() {
        try {
            if (Settings.System.getInt(UCBasicUtils.sContext.getContentResolver(), "screen_brightness_mode") == 1) {
                return true;
            }
            return false;
        } catch (Settings.SettingNotFoundException e) {
            UCLogUtil.e(TAG, e);
            return false;
        }
    }

    public static boolean setAutoBrightnessEnabled(boolean z) {
        return Settings.System.putInt(UCBasicUtils.sContext.getContentResolver(), "screen_brightness_mode", z ? 1 : 0);
    }

    public static boolean setBrightness(@IntRange(from = 0, to = 255) int i) {
        ContentResolver contentResolver = UCBasicUtils.sContext.getContentResolver();
        boolean putInt = Settings.System.putInt(contentResolver, "screen_brightness", i);
        contentResolver.notifyChange(Settings.System.getUriFor("screen_brightness"), null);
        return putInt;
    }

    public static void setWindowBrightness(@NonNull Window window, @IntRange(from = 0, to = 255) int i) {
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.screenBrightness = ((float) i) / 255.0f;
        window.setAttributes(attributes);
    }
}
