package com.platform.usercenter.tools.device;

import android.content.Context;
import com.platform.usercenter.tools.log.UCLogUtil;

/* loaded from: classes4.dex */
public final class ClientIdUtils {
    private static final String DEFAULT_CLIENT_ID = "000000000000000";
    private static final String TAG = "ClientIdUtils";

    private ClientIdUtils() {
    }

    @Deprecated
    public static String getClientId(Context context) {
        if (context != null) {
            try {
                return UCDeviceInfoUtil.getDeviceId(context);
            } catch (Exception e) {
                UCLogUtil.e(e);
                return DEFAULT_CLIENT_ID;
            }
        } else {
            throw new NullPointerException(UCDeviceInfoUtil.CONTEXT_IS_NULL);
        }
    }
}
