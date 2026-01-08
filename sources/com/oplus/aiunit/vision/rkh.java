package com.oplus.aiunit.vision;

import android.os.PowerManager;
import androidx.annotation.RequiresApi;

/* compiled from: PowerManagerNative.java */
/* loaded from: classes7.dex */
public final class rkh {
    @RequiresApi(api = 24)
    public static int a(PowerManager powerManager) {
        int i = kbn.f6254a;
        return powerManager.getMaximumScreenBrightnessSetting();
    }
}
