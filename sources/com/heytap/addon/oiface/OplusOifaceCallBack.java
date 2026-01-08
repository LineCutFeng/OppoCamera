package com.heytap.addon.oiface;

/* loaded from: classes6.dex */
public interface OplusOifaceCallBack {
    void onEngineBoostINfo(String str, int i, int i2);

    String onFBNotification(int i);

    String onGPANotification(String str);

    void onGameJitter(String str, int i);

    void onGameStatusChanged(String str, String str2);

    void onHyperBoostInfo(String str, int i, int i2);

    void onNetworkChanged(String str, int i);

    void onOifaceGeneralInfo(String str, int i, int i2, int i3);

    void onSystemNotify(String str);

    void onTGPAInfo(String str, int i, int i2);

    void onThermalStatusChanged(String str);
}
