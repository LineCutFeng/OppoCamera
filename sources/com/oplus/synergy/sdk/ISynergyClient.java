package com.oplus.synergy.sdk;

import android.content.Intent;
import android.os.IBinder;
import com.oplus.synergy.api.FileInfo;
import com.oplus.synergy.sdk.bean.SynergyFileInfo;
import com.oplus.synergy.sdk.listener.SynergyClientManagerDelegate;
import com.oplus.synergy.sdk.listener.SynergyFileTransferCallback;
import com.oplus.synergy.sdk.listener.SynergyResponseCallback;
import java.util.List;

/* loaded from: classes9.dex */
public interface ISynergyClient {
    void close();

    int dragFileOnRemote(List<FileInfo> list);

    int getDisplayState();

    String getSdkVersion();

    boolean isCastingPC();

    boolean isConnected();

    boolean isPCConnectSupport();

    void linkToDeath(IBinder.DeathRecipient deathRecipient);

    void open();

    void open(Intent intent);

    int openFileOnRemote(SynergyFileInfo synergyFileInfo);

    void registerClientManagerDelegate(SynergyClientManagerDelegate synergyClientManagerDelegate);

    void registerFileTransferCallback(SynergyFileTransferCallback synergyFileTransferCallback);

    void registerResponseCallback(SynergyResponseCallback synergyResponseCallback);

    boolean setCommand(String str, String str2);

    boolean setCommand(String str, String str2, String str3);

    void startMirrorCast();

    void stopMirrorCast();

    int transFileState(int i, String str);

    void unRegisterClientManagerDelegate();

    void unRegisterResponseCallback(SynergyResponseCallback synergyResponseCallback);

    void unlinkToDeath(IBinder.DeathRecipient deathRecipient);

    void unregisterFileTransferCallback(SynergyFileTransferCallback synergyFileTransferCallback);
}
