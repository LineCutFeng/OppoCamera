package com.platform.usercenter.tools.os;

import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.wrapper.os.SystemProperties;
import com.platform.usercenter.tools.UCBasicUtils;
import com.platform.usercenter.tools.log.UCLogUtil;
import com.platform.usercenter.tools.osdk.CompatUtils;
import java.lang.reflect.Method;

/* loaded from: classes4.dex */
public class SystemPropertyUtils {
    private static final String TAG = "SystemPropertyUtils";
    private static volatile Method get;

    public static String get(String str, String str2) {
        if (CompatUtils.check(30, 1)) {
            try {
                return SystemProperties.get(str, str2);
            } catch (Throwable th) {
                UCLogUtil.e(UCBasicUtils.SDK_TAG, "SystemPropertyUtilsaddon：" + th);
            }
        }
        try {
            if (get == null) {
                synchronized (SystemPropertyUtils.class) {
                    if (get == null) {
                        get = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getDeclaredMethod("get", String.class, String.class);
                    }
                }
            }
            return (String) get.invoke(null, str, str2);
        } catch (Throwable th2) {
            UCLogUtil.e(UCBasicUtils.SDK_TAG, TAG + th2);
            return str2;
        }
    }
}
