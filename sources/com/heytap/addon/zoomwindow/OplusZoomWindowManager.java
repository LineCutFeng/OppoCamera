package com.heytap.addon.zoomwindow;

import androidx.annotation.NonNull;
import com.color.zoomwindow.ColorZoomWindowManager;
import com.color.zoomwindow.IColorZoomWindowObserver;
import com.heytap.addon.utils.VersionUtils;
import com.heytap.addon.zoomwindow.IOplusZoomWindowObserver;

/* loaded from: classes6.dex */
public class OplusZoomWindowManager {
    public static int WINDOWING_MODE_ZOOM;
    private static OplusZoomWindowManager sInstance;
    private ColorZoomWindowManager mManager;
    private com.oplus.zoomwindow.OplusZoomWindowManager mOplusManager;

    static {
        if (VersionUtils.greaterOrEqualsToR()) {
            WINDOWING_MODE_ZOOM = 100;
        } else {
            WINDOWING_MODE_ZOOM = ColorZoomWindowManager.WINDOWING_MODE_ZOOM;
        }
    }

    private OplusZoomWindowManager(ColorZoomWindowManager colorZoomWindowManager) {
        this.mManager = colorZoomWindowManager;
    }

    public static OplusZoomWindowManager getInstance() {
        if (sInstance == null) {
            synchronized (OplusZoomWindowManager.class) {
                if (sInstance == null) {
                    if (VersionUtils.greaterOrEqualsToR()) {
                        sInstance = new OplusZoomWindowManager(com.oplus.zoomwindow.OplusZoomWindowManager.getInstance());
                    } else if (VersionUtils.greaterOrEqualsToQ()) {
                        sInstance = new OplusZoomWindowManager(ColorZoomWindowManager.getInstance());
                    } else {
                        sInstance = new OplusZoomWindowManager();
                    }
                }
            }
        }
        return sInstance;
    }

    public OplusZoomWindowInfo getCurrentZoomWindowState() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return new OplusZoomWindowInfo(this.mOplusManager.getCurrentZoomWindowState());
        }
        if (VersionUtils.greaterOrEqualsToQ()) {
            return new OplusZoomWindowInfo(this.mManager.getCurrentZoomWindowState());
        }
        return new OplusZoomWindowInfo();
    }

    public boolean isSupportZoomWindowMode() {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusManager.isSupportZoomWindowMode();
        }
        return this.mManager.isSupportZoomWindowMode();
    }

    public boolean registerZoomWindowObserver(@NonNull IOplusZoomWindowObserver iOplusZoomWindowObserver) {
        if (iOplusZoomWindowObserver.isStub()) {
            if (VersionUtils.greaterOrEqualsToR()) {
                return this.mOplusManager.registerZoomWindowObserver(new IOplusZoomWindowObserver.Stub.IOplusZoomWindowObserverStubImplR(iOplusZoomWindowObserver));
            }
            if (VersionUtils.greaterOrEqualsToQ()) {
                return this.mManager.registerZoomWindowObserver(new IOplusZoomWindowObserver.Stub.IColorZoomWindowObserverStubImplQ(iOplusZoomWindowObserver));
            }
            return false;
        } else if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusManager.registerZoomWindowObserver(new IOplusZoomWindowObserver.IOplusZoomWindowObserverRImpl(iOplusZoomWindowObserver));
        } else {
            if (VersionUtils.greaterOrEqualsToQ()) {
                return this.mManager.registerZoomWindowObserver(new IOplusZoomWindowObserver.IOplusZoomWindowObserverQImpl(iOplusZoomWindowObserver));
            }
            return false;
        }
    }

    public boolean unregisterZoomWindowObserver(@NonNull IOplusZoomWindowObserver iOplusZoomWindowObserver) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOplusManager.unregisterZoomWindowObserver((com.oplus.zoomwindow.IOplusZoomWindowObserver) iOplusZoomWindowObserver.getZoomWindowObserver());
        } else if (!VersionUtils.greaterOrEqualsToQ()) {
            return false;
        } else {
            return this.mManager.unregisterZoomWindowObserver((IColorZoomWindowObserver) iOplusZoomWindowObserver.getZoomWindowObserver());
        }
    }

    private OplusZoomWindowManager(com.oplus.zoomwindow.OplusZoomWindowManager oplusZoomWindowManager) {
        this.mOplusManager = oplusZoomWindowManager;
    }

    private OplusZoomWindowManager() {
    }
}
