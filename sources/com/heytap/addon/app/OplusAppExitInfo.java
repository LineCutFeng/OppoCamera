package com.heytap.addon.app;

import android.os.Bundle;
import com.color.app.ColorAppExitInfo;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusAppExitInfo {
    public static int APP_SWITCH_VERSION;
    public static int SWITCH_TYPE_ACTIVITY;
    public static int SWITCH_TYPE_APP;
    private ColorAppExitInfo mAppExitInfo;
    private com.oplus.app.OplusAppExitInfo mOplusAppExitInfo;

    static {
        if (VersionUtils.greaterOrEqualsToR()) {
            SWITCH_TYPE_ACTIVITY = 1;
            SWITCH_TYPE_APP = 2;
            APP_SWITCH_VERSION = 1;
            return;
        }
        SWITCH_TYPE_ACTIVITY = 1;
        SWITCH_TYPE_APP = 2;
        APP_SWITCH_VERSION = 1;
    }

    public OplusAppExitInfo() {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppExitInfo = new com.oplus.app.OplusAppExitInfo();
        } else {
            this.mAppExitInfo = new ColorAppExitInfo();
        }
    }

    public Bundle getExtension() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppExitInfo.extension;
        }
        return this.mAppExitInfo.extension;
    }

    public boolean getHasResumingActivity() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppExitInfo.hasResumingActivity;
        }
        return this.mAppExitInfo.hasResumingActivity;
    }

    public boolean getIsResumingFirstStart() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppExitInfo.isResumingFirstStart;
        }
        return this.mAppExitInfo.isResumingFirstStart;
    }

    public boolean getIsResumingMultiApp() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppExitInfo.isResumingMultiApp;
        }
        return this.mAppExitInfo.isResumingMultiApp;
    }

    public String getResumingActivityName() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppExitInfo.resumingActivityName;
        }
        return this.mAppExitInfo.resumingActivityName;
    }

    public String getResumingPackageName() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppExitInfo.resumingPackageName;
        }
        return this.mAppExitInfo.resumingPackageName;
    }

    public int getResumingWindowMode() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppExitInfo.resumingWindowMode;
        }
        return this.mAppExitInfo.resumingWindowMode;
    }

    public String getTargetName() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppExitInfo.targetName;
        }
        return this.mAppExitInfo.targetName;
    }

    public void setExtension(Bundle bundle) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppExitInfo.extension = bundle;
        } else {
            this.mAppExitInfo.extension = bundle;
        }
    }

    public void setHasResumingActivity(boolean z) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppExitInfo.hasResumingActivity = z;
        } else {
            this.mAppExitInfo.hasResumingActivity = z;
        }
    }

    public void setIsResumingFirstStart(boolean z) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppExitInfo.isResumingFirstStart = z;
        } else {
            this.mAppExitInfo.isResumingFirstStart = z;
        }
    }

    public void setIsResumingMultiApp(boolean z) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppExitInfo.isResumingMultiApp = z;
        } else {
            this.mAppExitInfo.isResumingMultiApp = z;
        }
    }

    public void setResumingActivityName(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppExitInfo.resumingActivityName = str;
        } else {
            this.mAppExitInfo.resumingActivityName = str;
        }
    }

    public void setResumingPackageName(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppExitInfo.resumingPackageName = str;
        } else {
            this.mAppExitInfo.resumingPackageName = str;
        }
    }

    public void setResumingWindowMode(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppExitInfo.resumingWindowMode = i;
        } else {
            this.mAppExitInfo.resumingWindowMode = i;
        }
    }

    public void setTargetName(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppExitInfo.targetName = str;
        } else {
            this.mAppExitInfo.targetName = str;
        }
    }

    public String toString() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppExitInfo.toString();
        }
        return this.mAppExitInfo.toString();
    }

    public OplusAppExitInfo(com.oplus.app.OplusAppExitInfo oplusAppExitInfo) {
        this.mOplusAppExitInfo = oplusAppExitInfo;
    }

    public OplusAppExitInfo(ColorAppExitInfo colorAppExitInfo) {
        this.mAppExitInfo = colorAppExitInfo;
    }
}
