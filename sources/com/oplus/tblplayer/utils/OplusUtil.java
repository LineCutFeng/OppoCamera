package com.oplus.tblplayer.utils;

import android.content.Context;

/* loaded from: classes8.dex */
public class OplusUtil {
    private static final String OPLUS_VPP_FILTER_FEATURE_OSIE = "oplus.software.video.osie_support";
    private static final String OPLUS_VPP_FILTER_FEATURE_SR = "oplus.software.video.sr_support";

    private static boolean hasSystemFeature(Context context, String str) {
        return context.getPackageManager().hasSystemFeature(str);
    }

    private static boolean invokeOplusFeatureConfigManager(String str) {
        Object invokeNoException;
        try {
            Class<?> cls = Class.forName("com.oplus.content.OplusFeatureConfigManager");
            Object invokeNoException2 = ReflectUtil.invokeNoException(cls, (Object) null, "getInstance", (Class<?>[]) null, new Object[0]);
            if (!(invokeNoException2 == null || !cls.isInstance(invokeNoException2) || (invokeNoException = ReflectUtil.invokeNoException(cls, cls.cast(invokeNoException2), "hasFeature", new Class[]{String.class}, str)) == null)) {
                return ((Boolean) invokeNoException).booleanValue();
            }
        } catch (ClassNotFoundException e) {
            LogUtil.e("TBLPlayer", "OplusFeatureConfigManager class not found." + e.getMessage());
        } catch (Exception e2) {
            throw new RuntimeException("Error invoke method.", e2);
        }
        return false;
    }

    public static boolean isSupportedConfigureVPPFilterMode(Context context) {
        boolean hasSystemFeature = hasSystemFeature(context, OPLUS_VPP_FILTER_FEATURE_SR);
        boolean hasSystemFeature2 = hasSystemFeature(context, OPLUS_VPP_FILTER_FEATURE_OSIE);
        if (!hasSystemFeature || !hasSystemFeature2) {
            return false;
        }
        return true;
    }
}
