package com.coui.appcompat.roundcorner;

import android.text.TextUtils;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.version.COUIVersionUtil;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import java.lang.reflect.InvocationTargetException;

/* loaded from: classes5.dex */
public class RoundCornerUtil {
    private static final String ANIM_LEVEL_KEY = "persist.sys.oplus.anim_level";
    private static final String DEFAULT_WEIGHT_KEY = "persist.sys.oplus.default_smooth_weight";
    private static final int DEFAULT_WIGHT = 170;
    private static final float DEFAULT_WIGHT_DIVISOR = 100.0f;
    private static final int LIGHT_ANIM = 3;
    private static final float NON_WEIGHT = 2.0f;
    private static final int SDK_SUB_VERSION_PATH_SUPPORT_SINGLE_CORNER = 12;
    public static final int SDK_SUB_VERSION_SUPPORT_BLUR = 10;
    public static final int SDK_VERSION = 34;
    public static final int SMOOTH_ROUND_CORNER_TYPE_OS15 = 0;
    public static final int SMOOTH_ROUND_CORNER_TYPE_OS16 = 1;
    public static final int SMOOTH_ROUND_CORNER_TYPE_UNSUPPORTED = -1;
    private static final String TAG = "RoundCornerUtil";
    private static final String UPGRADE_ANIM_LEVEL_KEY = "persist.sys.oplus.upgrade_anim_level";
    private static Integer sAnimLevel;
    private static Float sDefaultWeight;
    private static Boolean sIsSmoothOn;
    private static Integer sSdkVersion;
    private static Integer sUpgradeAnimLevel;

    public static int getSmoothStyleType() {
        if (sSdkVersion == null) {
            sSdkVersion = Integer.valueOf(COUIVersionUtil.getOSVersionCode());
        }
        if (isVersionSupport() && sSdkVersion.intValue() >= 37) {
            return 1;
        }
        if (isVersionSupport()) {
            return 0;
        }
        return -1;
    }

    private static int getSystemProp(String str, int i) {
        try {
            String str2 = (String) Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getMethod("get", String.class).invoke(null, str);
            if (!TextUtils.isEmpty(str2)) {
                return Integer.parseInt(str2);
            }
            return i;
        } catch (ClassNotFoundException e) {
            COUILog.e(TAG, "Class not found:" + e);
            return i;
        } catch (IllegalAccessException e2) {
            COUILog.e(TAG, "Illegal access:" + e2);
            return i;
        } catch (NoSuchMethodException e3) {
            COUILog.e(TAG, "Method not found:" + e3);
            return i;
        } catch (InvocationTargetException e4) {
            COUILog.e(TAG, "Invocation target exception:" + e4);
            return i;
        }
    }

    public static boolean isPathSupportSingleCorner() {
        if (sSdkVersion == null) {
            sSdkVersion = Integer.valueOf(COUIVersionUtil.getOSVersionCode());
        }
        if (sSdkVersion.intValue() > 34) {
            return true;
        }
        if (sSdkVersion.intValue() != 34 || COUIVersionUtil.getSDKSubVersion() < 12) {
            return false;
        }
        return true;
    }

    public static boolean isSmoothRoundRectOn() {
        boolean z;
        Boolean bool = sIsSmoothOn;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (isVersionSupport()) {
            if (sAnimLevel == null) {
                sAnimLevel = Integer.valueOf(getSystemProp(ANIM_LEVEL_KEY, 3));
            }
            if (sUpgradeAnimLevel == null) {
                sUpgradeAnimLevel = Integer.valueOf(getSystemProp(UPGRADE_ANIM_LEVEL_KEY, 3));
            }
            if (sDefaultWeight == null) {
                sDefaultWeight = Float.valueOf(((float) getSystemProp(DEFAULT_WEIGHT_KEY, DEFAULT_WIGHT)) / 100.0f);
            }
            if ((sAnimLevel.intValue() < 3 || sUpgradeAnimLevel.intValue() < 3) && sDefaultWeight.floatValue() != 2.0f) {
                z = true;
            } else {
                z = false;
            }
            sIsSmoothOn = Boolean.valueOf(z);
        } else {
            sIsSmoothOn = Boolean.FALSE;
        }
        return sIsSmoothOn.booleanValue();
    }

    public static boolean isSupportRoundCornerWhenBlur() {
        if (sSdkVersion == null) {
            sSdkVersion = Integer.valueOf(COUIVersionUtil.getOSVersionCode());
        }
        if (sSdkVersion.intValue() > 34) {
            return true;
        }
        if (sSdkVersion.intValue() != 34 || COUIVersionUtil.getSDKSubVersion() < 10) {
            return false;
        }
        return true;
    }

    public static boolean isVersionSupport() {
        if (sSdkVersion == null) {
            sSdkVersion = Integer.valueOf(COUIVersionUtil.getOSVersionCode());
        }
        if (sSdkVersion.intValue() >= 34) {
            return true;
        }
        return false;
    }

    public static boolean supportSRCCompatibleBlur(boolean z) {
        if (!isVersionSupport() || (z && !isSupportRoundCornerWhenBlur())) {
            return false;
        }
        return true;
    }
}
