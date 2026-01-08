package com.heytap.cloudkit.libsync.cloudswitch.log;

import com.oplus.aiunit.vision.el3;

/* loaded from: classes6.dex */
public class CloudSwitchLogger {
    private static final String PRE_TAG = "CloudKitSwitch.";

    private CloudSwitchLogger() {
    }

    public static void d(String str, String str2) {
        el3.a(PRE_TAG + str, str2);
    }

    public static void e(String str, String str2) {
        el3.b(PRE_TAG + str, str2);
    }

    public static void i(String str, String str2) {
        el3.d(PRE_TAG + str, str2);
    }

    public static void w(String str, String str2) {
        el3.h(PRE_TAG + str, str2);
    }
}
