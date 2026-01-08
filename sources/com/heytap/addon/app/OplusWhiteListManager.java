package com.heytap.addon.app;

import android.app.OppoWhiteListManager;
import android.content.Context;
import com.heytap.addon.utils.VersionUtils;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class OplusWhiteListManager {
    android.app.OplusWhiteListManager mOplusWhiteListManager;
    OppoWhiteListManager mOppoWhiteListManager;

    public OplusWhiteListManager(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusWhiteListManager = new android.app.OplusWhiteListManager(context);
        } else {
            this.mOppoWhiteListManager = new OppoWhiteListManager(context);
        }
    }

    public void addStageProtectInfo(String str, long j) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusWhiteListManager.addStageProtectInfo(str, j);
        } else {
            this.mOppoWhiteListManager.addStageProtectInfo(str, j);
        }
    }

    public ArrayList<String> getGlobalProcessWhiteList() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusWhiteListManager.getGlobalProcessWhiteList();
        }
        return this.mOppoWhiteListManager.getGlobalProcessWhiteList();
    }

    public ArrayList<String> getGlobalWhiteList() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusWhiteListManager.getGlobalWhiteList();
        }
        return this.mOppoWhiteListManager.getGlobalWhiteList();
    }

    public ArrayList<String> getStageProtectListFromPkg(String str, int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusWhiteListManager.getStageProtectListFromPkg(str, i);
        }
        return this.mOppoWhiteListManager.getStageProtectListFromPkg(str, i);
    }

    public void removeStageProtectInfo(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusWhiteListManager.removeStageProtectInfo(str);
        } else {
            this.mOppoWhiteListManager.removeStageProtectInfo(str);
        }
    }

    public ArrayList<String> getGlobalWhiteList(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusWhiteListManager.getGlobalWhiteList(i);
        }
        return this.mOppoWhiteListManager.getGlobalWhiteList(i);
    }
}
