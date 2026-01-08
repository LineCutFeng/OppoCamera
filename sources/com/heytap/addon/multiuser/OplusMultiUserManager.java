package com.heytap.addon.multiuser;

import android.os.UserHandle;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class OplusMultiUserManager {
    private static OplusMultiUserManager sInstance;
    private com.oplus.multiuser.OplusMultiUserManager mOplusMultiUserManager;

    private OplusMultiUserManager(com.oplus.multiuser.OplusMultiUserManager oplusMultiUserManager) {
        this.mOplusMultiUserManager = oplusMultiUserManager;
    }

    public static OplusMultiUserManager getInstance() {
        if (sInstance == null) {
            synchronized (OplusMultiUserManager.class) {
                if (sInstance == null) {
                    if (VersionUtils.greaterOrEqualsToR()) {
                        sInstance = new OplusMultiUserManager(com.oplus.multiuser.OplusMultiUserManager.getInstance());
                    } else {
                        sInstance = new OplusMultiUserManager();
                    }
                }
            }
        }
        return sInstance;
    }

    public boolean isMultiSystemUserHandle(UserHandle userHandle) {
        com.oplus.multiuser.OplusMultiUserManager oplusMultiUserManager;
        if (!VersionUtils.greaterOrEqualsToR() || (oplusMultiUserManager = this.mOplusMultiUserManager) == null) {
            return false;
        }
        return oplusMultiUserManager.isMultiSystemUserHandle(userHandle);
    }

    private OplusMultiUserManager() {
    }
}
