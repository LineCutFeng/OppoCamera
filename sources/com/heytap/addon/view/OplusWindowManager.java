package com.heytap.addon.view;

import android.util.Log;
import android.view.IOppoWindowManagerImpl;
import android.view.IOppoWindowStateObserver;
import android.view.OppoWindowManager;
import androidx.annotation.NonNull;
import com.heytap.addon.utils.VersionUtils;
import com.heytap.addon.view.IOplusWindowStateObserver;

/* loaded from: classes6.dex */
public class OplusWindowManager {
    private static String TAG = "OplusWindowManager";
    private IOppoWindowManagerImpl mIOppoWindowManager;
    private OppoWindowManager mManager;
    private android.view.OplusWindowManager mOplusWindowManager;

    public OplusWindowManager() {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusWindowManager = new android.view.OplusWindowManager();
        } else if (VersionUtils.greaterOrEqualsToQ()) {
            this.mManager = new OppoWindowManager();
        } else {
            try {
                if (VersionUtils.greaterOrEqualsToN_MR1()) {
                    this.mIOppoWindowManager = new IOppoWindowManagerImpl();
                    return;
                }
                throw new UnsupportedOperationException();
            } catch (Exception e) {
                Log.e(TAG, e.toString());
            }
        }
    }

    public int getLongshotSurfaceLayerByType(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusWindowManager.getLongshotSurfaceLayerByType(i);
        }
        return this.mManager.getLongshotSurfaceLayerByType(i);
    }

    public boolean isInputShow() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusWindowManager.isInputShow();
        }
        if (VersionUtils.greaterOrEqualsToQ()) {
            return this.mManager.isInputShow();
        }
        try {
            if (VersionUtils.greaterOrEqualsToN_MR1()) {
                return this.mIOppoWindowManager.isInputShow();
            }
            throw new UnsupportedOperationException();
        } catch (Exception e) {
            Log.e(TAG, e.toString());
            return false;
        }
    }

    public void registerOplusWindowStateObserver(@NonNull IOplusWindowStateObserver iOplusWindowStateObserver) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusWindowManager.registerOplusWindowStateObserver(new IOplusWindowStateObserver.IOplusWindowStateObserverRImpl(iOplusWindowStateObserver));
        } else {
            this.mManager.registerOppoWindowStateObserver(new IOplusWindowStateObserver.IOplusWindowStateObserverQImpl(iOplusWindowStateObserver));
        }
    }

    public void requestKeyguard(String str) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusWindowManager.requestKeyguard(str);
        } else {
            this.mManager.requestKeyguard(str);
        }
    }

    public void unregisterOplusWindowStateObserver(@NonNull IOplusWindowStateObserver iOplusWindowStateObserver) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mOplusWindowManager.unregisterOplusWindowStateObserver((android.view.IOplusWindowStateObserver) iOplusWindowStateObserver.getWindowStateObserver());
            return;
        }
        this.mManager.unregisterOppoWindowStateObserver((IOppoWindowStateObserver) iOplusWindowStateObserver.getWindowStateObserver());
    }
}
