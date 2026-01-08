package com.oplus.cast.service.sdk.router;

import android.util.Log;
import com.oplus.aiunit.vision.znl;
import com.oplus.cast.service.sdk.ISynergyCmdListener;

/* loaded from: classes7.dex */
public class OCSynergyCmdListener extends ISynergyCmdListener.Stub {
    private static final String TAG = "OCSynergyCmdListener";
    private znl mSynergyCmdListener;

    public znl getSynergyCmdListener() {
        synchronized (this) {
        }
        return null;
    }

    @Override // com.oplus.cast.service.sdk.ISynergyCmdListener
    public void sendSynergyCmd(String str, String str2) {
        synchronized (this) {
            Log.w(TAG, "mSynergyCmdListener is NULL");
        }
    }

    public void setSynergyCmdListener(znl znl) {
        synchronized (this) {
        }
    }

    public void OCSynergyCmdListener() {
    }
}
