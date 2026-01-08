package com.oplus.aiunit.vision;

import android.os.Build;
import androidx.annotation.ChecksSdkIntAtLeast;

/* compiled from: ApiLevelUtil.java */
/* loaded from: classes12.dex */
public final class g01 {
    @ChecksSdkIntAtLeast(api = 34)
    public static boolean a() {
        if (Build.VERSION.SDK_INT >= 34) {
            return true;
        }
        return false;
    }
}
