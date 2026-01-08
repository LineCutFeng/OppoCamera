package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import java.lang.reflect.Method;

/* compiled from: SystemPropertyUtils.java */
/* loaded from: classes4.dex */
public final class epl {

    /* renamed from: a  reason: collision with root package name */
    public static volatile Method f3795a;

    public static String a(String str, String str2) {
        try {
            if (f3795a == null) {
                synchronized (epl.class) {
                    if (f3795a == null) {
                        f3795a = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getDeclaredMethod("get", String.class, String.class);
                    }
                }
            }
            return (String) f3795a.invoke(null, str, str2);
        } catch (Throwable th) {
            jn3.a("SystemPropertyUtils", th.toString());
            return str2;
        }
    }
}
