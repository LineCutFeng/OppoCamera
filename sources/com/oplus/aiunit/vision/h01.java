package com.oplus.aiunit.vision;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;

/* compiled from: ApiLevelUtil.java */
/* loaded from: classes9.dex */
public final class h01 {
    @ChecksSdkIntAtLeast(api = 36)
    public static boolean a() {
        if (Build.VERSION.SDK_INT >= 36) {
            return true;
        }
        return false;
    }

    public static boolean b() {
        if (Build.VERSION.SDK_INT > 34) {
            return true;
        }
        return false;
    }

    @ChecksSdkIntAtLeast(api = 34)
    public static boolean c() {
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        return false;
    }

    @ChecksSdkIntAtLeast(api = 36)
    public static boolean d() {
        if (bi8.c0() >= 36) {
            return true;
        }
        return false;
    }

    @ChecksSdkIntAtLeast(api = 34)
    public static boolean e() {
        if (bi8.c0() >= 34) {
            return true;
        }
        return false;
    }

    @ChecksSdkIntAtLeast(api = 34)
    public static boolean f() {
        if (bi8.c0() > 34) {
            return true;
        }
        return false;
    }
}
