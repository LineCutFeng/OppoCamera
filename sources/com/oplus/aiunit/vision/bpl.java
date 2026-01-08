package com.oplus.aiunit.vision;

import android.os.SystemProperties;
import androidx.annotation.RequiresApi;

/* compiled from: SystemPropertiesNative.java */
/* loaded from: classes7.dex */
public final class bpl {
    @RequiresApi(api = 21)
    public static String a(String str) {
        int i = kbn.f6254a;
        return SystemProperties.get(str);
    }

    @RequiresApi(api = 21)
    public static String b(String str, String str2) {
        int i = kbn.f6254a;
        return SystemProperties.get(str, str2);
    }

    @RequiresApi(api = 21)
    public static boolean c(String str, boolean z) {
        int i = kbn.f6254a;
        return SystemProperties.getBoolean(str, z);
    }

    @RequiresApi(api = 21)
    public static int d(String str, int i) {
        int i2 = kbn.f6254a;
        return SystemProperties.getInt(str, i);
    }

    @RequiresApi(api = 21)
    public static long e(String str, long j) {
        int i = kbn.f6254a;
        return SystemProperties.getLong(str, j);
    }
}
