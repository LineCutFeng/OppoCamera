package com.oplusos.sauaar.client;

import android.content.Context;
import com.oplus.aiunit.vision.h8b;
import com.oplusos.sau.common.client.SauUpdateAgent;

/* loaded from: classes4.dex */
public class SauAppUpdateAgent extends h8b {
    private static SauAppUpdateAgent sSauAppUpdateAgent;

    private SauAppUpdateAgent(SauUpdateAgent sauUpdateAgent) {
        super(sauUpdateAgent);
    }

    public static SauAppUpdateAgent getInstance(Context context, AppUpdateObserver appUpdateObserver) {
        SauUpdateAgent e = SauUpdateAgent.e(context.getApplicationContext(), appUpdateObserver);
        if (sSauAppUpdateAgent == null) {
            sSauAppUpdateAgent = new SauAppUpdateAgent(e);
        }
        return sSauAppUpdateAgent;
    }

    public static SauAppUpdateAgent getInstance(Context context) {
        return getInstance(context, null);
    }
}
