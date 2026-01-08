package com.heytap.addon.util;

import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;

/* loaded from: classes6.dex */
public class OplusBaseConfigurationUtil {
    public static int getOplusExtraConfigurationFontVariationSettings(Configuration configuration) {
        return ((OplusBaseConfiguration) typeCasting(OplusBaseConfiguration.class, configuration)).mOplusExtraConfiguration.mFontVariationSettings;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    public static <T> T typeCasting(Class<T> cls, Object obj) {
        if (obj == 0 || !cls.isInstance(obj)) {
            return null;
        }
        return obj;
    }
}
