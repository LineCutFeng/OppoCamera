package com.heytap.cloudkit.libcommon.netrequest;

import android.text.TextUtils;
import androidx.annotation.Keep;
import com.heytap.cloudkit.libcommon.netrequest.bean.CloudBaseResponse;
import com.heytap.cloudkit.libsync.service.CloudDataType;
import com.oplus.aiunit.vision.el3;
import com.oplus.aiunit.vision.lj3;
import com.oplus.aiunit.vision.mz4;
import com.oplus.aiunit.vision.nyi;
import com.oplus.aiunit.vision.xv2;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

@Keep
/* loaded from: classes6.dex */
public class CloudHttpProxy {
    private static final String TAG = "CloudHttpProxy";

    /* loaded from: classes6.dex */
    public enum CloudProxyRspError {
        RSP_NULL(-1),
        RSP_DATA_NULL(-2),
        STOP(-3),
        EXCEPTION(-4),
        NETWORK_ERROR(-5);
        
        private final int error;

        CloudProxyRspError(int i) {
            this.error = i;
        }

        public int getError() {
            return this.error;
        }
    }

    public static <T> CloudBaseResponse<T> execute(xv2<CloudBaseResponse<T>> xv2) {
        CloudDataType cloudDataType;
        try {
            nyi<CloudBaseResponse<T>> execute = xv2.execute();
            if (200 != execute.a()) {
                CloudBaseResponse<T> cloudBaseResponse = new CloudBaseResponse<>();
                cloudBaseResponse.code = execute.a();
                cloudBaseResponse.errmsg = String.format("HTTP_STATUS code:%s, msg %s", Integer.valueOf(execute.a()), execute.c());
                return cloudBaseResponse;
            }
            CloudBaseResponse<T> cloudBaseResponse2 = execute.b;
            if (cloudBaseResponse2 == null) {
                CloudBaseResponse<T> cloudBaseResponse3 = new CloudBaseResponse<>();
                cloudBaseResponse3.code = CloudProxyRspError.RSP_NULL.error;
                cloudBaseResponse3.errmsg = "response is null";
                return cloudBaseResponse3;
            }
            int i = cloudBaseResponse2.code;
            if (i != 200) {
                cloudBaseResponse2.errmsg = String.format("ServerError code:%s, msg %s", Integer.valueOf(i), cloudBaseResponse2.errmsg);
                return cloudBaseResponse2;
            }
            if (!TextUtils.isEmpty(cloudBaseResponse2.mgc)) {
                List<String> pathSegments = xv2.request().url().pathSegments();
                if (pathSegments.size() >= 4 && (cloudDataType = CloudDataType.get(pathSegments.get(3))) != null) {
                    String str = cloudBaseResponse2.mgc;
                    ConcurrentHashMap concurrentHashMap = lj3.f6795a;
                    el3.d("CloudIORouteController", "setMgc new_mgc:" + str);
                    lj3.f6795a.put(cloudDataType, str);
                }
            } else {
                el3.h(TAG, "execute rsp mgc is empty");
            }
            return cloudBaseResponse2;
        } catch (Exception e) {
            CloudBaseResponse<T> cloudBaseResponse4 = new CloudBaseResponse<>();
            el3.b(TAG, "send exception msg: " + e.getMessage());
            cloudBaseResponse4.code = CloudNetworkException.doException(e);
            cloudBaseResponse4.errmsg = mz4.b(e, new StringBuilder("request is exception msg:"));
            return cloudBaseResponse4;
        }
    }
}
