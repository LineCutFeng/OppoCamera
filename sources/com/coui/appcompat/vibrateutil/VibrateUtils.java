package com.coui.appcompat.vibrateutil;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.os.SystemClock;
import android.provider.Settings;
import android.util.Log;
import com.heytap.addon.content.IOplusFeatureConfigList;
import com.oplus.aiunit.vision.df1;
import com.oplus.aiunit.vision.dz5;
import com.oplus.content.OplusFeatureConfigManager;
import com.oplus.os.LinearmotorVibrator;
import com.oplus.os.WaveformEffect;

/* loaded from: classes5.dex */
public class VibrateUtils {
    private static final boolean DEBUG = false;
    private static final String FEATURE_VIBRATOR_LUXUNVIBRATOR_SUPPORT = "oplus.software.vibrator_luxunvibrator";
    public static final int MIN_VIBRATOR_TIME = 25;
    public static final int STRENGTH_MAX_EDGE = 1200;
    public static final int STRENGTH_MAX_GRANULAR = 1600;
    public static final int STRENGTH_MAX_STEP = 2000;
    public static final int STRENGTH_MIN_EDGE = 800;
    public static final int STRENGTH_MIN_GRANULAR = 1200;
    public static final int STRENGTH_MIN_STEP = 200;
    public static final int STRENGTH_OFFSET = 400;
    private static final String TAG = "VibrateUtils";
    public static final int TYPE_GRANULAR_SHORT_MODERATE = 1;
    public static final int TYPE_GRANULAR_SHORT_WEAK = 1;
    public static final int TYPE_GRANULAR_SHORT_WEAKEST = 0;
    public static final int TYPE_STEPABLE_EDGE = 154;
    public static final int TYPE_STEPABLE_REGULATE = 152;
    public static final int VIBRATE_CRISP_LEVEL_CRISP = 0;
    public static final int VIBRATE_CRISP_MAX_FREQUENCY = 90;
    public static final int VIBRATE_CRISP_MAX_INTENSITY = 100;
    public static final int VIBRATE_CRISP_MIN_FREQUENCY = 75;
    public static final int VIBRATE_CRISP_MIN_INTENSITY = 50;
    public static final int VIBRATE_SOFT_LEVEL_CRISP = 1;
    public static final int VIBRATE_SOFT_MAX_FREQUENCY = 55;
    public static final int VIBRATE_SOFT_MAX_INTENSITY = 68;
    public static final int VIBRATE_SOFT_MIN_FREQUENCY = 48;
    public static final int VIBRATE_SOFT_MIN_INTENSITY = 52;
    private static long lastVibratorTime = -1;
    private static final ContentObserver mHapticObserver = new ContentObserver(null) { // from class: com.coui.appcompat.vibrateutil.VibrateUtils.1
        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            super.onChange(z);
            boolean z2 = false;
            if (Settings.System.getInt(VibrateUtils.sContext.getContentResolver(), "haptic_feedback_enabled", 0) == 1) {
                z2 = true;
            }
            boolean unused = VibrateUtils.sHapticEnable = z2;
        }
    };
    private static Context sContext = null;
    private static boolean sHapticEnable = false;

    private static boolean filterVibrator() {
        if (lastVibratorTime == -1) {
            lastVibratorTime = SystemClock.elapsedRealtime();
            return false;
        } else if (SystemClock.elapsedRealtime() - lastVibratorTime < 25) {
            return true;
        } else {
            lastVibratorTime = SystemClock.elapsedRealtime();
            return false;
        }
    }

    private static dz5 getDynamicEffect(int i, int i2) {
        return null;
    }

    @SuppressLint({"WrongConstant"})
    public static LinearmotorVibrator getLinearMotorVibrator(Context context) {
        try {
            if (!OplusFeatureConfigManager.getInstance().hasFeature(FEATURE_VIBRATOR_LUXUNVIBRATOR_SUPPORT)) {
                return null;
            }
            return (LinearmotorVibrator) context.getSystemService("linearmotor");
        } catch (Exception e) {
            df1.a(e, new StringBuilder("get linear motor vibrator failed. error = "), TAG);
            return null;
        }
    }

    private static int getVibratorStrengthWithLimit(int i, int i2, int i3, int i4) {
        int i5 = (int) ((((((double) i) * 1.0d) / ((double) i2)) * ((double) (i4 - i3))) + ((double) i3));
        if (i3 < i4) {
            return Math.max(i3, Math.min(i5, i4));
        }
        return Math.max(i4, Math.min(i5, i3));
    }

    private static int getVibratorValueWithLimit(int i, int i2, int i3, int i4) {
        int i5 = (int) ((((((double) i) * 1.0d) / ((double) i2)) * ((double) (i4 - i3))) + ((double) i3));
        if (i3 < i4) {
            return Math.max(i3, Math.min(i5, i4));
        }
        return Math.max(i4, Math.min(i5, i3));
    }

    public static boolean isLinearMotorVersion(Context context) {
        try {
            return OplusFeatureConfigManager.getInstance().hasFeature(IOplusFeatureConfigList.FEATURE_LMVIBRATOR_SUPPORT);
        } catch (Throwable th) {
            Log.e(TAG, "get isLinearMotorVersion failed. error = " + th.getMessage());
            return false;
        }
    }

    public static void registerHapticObserver(Context context) {
        if (sContext == null && context != null) {
            Context applicationContext = context.getApplicationContext();
            sContext = applicationContext;
            ContentResolver contentResolver = applicationContext.getContentResolver();
            boolean z = true;
            if (Settings.System.getInt(contentResolver, "haptic_feedback_enabled", 0) != 1) {
                z = false;
            }
            sHapticEnable = z;
            contentResolver.registerContentObserver(Settings.System.getUriFor("haptic_feedback_enabled"), false, mHapticObserver);
        }
    }

    public static void setLinearMotorVibratorStrength(LinearmotorVibrator linearmotorVibrator, int i, int i2, int i3, int i4, int i5) {
        if (linearmotorVibrator != null && sHapticEnable) {
            int vibratorStrengthWithLimit = getVibratorStrengthWithLimit(i2, i3, i4, i5);
            if (i == 0) {
                vibratorStrengthWithLimit += 400;
            }
            linearmotorVibrator.vibrate(new WaveformEffect.Builder().setStrengthSettingEnabled(false).setEffectStrength(vibratorStrengthWithLimit).setEffectType(i).setAsynchronous(true).build());
        }
    }

    public static void unRegisterHapticObserver() {
        Context context = sContext;
        if (context != null) {
            context.getContentResolver().unregisterContentObserver(mHapticObserver);
            sContext = null;
        }
    }

    public static void setLinearMotorVibratorStrength(LinearmotorVibrator linearmotorVibrator, int i, int i2, int i3, int i4, int i5, int i6, float f) {
        if (linearmotorVibrator != null && sHapticEnable && !filterVibrator()) {
            try {
                getDynamicEffect(getVibratorValueWithLimit(i2, i3, i6 == 0 ? 75 : 48, i6 == 0 ? 90 : 55), Math.round(((float) getVibratorValueWithLimit(i2, i3, i6 == 0 ? 50 : 52, i6 == 0 ? 100 : 68)) * f));
            } catch (Exception e) {
                df1.a(e, new StringBuilder("get haptic player failed. error = "), TAG);
            }
            setLinearMotorVibratorStrength(linearmotorVibrator, i, i2, i3, i4, i5);
        }
    }
}
