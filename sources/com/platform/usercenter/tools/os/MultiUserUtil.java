package com.platform.usercenter.tools.os;

import android.content.Context;
import android.os.Process;
import android.os.UserHandle;
import android.os.UserManager;
import androidx.exifinterface.media.ExifInterface;
import com.platform.usercenter.tools.UCBasicUtils;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.osdk.CompatUtils;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes4.dex */
public class MultiUserUtil {
    private static final String TAG = "MultiUserUtil";

    @Deprecated
    public static long getSerialNumberForUser(Context context) {
        return 0;
    }

    public static int getUserId() {
        return Process.myUid() / 100000;
    }

    public static String getUserType(Context context) {
        if (isPrimaryUser()) {
            return "P";
        }
        if (isDemoUser(context)) {
            return "D";
        }
        return ExifInterface.LATITUDE_SOUTH;
    }

    public static boolean isDemoUser(Context context) {
        UserManager userManager = (UserManager) context.getSystemService("user");
        if (userManager == null || !Version.hasNMR1()) {
            return false;
        }
        return userManager.isDemoUser();
    }

    public static boolean isGuestUser(Context context) {
        UserManager userManager = (UserManager) context.getSystemService("user");
        if (CompatUtils.check(30, 1)) {
            try {
                return new com.oplus.wrapper.os.UserManager(userManager).isGuestUser();
            } catch (Throwable th) {
                UCLogUtil.e(UCBasicUtils.SDK_TAG, "MultiUserUtiladdon：" + th);
            }
        }
        if (userManager == null) {
            return false;
        }
        try {
            Method declaredMethod = userManager.getClass().getDeclaredMethod("isGuestUser", Integer.TYPE);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(userManager, Integer.valueOf(getUserId()))).booleanValue();
        } catch (IllegalAccessException e) {
            UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + e);
            return false;
        } catch (NoSuchMethodException e2) {
            UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + e2);
            return false;
        } catch (InvocationTargetException e3) {
            UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + e3);
            return false;
        }
    }

    public static boolean isPrimaryUser(Context context) {
        if (!Version.hasJellyBeanMR1()) {
            return true;
        }
        UserManager userManager = (UserManager) context.getSystemService("user");
        if (Version.hasM() && userManager != null) {
            return userManager.isSystemUser();
        }
        UserHandle myUserHandle = Process.myUserHandle();
        if (CompatUtils.check(30, 1)) {
            try {
                return myUserHandle.equals(com.oplus.wrapper.os.UserHandle.OWNER);
            } catch (Throwable th) {
                UCLogUtil.e(UCBasicUtils.SDK_TAG, "MultiUserUtiladdon：" + th);
            }
        }
        try {
            Field declaredField = UserHandle.class.getDeclaredField("OWNER");
            declaredField.setAccessible(true);
            return myUserHandle.equals((UserHandle) declaredField.get(null));
        } catch (IllegalAccessException e) {
            UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + e);
            return true;
        } catch (NoSuchFieldException e2) {
            UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + e2);
            return true;
        }
    }

    public static boolean isSecondaryUser(Context context) {
        return !isPrimaryUser(context);
    }

    public static boolean isSecondaryUser() {
        return !isPrimaryUser();
    }

    public static boolean isPrimaryUser() {
        return getUserId() == 0;
    }
}
