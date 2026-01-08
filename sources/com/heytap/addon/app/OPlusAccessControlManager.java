package com.heytap.addon.app;

import android.annotation.SuppressLint;
import android.util.Log;
import com.color.app.ColorAccessControlManager;
import com.heytap.addon.utils.VersionUtils;
import com.oplus.app.IOplusAccessControlObserver;
import com.oplus.app.OplusAccessControlInfo;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class OPlusAccessControlManager {
    public static String ACCESS_CONTROL_LOCK_ENABLED = null;
    public static int FLAG_HIDE_ICON = 0;
    private static final String TAG = "OPlusAccessControlManager";
    public static String TYPE_ENCRYPT;
    public static String TYPE_HIDE;
    public static int USER_CURRENT;
    private static OPlusAccessControlManager sInstance;
    private ColorAccessControlManager mColorAccessControlManager;
    private com.oplus.app.OPlusAccessControlManager mOPlusAccessControlManager;
    private Map<IOplusAccessControlObserver, OplusAccessControlObserver> mObserverMap = new HashMap();

    /* loaded from: classes6.dex */
    public class OplusAccessControlObserver extends IOplusAccessControlObserver.Stub {
        private final IOplusAccessControlObserver observer;

        public OplusAccessControlObserver(IOplusAccessControlObserver iOplusAccessControlObserver) {
            this.observer = iOplusAccessControlObserver;
        }

        public void onEncryptEnableChange(boolean z) {
            this.observer.onEncryptEnableChange(z);
        }

        public void onEncryptStateChange(OplusAccessControlInfo oplusAccessControlInfo) {
            this.observer.onEncryptStateChange();
        }

        public void onHideEnableChange(boolean z) {
            this.observer.onHideEnableChange(z);
        }

        public void onHideStateChange(OplusAccessControlInfo oplusAccessControlInfo) {
            this.observer.onHideStateChange();
        }
    }

    static {
        if (VersionUtils.greaterOrEqualsToR()) {
            TYPE_ENCRYPT = "type_encrypt";
            TYPE_HIDE = "type_hide";
            USER_CURRENT = com.oplus.app.OPlusAccessControlManager.USER_CURRENT;
            ACCESS_CONTROL_LOCK_ENABLED = "access_control_lock_enabled";
            FLAG_HIDE_ICON = 1;
            return;
        }
        USER_CURRENT = ColorAccessControlManager.USER_CURRENT;
        ACCESS_CONTROL_LOCK_ENABLED = "access_control_lock_enabled";
        FLAG_HIDE_ICON = 1;
    }

    private OPlusAccessControlManager(com.oplus.app.OPlusAccessControlManager oPlusAccessControlManager) {
        this.mOPlusAccessControlManager = oPlusAccessControlManager;
    }

    public static OPlusAccessControlManager getInstance() {
        if (sInstance == null) {
            synchronized (OPlusAccessControlManager.class) {
                if (sInstance == null) {
                    if (VersionUtils.greaterOrEqualsToR()) {
                        sInstance = new OPlusAccessControlManager(com.oplus.app.OPlusAccessControlManager.getInstance());
                    } else {
                        sInstance = new OPlusAccessControlManager(ColorAccessControlManager.getInstance());
                    }
                }
            }
        }
        return sInstance;
    }

    @SuppressLint({"LongLogTag"})
    public Map<String, Integer> getAccessControlAppsInfo(String str, int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOPlusAccessControlManager.getAccessControlAppsInfo(str, i);
        }
        try {
            return (Map) Class.forName("com.color.app.ColorAccessControlManager").getMethod("getAccessControlAppsInfo", String.class, Integer.TYPE).invoke(this.mColorAccessControlManager, str, Integer.valueOf(i));
        } catch (Throwable th) {
            Log.e(TAG, "getAccessControlAppsInfo: " + th.toString());
            return null;
        }
    }

    public boolean getAccessControlEnabled(String str, int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOPlusAccessControlManager.getAccessControlEnabled(str, i);
        }
        return false;
    }

    public boolean getApplicationAccessControlEnabledAsUser(String str, int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOPlusAccessControlManager.getApplicationAccessControlEnabledAsUser(str, i);
        }
        return this.mColorAccessControlManager.getApplicationAccessControlEnabledAsUser(str, i);
    }

    public Map<String, Integer> getPrivacyAppInfo(int i) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return this.mOPlusAccessControlManager.getPrivacyAppInfo(i);
        }
        return this.mColorAccessControlManager.getPrivacyAppInfo(i);
    }

    public void registerAccessControlObserver(String str, IOplusAccessControlObserver iOplusAccessControlObserver) {
        if (VersionUtils.greaterOrEqualsToR()) {
            OplusAccessControlObserver oplusAccessControlObserver = new OplusAccessControlObserver(iOplusAccessControlObserver);
            this.mObserverMap.put(iOplusAccessControlObserver, oplusAccessControlObserver);
            this.mOPlusAccessControlManager.registerAccessControlObserver(str, oplusAccessControlObserver);
        }
    }

    public void unregisterAccessControlObserver(String str, IOplusAccessControlObserver iOplusAccessControlObserver) {
        OplusAccessControlObserver remove;
        if (VersionUtils.greaterOrEqualsToR() && (remove = this.mObserverMap.remove(iOplusAccessControlObserver)) != null) {
            this.mOPlusAccessControlManager.unregisterAccessControlObserver(str, remove);
        }
    }

    private OPlusAccessControlManager(ColorAccessControlManager colorAccessControlManager) {
        this.mColorAccessControlManager = colorAccessControlManager;
    }
}
