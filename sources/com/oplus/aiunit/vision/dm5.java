package com.oplus.aiunit.vision;

import android.os.Bundle;
import com.oplus.epona.Request;

/* compiled from: DisplayManagerNative.java */
/* loaded from: classes4.dex */
public final class dm5 {
    public static final String a(String str) {
        boolean z;
        if (str == null || str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        return str;
    }

    public static void b(float f) {
        Bundle bundle = new Bundle();
        bundle.putFloat("adjustment", f);
        xb7.c(new Request("android.hardware.display.DisplayManager", "setTemporaryAutoBrightnessAdjustment", bundle, null, null)).a();
    }
}
