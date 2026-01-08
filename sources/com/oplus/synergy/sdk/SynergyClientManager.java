package com.oplus.synergy.sdk;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.util.Log;
import com.oplus.synergy.api.FileInfo;
import com.oplus.synergy.sdk.bean.SynergyFileInfo;
import com.oplus.synergy.sdk.listener.SynergyClientManagerDelegate;
import com.oplus.synergy.sdk.listener.SynergyFileTransferCallback;
import com.oplus.synergy.sdk.listener.SynergyResponseCallback;
import java.util.List;

/* loaded from: classes9.dex */
public class SynergyClientManager {
    private static final String TAG = "SynergyClientManager";
    private Context mContext;
    private ISynergyClient mSynergyClient;

    public SynergyClientManager(Context context) {
        if (context == null) {
            Log.e(TAG, "SynergyClientManager, context is null");
            return;
        }
        this.mContext = context.getApplicationContext();
        this.mSynergyClient = SynergyClientBuilder.getInstance().build(this.mContext);
    }

    private ISynergyClient synergyClientNotNull(ISynergyClient iSynergyClient) {
        if (iSynergyClient != null) {
            return iSynergyClient;
        }
        Log.e(TAG, "synergyClient is null!");
        return SynergyClientBuilder.getInstance().build(this.mContext);
    }

    public void close() {
        synergyClientNotNull(this.mSynergyClient).close();
    }

    public int dragFileOnRemote(List<FileInfo> list) {
        return synergyClientNotNull(this.mSynergyClient).dragFileOnRemote(list);
    }

    public int getDisplayState() {
        return synergyClientNotNull(this.mSynergyClient).getDisplayState();
    }

    public String getSdkVersion() {
        return synergyClientNotNull(this.mSynergyClient).getSdkVersion();
    }

    public boolean isCastingPC() {
        return synergyClientNotNull(this.mSynergyClient).isCastingPC();
    }

    public boolean isConnected() {
        return synergyClientNotNull(this.mSynergyClient).isConnected();
    }

    public boolean isPCConnectSupport() {
        return synergyClientNotNull(this.mSynergyClient).isPCConnectSupport();
    }

    public void linkToDeath(IBinder.DeathRecipient deathRecipient) {
        synergyClientNotNull(this.mSynergyClient).linkToDeath(deathRecipient);
    }

    public void open() {
        synergyClientNotNull(this.mSynergyClient).open();
    }

    public int openFileOnRemote(SynergyFileInfo synergyFileInfo) {
        return synergyClientNotNull(this.mSynergyClient).openFileOnRemote(synergyFileInfo);
    }

    public void registerClientManagerDelegate(SynergyClientManagerDelegate synergyClientManagerDelegate) {
        synergyClientNotNull(this.mSynergyClient).registerClientManagerDelegate(synergyClientManagerDelegate);
    }

    public void registerFileTransferCallback(SynergyFileTransferCallback synergyFileTransferCallback) {
        synergyClientNotNull(this.mSynergyClient).registerFileTransferCallback(synergyFileTransferCallback);
    }

    public void registerResponseCallback(SynergyResponseCallback synergyResponseCallback) {
        synergyClientNotNull(this.mSynergyClient).registerResponseCallback(synergyResponseCallback);
    }

    public boolean setCommand(String str, String str2) {
        return synergyClientNotNull(this.mSynergyClient).setCommand(str, str2);
    }

    public void startMirrorCast() {
        synergyClientNotNull(this.mSynergyClient).startMirrorCast();
    }

    public void stopMirrorCast() {
        synergyClientNotNull(this.mSynergyClient).stopMirrorCast();
    }

    public int transFileState(int i, String str) {
        return synergyClientNotNull(this.mSynergyClient).transFileState(i, str);
    }

    public void unRegisterClientManagerDelegate() {
        synergyClientNotNull(this.mSynergyClient).unRegisterClientManagerDelegate();
    }

    public void unRegisterResponseCallback(SynergyResponseCallback synergyResponseCallback) {
        synergyClientNotNull(this.mSynergyClient).unRegisterResponseCallback(synergyResponseCallback);
    }

    public void unlinkToDeath(IBinder.DeathRecipient deathRecipient) {
        synergyClientNotNull(this.mSynergyClient).unlinkToDeath(deathRecipient);
    }

    public void unregisterFileTransferCallback(SynergyFileTransferCallback synergyFileTransferCallback) {
        synergyClientNotNull(this.mSynergyClient).unregisterFileTransferCallback(synergyFileTransferCallback);
    }

    public void open(Intent intent) {
        synergyClientNotNull(this.mSynergyClient).open(intent);
    }

    public boolean setCommand(String str, String str2, String str3) {
        return synergyClientNotNull(this.mSynergyClient).setCommand(str, str2, str3);
    }
}
