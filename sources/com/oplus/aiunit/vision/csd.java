package com.oplus.aiunit.vision;

import kotlin.jvm.JvmStatic;

/* compiled from: OSVersionUtils.kt */
/* loaded from: classes6.dex */
public final class csd {
    public static final int a() {
        try {
            return pg2.a();
        } catch (Throwable unused) {
            return 0;
        }
    }

    @JvmStatic
    public static final boolean b(int i) {
        if (a() >= i) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean c(int i) {
        if (a() <= i) {
            return true;
        }
        return false;
    }
}
