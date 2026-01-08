package com.platform.usercenter.tools.osdk;

import com.oplus.os.OplusBuild;
import com.platform.usercenter.tools.log.UCLogUtil;

/* loaded from: classes4.dex */
public class CompatUtils {
    public static final int OSDK_SUB_API_VERSION = 1;

    public static boolean check(int i, int i2) {
        try {
        } catch (Throwable th) {
            UCLogUtil.e(th.getMessage());
        }
        if (OplusBuild.VERSION.SDK_VERSION > i) {
            return true;
        }
        if (OplusBuild.VERSION.SDK_VERSION == i) {
            if (OplusBuild.VERSION.SDK_SUB_VERSION >= i2) {
                return true;
            }
            return false;
        }
        return false;
    }
}
