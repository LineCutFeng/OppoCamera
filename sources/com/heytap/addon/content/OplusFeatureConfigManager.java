package com.heytap.addon.content;

import android.content.Context;
import android.content.pm.PackageManager;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusFeatureConfigManager {
    public static String FEATURE_5G_SUPPORT;
    public static String FEATURE_SCREEN_HETEROMORPHISM;
    private static OplusFeatureConfigManager sInstance;
    private com.oplus.content.OplusFeatureConfigManager mOplusFeatureConfigManager;
    private PackageManager mPackageManager;

    static {
        if (VersionUtils.greaterOrEqualsToR()) {
            FEATURE_5G_SUPPORT = "oplus.software.radio.support_5g";
            FEATURE_SCREEN_HETEROMORPHISM = "oplus.software.display.screen_heteromorphism";
            return;
        }
        FEATURE_5G_SUPPORT = "oppo.phone.5g.support";
        FEATURE_SCREEN_HETEROMORPHISM = "com.oppo.feature.screen.heteromorphism";
    }

    private OplusFeatureConfigManager(com.oplus.content.OplusFeatureConfigManager oplusFeatureConfigManager) {
        this.mOplusFeatureConfigManager = oplusFeatureConfigManager;
    }

    public static OplusFeatureConfigManager getInstance(Context context) {
        if (sInstance == null) {
            synchronized (OplusFeatureConfigManager.class) {
                if (sInstance == null) {
                    if (VersionUtils.greaterOrEqualsToR()) {
                        sInstance = new OplusFeatureConfigManager(com.oplus.content.OplusFeatureConfigManager.getInstance());
                    } else {
                        sInstance = new OplusFeatureConfigManager(context);
                    }
                }
            }
        }
        return sInstance;
    }

    public boolean hasFeature(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusFeatureConfigManager.hasFeature(str);
        }
        return this.mPackageManager.hasSystemFeature(str);
    }

    private OplusFeatureConfigManager(Context context) {
        this.mPackageManager = context.getPackageManager();
    }
}
