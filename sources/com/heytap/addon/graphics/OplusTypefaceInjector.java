package com.heytap.addon.graphics;

import android.graphics.Typeface;
import com.heytap.addon.utils.VersionUtils;
import oppo.content.res.OppoFontUtils;

/* loaded from: classes6.dex */
public final class OplusTypefaceInjector {
    public static Typeface OPLUSUI_MEDIUM;

    static {
        if (VersionUtils.greaterOrEqualsToR()) {
            OPLUSUI_MEDIUM = android.graphics.OplusTypefaceInjector.OPLUSUI_MEDIUM;
        } else {
            OPLUSUI_MEDIUM = OppoFontUtils.COLOROSUI_MEDIUM;
        }
    }
}
