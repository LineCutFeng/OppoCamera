package com.heytap.addon.app;

import android.app.ColorStatusBarManager;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusStatusBarManager {
    private android.app.OplusStatusBarManager mOplusStatusBarManager;
    private ColorStatusBarManager mStatusBarManager;

    public OplusStatusBarManager() {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusStatusBarManager = new android.app.OplusStatusBarManager();
        } else {
            this.mStatusBarManager = new ColorStatusBarManager();
        }
    }

    public boolean getTopIsFullscreen() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusStatusBarManager.getTopIsFullscreen();
        }
        return this.mStatusBarManager.getTopIsFullscreen();
    }

    public void topIsFullscreen(boolean z) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusStatusBarManager.topIsFullscreen(z);
        } else {
            this.mStatusBarManager.topIsFullscreen(z);
        }
    }
}
