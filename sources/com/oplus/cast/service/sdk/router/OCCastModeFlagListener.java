package com.oplus.cast.service.sdk.router;

import android.util.Log;
import com.oplus.aiunit.vision.r73;
import com.oplus.cast.service.sdk.CastModeFlagInfo;
import com.oplus.cast.service.sdk.ICastModeFlagChangeListener;

/* loaded from: classes7.dex */
public class OCCastModeFlagListener extends ICastModeFlagChangeListener.Stub {
    private static final String TAG = "OCCastModeFlagListener";
    private r73 mCastModeFlagChangeListener;

    @Override // com.oplus.cast.service.sdk.ICastModeFlagChangeListener
    public void onMirageWindConfigChanged(CastModeFlagInfo castModeFlagInfo) {
        Log.d(TAG, "onMirageWindConfigChanged null/" + this);
        Log.e(TAG, "listener is null");
    }

    @Override // com.oplus.cast.service.sdk.ICastModeFlagChangeListener
    public void onMirageWindowDied(String str) {
        Log.d(TAG, "onMirageWindowDied null/" + this);
        Log.e(TAG, "listener is null");
    }

    @Override // com.oplus.cast.service.sdk.ICastModeFlagChangeListener
    public void onMirageWindowExit(CastModeFlagInfo castModeFlagInfo) {
        Log.d(TAG, "onMirageWindowExit null/" + this);
        Log.e(TAG, "listener is null");
    }

    @Override // com.oplus.cast.service.sdk.ICastModeFlagChangeListener
    public void onMirageWindowShow(CastModeFlagInfo castModeFlagInfo) {
        Log.d(TAG, "onMirageWindowShow null/" + this);
        Log.e(TAG, "listener is null");
    }

    public void setCastModeFlagChangeListener(r73 r73) {
    }
}
