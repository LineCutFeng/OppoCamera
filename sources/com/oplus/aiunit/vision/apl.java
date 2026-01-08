package com.oplus.aiunit.vision;

import android.os.OplusSystemProperties;
import com.oplus.wrapper.os.SystemProperties;

/* compiled from: SystemPropertiesAddonUtil.java */
/* loaded from: classes11.dex */
public final class apl {
    public static int a(int i, String str) {
        return SystemProperties.getInt(str, i);
    }

    public static String b(String str) {
        try {
            return OplusSystemProperties.get(str, "");
        } catch (Throwable unused) {
            m0c.c("SystemPropertiesAddonUt", "getSystemProperties fail, return default value");
            return "";
        }
    }

    public static boolean c() {
        return SystemProperties.getBoolean("persist.sys.state.is.otest.running", false);
    }
}
