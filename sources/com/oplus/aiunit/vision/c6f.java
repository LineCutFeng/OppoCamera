package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.heytap.nearx.cloudconfig.AreaHostServiceKt;

/* compiled from: PhoneSystemHelper.java */
/* loaded from: classes11.dex */
public final class c6f {
    public static String a() {
        String h = zzb.h(s58.M("xmz{a{|&{q{&gxd}{&zmoagf"));
        if (h.isEmpty()) {
            try {
                Object invoke = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES).getDeclaredMethod("get", String.class, String.class).invoke(null, s58.M("xmz{a{|&{q{&gxxg&zmoagf"), "CN");
                if (invoke != null) {
                    h = (String) invoke;
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
            } catch (Throwable unused) {
                h = "CN";
            }
        }
        if (h.equalsIgnoreCase(AreaHostServiceKt.OC)) {
            return "CN";
        }
        return h;
    }

    public static int b() {
        try {
            Class<?> cls = Class.forName(s58.M("kge&gxd}{&g{&Gxd}{J}adl"));
            Object invoke = cls.getDeclaredMethod(s58.M("om|Gxd}{G[^MZ[AGF"), new Class[0]).invoke(cls, new Object[0]);
            if (invoke != null) {
                return ((Integer) invoke).intValue();
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Int");
        } catch (Exception unused) {
            return 0;
        }
    }
}
