package com.oplus.aiunit.vision;

import android.os.Message;
import android.util.Log;
import com.oplusos.sau.aidl.AppUpdateInfo;
import com.oplusos.sau.common.client.SauUpdateAgent;

/* loaded from: classes4.dex */
public class h8b {
    private static final String TAG = "SauAppUpdateAgent";
    private SauUpdateAgent mSauUpdateAgent;

    public h8b(SauUpdateAgent sauUpdateAgent) {
        this.mSauUpdateAgent = sauUpdateAgent;
    }

    public long getApkUpdateSize(String str) {
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.mSauUpdateAgent.h.get(str);
        if (appUpdateInfo != null) {
            return appUpdateInfo.i;
        }
        return -1;
    }

    public int getApkUpdateVersion(String str) {
        return this.mSauUpdateAgent.c(str);
    }

    public String getApkUpdateVersionName(String str) {
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.mSauUpdateAgent.h.get(str);
        if (appUpdateInfo != null) {
            return appUpdateInfo.l;
        }
        return null;
    }

    public boolean getCanUseOld(String str) {
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.mSauUpdateAgent.h.get(str);
        if (appUpdateInfo == null || appUpdateInfo.d != 1) {
            return false;
        }
        return true;
    }

    public String getDescription(String str) {
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.mSauUpdateAgent.h.get(str);
        if (appUpdateInfo != null) {
            return appUpdateInfo.m;
        }
        return null;
    }

    public boolean getIsAutoDownloadWithMobile(String str) {
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.mSauUpdateAgent.h.get(str);
        if (appUpdateInfo == null || appUpdateInfo.b != 2) {
            return false;
        }
        return true;
    }

    public boolean getIsAutoDownloadWithWifi(String str) {
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.mSauUpdateAgent.h.get(str);
        if (appUpdateInfo == null || appUpdateInfo.b != 1) {
            return false;
        }
        return true;
    }

    public boolean getIsAutoInstall(String str) {
        AppUpdateInfo appUpdateInfo = (AppUpdateInfo) this.mSauUpdateAgent.h.get(str);
        if (appUpdateInfo == null || appUpdateInfo.c != 1) {
            return false;
        }
        return true;
    }

    public boolean hasFinishDownload(String str) {
        return this.mSauUpdateAgent.f(str);
    }

    public boolean isSupportSauRequest() {
        return this.mSauUpdateAgent.b();
    }

    public void registerObserver(y7b y7b) {
        this.mSauUpdateAgent.d = y7b;
    }

    public void requestApkCancelDownload(String str) {
        Message obtainMessage = this.mSauUpdateAgent.g.obtainMessage(2006);
        obtainMessage.obj = str;
        obtainMessage.sendToTarget();
    }

    public void requestApkPausedDownload(String str) {
        Message obtainMessage = this.mSauUpdateAgent.g.obtainMessage(2003);
        obtainMessage.obj = str;
        obtainMessage.sendToTarget();
    }

    public void requestApkResumeDownload(String str) {
        Message obtainMessage = this.mSauUpdateAgent.g.obtainMessage(2004);
        obtainMessage.obj = str;
        obtainMessage.sendToTarget();
    }

    public void requestCheckApkUpdate(String str) {
        requestCheckApkUpdate(str, false);
    }

    public void requestStartApkDownload(String str) {
        requestStartApkDownload(str, false, false, false, false);
    }

    public void requestStartApkInstall(String str) {
        Message obtainMessage = this.mSauUpdateAgent.g.obtainMessage(2005);
        obtainMessage.obj = str;
        obtainMessage.arg1 = 0;
        obtainMessage.sendToTarget();
    }

    public void unRegisterObserver() {
        this.mSauUpdateAgent.d = null;
    }

    public void unbindService() {
        this.mSauUpdateAgent.g.obtainMessage(1002).sendToTarget();
    }

    public void requestCheckApkUpdate(String str, boolean z) {
        if (isSupportSauRequest()) {
            Message obtainMessage = this.mSauUpdateAgent.g.obtainMessage(2001);
            obtainMessage.obj = str;
            obtainMessage.arg1 = z ? 1 : 0;
            obtainMessage.sendToTarget();
            return;
        }
        Log.w("SauAar", "SauAppUpdateAgent: this interface can't be call,sau version lower than 20");
    }

    public void requestStartApkDownload(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        int i = z ? 1073741824 : 0;
        if (z2) {
            i |= 536870912;
        }
        if (z3) {
            i |= 268435456;
        }
        if (z4) {
            i |= 134217728;
        }
        Message obtainMessage = this.mSauUpdateAgent.g.obtainMessage(2002);
        obtainMessage.obj = str;
        obtainMessage.arg1 = i;
        obtainMessage.sendToTarget();
    }
}
