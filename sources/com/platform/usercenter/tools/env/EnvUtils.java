package com.platform.usercenter.tools.env;

import com.platform.usercenter.BaseApp;

/* loaded from: classes4.dex */
public final class EnvUtils {
    private EnvUtils() {
    }

    public static boolean isApkInDebug() {
        try {
            if ((BaseApp.mContext.getApplicationInfo().flags & 2) != 0) {
                return true;
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
