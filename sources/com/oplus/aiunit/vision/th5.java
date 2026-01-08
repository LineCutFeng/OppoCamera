package com.oplus.aiunit.vision;

import android.app.UiModeManager;
import android.content.Context;

/* compiled from: DeviceInfoHelper.java */
/* loaded from: classes11.dex */
public final class th5 {
    public static String a(Context context) {
        boolean z;
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.watch")) {
            return "Watch";
        }
        Object systemService = context.getSystemService("uimode");
        boolean z2 = true;
        if (!(systemService instanceof UiModeManager) || ((UiModeManager) systemService).getCurrentModeType() != 4) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return "tv";
        }
        if (context.getPackageManager().hasSystemFeature("android.hardware.type.pc")) {
            return "pc";
        }
        String h = zzb.h("ro.build.characteristics");
        if (h.length() == 0 || !h.toLowerCase().contains("tablet")) {
            z2 = false;
        }
        if (z2) {
            return "pad";
        }
        return "Mobile";
    }
}
