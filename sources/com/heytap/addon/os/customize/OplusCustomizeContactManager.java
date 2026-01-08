package com.heytap.addon.os.customize;

import android.content.Context;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusCustomizeContactManager {
    private static OplusCustomizeContactManager sInstance;
    private android.os.customize.OplusCustomizeContactManager mCustomizeContactManager;

    private OplusCustomizeContactManager(android.os.customize.OplusCustomizeContactManager oplusCustomizeContactManager) {
        this.mCustomizeContactManager = oplusCustomizeContactManager;
    }

    public static OplusCustomizeContactManager getInstance(Context context) {
        if (sInstance == null) {
            synchronized (OplusCustomizeContactManager.class) {
                if (sInstance == null) {
                    sInstance = new OplusCustomizeContactManager(android.os.customize.OplusCustomizeContactManager.getInstance(context));
                }
            }
        }
        return sInstance;
    }

    public int getContactBlockPattern() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mCustomizeContactManager.getContactBlockPattern();
        }
        throw new Exception("UnSupportedApiVersionException");
    }

    public int getContactMatchPattern() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mCustomizeContactManager.getContactMatchPattern();
        }
        throw new Exception("UnSupportedApiVersionException");
    }

    public int getContactNumberHideMode() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mCustomizeContactManager.getContactNumberHideMode();
        }
        throw new Exception("UnSupportedApiVersionException");
    }

    public int getContactNumberMaskEnable() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mCustomizeContactManager.getContactNumberMaskEnable();
        }
        throw new Exception("UnSupportedApiVersionException");
    }

    public int getContactOutgoOrIncomePattern() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mCustomizeContactManager.getContactOutgoOrIncomePattern();
        }
        throw new Exception("UnSupportedApiVersionException");
    }

    public boolean isContactBlackListEnable() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mCustomizeContactManager.isContactBlackListEnable();
        }
        throw new Exception("UnSupportedApiVersionException");
    }

    public boolean isForbidCallLogEnable() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mCustomizeContactManager.isForbidCallLogEnable();
        }
        throw new Exception("UnSupportedApiVersionException");
    }
}
