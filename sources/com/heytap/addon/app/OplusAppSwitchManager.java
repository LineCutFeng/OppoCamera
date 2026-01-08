package com.heytap.addon.app;

import android.content.Context;
import com.color.app.ColorAppEnterInfo;
import com.color.app.ColorAppExitInfo;
import com.color.app.ColorAppSwitchConfig;
import com.color.app.ColorAppSwitchManager;
import com.heytap.addon.utils.VersionUtils;
import com.oplus.app.OplusAppEnterInfo;
import com.oplus.app.OplusAppExitInfo;
import com.oplus.app.OplusAppSwitchConfig;
import com.oplus.app.OplusAppSwitchManager;
import com.videoeditor.requestconverter.utils.VideoUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public class OplusAppSwitchManager {
    public static int APP_SWITCH_VERSION;
    public static String EXTRA_NOTIFY_TYPE;
    public static String EXTRA_SWITCH_INFO;
    public static String INTENT_OPLUS_APP_SWITCH;
    public static int NOTIFY_TYPE_ACTIVITY_ENTER;
    public static int NOTIFY_TYPE_ACTIVITY_EXIT;
    public static int NOTIFY_TYPE_APP_ENTER;
    public static int NOTIFY_TYPE_APP_EXIT;
    public static String OPLUS_APP_SWITCH_SAFE_PERMISSIONS;
    private static OplusAppSwitchManager sInstance;
    private ColorAppSwitchManager mAppSwitchManager;
    private Map<OnAppSwitchObserver, Object> mMap = new HashMap();
    private com.oplus.app.OplusAppSwitchManager mOplusAppSwitchManager;

    /* loaded from: classes6.dex */
    public interface OnAppSwitchObserver {
        void onActivityEnter(OplusAppEnterInfo oplusAppEnterInfo);

        void onActivityExit(OplusAppExitInfo oplusAppExitInfo);

        void onAppEnter(OplusAppEnterInfo oplusAppEnterInfo);

        void onAppExit(OplusAppExitInfo oplusAppExitInfo);
    }

    static {
        if (VersionUtils.greaterOrEqualsToR()) {
            APP_SWITCH_VERSION = com.oplus.app.OplusAppSwitchManager.APP_SWITCH_VERSION;
            INTENT_OPLUS_APP_SWITCH = "oppo.intent.action.APP_SWITCH";
            OPLUS_APP_SWITCH_SAFE_PERMISSIONS = VideoUtils.OPPO_COMPONENT_SAFE_PERMISSION;
            EXTRA_NOTIFY_TYPE = "extra_notify_type";
            NOTIFY_TYPE_APP_ENTER = 1;
            NOTIFY_TYPE_APP_EXIT = 2;
            NOTIFY_TYPE_ACTIVITY_ENTER = 3;
            NOTIFY_TYPE_ACTIVITY_EXIT = 4;
            EXTRA_SWITCH_INFO = "extyra_switch_info";
            return;
        }
        APP_SWITCH_VERSION = ColorAppSwitchManager.APP_SWITCH_VERSION;
        EXTRA_NOTIFY_TYPE = "extra_notify_type";
        NOTIFY_TYPE_APP_ENTER = 1;
        NOTIFY_TYPE_APP_EXIT = 2;
        NOTIFY_TYPE_ACTIVITY_ENTER = 3;
        NOTIFY_TYPE_ACTIVITY_EXIT = 4;
        EXTRA_SWITCH_INFO = "extyra_switch_info";
    }

    private OplusAppSwitchManager(com.oplus.app.OplusAppSwitchManager oplusAppSwitchManager) {
        this.mOplusAppSwitchManager = oplusAppSwitchManager;
    }

    public static OplusAppSwitchManager getInstance() {
        if (sInstance == null) {
            synchronized (OplusAppSwitchManager.class) {
                if (sInstance == null) {
                    if (VersionUtils.greaterOrEqualsToR()) {
                        sInstance = new OplusAppSwitchManager(com.oplus.app.OplusAppSwitchManager.getInstance());
                    } else {
                        sInstance = new OplusAppSwitchManager(ColorAppSwitchManager.getInstance());
                    }
                }
            }
        }
        return sInstance;
    }

    public boolean registerAppSwitchObserver(Context context, final OnAppSwitchObserver onAppSwitchObserver, OplusAppSwitchConfig oplusAppSwitchConfig) {
        if (VersionUtils.greaterOrEqualsToR()) {
            if (onAppSwitchObserver != null) {
                AnonymousClass1 r0 = (OplusAppSwitchManager.OnAppSwitchObserver) this.mMap.get(onAppSwitchObserver);
                if (r0 == null) {
                    r0 = new OplusAppSwitchManager.OnAppSwitchObserver() { // from class: com.heytap.addon.app.OplusAppSwitchManager.1
                        public void onActivityEnter(OplusAppEnterInfo oplusAppEnterInfo) {
                            onAppSwitchObserver.onActivityEnter(new OplusAppEnterInfo(oplusAppEnterInfo));
                        }

                        public void onActivityExit(OplusAppExitInfo oplusAppExitInfo) {
                            onAppSwitchObserver.onActivityExit(new OplusAppExitInfo(oplusAppExitInfo));
                        }

                        public void onAppEnter(OplusAppEnterInfo oplusAppEnterInfo) {
                            onAppSwitchObserver.onAppEnter(new OplusAppEnterInfo(oplusAppEnterInfo));
                        }

                        public void onAppExit(OplusAppExitInfo oplusAppExitInfo) {
                            onAppSwitchObserver.onAppExit(new OplusAppExitInfo(oplusAppExitInfo));
                        }
                    };
                    this.mMap.put(onAppSwitchObserver, r0);
                }
                if (oplusAppSwitchConfig == null) {
                    return this.mOplusAppSwitchManager.registerAppSwitchObserver(context, r0, (OplusAppSwitchConfig) null);
                }
                return this.mOplusAppSwitchManager.registerAppSwitchObserver(context, r0, oplusAppSwitchConfig.mOplusAppSwitchConfig);
            } else if (oplusAppSwitchConfig == null) {
                return this.mOplusAppSwitchManager.registerAppSwitchObserver(context, (OplusAppSwitchManager.OnAppSwitchObserver) null, (OplusAppSwitchConfig) null);
            } else {
                return this.mOplusAppSwitchManager.registerAppSwitchObserver(context, (OplusAppSwitchManager.OnAppSwitchObserver) null, oplusAppSwitchConfig.mOplusAppSwitchConfig);
            }
        } else if (onAppSwitchObserver != null) {
            AnonymousClass2 r02 = (ColorAppSwitchManager.OnAppSwitchObserver) this.mMap.get(onAppSwitchObserver);
            if (r02 == null) {
                r02 = new ColorAppSwitchManager.OnAppSwitchObserver() { // from class: com.heytap.addon.app.OplusAppSwitchManager.2
                    public void onActivityEnter(ColorAppEnterInfo colorAppEnterInfo) {
                        onAppSwitchObserver.onActivityEnter(new OplusAppEnterInfo(colorAppEnterInfo));
                    }

                    public void onActivityExit(ColorAppExitInfo colorAppExitInfo) {
                        onAppSwitchObserver.onActivityExit(new OplusAppExitInfo(colorAppExitInfo));
                    }

                    public void onAppEnter(ColorAppEnterInfo colorAppEnterInfo) {
                        onAppSwitchObserver.onAppEnter(new OplusAppEnterInfo(colorAppEnterInfo));
                    }

                    public void onAppExit(ColorAppExitInfo colorAppExitInfo) {
                        onAppSwitchObserver.onAppExit(new OplusAppExitInfo(colorAppExitInfo));
                    }
                };
                this.mMap.put(onAppSwitchObserver, r02);
            }
            if (oplusAppSwitchConfig == null) {
                return this.mAppSwitchManager.registerAppSwitchObserver(context, r02, (ColorAppSwitchConfig) null);
            }
            return this.mAppSwitchManager.registerAppSwitchObserver(context, r02, oplusAppSwitchConfig.mAppSwitchConfig);
        } else if (oplusAppSwitchConfig == null) {
            return this.mAppSwitchManager.registerAppSwitchObserver(context, (ColorAppSwitchManager.OnAppSwitchObserver) null, (ColorAppSwitchConfig) null);
        } else {
            return this.mAppSwitchManager.registerAppSwitchObserver(context, (ColorAppSwitchManager.OnAppSwitchObserver) null, oplusAppSwitchConfig.mAppSwitchConfig);
        }
    }

    public boolean unregisterAppSwitchObserver(Context context, OnAppSwitchObserver onAppSwitchObserver) {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.mMap.remove(onAppSwitchObserver);
            return this.mOplusAppSwitchManager.unregisterAppSwitchObserver(context, (OplusAppSwitchManager.OnAppSwitchObserver) this.mMap.get(onAppSwitchObserver));
        }
        this.mMap.remove(onAppSwitchObserver);
        return this.mAppSwitchManager.unregisterAppSwitchObserver(context, (ColorAppSwitchManager.OnAppSwitchObserver) this.mMap.get(onAppSwitchObserver));
    }

    private OplusAppSwitchManager(ColorAppSwitchManager colorAppSwitchManager) {
        this.mAppSwitchManager = colorAppSwitchManager;
    }
}
