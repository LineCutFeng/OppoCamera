package com.heytap.addon.app;

import android.content.Intent;
import android.os.Bundle;
import com.color.app.ColorAppEnterInfo;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusAppEnterInfo {
    public static int SWITCH_TYPE_ACTIVITY;
    public static int SWITCH_TYPE_APP;
    private ColorAppEnterInfo mAppEnterInfo;
    private com.oplus.app.OplusAppEnterInfo mOplusAppEnterInfo;

    static {
        if (VersionUtils.greaterOrEqualsToR()) {
            SWITCH_TYPE_ACTIVITY = 1;
            SWITCH_TYPE_APP = 2;
            return;
        }
        SWITCH_TYPE_ACTIVITY = 1;
        SWITCH_TYPE_APP = 2;
    }

    public OplusAppEnterInfo() {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppEnterInfo = new com.oplus.app.OplusAppEnterInfo();
        } else {
            this.mAppEnterInfo = new ColorAppEnterInfo();
        }
    }

    public Bundle getExtension() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppEnterInfo.extension;
        }
        return this.mAppEnterInfo.extension;
    }

    public boolean getFirstStart() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppEnterInfo.firstStart;
        }
        return this.mAppEnterInfo.firstStart;
    }

    public Intent getIntent() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppEnterInfo.intent;
        }
        return this.mAppEnterInfo.intent;
    }

    public String getLaunchedFromPackage() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppEnterInfo.launchedFromPackage;
        }
        return this.mAppEnterInfo.launchedFromPackage;
    }

    public boolean getMutiApp() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppEnterInfo.multiApp;
        }
        return this.mAppEnterInfo.multiApp;
    }

    public String getTargetName() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppEnterInfo.targetName;
        }
        return this.mAppEnterInfo.targetName;
    }

    public int getWindowMode() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppEnterInfo.windowMode;
        }
        return this.mAppEnterInfo.windowMode;
    }

    public void setExtension(Bundle bundle) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppEnterInfo.extension = bundle;
        } else {
            this.mAppEnterInfo.extension = bundle;
        }
    }

    public void setFirstStart(boolean z) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppEnterInfo.firstStart = z;
        } else {
            this.mAppEnterInfo.firstStart = z;
        }
    }

    public void setIntent(Intent intent) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppEnterInfo.intent = intent;
        } else {
            this.mAppEnterInfo.intent = intent;
        }
    }

    public void setLaunchedFromPackage(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppEnterInfo.launchedFromPackage = str;
        } else {
            this.mAppEnterInfo.launchedFromPackage = str;
        }
    }

    public void setMutiApp(boolean z) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppEnterInfo.multiApp = z;
        } else {
            this.mAppEnterInfo.multiApp = z;
        }
    }

    public void setTargetName(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppEnterInfo.targetName = str;
        } else {
            this.mAppEnterInfo.targetName = str;
        }
    }

    public void setWindowMode(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppEnterInfo.windowMode = i;
        } else {
            this.mAppEnterInfo.windowMode = i;
        }
    }

    public String toString() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppEnterInfo.toString();
        }
        return this.mAppEnterInfo.toString();
    }

    public OplusAppEnterInfo(com.oplus.app.OplusAppEnterInfo oplusAppEnterInfo) {
        this.mOplusAppEnterInfo = oplusAppEnterInfo;
    }

    public OplusAppEnterInfo(ColorAppEnterInfo colorAppEnterInfo) {
        this.mAppEnterInfo = colorAppEnterInfo;
    }
}
