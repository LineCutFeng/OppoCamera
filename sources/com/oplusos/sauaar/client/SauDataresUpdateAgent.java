package com.oplusos.sauaar.client;

import android.content.Context;
import com.oplus.aiunit.vision.i8b;
import com.oplusos.sau.common.client.SauUpdateAgent;

/* loaded from: classes4.dex */
public class SauDataresUpdateAgent extends i8b {
    private static SauDataresUpdateAgent sSauDataresUpdateAgent;

    private SauDataresUpdateAgent(SauUpdateAgent sauUpdateAgent) {
        super(sauUpdateAgent);
    }

    public static SauDataresUpdateAgent getInstance(Context context, DataresUpdateObserver dataresUpdateObserver) {
        Context applicationContext = context.getApplicationContext();
        if (SauUpdateAgent.r == null) {
            synchronized (SauUpdateAgent.class) {
                if (SauUpdateAgent.r == null) {
                    SauUpdateAgent.r = new SauUpdateAgent(applicationContext, null, dataresUpdateObserver);
                }
            }
        }
        if (dataresUpdateObserver != null) {
            SauUpdateAgent.r.f = dataresUpdateObserver;
        }
        SauUpdateAgent sauUpdateAgent = SauUpdateAgent.r;
        if (sSauDataresUpdateAgent == null) {
            sSauDataresUpdateAgent = new SauDataresUpdateAgent(sauUpdateAgent);
        }
        return sSauDataresUpdateAgent;
    }

    public static SauDataresUpdateAgent getInstance(Context context) {
        return getInstance(context, null);
    }
}
