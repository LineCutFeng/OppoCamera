package com.oplus.aiunit.vision;

import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

/* compiled from: GalleryScanDataManager.java */
/* loaded from: classes9.dex */
public final class xm8 implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        if (ym8.a().f12614a) {
            ym8.a().f12614a = false;
            ew4.c(y41.f12395a, Dispatchers.getIO(), CoroutineStart.DEFAULT, new tuc(), null);
        }
    }
}
