package com.heytap.addon.app;

import com.color.app.ColorAppSwitchConfig;
import com.heytap.addon.utils.VersionUtils;
import java.util.HashSet;
import java.util.List;

/* loaded from: classes6.dex */
public class OplusAppSwitchConfig {
    public static int TYPE_ACTIVITY;
    public static int TYPE_PACKAGE;
    ColorAppSwitchConfig mAppSwitchConfig;
    com.oplus.app.OplusAppSwitchConfig mOplusAppSwitchConfig;

    static {
        if (VersionUtils.greaterOrEqualsToR()) {
            TYPE_ACTIVITY = 1;
            TYPE_PACKAGE = 2;
            return;
        }
        TYPE_ACTIVITY = 1;
        TYPE_PACKAGE = 2;
    }

    public OplusAppSwitchConfig() {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppSwitchConfig = new com.oplus.app.OplusAppSwitchConfig();
        } else {
            this.mAppSwitchConfig = new ColorAppSwitchConfig();
        }
    }

    public void addAppConfig(int i, List<String> list) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppSwitchConfig.addAppConfig(i, list);
        } else {
            this.mAppSwitchConfig.addAppConfig(i, list);
        }
    }

    public HashSet<String> getActivitySet() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppSwitchConfig.mActivitySet;
        }
        return this.mAppSwitchConfig.mActivitySet;
    }

    public List<String> getConfigs(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppSwitchConfig.getConfigs(i);
        }
        return this.mAppSwitchConfig.getConfigs(i);
    }

    public int getObserverFingerPrint() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppSwitchConfig.observerFingerPrint;
        }
        return this.mAppSwitchConfig.observerFingerPrint;
    }

    public HashSet<String> getPackageSet() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppSwitchConfig.mActivitySet;
        }
        return this.mAppSwitchConfig.mActivitySet;
    }

    public void removeAppConfig(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppSwitchConfig.removeAppConfig(i);
        } else {
            this.mAppSwitchConfig.removeAppConfig(i);
        }
    }

    public void setActivitySet(HashSet<String> hashSet) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppSwitchConfig.mActivitySet = hashSet;
        } else {
            this.mAppSwitchConfig.mActivitySet = hashSet;
        }
    }

    public void setObserverFingerPrint(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppSwitchConfig.observerFingerPrint = i;
        } else {
            this.mAppSwitchConfig.observerFingerPrint = i;
        }
    }

    public void setPackageSet(HashSet<String> hashSet) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusAppSwitchConfig.mActivitySet = hashSet;
        } else {
            this.mAppSwitchConfig.mActivitySet = hashSet;
        }
    }

    public String toString() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusAppSwitchConfig.toString();
        }
        return this.mAppSwitchConfig.toString();
    }
}
