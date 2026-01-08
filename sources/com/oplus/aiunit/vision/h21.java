package com.oplus.aiunit.vision;

import kotlin.jvm.JvmStatic;

/* compiled from: AppConstants.kt */
/* loaded from: classes10.dex */
public final class h21 {
    @JvmStatic
    public static final boolean a(int i) {
        if ((i + 90) % 180 == 0) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final int b(int i) {
        if (i == 3) {
            return 180;
        }
        if (i == 6) {
            return 90;
        }
        if (i != 8) {
            return 0;
        }
        return 270;
    }
}
