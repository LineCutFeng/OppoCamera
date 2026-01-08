package com.heytap.addon.os;

import android.os.IBinder;
import android.os.IOplusExService;
import android.os.IOppoExService;
import com.heytap.addon.utils.VersionUtils;

/* loaded from: classes6.dex */
public class IOplusExService {
    private static android.os.IOplusExService sIOplusExService;
    private static IOppoExService sIOppoExService;

    /* loaded from: classes6.dex */
    public static class Stub {
        public static IOplusExService asInterface(IBinder iBinder) {
            if (VersionUtils.greaterOrEqualsToR()) {
                android.os.IOplusExService unused = IOplusExService.sIOplusExService = IOplusExService.Stub.asInterface(iBinder);
            } else {
                IOppoExService unused2 = IOplusExService.sIOppoExService = IOppoExService.Stub.asInterface(iBinder);
            }
            return new IOplusExService();
        }
    }

    public boolean registerInputEvent(IOplusExInputCallBack iOplusExInputCallBack) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return sIOplusExService.registerInputEvent(iOplusExInputCallBack.getIOplusExInputCallBack());
        }
        return sIOppoExService.registerInputEvent(iOplusExInputCallBack.getIOppoExInputCallBack());
    }

    public boolean registerRawInputEvent(IOplusExInputCallBack iOplusExInputCallBack) {
        if (VersionUtils.greaterOrEqualsToR()) {
            return sIOplusExService.registerRawInputEvent(iOplusExInputCallBack.getIOplusExInputCallBack());
        }
        return sIOppoExService.registerRawInputEvent(iOplusExInputCallBack.getIOppoExInputCallBack());
    }

    public void unregisterInputEvent(IOplusExInputCallBack iOplusExInputCallBack) {
        if (VersionUtils.greaterOrEqualsToR()) {
            sIOplusExService.unregisterInputEvent(iOplusExInputCallBack.getIOplusExInputCallBack());
        } else {
            sIOppoExService.unregisterInputEvent(iOplusExInputCallBack.getIOppoExInputCallBack());
        }
    }
}
