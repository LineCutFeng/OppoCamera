package com.heytap.addon.app;

import android.app.ActivityManager;
import android.app.OppoActivityManager;
import android.content.ComponentName;
import com.color.app.ColorAppInfo;
import com.heytap.addon.utils.VersionUtils;
import com.oplus.app.OplusAppInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class OplusActivityManager {
    private OppoActivityManager mManager;
    private android.app.OplusActivityManager mOplusActivityManager;

    public OplusActivityManager() {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusActivityManager = new android.app.OplusActivityManager();
        } else {
            this.mManager = new OppoActivityManager();
        }
    }

    public static List<ActivityManager.RunningTaskInfo> getFilteredTasks(int i, int i2, int i3, boolean z) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return android.app.OplusActivityManager.getFilteredTasks(i, z);
        }
        return OppoActivityManager.getFilteredTasks(i, i2, i3);
    }

    public void addBackgroundRestrictedInfo(String str, List<String> list) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusActivityManager.addBackgroundRestrictedInfo(str, list);
        } else {
            this.mManager.addBackgroundRestrictedInfo(str, list);
        }
    }

    public void addPreventIndulgeList(List<String> list) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusActivityManager.addPreventIndulgeList(list);
        } else {
            this.mManager.addPreventIndulgeList(list);
        }
    }

    public List<OplusAppInfo> getAllTopAppInfos() {
        int i = 0;
        if (VersionUtils.greaterOrEqualsToR()) {
            List allTopAppInfos = this.mOplusActivityManager.getAllTopAppInfos();
            ArrayList arrayList = new ArrayList();
            while (i < allTopAppInfos.size()) {
                arrayList.add(new OplusAppInfo((OplusAppInfo) allTopAppInfos.get(i)));
                i++;
            }
            return arrayList;
        }
        List allTopAppInfos2 = this.mManager.getAllTopAppInfos();
        ArrayList arrayList2 = new ArrayList();
        while (i < allTopAppInfos2.size()) {
            arrayList2.add(new OplusAppInfo((ColorAppInfo) allTopAppInfos2.get(i)));
            i++;
        }
        return arrayList2;
    }

    public List<String> getTaskPkgList(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusActivityManager.getTaskPkgList(i);
        }
        return this.mManager.getTaskPkgList(i);
    }

    public ComponentName getTopActivityComponentName() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusActivityManager.getTopActivityComponentName();
        }
        return this.mManager.getTopActivityComponentName();
    }

    public void handleAppFromControlCenter(String str, int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusActivityManager.handleAppFromControlCenter(str, i);
        } else {
            this.mManager.handleAppFromControlCenter(str, i);
        }
    }

    public boolean isAppCallRefuseMode() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusActivityManager.isAppCallRefuseMode();
        }
        return this.mManager.isAppCallRefuseMode();
    }

    public void setAllowLaunchApps(List<String> list) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusActivityManager.setAllowLaunchApps(list);
        } else {
            this.mManager.setAllowLaunchApps(list);
        }
    }

    public void setAppCallRefuseMode(boolean z) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusActivityManager.setAppCallRefuseMode(z);
        } else {
            this.mManager.setAppCallRefuseMode(z);
        }
    }

    public void setChildSpaceMode(boolean z) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusActivityManager.setChildSpaceMode(z);
        } else {
            this.mManager.setChildSpaceMode(z);
        }
    }

    public void setPreventIndulgeController(OStartController oStartController) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusActivityManager.setPreventIndulgeController(new OplusAppStartController(oStartController));
        } else {
            this.mManager.setPreventIndulgeController(new OppoAppStartController(oStartController));
        }
    }
}
