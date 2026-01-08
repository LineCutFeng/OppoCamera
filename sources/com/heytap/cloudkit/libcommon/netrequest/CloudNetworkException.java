package com.heytap.cloudkit.libcommon.netrequest;

import androidx.annotation.Keep;
import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.jd3;
import com.oplus.aiunit.vision.kn3;
import java.io.IOException;
import java.net.UnknownHostException;

@Keep
/* loaded from: classes6.dex */
public class CloudNetworkException {
    private static final String TAG = "CloudNetworkException";

    public static int doException(Throwable th) {
        boolean z;
        if (kn3.a().b == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            el3.b(TAG, "network is disConnected");
            return CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError();
        }
        if (th instanceof UnknownHostException) {
            el3.b(TAG, "--------->UnknownHostException:" + th.getMessage());
            jd3.h(null);
        }
        if (th instanceof IOException) {
            el3.b(TAG, "--------->IOException:" + th.getMessage());
            if (isCancel(th)) {
                return CloudHttpProxy.CloudProxyRspError.EXCEPTION.getError();
            }
            return CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError();
        }
        el3.b(TAG, "send exception msg: " + th.getMessage());
        return CloudHttpProxy.CloudProxyRspError.EXCEPTION.getError();
    }

    private static boolean isCancel(Throwable th) {
        if (th.getMessage() == null || !th.getMessage().contains("Canceled")) {
            return false;
        }
        return true;
    }

    public static boolean isNetworkException(Exception exc) {
        if (doException(exc) == CloudHttpProxy.CloudProxyRspError.NETWORK_ERROR.getError()) {
            return true;
        }
        return false;
    }
}
