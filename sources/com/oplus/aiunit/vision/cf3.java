package com.oplus.aiunit.vision;

import android.content.Context;

/* compiled from: CloudDarkModeUtil.java */
/* loaded from: classes6.dex */
public final class cf3 {
    public static boolean a(Context context) {
        if (32 == (context.getResources().getConfiguration().uiMode & 48)) {
            return true;
        }
        return false;
    }
}
