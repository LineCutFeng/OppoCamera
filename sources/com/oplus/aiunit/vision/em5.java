package com.oplus.aiunit.vision;

import android.hardware.display.DisplayManager;
import android.hardware.display.WifiDisplayStatus;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import com.oplus.dmp.sdk.index.IndexProtocol;
import com.oplus.epona.Request;

/* compiled from: DisplayManagerNative.java */
/* loaded from: classes7.dex */
public final class em5 {
    @RequiresApi(api = 30)
    public static int a() {
        int i = kbn.f6254a;
        WifiDisplayStatus wifiDisplayStatus = ((DisplayManager) xb7.a().getSystemService(IndexProtocol.CONFIG_DISPLAY)).getWifiDisplayStatus();
        if (wifiDisplayStatus != null) {
            return wifiDisplayStatus.getActiveDisplayState();
        }
        return -1;
    }

    @RequiresApi(api = 29)
    public static void b(float f) {
        int i = kbn.f6254a;
        Bundle bundle = new Bundle();
        bundle.putFloat("adjustment", f);
        xb7.c(new Request("android.hardware.display.DisplayManager", "setTemporaryAutoBrightnessAdjustment", bundle, null, null)).a();
    }
}
