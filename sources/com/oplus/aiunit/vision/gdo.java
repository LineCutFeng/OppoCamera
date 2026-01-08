package com.oplus.aiunit.vision;

import com.heytap.cloudkit.libcommon.utils.CloudDeviceInfoUtil;
import com.oplus.log.Logger;

/* compiled from: BrandPBuildUtil.java */
/* loaded from: classes.dex */
public final class gdo {

    /* renamed from: a  reason: collision with root package name */
    public static final String[] f4542a = {null, null, null, null, null, null, null, null, null, null, "9.0", "9.5", "10.0", "10.5", null};

    /* compiled from: BrandPBuildUtil.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final String f4543a = gdo.a();
    }

    public static String a() {
        try {
            Class<?> cls = Class.forName(CloudDeviceInfoUtil.PHONE_SYSTEM_PROPERTIES);
            return (String) cls.getMethod("get", String.class, String.class).invoke(cls, "ro.rom.version", "unknown");
        } catch (Exception e) {
            if (!Logger.isDebug()) {
                return "unknown";
            }
            e.printStackTrace();
            return "unknown";
        }
    }
}
