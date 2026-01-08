package com.heytap.addon.os;

import android.content.Context;
import com.heytap.addon.utils.VersionUtils;
import com.oppo.os.OppoUsbEnvironment;
import java.io.File;
import java.util.List;

/* loaded from: classes6.dex */
public class OplusUsbEnvironment {
    public static int EXTERNAL;
    public static int INTERNAL;
    public static String MEDIA_MOUNTED;
    public static int NONE;
    public static int OTG;

    static {
        if (VersionUtils.greaterOrEqualsToR()) {
            NONE = -1;
            INTERNAL = 1;
            EXTERNAL = 2;
            OTG = 3;
            MEDIA_MOUNTED = "mounted";
            return;
        }
        NONE = -1;
        INTERNAL = 1;
        EXTERNAL = 2;
        OTG = 3;
        MEDIA_MOUNTED = "mounted";
    }

    public static String getExternalPath(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.getExternalPath(context);
        }
        return OppoUsbEnvironment.getExternalPath(context);
    }

    public static File getExternalSdDirectory(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.getExternalSdDirectory(context);
        }
        return OppoUsbEnvironment.getExternalSdDirectory(context);
    }

    public static String getExternalSdState(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.getExternalSdState(context);
        }
        return OppoUsbEnvironment.getExternalSdState(context);
    }

    public static File getExternalStorageDirectory() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.getExternalStorageDirectory();
        }
        return OppoUsbEnvironment.getExternalStorageDirectory();
    }

    public static String getInternalPath(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.getInternalPath(context);
        }
        return OppoUsbEnvironment.getInternalPath(context);
    }

    public static File getInternalSdDirectory(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.getInternalSdDirectory(context);
        }
        return OppoUsbEnvironment.getInternalSdDirectory(context);
    }

    public static String getInternalSdState(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.getInternalSdState(context);
        }
        return OppoUsbEnvironment.getInternalSdState(context);
    }

    public static String getMultiappSdDirectory() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.getMultiappSdDirectory();
        }
        return OppoUsbEnvironment.getMultiappSdDirectory();
    }

    public static List<String> getOtgPath(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.getOtgPath(context);
        }
        return OppoUsbEnvironment.getOtgPath(context);
    }

    public static int getPathType(Context context, String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.getPathType(context, str);
        }
        return OppoUsbEnvironment.getPathType(context, str);
    }

    public static boolean isExternalSDRemoved(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.isExternalSDRemoved(context);
        }
        return OppoUsbEnvironment.isExternalSDRemoved(context);
    }

    public static boolean isNestMounted() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.isNestMounted();
        }
        return OppoUsbEnvironment.isNestMounted();
    }

    public static boolean isVolumeMounted(Context context, String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.os.OplusUsbEnvironment.isVolumeMounted(context, str);
        }
        return OppoUsbEnvironment.isVolumeMounted(context, str);
    }
}
