package com.heytap.cloudkit.libsync.io.net;

import com.heytap.cloudkit.libcommon.netrequest.CloudHttpProxy;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libsync.io.limit.CloudSpeedLimitController;
import com.oplus.aiunit.vision.xv2;

/* loaded from: classes6.dex */
public class CloudIOHttpProxy {
    private CloudIOHttpProxy() {
    }

    public static <T> CloudBaseResponse<T> execute(xv2<CloudBaseResponse<T>> xv2) {
        CloudBaseResponse<T> execute = CloudHttpProxy.execute(xv2);
        if (execute.code == 200 && (execute.data instanceof CloudIOLimitRsp)) {
            CloudSpeedLimitController.getInstance().setServerLimitConfig(((CloudIOLimitRsp) execute.data).getLimitSpeedMin());
        }
        return execute;
    }
}
