package com.oplus.stdmpp.pixelatesdk.util;

import android.content.Context;
import com.oplus.coreapp.appfeature.AppFeatureProviderUtils;

/* loaded from: classes11.dex */
public class SystemUtil {
    private static final int MAX_VERSION = 9999;
    private static final String STDPPS_FEATRUE_NAME = "com.oplus.stdsp.stdpps_enabled";
    private static final String STDPPS_FEATRUE_NAME_SKILL_VERSION = "com.oplus.stdsp.stdpps_skill_version";
    private static final String TAG = "SystemUtil";

    public static int getSkillVersion(Context context) {
        try {
            return AppFeatureProviderUtils.b(context.getContentResolver(), STDPPS_FEATRUE_NAME_SKILL_VERSION, 9999);
        } catch (Exception unused) {
            LogUtil.e(TAG, "isAppFeatureSupport error");
            return 9999;
        }
    }

    public static boolean isAppFeatureSupport(Context context) {
        try {
            return AppFeatureProviderUtils.a(context.getContentResolver(), STDPPS_FEATRUE_NAME, true);
        } catch (Exception unused) {
            LogUtil.e(TAG, "isAppFeatureSupport error");
            return true;
        }
    }
}
