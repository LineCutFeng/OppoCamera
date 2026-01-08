package com.baidu.sec.privacy.f;

import com.baidu.sec.privacy.b.b;
import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;

/* compiled from: SystemPropertiesCompat.java */
/* loaded from: classes.dex */
public class g {
    public static String a(String str, String str2) {
        try {
            Class a2 = b.a(b.a()).a(g.class.getClassLoader(), CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
            if (a2 == null) {
                return str2;
            }
            return (String) a2.getMethod("get", String.class).invoke(a2, str);
        } catch (Throwable th) {
            c.a(th);
            return str2;
        }
    }
}
