package com.oplus.aiunit.vision;

import android.os.IBinder;
import android.os.ServiceManager;
import androidx.annotation.RequiresApi;

/* compiled from: ServiceManagerNative.java */
/* loaded from: classes7.dex */
public final class ezj {
    @RequiresApi(api = 26)
    public static IBinder a(String str) {
        int i = kbn.f6254a;
        return ServiceManager.checkService(str);
    }
}
