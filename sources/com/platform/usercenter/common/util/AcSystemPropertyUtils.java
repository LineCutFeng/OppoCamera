package com.platform.usercenter.common.util;

import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import java.lang.reflect.Method;

/* loaded from: classes4.dex */
public class AcSystemPropertyUtils {
    private static final String TAG = "AcSystemPropertyUtils";
    private static volatile Method get;

    public static String get(String str, String str2) {
        try {
            if (get == null) {
                synchronized (AcSystemPropertyUtils.class) {
                    if (get == null) {
                        get = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getDeclaredMethod("get", String.class, String.class);
                    }
                }
            }
            return (String) get.invoke(null, str, str2);
        } catch (Throwable th) {
            AcLogUtil.e(TAG, th.toString());
            return str2;
        }
    }
}
