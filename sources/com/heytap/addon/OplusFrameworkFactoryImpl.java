package com.heytap.addon;

import android.common.ColorFrameworkFactory;
import android.content.Context;
import com.coloros.deepthinker.IColorDeepThinkerManager;
import com.heytap.addon.deepthinker.IOplusDeepThinkerManager;
import com.heytap.addon.deepthinker.OplusDeepThinkerManager;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusFrameworkFactoryImpl {
    private static OplusFrameworkFactoryImpl sInstance;
    private ColorFrameworkFactory colorFrameworkFactory;
    private oplus.android.OplusFrameworkFactoryImpl oplusFrameworkFactory;

    public OplusFrameworkFactoryImpl() {
        if (VersionUtils.greaterOrEqualsToR()) {
            this.oplusFrameworkFactory = oplus.android.OplusFrameworkFactoryImpl.getInstance();
        } else {
            this.colorFrameworkFactory = ColorFrameworkFactory.getInstance();
        }
    }

    public static OplusFrameworkFactoryImpl getInstance() {
        if (sInstance == null) {
            synchronized (OplusFrameworkFactoryImpl.class) {
                if (sInstance == null) {
                    return new OplusFrameworkFactoryImpl();
                }
            }
        }
        return sInstance;
    }

    public IOplusDeepThinkerManager getOplusDeepThinkerManager(Context context) {
        if (VersionUtils.greaterOrEqualsToR()) {
            com.oplus.deepthinker.IOplusDeepThinkerManager oplusDeepThinkerManager = this.oplusFrameworkFactory.getOplusDeepThinkerManager(context);
            if (oplusDeepThinkerManager != null) {
                return new OplusDeepThinkerManager(oplusDeepThinkerManager);
            }
            return null;
        }
        IColorDeepThinkerManager colorDeepThinkerManager = this.colorFrameworkFactory.getColorDeepThinkerManager(context);
        if (colorDeepThinkerManager != null) {
            return new OplusDeepThinkerManager(colorDeepThinkerManager);
        }
        return null;
    }
}
