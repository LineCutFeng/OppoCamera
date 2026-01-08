package com.oplus.aiunit.vision;

import android.content.res.Configuration;
import android.content.res.OplusBaseConfiguration;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* compiled from: ConfigurationNative.java */
/* loaded from: classes7.dex */
public final class cr4 {
    @RequiresApi(api = 25)
    public static int a(@NonNull Configuration configuration) {
        int i = kbn.f6254a;
        OplusBaseConfiguration oplusBaseConfiguration = (OplusBaseConfiguration) hel.j(OplusBaseConfiguration.class, configuration);
        if (oplusBaseConfiguration != null) {
            return oplusBaseConfiguration.getOplusExtraConfiguration().mFlipFont;
        }
        return -1;
    }
}
