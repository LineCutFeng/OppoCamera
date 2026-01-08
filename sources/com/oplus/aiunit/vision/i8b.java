package com.oplus.aiunit.vision;

import android.os.Message;
import com.baidu.platform.comapi.UIMsg;
import com.oplusos.sau.aidl.DataresUpdateInfo;
import com.oplusos.sau.common.client.SauUpdateAgent;

/* loaded from: classes4.dex */
public class i8b {
    private static final String TAG = "SauDataresUpdateAgent";
    private SauUpdateAgent mSauUpdateAgent;

    public i8b(SauUpdateAgent sauUpdateAgent) {
        this.mSauUpdateAgent = sauUpdateAgent;
    }

    public int getCurrentVersion(String str) {
        DataresUpdateInfo dataresUpdateInfo = (DataresUpdateInfo) this.mSauUpdateAgent.i.get(str);
        if (dataresUpdateInfo != null) {
            return dataresUpdateInfo.b;
        }
        return -1;
    }

    public long getUpdateSize(String str) {
        DataresUpdateInfo dataresUpdateInfo = (DataresUpdateInfo) this.mSauUpdateAgent.i.get(str);
        if (dataresUpdateInfo != null) {
            return dataresUpdateInfo.e;
        }
        return -1;
    }

    public int getUpdateVersion(String str) {
        DataresUpdateInfo dataresUpdateInfo = (DataresUpdateInfo) this.mSauUpdateAgent.i.get(str);
        if (dataresUpdateInfo != null) {
            return dataresUpdateInfo.c;
        }
        return -1;
    }

    public boolean isSupportSauRequest() {
        return this.mSauUpdateAgent.b();
    }

    public void registerObserver(d8b d8b) {
        this.mSauUpdateAgent.f = d8b;
    }

    public void requestCheckDataresUpdate(String str) {
        requestCheckDataresUpdate(str, false);
    }

    public void requestDataresCancelDownload(String str) {
        Message obtainMessage = this.mSauUpdateAgent.g.obtainMessage(2016);
        obtainMessage.obj = str;
        obtainMessage.sendToTarget();
    }

    public void requestDataresPausedDownload(String str) {
        Message obtainMessage = this.mSauUpdateAgent.g.obtainMessage(UIMsg.MsgDefine.MSG_ONLINE_DOWNLOAD);
        obtainMessage.obj = str;
        obtainMessage.sendToTarget();
    }

    public void requestDataresResumeDownload(String str) {
        Message obtainMessage = this.mSauUpdateAgent.g.obtainMessage(2014);
        obtainMessage.obj = str;
        obtainMessage.sendToTarget();
    }

    public void requestStartDataresDownload(String str) {
        requestStartDataresDownload(str, false, false, false, false);
    }

    public void requestStartDataresInstall(String str) {
        Message obtainMessage = this.mSauUpdateAgent.g.obtainMessage(2015);
        obtainMessage.obj = str;
        obtainMessage.arg1 = 0;
        obtainMessage.sendToTarget();
    }

    public void unRegisterObserver() {
        this.mSauUpdateAgent.f = null;
    }

    public void unbindService() {
        this.mSauUpdateAgent.g.obtainMessage(1002).sendToTarget();
    }

    public void requestCheckDataresUpdate(String str, boolean z) {
        Message obtainMessage = this.mSauUpdateAgent.g.obtainMessage(2011);
        obtainMessage.obj = str;
        obtainMessage.arg1 = z ? 1 : 0;
        obtainMessage.sendToTarget();
    }

    public void requestStartDataresDownload(String str, boolean z, boolean z2, boolean z3, boolean z4) {
        int i = z ? -1073741824 : Integer.MIN_VALUE;
        if (z2) {
            i |= 536870912;
        }
        if (z3) {
            i |= 268435456;
        }
        if (z4) {
            i |= 134217728;
        }
        Message obtainMessage = this.mSauUpdateAgent.g.obtainMessage(UIMsg.MsgDefine.MSG_ONLINE_UPDATA);
        obtainMessage.obj = str;
        obtainMessage.arg1 = i;
        obtainMessage.sendToTarget();
    }
}
