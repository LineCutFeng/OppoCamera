package com.platform.usercenter.tools.os;

import android.annotation.TargetApi;
import android.os.Build;
import android.os.StrictMode;

/* loaded from: classes4.dex */
public class Version {
    private Version() {
    }

    @TargetApi(11)
    public static void enableStrictMode() {
        if (hasGingerbread()) {
            StrictMode.ThreadPolicy.Builder penaltyLog = new StrictMode.ThreadPolicy.Builder().detectAll().penaltyLog();
            StrictMode.VmPolicy.Builder penaltyLog2 = new StrictMode.VmPolicy.Builder().detectAll().penaltyLog();
            if (hasHoneycomb()) {
                penaltyLog.penaltyFlashScreen();
            }
            StrictMode.setThreadPolicy(penaltyLog.build());
            StrictMode.setVmPolicy(penaltyLog2.build());
        }
    }

    public static boolean hasFroyo() {
        return true;
    }

    public static boolean hasGingerbread() {
        return true;
    }

    public static boolean hasHoneycomb() {
        return true;
    }

    public static boolean hasHoneycombMR1() {
        return true;
    }

    public static boolean hasJellyBean() {
        return true;
    }

    public static boolean hasJellyBeanMR1() {
        return true;
    }

    public static boolean hasKitKat() {
        return true;
    }

    public static boolean hasL() {
        return true;
    }

    public static boolean hasL_MR1() {
        return true;
    }

    public static boolean hasM() {
        return true;
    }

    public static boolean hasN() {
        return true;
    }

    public static boolean hasNMR1() {
        return true;
    }

    public static boolean hasO() {
        return true;
    }

    public static boolean hasOMR1() {
        return true;
    }

    public static boolean hasP() {
        return true;
    }

    public static boolean hasQ() {
        return true;
    }

    public static boolean hasR() {
        return true;
    }

    public static boolean hasS() {
        return true;
    }

    public static boolean hasT() {
        return true;
    }

    public static boolean hasU() {
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        return false;
    }
}
