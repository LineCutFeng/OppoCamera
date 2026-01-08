package com.heytap.addon.theme;

import com.heytap.addon.utils.VersionUtils;
import com.oppo.theme.OppoThirdPartUtil;

/* loaded from: classes6.dex */
public class OplusThirdPartUtil {
    public static boolean getDefaultTheme() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return com.oplus.theme.OplusThirdPartUtil.getDefaultTheme();
        }
        return OppoThirdPartUtil.getDefaultTheme();
    }
}
