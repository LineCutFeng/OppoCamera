package com.heytap.addon.util;

import com.color.util.ColorTypeCastingHelper;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusTypeCastingHelper {
    public static <T> T typeCasting(Class<T> cls, Object obj) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return (T) com.oplus.util.OplusTypeCastingHelper.typeCasting(cls, obj);
        }
        return (T) ColorTypeCastingHelper.typeCasting(cls, obj);
    }
}
